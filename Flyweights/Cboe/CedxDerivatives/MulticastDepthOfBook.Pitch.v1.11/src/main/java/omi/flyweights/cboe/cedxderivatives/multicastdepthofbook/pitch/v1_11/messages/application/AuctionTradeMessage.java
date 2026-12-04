package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.AlgorithmicTrade;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.ExCumDividend;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.MarketMechanism;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.TradingMode;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Message;

/**
 * Represents the AuctionTradeMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Auction Trade messages are used to disseminate executions resulting from an options auction
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 4;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #contractsLong()} starts, from the message's start.
     */
    public static final int CONTRACTS_LONG_OFFSET = 28;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 32;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 33;

    /**
     * Where {@link #exCumDividend()} starts, from the message's start.
     */
    public static final int EX_CUM_DIVIDEND_OFFSET = 34;

    /**
     * Where {@link #algorithmicTrade()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionTradeMessage() {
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
     * Day specific identifier assigned to this auction
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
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
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of contracts associated with this order after this modify
     *
     * @return the value
     */
    public long contractsLong() {
        return Codec.getIntLE(buffer, offset + CONTRACTS_LONG_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", price=").append(price());
        builder.append(", contractsLong=").append(contractsLong());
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
