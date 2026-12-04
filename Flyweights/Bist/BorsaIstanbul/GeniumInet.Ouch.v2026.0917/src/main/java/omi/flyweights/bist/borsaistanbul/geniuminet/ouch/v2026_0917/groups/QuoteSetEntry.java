package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.groups;

import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Flyweight;

/**
 * One entry of Quote Set.
 *
 * <p>
 * One double-sided quote entry in a repeating Mass Quote QuoteSet group. Repeats No Quote Entries times, up to a maximum of 5, within the containing Mass Quote message.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteSetEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #orderBookId()} starts, from the entry's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 0;

    /**
     * Where {@link #bidPrice()} starts, from the entry's start.
     */
    public static final int BID_PRICE_OFFSET = 4;

    /**
     * Where {@link #offerPrice()} starts, from the entry's start.
     */
    public static final int OFFER_PRICE_OFFSET = 8;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 12;

    /**
     * Where {@link #offerSize()} starts, from the entry's start.
     */
    public static final int OFFER_SIZE_OFFSET = 20;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteSetEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Order book identifier
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid price. Number of decimals and allowed tick steps are given by the Order book Directory message in ITCH
     *
     * @return the value
     */
    public int bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Offer price. Number of decimals and allowed tick steps are given by the Order book Directory message in ITCH
     *
     * @return the value
     */
    public int offerPrice() {
        return Codec.getIntBE(buffer, offset + OFFER_PRICE_OFFSET);
    }

    /**
     * Bid quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidSize() {
        return Codec.getLongBE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * Offer quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerSize() {
        return Codec.getLongBE(buffer, offset + OFFER_SIZE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderBookId=").append(orderBookId());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", offerPrice=").append(offerPrice());
        builder.append(", bidSize=").append(Long.toUnsignedString(bidSize()));
        builder.append(", offerSize=").append(Long.toUnsignedString(offerSize()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
