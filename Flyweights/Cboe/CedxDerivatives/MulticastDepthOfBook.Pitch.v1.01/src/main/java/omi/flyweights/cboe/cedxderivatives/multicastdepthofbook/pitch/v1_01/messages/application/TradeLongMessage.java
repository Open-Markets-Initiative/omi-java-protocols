package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.messages.application;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums.AlgorithmicTrade;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums.BenchmarkReferencePriceIndicator;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums.MarketMechanism;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums.SideIndicator;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums.TradingMode;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums.TransactionCategory;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Message;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.TextView;

/**
 * Represents the TradeLongMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Trade — Long
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeLongMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Long Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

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
     * Where {@link #contractsLong()} starts, from the message's start.
     */
    public static final int CONTRACTS_LONG_OFFSET = 13;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 17;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 25;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 33;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 41;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 42;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 43;

    /**
     * Where {@link #benchmarkReferencePriceIndicator()} starts, from the message's start.
     */
    public static final int BENCHMARK_REFERENCE_PRICE_INDICATOR_OFFSET = 44;

    /**
     * Where {@link #algorithmicTrade()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_OFFSET = 45;

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeLongMessage() {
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
     * B = Buy Order S = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #sideIndicatorRaw()}
     */
    public SideIndicator sideIndicator() {
        return SideIndicator.get(sideIndicatorRaw());
    }

    /**
     * B = Buy Order S = Sell Order
     *
     * @return the value as it was sent
     */
    public char sideIndicatorRaw() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts associated with this order after this modify (may be less than the number of contracts entered)
     *
     * @return the value
     */
    public long contractsLong() {
        return Codec.getIntLE(buffer, offset + CONTRACTS_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolLongRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_LONG_OFFSET);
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
     * Cboe generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break Message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * MMT Level 1
     *
     * @return the value, or null when the protocol declares none for {@link #marketMechanismRaw()}
     */
    public MarketMechanism marketMechanism() {
        return MarketMechanism.get(marketMechanismRaw());
    }

    /**
     * MMT Level 1
     *
     * @return the value as it was sent
     */
    public char marketMechanismRaw() {
        return (char) (buffer.getByte(offset + MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 2
     *
     * @return the value, or null when the protocol declares none for {@link #tradingModeRaw()}
     */
    public TradingMode tradingMode() {
        return TradingMode.get(tradingModeRaw());
    }

    /**
     * MMT Level 2
     *
     * @return the value as it was sent
     */
    public char tradingModeRaw() {
        return (char) (buffer.getByte(offset + TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.1
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * MMT Level 3.1
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.5
     *
     * @return the value, or null when the protocol declares none for {@link #benchmarkReferencePriceIndicatorRaw()}
     */
    public BenchmarkReferencePriceIndicator benchmarkReferencePriceIndicator() {
        return BenchmarkReferencePriceIndicator.get(benchmarkReferencePriceIndicatorRaw());
    }

    /**
     * MMT Level 3.5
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
        builder.append(", contractsLong=").append(contractsLong());
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", priceLong=").append(priceLong());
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
