package omi.flyweights.cboe.c1options.complextop.pitch.v1_1_66.groups;

import omi.flyweights.cboe.c1options.complextop.pitch.v1_1_66.enums.LegSecurityType;
import omi.flyweights.cboe.c1options.complextop.pitch.v1_1_66.types.Codec;
import omi.flyweights.cboe.c1options.complextop.pitch.v1_1_66.types.Flyweight;
import omi.flyweights.cboe.c1options.complextop.pitch.v1_1_66.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Complex Leg.
 *
 * <p>
 * Repeating leg definition group inside the Complex Instrument Definition Expanded message. Repeats Leg Count times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ComplexLegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #legSymbolLong()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_LONG_OFFSET = 0;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 8;

    /**
     * Where {@link #legSecurityType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_TYPE_OFFSET = 12;

    private final TextView legSymbolLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ComplexLegEntry() {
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
     * Option or Equity Symbol of leg, right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbolLong() {
        return legSymbolLongView.wrap(buffer, offset + LEG_SYMBOL_LONG_OFFSET);
    }

    /**
     * Option or Equity Symbol of leg, right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legSymbolLongRaw() {
        return Codec.getLongBE(buffer, offset + LEG_SYMBOL_LONG_OFFSET);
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
     * O = Leg is an Option instrument, E = Leg is an Equity instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #legSecurityTypeRaw()}
     */
    public LegSecurityType legSecurityType() {
        return LegSecurityType.get(legSecurityTypeRaw());
    }

    /**
     * O = Leg is an Option instrument, E = Leg is an Equity instrument.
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
        builder.append("legSymbolLong=").append(legSymbolLong());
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
