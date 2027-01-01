package omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.groups;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.LegRatioSign;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Instrument Leg.
 *
 * <p>
 * Instrument Leg Repeating Group
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class InstrumentLegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #legRatioSign()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_SIGN_OFFSET = 0;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 1;

    /**
     * Where {@link #legSymbol()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_OFFSET = 9;

    private final TextView legSymbolView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public InstrumentLegEntry() {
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
     * + : Buy the leg
     *
     * @return the value, or null when the protocol declares none for {@link #legRatioSignRaw()}
     */
    public LegRatioSign legRatioSign() {
        return LegRatioSign.get(legRatioSignRaw());
    }

    /**
     * + : Buy the leg
     *
     * @return the value as it was sent
     */
    public char legRatioSignRaw() {
        return (char) (buffer.getByte(offset + LEG_RATIO_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Quantity (bought or sold)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long legRatio() {
        return Codec.getDigits(buffer, offset + LEG_RATIO_OFFSET, 8);
    }

    /**
     * Instrument External Code of the leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol() {
        return legSymbolView.wrap(buffer, offset + LEG_SYMBOL_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LegRatioSign legRatioSign = legRatioSign();
        if (legRatioSign == null) {
            builder.append("legRatioSign=").append(legRatioSignRaw());
        }
        else {
            builder.append("legRatioSign=").append(legRatioSign.name());
        }
        builder.append(", legRatio=");
        Codec.appendText(builder, buffer, offset + LEG_RATIO_OFFSET, 8);
        builder.append(", legSymbol=").append(legSymbol());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
