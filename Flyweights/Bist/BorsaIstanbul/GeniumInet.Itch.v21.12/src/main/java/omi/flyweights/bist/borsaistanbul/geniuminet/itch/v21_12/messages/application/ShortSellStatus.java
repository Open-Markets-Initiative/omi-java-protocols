package omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.ShortSaleRestriction;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Message;

/**
 * Represents the ShortSellStatus message from the GeniumInet protocol.
 *
 * <p>
 * Indicates the short sell rules of an order book. Sent for order books which might have short sell allowing prior to the start of system. If an order book is absent from this message, clients should assume that the order book has no short selling rules at the start-of-day reference data messages. If short sell rules change during the day for an order book, this message will be re-sent for that order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ShortSellStatus extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Short Sell Status";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #shortSaleRestriction()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ShortSellStatus() {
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
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specifies Short Sell status and what Short Sell validation rule should be used
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionRaw()}
     */
    public ShortSaleRestriction shortSaleRestriction() {
        return ShortSaleRestriction.get(shortSaleRestrictionRaw());
    }

    /**
     * Specifies Short Sell status and what Short Sell validation rule should be used
     *
     * @return the value as it was sent
     */
    public short shortSaleRestrictionRaw() {
        return (short) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        ShortSaleRestriction shortSaleRestriction = shortSaleRestriction();
        if (shortSaleRestriction == null) {
            builder.append(", shortSaleRestriction=").append(shortSaleRestrictionRaw());
        }
        else {
            builder.append(", shortSaleRestriction=").append(shortSaleRestriction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
