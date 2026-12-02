package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Message;

/**
 * Represents the TickSizeTableEntry message from the DepthOfBook protocol.
 *
 * <p>
 * Contains information on a tick size for a price range. Together, all Tick Size messages with the same order book ID form a complete Tick Size Table. The number of decimals in prices are given by the Order Book Directory message for this order book
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TickSizeTableEntry extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tick Size Table Entry";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 8;

    /**
     * Where {@link #priceFrom()} starts, from the message's start.
     */
    public static final int PRICE_FROM_OFFSET = 16;

    /**
     * Where {@link #priceTo()} starts, from the message's start.
     */
    public static final int PRICE_TO_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TickSizeTableEntry() {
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
     * Timestamp - Nanoseconds. Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tick Size for the given price range
     *
     * @return the value
     */
    public long tickSize() {
        return Codec.getLongBE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * Start of price range for this entry
     *
     * @return the value
     */
    public int priceFrom() {
        return Codec.getIntBE(buffer, offset + PRICE_FROM_OFFSET);
    }

    /**
     * End of price range for this entry. Zero (0) means infinity
     *
     * @return the value
     */
    public int priceTo() {
        return Codec.getIntBE(buffer, offset + PRICE_TO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", tickSize=").append(tickSize());
        builder.append(", priceFrom=").append(priceFrom());
        builder.append(", priceTo=").append(priceTo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
