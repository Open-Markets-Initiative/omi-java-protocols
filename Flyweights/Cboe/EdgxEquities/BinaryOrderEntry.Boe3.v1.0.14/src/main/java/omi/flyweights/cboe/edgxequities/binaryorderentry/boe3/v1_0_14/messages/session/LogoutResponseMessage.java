package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.messages.session;

import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.enums.LogoutReason;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.types.Flyweight;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.types.Message;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.types.TextView;

/**
 * Represents the LogoutResponseMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Logout Response is usually sent in response to a Logout Request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogoutResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #logoutReason()} starts, from the message's start.
     */
    public static final int LOGOUT_REASON_OFFSET = 0;

    /**
     * Where {@link #logoutReasonText()} starts, from the message's start.
     */
    public static final int LOGOUT_REASON_TEXT_OFFSET = 1;

    private final TextView logoutReasonTextView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogoutResponseMessage() {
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
     * reason for the logout
     *
     * @return the value, or null when the protocol declares none for {@link #logoutReasonRaw()}
     */
    public LogoutReason logoutReason() {
        return LogoutReason.get(logoutReasonRaw());
    }

    /**
     * reason for the logout
     *
     * @return the value as it was sent
     */
    public char logoutReasonRaw() {
        return (char) (buffer.getByte(offset + LOGOUT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human-readable text with additional information about the reason for logout
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView logoutReasonText() {
        return logoutReasonTextView.wrap(buffer, offset + LOGOUT_REASON_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LogoutReason logoutReason = logoutReason();
        if (logoutReason == null) {
            builder.append("logoutReason=").append(logoutReasonRaw());
        }
        else {
            builder.append("logoutReason=").append(logoutReason.name());
        }
        builder.append(", logoutReasonText=").append(logoutReasonText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
