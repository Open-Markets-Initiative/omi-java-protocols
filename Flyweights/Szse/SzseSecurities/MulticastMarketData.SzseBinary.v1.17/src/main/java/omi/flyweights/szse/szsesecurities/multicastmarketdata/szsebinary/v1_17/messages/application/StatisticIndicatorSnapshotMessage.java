package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the StatisticIndicatorSnapshotMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Snapshot carrying market data category 910, statistic indicators.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticIndicatorSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistic Indicator Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 69;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 0;

    /**
     * Where {@link #channelNo()} starts, from the message's start.
     */
    public static final int CHANNEL_NO_OFFSET = 8;

    /**
     * Where {@link #mdStreamId()} starts, from the message's start.
     */
    public static final int MD_STREAM_ID_OFFSET = 10;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 13;

    /**
     * Where {@link #securityIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SOURCE_OFFSET = 21;

    /**
     * Where {@link #tradingPhaseCode()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_CODE_OFFSET = 25;

    /**
     * Where {@link #prevClosePx()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_PX_OFFSET = 33;

    /**
     * The decimal places of {@link #prevClosePx()}: its raw integer is the value times ten to this power.
     */
    public static final int PREV_CLOSE_PX_DECIMALS = 4;

    /**
     * Where {@link #numTrades()} starts, from the message's start.
     */
    public static final int NUM_TRADES_OFFSET = 41;

    /**
     * Where {@link #totalVolumeTrade()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_TRADE_OFFSET = 49;

    /**
     * The decimal places of {@link #totalVolumeTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_TRADE_DECIMALS = 2;

    /**
     * Where {@link #totalValueTrade()} starts, from the message's start.
     */
    public static final int TOTAL_VALUE_TRADE_OFFSET = 57;

    /**
     * The decimal places of {@link #totalValueTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VALUE_TRADE_DECIMALS = 4;

    /**
     * Where {@link #stockNum()} starts, from the message's start.
     */
    public static final int STOCK_NUM_OFFSET = 65;

    private final TextView mdStreamIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView securityIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView securityIdSourceView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradingPhaseCodeView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticIndicatorSnapshotMessage() {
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
     * Originated time of data
     *
     * @return the value
     */
    public long origTime() {
        return Codec.getLongBE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * Channel code
     *
     * @return the value
     */
    public int channelNo() {
        return Codec.getShortBE(buffer, offset + CHANNEL_NO_OFFSET) & 0xFFFF;
    }

    /**
     * Category of market data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdStreamId() {
        return mdStreamIdView.wrap(buffer, offset + MD_STREAM_ID_OFFSET);
    }

    /**
     * Category of market data
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mdStreamIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MD_STREAM_ID_OFFSET);
    }

    /**
     * Security code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Source of security code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityIdSource() {
        return securityIdSourceView.wrap(buffer, offset + SECURITY_ID_SOURCE_OFFSET);
    }

    /**
     * Source of security code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdSourceRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_ID_SOURCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trading phase code of the product. The No.0 digit carries the trading phase, S=start before the market opened, O=Opening call auction, T=Continuous bidding, B=Closed, C=Closing call auction, E=Closed market, H=Temporary trading halts, A=After-hours Dealing, V=Volatility interruption. The No.1 digit carries the sub phase, 0=normal status, 1=All day suspension
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingPhaseCode() {
        return tradingPhaseCodeView.wrap(buffer, offset + TRADING_PHASE_CODE_OFFSET);
    }

    /**
     * Trading phase code of the product. The No.0 digit carries the trading phase, S=start before the market opened, O=Opening call auction, T=Continuous bidding, B=Closed, C=Closing call auction, E=Closed market, H=Temporary trading halts, A=After-hours Dealing, V=Volatility interruption. The No.1 digit carries the sub phase, 0=normal status, 1=All day suspension
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingPhaseCodeRaw() {
        return Codec.getLongBE(buffer, offset + TRADING_PHASE_CODE_OFFSET);
    }

    /**
     * Previous close price
     *
     * @return the raw integer, the value times ten to the power of PREV_CLOSE_PX_DECIMALS
     */
    public long prevClosePx() {
        return Codec.getLongBE(buffer, offset + PREV_CLOSE_PX_OFFSET);
    }

    /**
     * Number of trades
     *
     * @return the value
     */
    public long numTrades() {
        return Codec.getLongBE(buffer, offset + NUM_TRADES_OFFSET);
    }

    /**
     * Total volume of trades
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_TRADE_DECIMALS
     */
    public long totalVolumeTrade() {
        return Codec.getLongBE(buffer, offset + TOTAL_VOLUME_TRADE_OFFSET);
    }

    /**
     * Total value of trades
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VALUE_TRADE_DECIMALS
     */
    public long totalValueTrade() {
        return Codec.getLongBE(buffer, offset + TOTAL_VALUE_TRADE_OFFSET);
    }

    /**
     * Number of stocks
     *
     * @return the value
     */
    public long stockNum() {
        return Codec.getIntBE(buffer, offset + STOCK_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origTime=").append(origTime());
        builder.append(", channelNo=").append(channelNo());
        builder.append(", mdStreamId=").append(mdStreamId());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityIdSource=").append(securityIdSource());
        builder.append(", tradingPhaseCode=").append(tradingPhaseCode());
        builder.append(", prevClosePx=").append(prevClosePx());
        builder.append(", numTrades=").append(numTrades());
        builder.append(", totalVolumeTrade=").append(totalVolumeTrade());
        builder.append(", totalValueTrade=").append(totalValueTrade());
        builder.append(", stockNum=").append(stockNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
