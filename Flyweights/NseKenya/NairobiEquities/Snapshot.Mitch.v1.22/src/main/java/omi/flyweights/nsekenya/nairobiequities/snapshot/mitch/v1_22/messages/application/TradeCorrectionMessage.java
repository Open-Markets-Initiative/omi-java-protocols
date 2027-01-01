package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums.SubBook;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.TextView;

/**
 * Represents the TradeCorrectionMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent to report the correction of the executed quantity of a trade.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 28;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 32;

    /**
     * Where {@link #buyFirm()} starts, from the message's start.
     */
    public static final int BUY_FIRM_OFFSET = 33;

    /**
     * Where {@link #sellFirm()} starts, from the message's start.
     */
    public static final int SELL_FIRM_OFFSET = 39;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView buyFirmView = new TextView(6, (byte) ' ', false, true);

    private final TextView sellFirmView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Displayed quantity of the order.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order book the status relates to.
     *
     * @return the value, or null when the protocol declares none for {@link #subBookRaw()}
     */
    public SubBook subBook() {
        return SubBook.get(subBookRaw());
    }

    /**
     * Order book the status relates to.
     *
     * @return the value as it was sent
     */
    public short subBookRaw() {
        return (short) (buffer.getByte(offset + SUB_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the firm which submitted the buy order. Required only if the 'Publish Firms' is enabled for the order book in which the execution occurred.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyFirm() {
        return buyFirmView.wrap(buffer, offset + BUY_FIRM_OFFSET);
    }

    /**
     * Identifier of the firm which submitted the buy order. Required only if the 'Publish Firms' is enabled for the order book in which the execution occurred.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long buyFirmRaw() {
        return Codec.getUnsigned6BE(buffer, offset + BUY_FIRM_OFFSET);
    }

    /**
     * Identifier of the firm which submitted the sell order. Required only if the 'Publish Firms' is enabled for the order book in which the execution occurred.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellFirm() {
        return sellFirmView.wrap(buffer, offset + SELL_FIRM_OFFSET);
    }

    /**
     * Identifier of the firm which submitted the sell order. Required only if the 'Publish Firms' is enabled for the order book in which the execution occurred.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellFirmRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SELL_FIRM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        builder.append(", buyFirm=").append(buyFirm());
        builder.append(", sellFirm=").append(sellFirm());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
