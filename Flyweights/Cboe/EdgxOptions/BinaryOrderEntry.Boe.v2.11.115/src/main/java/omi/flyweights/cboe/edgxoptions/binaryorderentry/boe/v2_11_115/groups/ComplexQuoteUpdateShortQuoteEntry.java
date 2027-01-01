package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.groups;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Complex Quote Update Short Quote.
 *
 * <p>
 * Repeating group stated QuoteCnt times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ComplexQuoteUpdateShortQuoteEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #symbolShort()} starts, from the entry's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 0;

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

    private final TextView symbolShortView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ComplexQuoteUpdateShortQuoteEntry() {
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
     * Cboe native identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Cboe native identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Open Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open Close
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Limit price. To cancel an existing quote, specify a size of 0.
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public int priceShort() {
        return Codec.getIntLE(buffer, offset + PRICE_SHORT_OFFSET);
    }

    /**
     * Order quantity. System limit is 999,999 contracts. To cancel an existing quote, specify a size of 0.
     *
     * @return the value
     */
    public int orderQtyShort() {
        return Codec.getShortLE(buffer, offset + ORDER_QTY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("symbolShort=").append(symbolShort());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
