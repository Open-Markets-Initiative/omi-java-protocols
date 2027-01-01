package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_49.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_49.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_49.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_49.types.Message;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_49.types.TextView;

/**
 * Represents the StockConnectMarketTurnoverMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * Provides aggregate turnover under Shanghai-Hong Kong and Shenzhen-Hong Kong Stock Connect programs. Aggregate turnover provided separately for Northbound and Southbound trading. For Northbound, Buy+Sell Turnover only provided after market close (typically by 16:00). For Southbound, updates disseminated around every minute during trading hours.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockConnectMarketTurnoverMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Connect Market Turnover Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #stockConnectMarket()} starts, from the message's start.
     */
    public static final int STOCK_CONNECT_MARKET_OFFSET = 0;

    /**
     * Where {@link #tradingDirection()} starts, from the message's start.
     */
    public static final int TRADING_DIRECTION_OFFSET = 2;

    /**
     * Where {@link #buyTurnover()} starts, from the message's start.
     */
    public static final int BUY_TURNOVER_OFFSET = 4;

    /**
     * Where {@link #sellTurnover()} starts, from the message's start.
     */
    public static final int SELL_TURNOVER_OFFSET = 12;

    /**
     * Where {@link #buySellTurnover()} starts, from the message's start.
     */
    public static final int BUY_SELL_TURNOVER_OFFSET = 20;

    private final TextView stockConnectMarketView = new TextView(2, (byte) ' ', false, true);

    private final TextView tradingDirectionView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockConnectMarketTurnoverMessage() {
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
     * Markets connected under Stock Connect Program.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockConnectMarket() {
        return stockConnectMarketView.wrap(buffer, offset + STOCK_CONNECT_MARKET_OFFSET);
    }

    /**
     * Markets connected under Stock Connect Program.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockConnectMarketRaw() {
        return (Codec.getShortBE(buffer, offset + STOCK_CONNECT_MARKET_OFFSET) & 0xFFFFL);
    }

    /**
     * Trading Direction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingDirection() {
        return tradingDirectionView.wrap(buffer, offset + TRADING_DIRECTION_OFFSET);
    }

    /**
     * Trading Direction.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingDirectionRaw() {
        return (Codec.getShortBE(buffer, offset + TRADING_DIRECTION_OFFSET) & 0xFFFFL);
    }

    /**
     * Total turnover of Buy trades from Southbound trading, rounded down to integer. HKD for Southbound; Null for Northbound.
     *
     * @return the value
     */
    public long buyTurnover() {
        return Codec.getLongLE(buffer, offset + BUY_TURNOVER_OFFSET);
    }

    /**
     * Total turnover of Sell trades from Southbound trading, rounded down to integer. HKD for Southbound; Null for Northbound.
     *
     * @return the value
     */
    public long sellTurnover() {
        return Codec.getLongLE(buffer, offset + SELL_TURNOVER_OFFSET);
    }

    /**
     * Sum of BuyTurnover and SellTurnover, rounded down to integer. RMB for Northbound, HKD for Southbound.
     *
     * @return the value
     */
    public long buySellTurnover() {
        return Codec.getLongLE(buffer, offset + BUY_SELL_TURNOVER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockConnectMarket=").append(stockConnectMarket());
        builder.append(", tradingDirection=").append(tradingDirection());
        builder.append(", buyTurnover=").append(buyTurnover());
        builder.append(", sellTurnover=").append(sellTurnover());
        builder.append(", buySellTurnover=").append(buySellTurnover());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
