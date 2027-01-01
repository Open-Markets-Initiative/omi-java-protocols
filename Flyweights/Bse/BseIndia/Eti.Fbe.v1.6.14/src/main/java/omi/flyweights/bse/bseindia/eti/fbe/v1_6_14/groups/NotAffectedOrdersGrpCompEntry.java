package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Not Affected Orders Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class NotAffectedOrdersGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #notAffectedOrderId()} starts, from the entry's start.
     */
    public static final int NOT_AFFECTED_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #notAffOrigClOrdId()} starts, from the entry's start.
     */
    public static final int NOT_AFF_ORIG_CL_ORD_ID_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public NotAffectedOrdersGrpCompEntry() {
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
     * Not Affected Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long notAffectedOrderId() {
        return Codec.getLongLE(buffer, offset + NOT_AFFECTED_ORDER_ID_OFFSET);
    }

    /**
     * Not Aff Orig Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long notAffOrigClOrdId() {
        return Codec.getLongLE(buffer, offset + NOT_AFF_ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("notAffectedOrderId=").append(Long.toUnsignedString(notAffectedOrderId()));
        builder.append(", notAffOrigClOrdId=").append(Long.toUnsignedString(notAffOrigClOrdId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
