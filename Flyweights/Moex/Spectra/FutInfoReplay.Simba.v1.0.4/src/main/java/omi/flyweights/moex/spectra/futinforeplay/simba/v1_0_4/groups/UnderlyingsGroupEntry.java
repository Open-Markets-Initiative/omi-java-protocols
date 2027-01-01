package omi.flyweights.moex.spectra.futinforeplay.simba.v1_0_4.groups;

import omi.flyweights.moex.spectra.futinforeplay.simba.v1_0_4.types.Codec;
import omi.flyweights.moex.spectra.futinforeplay.simba.v1_0_4.types.Flyweight;
import omi.flyweights.moex.spectra.futinforeplay.simba.v1_0_4.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Underlyings Group.
 *
 * <p>
 * NoUnderlyings
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class UnderlyingsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #underlyingSymbol()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #underlyingSecurityId()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ID_OFFSET = 25;

    /**
     * Where {@link #underlyingFutureId()} starts, from the entry's start.
     */
    public static final int UNDERLYING_FUTURE_ID_OFFSET = 29;

    private final TextView underlyingSymbolView = new TextView(25, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public UnderlyingsGroupEntry() {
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
     * Underlying asset code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Futures instrument ID
     *
     * @return the value
     */
    public int underlyingSecurityId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SECURITY_ID_OFFSET);
    }

    /**
     * ID of the base futures instrument, applicable to options only
     *
     * @return the value
     */
    public int underlyingFutureId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_FUTURE_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("underlyingSymbol=").append(underlyingSymbol());
        builder.append(", underlyingSecurityId=").append(underlyingSecurityId());
        builder.append(", underlyingFutureId=").append(underlyingFutureId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
