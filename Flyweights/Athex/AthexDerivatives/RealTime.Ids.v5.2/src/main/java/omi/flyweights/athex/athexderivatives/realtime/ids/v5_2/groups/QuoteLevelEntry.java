package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.groups;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Level.
 *
 * <p>
 * One Bid and Ask level of the given instrument, repeated as many times as the Quote Levels field states
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteLevelEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #bidPrice()} starts, from the entry's start.
     */
    public static final int BID_PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 9;

    /**
     * The decimal places of {@link #bidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_SIZE_DECIMALS = 2;

    /**
     * Where {@link #bidOrders()} starts, from the entry's start.
     */
    public static final int BID_ORDERS_OFFSET = 26;

    /**
     * Where {@link #askPrice()} starts, from the entry's start.
     */
    public static final int ASK_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #askSize()} starts, from the entry's start.
     */
    public static final int ASK_SIZE_OFFSET = 42;

    /**
     * The decimal places of {@link #askSize()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_SIZE_DECIMALS = 2;

    /**
     * Where {@link #askOrders()} starts, from the entry's start.
     */
    public static final int ASK_ORDERS_OFFSET = 59;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteLevelEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * The best Bid price
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidPrice() {
        return Codec.getTextDecimal(buffer, offset + BID_PRICE_OFFSET, 9, 4, false);
    }

    /**
     * The best Bid volume
     *
     * @return the raw integer, the value times ten to the power of BID_SIZE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidSize() {
        return Codec.getTextDecimal(buffer, offset + BID_SIZE_OFFSET, 17, 2, false);
    }

    /**
     * The number of orders composing the current bid level
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidOrders() {
        return Codec.getDigits(buffer, offset + BID_ORDERS_OFFSET, 7);
    }

    /**
     * The best Ask price
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askPrice() {
        return Codec.getTextDecimal(buffer, offset + ASK_PRICE_OFFSET, 9, 4, false);
    }

    /**
     * The best Ask volume
     *
     * @return the raw integer, the value times ten to the power of ASK_SIZE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askSize() {
        return Codec.getTextDecimal(buffer, offset + ASK_SIZE_OFFSET, 17, 2, false);
    }

    /**
     * The number of orders composing the current ask level
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askOrders() {
        return Codec.getDigits(buffer, offset + ASK_ORDERS_OFFSET, 7);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("bidPrice=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_OFFSET, 9);
        builder.append(", bidSize=");
        Codec.appendText(builder, buffer, offset + BID_SIZE_OFFSET, 17);
        builder.append(", bidOrders=");
        Codec.appendText(builder, buffer, offset + BID_ORDERS_OFFSET, 7);
        builder.append(", askPrice=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_OFFSET, 9);
        builder.append(", askSize=");
        Codec.appendText(builder, buffer, offset + ASK_SIZE_OFFSET, 17);
        builder.append(", askOrders=");
        Codec.appendText(builder, buffer, offset + ASK_ORDERS_OFFSET, 7);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
