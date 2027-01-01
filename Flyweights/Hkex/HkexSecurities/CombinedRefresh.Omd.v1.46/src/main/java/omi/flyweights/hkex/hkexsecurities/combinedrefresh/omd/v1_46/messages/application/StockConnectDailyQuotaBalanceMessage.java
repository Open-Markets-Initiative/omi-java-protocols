package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.Message;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.TextView;

/**
 * Represents the StockConnectDailyQuotaBalanceMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * Provides updates on the Northbound Daily Quota Balance (DQB) for Shanghai-Hong Kong Stock Connect and Shenzhen-Hong Kong Stock Connect separately. Updates disseminated around every 5 seconds during trading hours.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockConnectDailyQuotaBalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Connect Daily Quota Balance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #stockConnectMarket()} starts, from the message's start.
     */
    public static final int STOCK_CONNECT_MARKET_OFFSET = 0;

    /**
     * Where {@link #tradingDirection()} starts, from the message's start.
     */
    public static final int TRADING_DIRECTION_OFFSET = 2;

    /**
     * Where {@link #dailyQuotaBalance()} starts, from the message's start.
     */
    public static final int DAILY_QUOTA_BALANCE_OFFSET = 4;

    /**
     * Where {@link #dailyQuotaBalanceTime()} starts, from the message's start.
     */
    public static final int DAILY_QUOTA_BALANCE_TIME_OFFSET = 12;

    private final TextView stockConnectMarketView = new TextView(2, (byte) ' ', false, true);

    private final TextView tradingDirectionView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockConnectDailyQuotaBalanceMessage() {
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
     * Northbound Daily Quota Balance (DQB) value for specified Stock Connect Program. DQB in Renminbi (RMB). NULL when DQB is above/equal 30% of the daily quota; actual value when below 30%; 0 when quota is used up.
     *
     * @return the value
     */
    public long dailyQuotaBalance() {
        return Codec.getLongLE(buffer, offset + DAILY_QUOTA_BALANCE_OFFSET);
    }

    /**
     * Time of DailyQuotaBalance. Nanoseconds since Unix epoch UTC, precision to the nearest second.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long dailyQuotaBalanceTime() {
        return Codec.getLongLE(buffer, offset + DAILY_QUOTA_BALANCE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockConnectMarket=").append(stockConnectMarket());
        builder.append(", tradingDirection=").append(tradingDirection());
        builder.append(", dailyQuotaBalance=").append(dailyQuotaBalance());
        builder.append(", dailyQuotaBalanceTime=").append(dailyQuotaBalanceTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
