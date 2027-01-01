package omi.flyweights.cboe.c1options.complextop.pitch.v1_1_54.groups;

import omi.flyweights.cboe.c1options.complextop.pitch.v1_1_54.types.Codec;
import omi.flyweights.cboe.c1options.complextop.pitch.v1_1_54.types.Flyweight;
import omi.flyweights.cboe.c1options.complextop.pitch.v1_1_54.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Edcid Leg.
 *
 * <p>
 * Repeating leg definition group inside the Exchange Designated Complex Instrument Definition message. Repeats Leg Count times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class EdcidLegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #legSymbolShort()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_SHORT_OFFSET = 0;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 6;

    private final TextView legSymbolShortView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public EdcidLegEntry() {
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
     * Option symbol of leg, right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbolShort() {
        return legSymbolShortView.wrap(buffer, offset + LEG_SYMBOL_SHORT_OFFSET);
    }

    /**
     * Option symbol of leg, right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legSymbolShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + LEG_SYMBOL_SHORT_OFFSET);
    }

    /**
     * Leg ratio (positive for buy-side, negative for sell-side). For options this is the number of contracts, for equities this is the number of shares.
     *
     * @return the value
     */
    public int legRatio() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSymbolShort=").append(legSymbolShort());
        builder.append(", legRatio=").append(legRatio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
