package omi.flyweights.eurex.t7.xti.fbe.v10_1.groups;

import omi.flyweights.eurex.t7.xti.fbe.v10_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v10_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Affected Ord Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class AffectedOrdGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #affectedOrderId()} starts, from the entry's start.
     */
    public static final int AFFECTED_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #affectedOrigClOrdId()} starts, from the entry's start.
     */
    public static final int AFFECTED_ORIG_CL_ORD_ID_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public AffectedOrdGrpCompEntry() {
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
     * Affected Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long affectedOrderId() {
        return Codec.getLongLE(buffer, offset + AFFECTED_ORDER_ID_OFFSET);
    }

    /**
     * Affected Orig Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long affectedOrigClOrdId() {
        return Codec.getLongLE(buffer, offset + AFFECTED_ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("affectedOrderId=").append(Long.toUnsignedString(affectedOrderId()));
        builder.append(", affectedOrigClOrdId=").append(Long.toUnsignedString(affectedOrigClOrdId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
