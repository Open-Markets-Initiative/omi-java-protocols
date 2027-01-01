package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.LegSide;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Legs Group.
 *
 * <p>
 * NoLegs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #legInstrumentId()} starts, from the entry's start.
     */
    public static final int LEG_INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #legSymbol()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #legProduct()} starts, from the entry's start.
     */
    public static final int LEG_PRODUCT_OFFSET = 29;

    /**
     * Where {@link #legRatioQuantity()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QUANTITY_OFFSET = 37;

    /**
     * The decimal places of {@link #legRatioQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_RATIO_QUANTITY_DECIMALS = 0;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 45;

    private final TextView legSymbolView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView legProductView = new TextView(8, (byte) '\u0000', false, true);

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
     * Unique numeric ID of the leg instrument. The ID is used to reference instrument definition message of the leg transmitted in the snapshot line for getting details and all information data fields from it
     *
     * @return the value
     */
    public int legInstrumentId() {
        return Codec.getIntLE(buffer, offset + LEG_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Leg instrument symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol() {
        return legSymbolView.wrap(buffer, offset + LEG_SYMBOL_OFFSET);
    }

    /**
     * Leg instrument product
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legProduct() {
        return legProductView.wrap(buffer, offset + LEG_PRODUCT_OFFSET);
    }

    /**
     * Leg instrument product
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legProductRaw() {
        return Codec.getLongBE(buffer, offset + LEG_PRODUCT_OFFSET);
    }

    /**
     * Leg quantity in a single quantity of the multi-leg instrument
     *
     * @return the raw integer, the value times ten to the power of LEG_RATIO_QUANTITY_DECIMALS
     */
    public long legRatioQuantity() {
        return Codec.getLongLE(buffer, offset + LEG_RATIO_QUANTITY_OFFSET);
    }

    /**
     * Leg side
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Leg side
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
        builder.append("legInstrumentId=").append(legInstrumentId());
        builder.append(", legSymbol=").append(legSymbol());
        builder.append(", legProduct=").append(legProduct());
        builder.append(", legRatioQuantity=").append(legRatioQuantity());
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
