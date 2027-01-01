package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums.CancelOnDisconnectType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.TextView;

/**
 * Represents the EstablishMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * EstablishMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establish Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 43;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #sessionVerId()} starts, from the message's start.
     */
    public static final int SESSION_VER_ID_OFFSET = 4;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 12;

    /**
     * Where {@link #keepAliveInterval()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_INTERVAL_OFFSET = 20;

    /**
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 28;

    /**
     * Where {@link #cancelOnDisconnectType()} starts, from the message's start.
     */
    public static final int CANCEL_ON_DISCONNECT_TYPE_OFFSET = 32;

    /**
     * Where {@link #codTimeoutWindow()} starts, from the message's start.
     */
    public static final int COD_TIMEOUT_WINDOW_OFFSET = 34;

    /**
     * Where {@link #credentialsCredentialsLength()} starts, from the message's start.
     */
    public static final int CREDENTIALS_CREDENTIALS_LENGTH_OFFSET = 42;

    /**
     * Where {@link #credentialsData()} starts, from the message's start.
     */
    public static final int CREDENTIALS_DATA_OFFSET = 43;

    private final TextView credentialsDataView = new TextView(0, (byte) ' ', false, false);

    private int credentialsDataStart;

    private int credentialsDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = CREDENTIALS_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = credentialsCredentialsLength();
        if (count < 0) {
            throw new DecodeException("Establish Message states a Credentials Data of " + count + " bytes");
        }
        credentialsDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        credentialsDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sessionVerID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sessionVerId() {
        return Codec.getLongLE(buffer, offset + SESSION_VER_ID_OFFSET);
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * keepAliveInterval
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long keepAliveInterval() {
        return Codec.getLongLE(buffer, offset + KEEP_ALIVE_INTERVAL_OFFSET);
    }

    /**
     * nextSeqNo
     *
     * @return the value
     */
    public long nextSeqNo() {
        return Codec.getIntLE(buffer, offset + NEXT_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * cancelOnDisconnectType
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOnDisconnectTypeRaw()}
     */
    public CancelOnDisconnectType cancelOnDisconnectType() {
        return CancelOnDisconnectType.get(cancelOnDisconnectTypeRaw());
    }

    /**
     * cancelOnDisconnectType
     *
     * @return the value as it was sent
     */
    public short cancelOnDisconnectTypeRaw() {
        return (short) (buffer.getByte(offset + CANCEL_ON_DISCONNECT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * codTimeoutWindow
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long codTimeoutWindow() {
        return Codec.getLongLE(buffer, offset + COD_TIMEOUT_WINDOW_OFFSET);
    }

    /**
     * Length of credentials data.
     *
     * @return the value
     */
    public short credentialsCredentialsLength() {
        return (short) (buffer.getByte(offset + CREDENTIALS_CREDENTIALS_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Credentials data in ASCII.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView credentialsData() {
        return credentialsDataView.wrap(buffer, offset + CREDENTIALS_DATA_OFFSET, credentialsDataEnd - credentialsDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", sessionVerId=").append(Long.toUnsignedString(sessionVerId()));
        builder.append(", timestamp=").append(timestamp());
        builder.append(", keepAliveInterval=").append(Long.toUnsignedString(keepAliveInterval()));
        builder.append(", nextSeqNo=").append(nextSeqNo());
        CancelOnDisconnectType cancelOnDisconnectType = cancelOnDisconnectType();
        if (cancelOnDisconnectType == null) {
            builder.append(", cancelOnDisconnectType=").append(cancelOnDisconnectTypeRaw());
        }
        else {
            builder.append(", cancelOnDisconnectType=").append(cancelOnDisconnectType.name());
        }
        builder.append(", codTimeoutWindow=").append(Long.toUnsignedString(codTimeoutWindow()));
        builder.append(", credentialsCredentialsLength=").append(credentialsCredentialsLength());
        builder.append(", credentialsData=").append(credentialsData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
