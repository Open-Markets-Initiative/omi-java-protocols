package omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application;

import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Message;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.TextView;

/**
 * Represents the TradeReportMessage message from the MulticastLevel1 protocol.
 *
 * <p>
 * Relays all transactions available from or reported by Tradelogiq's two trading books for the current business day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #conditions()} starts, from the message's start.
     */
    public static final int CONDITIONS_OFFSET = 0;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 5;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 15;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 23;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradeSize()} starts, from the message's start.
     */
    public static final int TRADE_SIZE_OFFSET = 35;

    /**
     * Where {@link #buyBroker()} starts, from the message's start.
     */
    public static final int BUY_BROKER_OFFSET = 39;

    /**
     * Where {@link #sellBroker()} starts, from the message's start.
     */
    public static final int SELL_BROKER_OFFSET = 41;

    private final TextView conditionsView = new TextView(5, (byte) ' ', false, true);

    private final TextView stockSymbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportMessage() {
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
     * Trade condition codes, W for Bypass, X for Internal Cross and E for Odd Lot. Note: Field may be blank
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView conditions() {
        return conditionsView.wrap(buffer, offset + CONDITIONS_OFFSET);
    }

    /**
     * Trade condition codes, W for Bypass, X for Internal Cross and E for Odd Lot. Note: Field may be blank
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long conditionsRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CONDITIONS_OFFSET);
    }

    /**
     * Stock Identifier for which BBO quotation message is being generated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbol() {
        return stockSymbolView.wrap(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Indicates the internal number of the given trade transaction
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntBE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price associated with the trade transaction being reported.
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Number of shares on the trade transaction
     *
     * @return the value
     */
    public long tradeSize() {
        return Codec.getIntBE(buffer, offset + TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy Side Broker Number or 1 for Anonymous
     *
     * @return the value
     */
    public int buyBroker() {
        return Codec.getShortBE(buffer, offset + BUY_BROKER_OFFSET) & 0xFFFF;
    }

    /**
     * Sell Side Broker Number or 1 for Anonymous
     *
     * @return the value
     */
    public int sellBroker() {
        return Codec.getShortBE(buffer, offset + SELL_BROKER_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("conditions=").append(conditions());
        builder.append(", stockSymbol=").append(stockSymbol());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradePrice=").append(Long.toUnsignedString(tradePrice()));
        builder.append(", tradeSize=").append(tradeSize());
        builder.append(", buyBroker=").append(buyBroker());
        builder.append(", sellBroker=").append(sellBroker());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
