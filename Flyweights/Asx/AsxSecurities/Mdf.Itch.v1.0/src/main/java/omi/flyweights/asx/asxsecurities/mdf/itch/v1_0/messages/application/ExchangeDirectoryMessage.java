package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.TextView;

/**
 * Represents the ExchangeDirectoryMessage message from the Mdf protocol.
 *
 * <p>
 * Disseminated at the start of each trading day for all active Exchanges in the system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExchangeDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Exchange Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 4;

    /**
     * Where {@link #exchangeName()} starts, from the message's start.
     */
    public static final int EXCHANGE_NAME_OFFSET = 8;

    private final TextView exchangeNameView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExchangeDirectoryMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exchange code
     *
     * @return the value
     */
    public long exchangeId() {
        return Codec.getIntBE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exchange Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeName() {
        return exchangeNameView.wrap(buffer, offset + EXCHANGE_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", exchangeId=").append(exchangeId());
        builder.append(", exchangeName=").append(exchangeName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
