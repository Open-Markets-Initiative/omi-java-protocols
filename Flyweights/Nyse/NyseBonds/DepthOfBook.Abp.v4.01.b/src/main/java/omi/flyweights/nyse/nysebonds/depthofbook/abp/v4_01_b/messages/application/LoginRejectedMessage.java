package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.RejectCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Flyweight;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;

/**
 * Represents the LoginRejectedMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent when login fails authentication, the client does not log in within 5 seconds, no order data feed was subscribed to, the sequence number was invalid, no connections are available, or a timeout occurred. The socket is closed afterwards.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 0;

    /**
     * Where {@link #paddingAscii()} starts, from the message's start.
     */
    public static final int PADDING_ASCII_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRejectedMessage() {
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
     * The reason the login was rejected.
     *
     * @return the value, or null when the protocol declares none for {@link #rejectCodeRaw()}
     */
    public RejectCode rejectCode() {
        return RejectCode.get(rejectCodeRaw());
    }

    /**
     * The reason the login was rejected.
     *
     * @return the value as it was sent
     */
    public char rejectCodeRaw() {
        return (char) (buffer.getByte(offset + REJECT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Not used.
     *
     * @return the character
     */
    public char paddingAscii() {
        return (char) (buffer.getByte(offset + PADDING_ASCII_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RejectCode rejectCode = rejectCode();
        if (rejectCode == null) {
            builder.append("rejectCode=").append(rejectCodeRaw());
        }
        else {
            builder.append("rejectCode=").append(rejectCode.name());
        }
        builder.append(", paddingAscii=").append(paddingAscii());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
