package omi.flyweights.cme.globex.mdp3.sbe.v1_6.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_6.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_6.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Trade Summary Order Id Group.
 *
 * <p>
 * Number of OrderID entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshTradeSummaryOrderIdGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #lastQty()} starts, from the entry's start.
     */
    public static final int LAST_QTY_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshTradeSummaryOrderIdGroupEntry() {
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
     * Unique order identifier as assigned by the exchange
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Quantity bought or sold on this last fill
     *
     * @return the value
     */
    public int lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", lastQty=").append(lastQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
