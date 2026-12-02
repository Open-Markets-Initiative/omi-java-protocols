package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.session;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.types.Message;

/**
 * Represents the LoginRejectedPacket message from the TotalView protocol.
 *
 * <p>
 * The SoupTcp server sends this packet in response to an invalid Login Request Packet from the client.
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
     * Login Reject Codes
     *
     * @return the character
     */
    public char rejectReasonCode() {
        return (char) (buffer.getByte(offset + REJECT_REASON_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("rejectReasonCode=").append(rejectReasonCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
