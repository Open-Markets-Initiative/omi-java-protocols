package omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Affected Orders Group.
 *
 * <p>
 * Total number of order identifiers affected by the OrderMass Action Request. Only used if orders could actually be cancelled otherwise will be set to zero. Must be followed by OrigCIOrdID
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class AffectedOrdersGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #origclordid()} starts, from the entry's start.
     */
    public static final int ORIGCLORDID_OFFSET = 0;

    /**
     * Where {@link #affectedOrderId()} starts, from the entry's start.
     */
    public static final int AFFECTED_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #cxlQuantity()} starts, from the entry's start.
     */
    public static final int CXL_QUANTITY_OFFSET = 28;

    private final TextView origclordidView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public AffectedOrdersGroupEntry() {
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
     * Contains the ClOrd of the cancelled order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origclordid() {
        return origclordidView.wrap(buffer, offset + ORIGCLORDID_OFFSET);
    }

    /**
     * Order ID of an order cancelled by a mass action request.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long affectedOrderId() {
        return Codec.getLongLE(buffer, offset + AFFECTED_ORDER_ID_OFFSET);
    }

    /**
     * Total quantity cancelled for this order.
     *
     * @return the value
     */
    public long cxlQuantity() {
        return Codec.getIntLE(buffer, offset + CXL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("origclordid=").append(origclordid());
        builder.append(", affectedOrderId=").append(Long.toUnsignedString(affectedOrderId()));
        builder.append(", cxlQuantity=").append(cxlQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
