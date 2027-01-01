package omi.flyweights.eurex.t7.eti.fbe.v5_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v5_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Mm Parameter Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MmParameterGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #exposureDuration()} starts, from the entry's start.
     */
    public static final int EXPOSURE_DURATION_OFFSET = 0;

    /**
     * Where {@link #cumQty()} starts, from the entry's start.
     */
    public static final int CUM_QTY_OFFSET = 8;

    /**
     * Where {@link #pctCount()} starts, from the entry's start.
     */
    public static final int PCT_COUNT_OFFSET = 12;

    /**
     * Where {@link #delta()} starts, from the entry's start.
     */
    public static final int DELTA_OFFSET = 16;

    /**
     * Where {@link #vega()} starts, from the entry's start.
     */
    public static final int VEGA_OFFSET = 20;

    /**
     * Where {@link #productComplex()} starts, from the entry's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 24;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MmParameterGrpCompEntry() {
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
     * Exposure Duration
     *
     * @return the value
     */
    public long exposureDuration() {
        return Codec.getLongLE(buffer, offset + EXPOSURE_DURATION_OFFSET);
    }

    /**
     * Cum Qty
     *
     * @return the value
     */
    public int cumQty() {
        return Codec.getIntLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * Pct Count
     *
     * @return the value
     */
    public int pctCount() {
        return Codec.getIntLE(buffer, offset + PCT_COUNT_OFFSET);
    }

    /**
     * Delta
     *
     * @return the value
     */
    public int delta() {
        return Codec.getIntLE(buffer, offset + DELTA_OFFSET);
    }

    /**
     * Vega
     *
     * @return the value
     */
    public int vega() {
        return Codec.getIntLE(buffer, offset + VEGA_OFFSET);
    }

    /**
     * Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #productComplexRaw()}
     */
    public ProductComplex productComplex() {
        return ProductComplex.get(productComplexRaw());
    }

    /**
     * Product Complex
     *
     * @return the value as it was sent
     */
    public short productComplexRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("exposureDuration=").append(exposureDuration());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", pctCount=").append(pctCount());
        builder.append(", delta=").append(delta());
        builder.append(", vega=").append(vega());
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
