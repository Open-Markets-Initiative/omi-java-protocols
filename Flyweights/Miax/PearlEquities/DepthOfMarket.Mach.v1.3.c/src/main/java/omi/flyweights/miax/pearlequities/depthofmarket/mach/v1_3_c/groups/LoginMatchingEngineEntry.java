package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.groups;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.enums.LoginStatus;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Codec;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Login Matching Engine.
 *
 * <p>
 * The login status, trading session and highest sequence number of one matching engine, repeated once for each the login response counts
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LoginMatchingEngineEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #loginStatus()} starts, from the entry's start.
     */
    public static final int LOGIN_STATUS_OFFSET = 0;

    /**
     * Where {@link #tradingSessionId()} starts, from the entry's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 1;

    /**
     * Where {@link #highestSequenceNumber()} starts, from the entry's start.
     */
    public static final int HIGHEST_SEQUENCE_NUMBER_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LoginMatchingEngineEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Login Status
     *
     * @return the value, or null when the protocol declares none for {@link #loginStatusRaw()}
     */
    public LoginStatus loginStatus() {
        return LoginStatus.get(loginStatusRaw());
    }

    /**
     * Login Status
     *
     * @return the value as it was sent
     */
    public char loginStatusRaw() {
        return (char) (buffer.getByte(offset + LOGIN_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The current trading session ID of the corresponding Matching Engine
     *
     * @return the value
     */
    public short tradingSessionId() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * The highest sequence number the server currently has for the client from the Matching Engine
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long highestSequenceNumber() {
        return Codec.getLongLE(buffer, offset + HIGHEST_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LoginStatus loginStatus = loginStatus();
        if (loginStatus == null) {
            builder.append("loginStatus=").append(loginStatusRaw());
        }
        else {
            builder.append("loginStatus=").append(loginStatus.name());
        }
        builder.append(", tradingSessionId=").append(tradingSessionId());
        builder.append(", highestSequenceNumber=").append(Long.toUnsignedString(highestSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
