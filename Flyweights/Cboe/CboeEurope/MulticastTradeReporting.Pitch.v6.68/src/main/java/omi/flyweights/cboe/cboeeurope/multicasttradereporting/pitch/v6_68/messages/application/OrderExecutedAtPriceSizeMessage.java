package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application;

import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums.AlgorithmicTrade;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums.ExCumDividend;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums.MarketMechanism;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums.TradingMode;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.Codec;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.Flyweight;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.Message;

/**
 * Represents the OrderExecutedAtPriceSizeMessage message from the MulticastTradeReporting protocol.
 *
 * <p>
 * Order Executed at Price/Size messages are sent when a visible order on the Cboe book is executed in whole or in part at a different price than the limit price on the original Add Order message or the limit order price in the latest Modify Order message referencing the Order Id.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedAtPriceSizeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed At Price Size Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 12;

    /**
     * Where {@link #remainingShares()} starts, from the message's start.
     */
    public static final int REMAINING_SHARES_OFFSET = 16;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 20;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 28;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 36;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 37;

    /**
     * Where {@link #exCumDividend()} starts, from the message's start.
     */
    public static final int EX_CUM_DIVIDEND_OFFSET = 38;

    /**
     * Where {@link #algorithmicTrade()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_OFFSET = 39;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedAtPriceSizeMessage() {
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
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day-specific identifier assigned to this order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares executed
     *
     * @return the value
     */
    public long executedShares() {
        return Codec.getIntLE(buffer, offset + EXECUTED_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares remaining after the execution
     *
     * @return the value
     */
    public long remainingShares() {
        return Codec.getIntLE(buffer, offset + REMAINING_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cboe generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * MMT Level level 1
     *
     * @return the value, or null when the protocol declares none for {@link #marketMechanismRaw()}
     */
    public MarketMechanism marketMechanism() {
        return MarketMechanism.get(marketMechanismRaw());
    }

    /**
     * MMT Level level 1
     *
     * @return the value as it was sent
     */
    public char marketMechanismRaw() {
        return (char) (buffer.getByte(offset + MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * MMT Level level 2
     *
     * @return the value, or null when the protocol declares none for {@link #tradingModeRaw()}
     */
    public TradingMode tradingMode() {
        return TradingMode.get(tradingModeRaw());
    }

    /**
     * MMT Level level 2
     *
     * @return the value as it was sent
     */
    public char tradingModeRaw() {
        return (char) (buffer.getByte(offset + TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.6
     *
     * @return the value, or null when the protocol declares none for {@link #exCumDividendRaw()}
     */
    public ExCumDividend exCumDividend() {
        return ExCumDividend.get(exCumDividendRaw());
    }

    /**
     * MMT Level 3.6
     *
     * @return the value as it was sent
     */
    public char exCumDividendRaw() {
        return (char) (buffer.getByte(offset + EX_CUM_DIVIDEND_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.9
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicTradeRaw()}
     */
    public AlgorithmicTrade algorithmicTrade() {
        return AlgorithmicTrade.get(algorithmicTradeRaw());
    }

    /**
     * MMT Level 3.9
     *
     * @return the value as it was sent
     */
    public char algorithmicTradeRaw() {
        return (char) (buffer.getByte(offset + ALGORITHMIC_TRADE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", executedShares=").append(executedShares());
        builder.append(", remainingShares=").append(remainingShares());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", priceLong=").append(Long.toUnsignedString(priceLong()));
        MarketMechanism marketMechanism = marketMechanism();
        if (marketMechanism == null) {
            builder.append(", marketMechanism=").append(marketMechanismRaw());
        }
        else {
            builder.append(", marketMechanism=").append(marketMechanism.name());
        }
        TradingMode tradingMode = tradingMode();
        if (tradingMode == null) {
            builder.append(", tradingMode=").append(tradingModeRaw());
        }
        else {
            builder.append(", tradingMode=").append(tradingMode.name());
        }
        ExCumDividend exCumDividend = exCumDividend();
        if (exCumDividend == null) {
            builder.append(", exCumDividend=").append(exCumDividendRaw());
        }
        else {
            builder.append(", exCumDividend=").append(exCumDividend.name());
        }
        AlgorithmicTrade algorithmicTrade = algorithmicTrade();
        if (algorithmicTrade == null) {
            builder.append(", algorithmicTrade=").append(algorithmicTradeRaw());
        }
        else {
            builder.append(", algorithmicTrade=").append(algorithmicTrade.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
