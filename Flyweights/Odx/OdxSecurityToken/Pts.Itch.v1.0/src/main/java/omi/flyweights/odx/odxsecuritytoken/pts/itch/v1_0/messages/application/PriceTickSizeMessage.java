package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application;

import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.types.Codec;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.types.Flyweight;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.types.Message;

/**
 * Represents the PriceTickSizeMessage message from the Pts protocol.
 *
 * <p>
 * The Price Tick Size Message is used to communicate tick size information for a given price range.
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
     * Where {@link #priceTickSizeTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_TABLE_ID_OFFSET = 4;

    /**
     * Where {@link #priceTickSize()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_OFFSET = 8;

    /**
     * The decimal places of {@link #priceTickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_TICK_SIZE_DECIMALS = 2;

    /**
     * Where {@link #priceStart()} starts, from the message's start.
     */
    public static final int PRICE_START_OFFSET = 12;

    /**
     * The decimal places of {@link #priceStart()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_START_DECIMALS = 2;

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
     * Number of nanoseconds since last Timestamp Seconds Message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price tick size table identifier.
     *
     * @return the value
     */
    public long priceTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price tick size.
     *
     * @return the raw integer, the value times ten to the power of PRICE_TICK_SIZE_DECIMALS
     */
    public long priceTickSize() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Start of price range for this price tick size.
     *
     * @return the raw integer, the value times ten to the power of PRICE_START_DECIMALS
     */
    public long priceStart() {
        return Codec.getIntBE(buffer, offset + PRICE_START_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", priceTickSizeTableId=").append(priceTickSizeTableId());
        builder.append(", priceTickSize=").append(priceTickSize());
        builder.append(", priceStart=").append(priceStart());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
