package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.session;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums.LoginStatus;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Message;

/**
 * Represents the LoginResponse message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * The SesM server sends a Login response packet in response to a Login request packet from the client
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #loginStatus()} starts, from the message's start.
     */
    public static final int LOGIN_STATUS_OFFSET = 0;

    /**
     * Where {@link #sesmSessionId()} starts, from the message's start.
     */
    public static final int SESM_SESSION_ID_OFFSET = 1;

    /**
     * Where {@link #highestSequenceNumber()} starts, from the message's start.
     */
    public static final int HIGHEST_SEQUENCE_NUMBER_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginResponse() {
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
     * The session ID of the session that is now logged into
     *
     * @return the value
     */
    public short sesmSessionId() {
        return (short) (buffer.getByte(offset + SESM_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * The highest sequence number that the server currently has for the client
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long highestSequenceNumber() {
        return Codec.getLongLE(buffer, offset + HIGHEST_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LoginStatus loginStatus = loginStatus();
        if (loginStatus == null) {
            builder.append("loginStatus=").append(loginStatusRaw());
        }
        else {
            builder.append("loginStatus=").append(loginStatus.name());
        }
        builder.append(", sesmSessionId=").append(sesmSessionId());
        builder.append(", highestSequenceNumber=").append(Long.toUnsignedString(highestSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
