package omi.flyweights.eurex.t7.eti.fbe.v11_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v11_0.enums.SideTrdSubTyp;
import omi.flyweights.eurex.t7.eti.fbe.v11_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v11_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Basket Exec Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BasketExecGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #packageId()} starts, from the entry's start.
     */
    public static final int PACKAGE_ID_OFFSET = 0;

    /**
     * Where {@link #sideMarketSegmentId()} starts, from the entry's start.
     */
    public static final int SIDE_MARKET_SEGMENT_ID_OFFSET = 4;

    /**
     * Where {@link #allocId()} starts, from the entry's start.
     */
    public static final int ALLOC_ID_OFFSET = 8;

    /**
     * Where {@link #sideTrdSubTyp()} starts, from the entry's start.
     */
    public static final int SIDE_TRD_SUB_TYP_OFFSET = 12;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BasketExecGrpCompEntry() {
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
     * Package Id
     *
     * @return the value
     */
    public long packageId() {
        return Codec.getIntLE(buffer, offset + PACKAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side Market Segment Id
     *
     * @return the value
     */
    public int sideMarketSegmentId() {
        return Codec.getIntLE(buffer, offset + SIDE_MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Alloc Id
     *
     * @return the value
     */
    public long allocId() {
        return Codec.getIntLE(buffer, offset + ALLOC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side Trd Sub Typ
     *
     * @return the value, or null when the protocol declares none for {@link #sideTrdSubTypRaw()}
     */
    public SideTrdSubTyp sideTrdSubTyp() {
        return SideTrdSubTyp.get(sideTrdSubTypRaw());
    }

    /**
     * Side Trd Sub Typ
     *
     * @return the value as it was sent
     */
    public int sideTrdSubTypRaw() {
        return Codec.getShortLE(buffer, offset + SIDE_TRD_SUB_TYP_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("packageId=").append(packageId());
        builder.append(", sideMarketSegmentId=").append(sideMarketSegmentId());
        builder.append(", allocId=").append(allocId());
        SideTrdSubTyp sideTrdSubTyp = sideTrdSubTyp();
        if (sideTrdSubTyp == null) {
            builder.append(", sideTrdSubTyp=").append(sideTrdSubTypRaw());
        }
        else {
            builder.append(", sideTrdSubTyp=").append(sideTrdSubTyp.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
