package omi.flyweights.asx.asxsecurities.trade.itch.v3_1.messages.application;

import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Codec;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Flyweight;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Message;

/**
 * Represents the TickSizeTableEntryMessage message from the Trade protocol.
 *
 * <p>
 * This message contains information on a tick size for a price range. Together, all Tick Size messages with the same Order Book ID form a complete Tick Size Table. Each order book has a set of Tick Size Table Entries to define its tick size table.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TickSizeTableEntryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tick Size Table Entry Message";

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
     * The decimal places of {@link #priceFrom()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_FROM_DECIMALS = 2;

    /**
     * Where {@link #priceTo()} starts, from the message's start.
     */
    public static final int PRICE_TO_OFFSET = 20;

    /**
     * The decimal places of {@link #priceTo()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_TO_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TickSizeTableEntryMessage() {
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
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book (instrument).
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tick Size for the given price range.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tickSize() {
        return Codec.getLongBE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * Start of price range for this entry.
     *
     * @return the raw integer, the value times ten to the power of PRICE_FROM_DECIMALS
     */
    public int priceFrom() {
        return Codec.getIntBE(buffer, offset + PRICE_FROM_OFFSET);
    }

    /**
     * End of price range for this entry.
     *
     * @return the raw integer, the value times ten to the power of PRICE_TO_DECIMALS
     */
    public int priceTo() {
        return Codec.getIntBE(buffer, offset + PRICE_TO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", tickSize=").append(Long.toUnsignedString(tickSize()));
        builder.append(", priceFrom=").append(priceFrom());
        builder.append(", priceTo=").append(priceTo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
