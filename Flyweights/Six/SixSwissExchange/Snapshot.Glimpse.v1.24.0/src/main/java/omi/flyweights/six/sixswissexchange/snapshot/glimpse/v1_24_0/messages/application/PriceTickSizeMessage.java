package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application;

import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Codec;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Flyweight;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Message;

/**
 * Represents the PriceTickSizeMessage message from the Snapshot protocol.
 *
 * <p>
 * Shows the Price Tick (Category) of a Security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceTickSizeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Tick Size Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #priceTickTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_TABLE_ID_OFFSET = 4;

    /**
     * Where {@link #priceTickSize()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_OFFSET = 8;

    /**
     * Where {@link #priceStart()} starts, from the message's start.
     */
    public static final int PRICE_START_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceTickSizeMessage() {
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
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the Tick Size Table Id
     *
     * @return the value
     */
    public long priceTickTableId() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price Tick Size
     *
     * @return the value
     */
    public long priceTickSize() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Start of Price for this Tick Size
     *
     * @return the value
     */
    public long priceStart() {
        return Codec.getIntBE(buffer, offset + PRICE_START_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", priceTickTableId=").append(priceTickTableId());
        builder.append(", priceTickSize=").append(priceTickSize());
        builder.append(", priceStart=").append(priceStart());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
