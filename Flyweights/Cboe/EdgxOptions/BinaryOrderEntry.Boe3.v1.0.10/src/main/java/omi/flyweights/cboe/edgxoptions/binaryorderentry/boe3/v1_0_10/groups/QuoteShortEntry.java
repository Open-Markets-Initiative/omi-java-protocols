package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.groups;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Short.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteShortEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #quoteSymbol()} starts, from the entry's start.
     */
    public static final int QUOTE_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 6;

    /**
     * Where {@link #openClose()} starts, from the entry's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 7;

    /**
     * Where {@link #priceShort()} starts, from the entry's start.
     */
    public static final int PRICE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 4;

    /**
     * Where {@link #orderQtyShort()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_SHORT_OFFSET = 12;

    /**
     * Where {@link #scratchPad()} starts, from the entry's start.
     */
    public static final int SCRATCH_PAD_OFFSET = 14;

    private final TextView quoteSymbolView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteShortEntry() {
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
     * Entire Cboe format symbol for a quote update
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteSymbol() {
        return quoteSymbolView.wrap(buffer, offset + QUOTE_SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format symbol for a quote update
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quoteSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + QUOTE_SYMBOL_OFFSET);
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
     * Indicates status of member position in the option
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates status of member position in the option
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public int priceShort() {
        return Codec.getIntLE(buffer, offset + PRICE_SHORT_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public int orderQtyShort() {
        return Codec.getShortLE(buffer, offset + ORDER_QTY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Field ignored by Cboe (any value is accepted)
     *
     * @return the value
     */
    public int scratchPad() {
        return Codec.getShortLE(buffer, offset + SCRATCH_PAD_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("quoteSymbol=").append(quoteSymbol());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", priceShort=").append(priceShort());
        builder.append(", orderQtyShort=").append(orderQtyShort());
        builder.append(", scratchPad=").append(scratchPad());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
