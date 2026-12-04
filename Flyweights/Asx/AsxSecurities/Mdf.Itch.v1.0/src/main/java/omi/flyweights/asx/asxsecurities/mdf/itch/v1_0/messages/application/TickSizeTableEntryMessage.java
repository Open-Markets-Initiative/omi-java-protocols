package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;

/**
 * Represents the TickSizeTableEntryMessage message from the Mdf protocol.
 *
 * <p>
 * Contains information on a tick size for a price range.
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
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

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
    public static final int PRICE_FROM_DECIMALS = 4;

    /**
     * Where {@link #priceTo()} starts, from the message's start.
     */
    public static final int PRICE_TO_OFFSET = 24;

    /**
     * The decimal places of {@link #priceTo()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_TO_DECIMALS = 4;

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
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tick Size for the give price range
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tickSize() {
        return Codec.getLongBE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * Start of price range for this entry. Always set to 4 decimals
     *
     * @return the raw integer, the value times ten to the power of PRICE_FROM_DECIMALS
     */
    public long priceFrom() {
        return Codec.getLongBE(buffer, offset + PRICE_FROM_OFFSET);
    }

    /**
     * End of price range for this entry. Zero (0) means infinity.
     *
     * @return the raw integer, the value times ten to the power of PRICE_TO_DECIMALS
     */
    public long priceTo() {
        return Codec.getLongBE(buffer, offset + PRICE_TO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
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
