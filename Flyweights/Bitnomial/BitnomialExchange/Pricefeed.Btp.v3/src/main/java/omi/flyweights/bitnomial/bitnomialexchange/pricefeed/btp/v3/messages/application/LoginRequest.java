package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.messages.application;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Codec;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Flyweight;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the LoginRequest message from the Pricefeed protocol.
 *
 * <p>
 * Login request. The Bitnomial trading system requires a Connection to be provisioned in order to login; ConnectionIDs are provided as a hex-encoded byte string that must be converted into a single uint64, and AuthTokens as hex-encoded byte strings
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #connectionId()} starts, from the message's start.
     */
    public static final int CONNECTION_ID_OFFSET = 0;

    /**
     * Where {@link #authToken()} starts, from the message's start.
     */
    public static final int AUTH_TOKEN_OFFSET = 8;

    /**
     * Where {@link #heartbeatInterval()} starts, from the message's start.
     */
    public static final int HEARTBEAT_INTERVAL_OFFSET = 40;

    private final UnsafeBuffer authTokenView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRequest() {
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
     * Connection ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long connectionId() {
        return Codec.getLongLE(buffer, offset + CONNECTION_ID_OFFSET);
    }

    /**
     * Shared secret
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer authToken() {
        authTokenView.wrap(buffer, offset + AUTH_TOKEN_OFFSET, 32);
        return authTokenView;
    }

    /**
     * Heartbeat interval in seconds. If the heartbeat interval is less than or equal to 5 seconds, a default value of 30 seconds will be used instead
     *
     * @return the value
     */
    public short heartbeatInterval() {
        return (short) (buffer.getByte(offset + HEARTBEAT_INTERVAL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("connectionId=").append(Long.toUnsignedString(connectionId()));
        builder.append(", authToken=");
        Codec.appendHex(builder, buffer, offset + AUTH_TOKEN_OFFSET, 32);
        builder.append(", heartbeatInterval=").append(heartbeatInterval());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
