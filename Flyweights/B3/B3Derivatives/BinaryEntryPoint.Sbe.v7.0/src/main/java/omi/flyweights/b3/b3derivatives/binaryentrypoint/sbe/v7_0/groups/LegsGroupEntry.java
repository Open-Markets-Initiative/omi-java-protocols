package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.groups;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums.LegSide;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Legs Group.
 *
 * <p>
 * noLegs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #legSymbol()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #legRatioQty()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_OFFSET = 20;

    /**
     * The decimal places of {@link #legRatioQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_RATIO_QTY_DECIMALS = 7;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 28;

    private final TextView legSymbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegsGroupEntry() {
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
     * Multileg instrument's individual security’s Symbol. See Symbol (55) field for description.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol() {
        return legSymbolView.wrap(buffer, offset + LEG_SYMBOL_OFFSET);
    }

    /**
     * The ratio of quantity for this individual leg relative to the entire multileg security.
     *
     * @return the raw integer, the value times ten to the power of LEG_RATIO_QTY_DECIMALS
     */
    public long legRatioQty() {
        return Codec.getLongLE(buffer, offset + LEG_RATIO_QTY_OFFSET);
    }

    /**
     * The side of this individual leg (multileg security). See Side (54) field for description and values.
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * The side of this individual leg (multileg security). See Side (54) field for description and values.
     *
     * @return the value as it was sent
     */
    public char legSideRaw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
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
        builder.append(", legRatioQty=").append(legRatioQty());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
