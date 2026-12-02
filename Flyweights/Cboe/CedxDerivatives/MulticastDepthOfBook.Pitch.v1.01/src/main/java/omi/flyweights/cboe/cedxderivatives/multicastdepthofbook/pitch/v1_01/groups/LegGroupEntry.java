package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.groups;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.TextView;

/**
 * One entry of Leg Group.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #legSymbol()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 6;

    private final TextView legSymbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Option or Future Symbol of leg, right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol() {
        return legSymbolView.wrap(buffer, offset + LEG_SYMBOL_OFFSET);
    }

    /**
     * Leg Ratio (positive for buy-side, negative for sellside).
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
        builder.append("legSymbol=").append(legSymbol());
        builder.append(", legRatio=").append(legRatio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
