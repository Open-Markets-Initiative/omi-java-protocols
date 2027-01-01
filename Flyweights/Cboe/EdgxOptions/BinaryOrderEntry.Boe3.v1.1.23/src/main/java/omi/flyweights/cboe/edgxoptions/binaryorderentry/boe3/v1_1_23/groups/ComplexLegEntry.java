package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.groups;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Complex Leg.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ComplexLegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #maturityDate()} starts, from the entry's start.
     */
    public static final int MATURITY_DATE_OFFSET = 8;

    /**
     * Where {@link #strikePrice()} starts, from the entry's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #cfiCode()} starts, from the entry's start.
     */
    public static final int CFI_CODE_OFFSET = 20;

    /**
     * Where {@link #ratioQty()} starts, from the entry's start.
     */
    public static final int RATIO_QTY_OFFSET = 22;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 26;

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(2, (byte) '\u0000', false, true);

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
     * Entire Cboe format symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * When sending Cboe native symbology, set MaturityDate to zero
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strike Price for option
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * CFI Code for leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * CFI Code for leg
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return (Codec.getShortBE(buffer, offset + CFI_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Integer ratio of a complex leg with respect to the other legs of a
     *
     * @return the value
     */
    public long ratioQty() {
        return Codec.getIntLE(buffer, offset + RATIO_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", ratioQty=").append(ratioQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
