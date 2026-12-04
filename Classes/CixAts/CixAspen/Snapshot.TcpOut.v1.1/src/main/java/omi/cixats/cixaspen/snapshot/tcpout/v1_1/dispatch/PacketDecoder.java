package omi.cixats.cixaspen.snapshot.tcpout.v1_1.dispatch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.structs.LoginMessage;
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.structs.LoginRejectMessage;
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.structs.SuccessfulLoginMessage;
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.types.ByteOps;
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.types.GroupEntry;
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.types.Message;

/**
 * Walks a Tcp Packet: its headers, then the message it holds, selected through the envelope its Packet Type names: {@link PayloadDispatch}.
 */
public final class PacketDecoder {

    /**
     * The fixed length of the headers ahead of the first message.
     */
    public static final int HEADER_LENGTH = 0;

    /**
     * The fixed length of what follows the last message.
     */
    public static final int TRAILER_LENGTH = 0;

    /**
     * The fixed length of each message's own header.
     */
    public static final int MESSAGE_HEADER_LENGTH = 3;

    private PacketDecoder() {
    }

    /**
     * A decoded message and the bytes of its frame after it.
     *
     * @param message the message
     * @param bytes the bytes of its frame that followed it
     */
    public record Trailing(Message message, byte[] bytes) {
    }

    /**
     * What a packet decoded to.
     *
     * @param messages the messages decoded, in wire order
     * @param undecoded how many messages were passed over because this library does not decode their type
     * @param complete whether every message lay inside the packet and they ended where it ends
     * @param trailing the decoded messages that ended before their frame did
     * @param padding the decoded messages followed by their frame's padding
     * @param sessions the session packets decoded, in wire order, each filling its frame
     */
    public record Decoded(List<Message> messages, int undecoded, boolean complete, List<Trailing> trailing, List<Trailing> padding, List<GroupEntry> sessions) {

        /**
         * Holds unmodifiable copies of its lists.
         *
         * @param messages the messages decoded, in wire order
         * @param undecoded how many messages were passed over because this library does not decode their type
         * @param complete whether every message lay inside the packet and they ended where it ends
         * @param trailing the decoded messages that ended before their frame did
         * @param padding the decoded messages followed by their frame's padding
         * @param sessions the session packets decoded, in wire order, each filling its frame
         */
        public Decoded {
            messages = List.copyOf(messages);
            trailing = List.copyOf(trailing);
            padding = List.copyOf(padding);
            sessions = List.copyOf(sessions);
        }
    }

    /**
     * Decodes one packet.
     *
     * @param data the bytes holding the packet
     * @param offset where the packet starts
     * @param length the packet's length
     * @return the messages decoded, and whether the packet was walked to its end
     */
    public static Decoded decode(byte[] data, int offset, int length) {
        List<Message> messages = new ArrayList<>();
        List<Trailing> trailing = new ArrayList<>();
        List<Trailing> padding = new ArrayList<>();
        List<GroupEntry> sessions = new ArrayList<>();
        if (offset < 0 || length < HEADER_LENGTH + TRAILER_LENGTH || offset + length > data.length) {
            return new Decoded(messages, 0, false, trailing, padding, sessions);
        }

        int limit = offset + length - TRAILER_LENGTH;
        int position = offset + HEADER_LENGTH;
        int undecoded = 0;

        if (position <= limit) {
            if (position + 3 > limit) {
                return new Decoded(messages, undecoded, false, trailing, padding, sessions);
            }

            char packetType = (char) (data[position + 2] & 0xFF);
            if (packetType == 'R' || packetType == 'H') {
                return new Decoded(messages, 0, position + 3 == limit, trailing, padding, sessions);
            }

            if (position + MESSAGE_HEADER_LENGTH > limit) {
                return new Decoded(messages, undecoded, false, trailing, padding, sessions);
            }

            long size = ByteOps.unsigned(data, position + 0, 2, true) - 3 + MESSAGE_HEADER_LENGTH;
            if (size < MESSAGE_HEADER_LENGTH || size > limit - position) {
                return new Decoded(messages, undecoded, false, trailing, padding, sessions);
            }

            int frameEnd = position + (int) size;

            if (packetType == 'L') {
                LoginMessage session = new LoginMessage();
                if (!session.parseFrom(data, position + MESSAGE_HEADER_LENGTH, frameEnd) || position + MESSAGE_HEADER_LENGTH + session.byteLength() != frameEnd) {
                    return new Decoded(messages, undecoded, false, trailing, padding, sessions);
                }
                sessions.add(session);
                return new Decoded(messages, undecoded, frameEnd == limit, trailing, padding, sessions);
            }

            if (packetType == 'A') {
                SuccessfulLoginMessage session = new SuccessfulLoginMessage();
                if (!session.parseFrom(data, position + MESSAGE_HEADER_LENGTH, frameEnd) || position + MESSAGE_HEADER_LENGTH + session.byteLength() != frameEnd) {
                    return new Decoded(messages, undecoded, false, trailing, padding, sessions);
                }
                sessions.add(session);
                return new Decoded(messages, undecoded, frameEnd == limit, trailing, padding, sessions);
            }

            if (packetType == 'J') {
                LoginRejectMessage session = new LoginRejectMessage();
                if (!session.parseFrom(data, position + MESSAGE_HEADER_LENGTH, frameEnd) || position + MESSAGE_HEADER_LENGTH + session.byteLength() != frameEnd) {
                    return new Decoded(messages, undecoded, false, trailing, padding, sessions);
                }
                sessions.add(session);
                return new Decoded(messages, undecoded, frameEnd == limit, trailing, padding, sessions);
            }

            Optional<Message> selected;
            int envelope = 0;
            if (packetType == 'S') {
                envelope = 1;
                if (position + MESSAGE_HEADER_LENGTH + envelope > frameEnd) {
                    return new Decoded(messages, undecoded, false, trailing, padding, sessions);
                }
                selected = PayloadDispatch.decode((char) (data[position + 3] & 0xFF), data, position + MESSAGE_HEADER_LENGTH + envelope, frameEnd);
            } else {
                selected = Optional.empty();
            }
            if (selected.isPresent()) {
                Message message = selected.get();
                if (!message.isDecoded()) {
                    return new Decoded(messages, undecoded, false, trailing, padding, sessions);
                }
                messages.add(message);
                int consumed = position + MESSAGE_HEADER_LENGTH + envelope + message.byteLength();
                if (consumed < frameEnd) {
                    trailing.add(new Trailing(message, Arrays.copyOfRange(data, consumed, frameEnd)));
                }
            } else {
                undecoded++;
            }
            position = frameEnd;
        }

        return new Decoded(messages, undecoded, position == limit, trailing, padding, sessions);
    }
}
