package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.TextView;

/**
 * Represents the EstablishMessage message from the OrderEntry protocol.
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
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #keepaliveInterval()} starts, from the message's start.
     */
    public static final int KEEPALIVE_INTERVAL_OFFSET = 8;

    /**
     * Where {@link #credentials()} starts, from the message's start.
     */
    public static final int CREDENTIALS_OFFSET = 12;

    private final TextView credentialsView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * KeepaliveInterval
     *
     * @return the value
     */
    public long keepaliveInterval() {
        return Codec.getIntLE(buffer, offset + KEEPALIVE_INTERVAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Credentials
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView credentials() {
        return credentialsView.wrap(buffer, offset + CREDENTIALS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", keepaliveInterval=").append(keepaliveInterval());
        builder.append(", credentials=").append(credentials());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
