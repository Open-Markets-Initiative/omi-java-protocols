package omi.tmx.tsxalpha.quantumfeedlevel1.xmt.v2_1.dispatch;

import java.util.Optional;
import java.util.OptionalLong;
import omi.tmx.tsxalpha.quantumfeedlevel1.xmt.v2_1.messages.session.HeartbeatBody;
import omi.tmx.tsxalpha.quantumfeedlevel1.xmt.v2_1.types.Message;

/**
 * Selects the message a Packet Body branch holds by its Msg Type.
 *
 * <p>Messages it may select that this library does not decode: BusinessBodies.</p>
 */
public final class PacketBodyDispatch {

    private PacketBodyDispatch() {
    }

    /**
     * Decodes the message a Msg Type selects, given none of the values outside it that its rules read.
     *
     * @param msgType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char msgType, byte[] data, int offset, int end) {
        return decode(msgType, OptionalLong.empty(), data, offset, end);
    }

    /**
     * Decodes the message a Msg Type selects.
     *
     * @param msgType the value read ahead of the message
     * @param numBodyInput the NumBody outside the message, where its reader has it
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char msgType, OptionalLong numBodyInput, byte[] data, int offset, int end) {
        Message message;
        if (msgType == '0') {
            message = new HeartbeatBody();
        } else {
            return Optional.empty();
        }

        if (message instanceof HeartbeatBody selected && numBodyInput.isPresent()) {
            selected.numBodyInput(numBodyInput.getAsLong());
        }
        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
