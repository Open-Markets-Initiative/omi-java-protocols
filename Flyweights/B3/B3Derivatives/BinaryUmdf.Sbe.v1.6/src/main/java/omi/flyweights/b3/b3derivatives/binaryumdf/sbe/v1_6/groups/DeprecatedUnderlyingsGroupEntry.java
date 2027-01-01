package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.groups;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Deprecated Underlyings Group.
 *
 * <p>
 * noUnderlyings
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class DeprecatedUnderlyingsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #underlyingSecurityId()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #indexPct()} starts, from the entry's start.
     */
    public static final int INDEX_PCT_OFFSET = 8;

    /**
     * The decimal places of {@link #indexPct()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_PCT_DECIMALS = 9;

    /**
     * Where {@link #indexTheoreticalQty()} starts, from the entry's start.
     */
    public static final int INDEX_THEORETICAL_QTY_OFFSET = 16;

    /**
     * The decimal places of {@link #indexTheoreticalQty()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_THEORETICAL_QTY_DECIMALS = 8;

    /**
     * Where {@link #underlyingSymbol()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 24;

    private final TextView underlyingSymbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public DeprecatedUnderlyingsGroupEntry() {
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
     * Underlying instrument's security ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long underlyingSecurityId() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_SECURITY_ID_OFFSET);
    }

    /**
     * Required if this is an equity index instrument. Indicates the percentage that this underlying composes the index.
     *
     * @return the raw integer, the value times ten to the power of INDEX_PCT_DECIMALS
     */
    public long indexPct() {
        return Codec.getLongLE(buffer, offset + INDEX_PCT_OFFSET);
    }

    /**
     * The theoretical quantity of this underlying composing the index. This tag is only used for index instruments.
     *
     * @return the raw integer, the value times ten to the power of INDEX_THEORETICAL_QTY_DECIMALS
     */
    public long indexTheoreticalQty() {
        return Codec.getLongLE(buffer, offset + INDEX_THEORETICAL_QTY_OFFSET);
    }

    /**
     * Underlying instrument's ticker symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("underlyingSecurityId=").append(Long.toUnsignedString(underlyingSecurityId()));
        builder.append(", indexPct=").append(indexPct());
        builder.append(", indexTheoreticalQty=").append(indexTheoreticalQty());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
