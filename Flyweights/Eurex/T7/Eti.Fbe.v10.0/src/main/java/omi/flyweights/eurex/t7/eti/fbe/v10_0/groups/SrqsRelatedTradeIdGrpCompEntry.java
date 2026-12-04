package omi.flyweights.eurex.t7.eti.fbe.v10_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Flyweight;

/**
 * One entry of Srqs Related Trade Id Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SrqsRelatedTradeIdGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #srqsRelatedTradeId()} starts, from the entry's start.
     */
    public static final int SRQS_RELATED_TRADE_ID_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SrqsRelatedTradeIdGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Srqs Related Trade Id
     *
     * @return the value
     */
    public long srqsRelatedTradeId() {
        return Codec.getIntLE(buffer, offset + SRQS_RELATED_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("srqsRelatedTradeId=").append(srqsRelatedTradeId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
