package omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.messages.application;

import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Codec;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Flyweight;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Message;

/**
 * Represents the PriceTickSizeMessage message from the TotalView protocol.
 *
 * <p>
 * Orderbook price tick table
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
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tickSizeTableId()} starts, from the message's start.
     */
    public static final int TICK_SIZE_TABLE_ID_OFFSET = 4;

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
     * Nanoseconds since last Time Stamp seconds message
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the Tick Size Table id
     *
     * @return the value
     */
    public long tickSizeTableId() {
        return Codec.getIntBE(buffer, offset + TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price tick size
     *
     * @return the value
     */
    public long priceTickSize() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Start of price for this tick size
     *
     * @return the value
     */
    public long priceStart() {
        return Codec.getIntBE(buffer, offset + PRICE_START_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tickSizeTableId=").append(tickSizeTableId());
        builder.append(", priceTickSize=").append(priceTickSize());
        builder.append(", priceStart=").append(priceStart());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
