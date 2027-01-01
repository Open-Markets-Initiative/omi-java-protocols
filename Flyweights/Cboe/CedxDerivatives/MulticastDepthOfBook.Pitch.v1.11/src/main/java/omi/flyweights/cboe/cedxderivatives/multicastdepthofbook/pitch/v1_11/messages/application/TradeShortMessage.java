package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.AlgorithmicTrade;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.BenchmarkReferencePriceIndicator;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.MarketMechanism;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.SideIndicator;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.TradingMode;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.TransactionCategory;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Message;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.TextView;

/**
 * Represents the TradeShortMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #contractsShort()} starts, from the message's start.
     */
    public static final int CONTRACTS_SHORT_OFFSET = 13;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 15;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 21;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 23;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 31;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 32;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 33;

    /**
     * Where {@link #benchmarkReferencePriceIndicator()} starts, from the message's start.
     */
    public static final int BENCHMARK_REFERENCE_PRICE_INDICATOR_OFFSET = 34;

    /**
     * Where {@link #algorithmicTrade()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_OFFSET = 35;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeShortMessage() {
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
     * Order Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideIndicatorRaw()}
     */
    public SideIndicator sideIndicator() {
        return SideIndicator.get(sideIndicatorRaw());
    }

    /**
     * Order Side
     *
     * @return the value as it was sent
     */
    public char sideIndicatorRaw() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts associated with this order after this modify
     *
     * @return the value
     */
    public int contractsShort() {
        return Codec.getShortLE(buffer, offset + CONTRACTS_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public short priceShort() {
        return Codec.getShortLE(buffer, offset + PRICE_SHORT_OFFSET);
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
     * MMT Levels 3.1
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * MMT Levels 3.1
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * MMT Levels 3.5
     *
     * @return the value, or null when the protocol declares none for {@link #benchmarkReferencePriceIndicatorRaw()}
     */
    public BenchmarkReferencePriceIndicator benchmarkReferencePriceIndicator() {
        return BenchmarkReferencePriceIndicator.get(benchmarkReferencePriceIndicatorRaw());
    }

    /**
     * MMT Levels 3.5
     *
     * @return the value as it was sent
     */
    public char benchmarkReferencePriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + BENCHMARK_REFERENCE_PRICE_INDICATOR_OFFSET) & 0xFF);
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
        SideIndicator sideIndicator = sideIndicator();
        if (sideIndicator == null) {
            builder.append(", sideIndicator=").append(sideIndicatorRaw());
        }
        else {
            builder.append(", sideIndicator=").append(sideIndicator.name());
        }
        builder.append(", contractsShort=").append(contractsShort());
        builder.append(", symbol=").append(symbol());
        builder.append(", priceShort=").append(priceShort());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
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
        TransactionCategory transactionCategory = transactionCategory();
        if (transactionCategory == null) {
            builder.append(", transactionCategory=").append(transactionCategoryRaw());
        }
        else {
            builder.append(", transactionCategory=").append(transactionCategory.name());
        }
        BenchmarkReferencePriceIndicator benchmarkReferencePriceIndicator = benchmarkReferencePriceIndicator();
        if (benchmarkReferencePriceIndicator == null) {
            builder.append(", benchmarkReferencePriceIndicator=").append(benchmarkReferencePriceIndicatorRaw());
        }
        else {
            builder.append(", benchmarkReferencePriceIndicator=").append(benchmarkReferencePriceIndicator.name());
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
