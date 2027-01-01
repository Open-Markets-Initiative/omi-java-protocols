package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Package Components Group.
 *
 * <p>
 * PackageComponents
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PackageComponentsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #legSymbolIndex()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 4;

    /**
     * Where {@link #legLastPx()} starts, from the entry's start.
     */
    public static final int LEG_LAST_PX_OFFSET = 8;

    /**
     * Where {@link #legLastQty()} starts, from the entry's start.
     */
    public static final int LEG_LAST_QTY_OFFSET = 16;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PackageComponentsGroupEntry() {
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
     * legSymbolIndex
     *
     * @return the value
     */
    public long legSymbolIndex() {
        return Codec.getIntLE(buffer, offset + LEG_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * legRatio
     *
     * @return the value
     */
    public long legRatio() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * legLastPx
     *
     * @return the value
     */
    public long legLastPx() {
        return Codec.getLongLE(buffer, offset + LEG_LAST_PX_OFFSET);
    }

    /**
     * legLastQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long legLastQty() {
        return Codec.getLongLE(buffer, offset + LEG_LAST_QTY_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSymbolIndex=").append(legSymbolIndex());
        builder.append(", legRatio=").append(legRatio());
        builder.append(", legLastPx=").append(legLastPx());
        builder.append(", legLastQty=").append(Long.toUnsignedString(legLastQty()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
