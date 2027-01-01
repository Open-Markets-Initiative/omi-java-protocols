package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums.LogoutReason;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Message;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.TextView;

/**
 * Represents the LogoutRequest message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * The client may send a Logout request packet to request the connection be terminated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogoutRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout Request";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * Where {@link #logoutReason()} starts, from the message's start.
     */
    public static final int LOGOUT_REASON_OFFSET = 0;

    /**
     * Where {@link #logoutText()} starts, from the message's start.
     */
    public static final int LOGOUT_TEXT_OFFSET = 1;

    private final TextView logoutTextView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogoutRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #logoutText()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        long given = (long) end - offset;
        return (int) (given < length ? length : given);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Reason
     *
     * @return the value, or null when the protocol declares none for {@link #logoutReasonRaw()}
     */
    public LogoutReason logoutReason() {
        return LogoutReason.get(logoutReasonRaw());
    }

    /**
     * Reason
     *
     * @return the value as it was sent
     */
    public char logoutReasonRaw() {
        return (char) (buffer.getByte(offset + LOGOUT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Free form human readable text to provide more details beyond the reasons mentioned above
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView logoutText() {
        return logoutTextView.wrap(buffer, offset + LOGOUT_TEXT_OFFSET, byteLength() - LOGOUT_TEXT_OFFSET);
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
        builder.append(", logoutText=").append(logoutText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
