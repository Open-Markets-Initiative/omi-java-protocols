package omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.groups;

import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.enums.LegSecurityType;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.Codec;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.Flyweight;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.TextView;

/**
 * One entry of Option Leg.
 *
 * <p>
 * The following fields repeat Leg Count times for multi-leg strategies. Leg Index is zero-based.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OptionLegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #legSymbol()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 8;

    /**
     * Where {@link #legSecurityType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_TYPE_OFFSET = 12;

    private final TextView legSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OptionLegEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Option Symbol of leg. Six character, base 62.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol() {
        return legSymbolView.wrap(buffer, offset + LEG_SYMBOL_OFFSET);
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
     * O = Leg is an Option instrument
     *
     * @return the value, or null when the protocol declares none for {@link #legSecurityTypeRaw()}
     */
    public LegSecurityType legSecurityType() {
        return LegSecurityType.get(legSecurityTypeRaw());
    }

    /**
     * O = Leg is an Option instrument
     *
     * @return the value as it was sent
     */
    public char legSecurityTypeRaw() {
        return (char) (buffer.getByte(offset + LEG_SECURITY_TYPE_OFFSET) & 0xFF);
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
        LegSecurityType legSecurityType = legSecurityType();
        if (legSecurityType == null) {
            builder.append(", legSecurityType=").append(legSecurityTypeRaw());
        }
        else {
            builder.append(", legSecurityType=").append(legSecurityType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
