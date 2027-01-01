package omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.groups;

import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.enums.Side;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.types.Codec;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Snapshot Price Point.
 *
 * <p>
 * Snapshot Message Price Point
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SnapshotPricePointEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 0;

    /**
     * Where {@link #volume()} starts, from the entry's start.
     */
    public static final int VOLUME_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 8;

    /**
     * Where {@link #numOrders()} starts, from the entry's start.
     */
    public static final int NUM_ORDERS_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SnapshotPricePointEntry() {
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
     * This field contains the price point. Use the Price scale from the symbol mapping index.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the total interest quantity in shares at a price point
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field indicates the side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * This field indicates the side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * This field contains the number of orders at the current price point
     *
     * @return the value
     */
    public int numOrders() {
        return Codec.getShortLE(buffer, offset + NUM_ORDERS_OFFSET) & 0xFFFF;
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
        builder.append(", volume=").append(volume());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", numOrders=").append(numOrders());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
