package omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.messages.session;

import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.enums.MsgType;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.types.Codec;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.types.DecodeException;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.types.Flyweight;
import omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_6.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the ClientSeqMsg message from the StreamProtocol protocol.
 *
 * <p>
 * Used to transmit a stream message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClientSeqMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Client Seq Msg";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 36;

    /**
     * Where {@link #msgType()} starts, from the message's start.
     */
    public static final int MSG_TYPE_OFFSET = 0;

    /**
     * Where {@link #msgLength()} starts, from the message's start.
     */
    public static final int MSG_LENGTH_OFFSET = 2;

    /**
     * Where {@link #sess()} starts, from the message's start.
     */
    public static final int SESS_OFFSET = 4;

    /**
     * Where {@link #user()} starts, from the message's start.
     */
    public static final int USER_OFFSET = 8;

    /**
     * Where {@link #seq()} starts, from the message's start.
     */
    public static final int SEQ_OFFSET = 12;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 20;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 24;

    /**
     * Where {@link #seqMsgType()} starts, from the message's start.
     */
    public static final int SEQ_MSG_TYPE_OFFSET = 32;

    /**
     * Where {@link #seqMsgLength()} starts, from the message's start.
     */
    public static final int SEQ_MSG_LENGTH_OFFSET = 34;

    /**
     * Where {@link #clientSequencedMessage()} starts, from the message's start.
     */
    public static final int CLIENT_SEQUENCED_MESSAGE_OFFSET = 36;

    private final UnsafeBuffer clientSequencedMessageView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClientSeqMsg() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #clientSequencedMessage()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #seqMsgLength()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = seqMsgLength();
        if (stated < 0 || stated + -4 < 0) {
            throw new DecodeException("Client Seq Msg states a Client Sequenced Message of " + stated + " bytes, adjusted by -4");
        }
        length += stated + -4;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Pillar stream message type
     *
     * @return the value, or null when the protocol declares none for {@link #msgTypeRaw()}
     */
    public MsgType msgType() {
        return MsgType.get(msgTypeRaw());
    }

    /**
     * Pillar stream message type
     *
     * @return the value as it was sent
     */
    public int msgTypeRaw() {
        return Codec.getShortLE(buffer, offset + MSG_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Total message length, including this header
     *
     * @return the value
     */
    public int msgLength() {
        return Codec.getShortLE(buffer, offset + MSG_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * 32 bit session id
     *
     * @return the value
     */
    public long sess() {
        return Codec.getIntLE(buffer, offset + SESS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Id of stream within session
     *
     * @return the value
     */
    public long user() {
        return Codec.getIntLE(buffer, offset + USER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number, starting from 1
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long seq() {
        return Codec.getLongLE(buffer, offset + SEQ_OFFSET);
    }

    /**
     * 4 bytes reserved for future use
     *
     * @return the value
     */
    public long reserved() {
        return Codec.getIntLE(buffer, offset + RESERVED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Code identifying this message type
     *
     * @return the value
     */
    public int seqMsgType() {
        return Codec.getShortLE(buffer, offset + SEQ_MSG_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Length of sequenced data message including this field
     *
     * @return the value
     */
    public int seqMsgLength() {
        return Codec.getShortLE(buffer, offset + SEQ_MSG_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Raw sequenced message bytes sent by the member firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer clientSequencedMessage() {
        clientSequencedMessageView.wrap(buffer, offset + CLIENT_SEQUENCED_MESSAGE_OFFSET, byteLength() - CLIENT_SEQUENCED_MESSAGE_OFFSET);
        return clientSequencedMessageView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MsgType msgType = msgType();
        if (msgType == null) {
            builder.append("msgType=").append(msgTypeRaw());
        }
        else {
            builder.append("msgType=").append(msgType.name());
        }
        builder.append(", msgLength=").append(msgLength());
        builder.append(", sess=").append(sess());
        builder.append(", user=").append(user());
        builder.append(", seq=").append(Long.toUnsignedString(seq()));
        builder.append(", reserved=").append(reserved());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", seqMsgType=").append(seqMsgType());
        builder.append(", seqMsgLength=").append(seqMsgLength());
        builder.append(", clientSequencedMessage=").append('[').append(clientSequencedMessage().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
