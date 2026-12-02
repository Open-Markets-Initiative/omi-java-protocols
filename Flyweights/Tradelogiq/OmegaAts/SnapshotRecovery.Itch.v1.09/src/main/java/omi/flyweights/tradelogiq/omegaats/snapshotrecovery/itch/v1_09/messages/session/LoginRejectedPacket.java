package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.session;

import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums.RejectReasonCode;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Message;

/**
 * Represents the LoginRejectedPacket message from the SnapshotRecovery protocol.
 *
 * <p>
 * The server sends this packet in response to an invalid Login Request Packet from the client and closes the socket connection
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRejectedPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Rejected Packet";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #rejectReasonCode()} starts, from the message's start.
     */
    public static final int REJECT_REASON_CODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRejectedPacket() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Why the login was rejected
     *
     * @return the value, or null when the protocol declares none for {@link #rejectReasonCodeRaw()}
     */
    public RejectReasonCode rejectReasonCode() {
        return RejectReasonCode.get(rejectReasonCodeRaw());
    }

    /**
     * Why the login was rejected
     *
     * @return the value as it was sent
     */
    public char rejectReasonCodeRaw() {
        return (char) (buffer.getByte(offset + REJECT_REASON_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RejectReasonCode rejectReasonCode = rejectReasonCode();
        if (rejectReasonCode == null) {
            builder.append("rejectReasonCode=").append(rejectReasonCodeRaw());
        }
        else {
            builder.append("rejectReasonCode=").append(rejectReasonCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
