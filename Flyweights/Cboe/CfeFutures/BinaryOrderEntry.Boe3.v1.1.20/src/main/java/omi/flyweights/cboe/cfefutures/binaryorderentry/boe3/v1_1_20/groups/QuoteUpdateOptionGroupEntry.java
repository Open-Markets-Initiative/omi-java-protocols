package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.groups;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.OpenClose;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.Side;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.TextView;

/**
 * One entry of Quote Update Option Group.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteUpdateOptionGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 20;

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
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_OFFSET = 16;

    private final TextView quoteSymbolView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteUpdateOptionGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * CFE native identifier of the instrument being quoted
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteSymbol() {
        return quoteSymbolView.wrap(buffer, offset + QUOTE_SYMBOL_OFFSET);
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
     * Indicates status of client position in a trade resulting from the order
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates status of client position in a trade resulting from the order
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
