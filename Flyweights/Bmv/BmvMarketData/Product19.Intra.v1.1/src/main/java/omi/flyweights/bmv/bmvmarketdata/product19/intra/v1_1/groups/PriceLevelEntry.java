package omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.groups;

import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Price Level.
 *
 * <p>
 * One price level of the Depth message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PriceLevelEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #numberOfOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OFFSET = 8;

    /**
     * Where {@link #volume()} starts, from the entry's start.
     */
    public static final int VOLUME_OFFSET = 10;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PriceLevelEntry() {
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
     * Level price (Document label: Price-1)
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Level number of orders (Document label: Number of orders-1)
     *
     * @return the value
     */
    public short numberOfOrders() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_ORDERS_OFFSET);
    }

    /**
     * Traded stocks
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("price=").append(price());
        builder.append(", numberOfOrders=").append(numberOfOrders());
        builder.append(", volume=").append(volume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
