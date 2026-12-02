package omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Message;

/**
 * Represents the LogonRejectedMessage message from the Top protocol.
 *
 * <p>
 * Logon Rejected Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonRejectedMessage() {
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
     * "A" = Authentication or authorization problem (currently the only reason sent)
     *
     * @return the character
     */
    public char rejectReason() {
        return (char) (buffer.getByte(offset + REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("rejectReason=").append(rejectReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
