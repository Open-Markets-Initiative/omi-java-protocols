package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.TextView;

/**
 * Represents the NegotiateMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * NegotiateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NegotiateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Negotiate Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 32;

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
     * Where {@link #enteringFirm()} starts, from the message's start.
     */
    public static final int ENTERING_FIRM_OFFSET = 20;

    /**
     * Where {@link #onbehalfFirm()} starts, from the message's start.
     */
    public static final int ONBEHALF_FIRM_OFFSET = 24;

    /**
     * Where {@link #credentialsCredentialsLength()} starts, from the message's start.
     */
    public static final int CREDENTIALS_CREDENTIALS_LENGTH_OFFSET = 28;

    /**
     * Where {@link #credentialsData()} starts, from the message's start.
     */
    public static final int CREDENTIALS_DATA_OFFSET = 29;

    private final TextView credentialsDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView clientIpDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView clientAppNameDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView clientAppVersionDataView = new TextView(0, (byte) ' ', false, false);

    private int credentialsDataStart;

    private int credentialsDataEnd;

    private int clientIpDataStart;

    private int clientIpDataEnd;

    private int clientAppNameDataStart;

    private int clientAppNameDataEnd;

    private int clientAppVersionDataStart;

    private int clientAppVersionDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NegotiateMessage() {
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
            throw new DecodeException("Negotiate Message states a Credentials Data of " + count + " bytes");
        }
        credentialsDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        credentialsDataEnd = (int) at;

        at = credentialsDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = clientIpClientIpLength();
        if (count < 0) {
            throw new DecodeException("Negotiate Message states a Client Ip Data of " + count + " bytes");
        }
        clientIpDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clientIpDataEnd = (int) at;

        at = clientIpDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = clientAppNameClientAppNameLength();
        if (count < 0) {
            throw new DecodeException("Negotiate Message states a Client App Name Data of " + count + " bytes");
        }
        clientAppNameDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clientAppNameDataEnd = (int) at;

        at = clientAppNameDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = clientAppVersionClientAppVersionLength();
        if (count < 0) {
            throw new DecodeException("Negotiate Message states a Client App Version Data of " + count + " bytes");
        }
        clientAppVersionDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clientAppVersionDataEnd = (int) at;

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
     * enteringFirm
     *
     * @return the value
     */
    public long enteringFirm() {
        return Codec.getIntLE(buffer, offset + ENTERING_FIRM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * onbehalfFirm
     *
     * @return the value
     */
    public long onbehalfFirm() {
        return Codec.getIntLE(buffer, offset + ONBEHALF_FIRM_OFFSET) & 0xFFFFFFFFL;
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

    /**
     * Length of client system information.
     *
     * @return the value
     */
    public short clientIpClientIpLength() {
        return (short) (buffer.getByte(offset + offsetOfClientIpClientIpLength()) & 0xFF);
    }

    private int offsetOfClientIpClientIpLength() {
        return credentialsDataEnd;
    }

    /**
     * Client system information.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clientIpData() {
        return clientIpDataView.wrap(buffer, offset + offsetOfClientIpData(), clientIpDataEnd - clientIpDataStart);
    }

    private int offsetOfClientIpData() {
        return credentialsDataEnd + 1;
    }

    /**
     * Length of client system information.
     *
     * @return the value
     */
    public short clientAppNameClientAppNameLength() {
        return (short) (buffer.getByte(offset + offsetOfClientAppNameClientAppNameLength()) & 0xFF);
    }

    private int offsetOfClientAppNameClientAppNameLength() {
        return clientIpDataEnd;
    }

    /**
     * Client system information.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clientAppNameData() {
        return clientAppNameDataView.wrap(buffer, offset + offsetOfClientAppNameData(), clientAppNameDataEnd - clientAppNameDataStart);
    }

    private int offsetOfClientAppNameData() {
        return clientIpDataEnd + 1;
    }

    /**
     * Length of client system information.
     *
     * @return the value
     */
    public short clientAppVersionClientAppVersionLength() {
        return (short) (buffer.getByte(offset + offsetOfClientAppVersionClientAppVersionLength()) & 0xFF);
    }

    private int offsetOfClientAppVersionClientAppVersionLength() {
        return clientAppNameDataEnd;
    }

    /**
     * Client system information.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clientAppVersionData() {
        return clientAppVersionDataView.wrap(buffer, offset + offsetOfClientAppVersionData(), clientAppVersionDataEnd - clientAppVersionDataStart);
    }

    private int offsetOfClientAppVersionData() {
        return clientAppNameDataEnd + 1;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", sessionVerId=").append(Long.toUnsignedString(sessionVerId()));
        builder.append(", timestamp=").append(timestamp());
        builder.append(", enteringFirm=").append(enteringFirm());
        builder.append(", onbehalfFirm=").append(onbehalfFirm());
        builder.append(", credentialsCredentialsLength=").append(credentialsCredentialsLength());
        builder.append(", credentialsData=").append(credentialsData());
        builder.append(", clientIpClientIpLength=").append(clientIpClientIpLength());
        builder.append(", clientIpData=").append(clientIpData());
        builder.append(", clientAppNameClientAppNameLength=").append(clientAppNameClientAppNameLength());
        builder.append(", clientAppNameData=").append(clientAppNameData());
        builder.append(", clientAppVersionClientAppVersionLength=").append(clientAppVersionClientAppVersionLength());
        builder.append(", clientAppVersionData=").append(clientAppVersionData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
