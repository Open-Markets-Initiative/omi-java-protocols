package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums.LiquidityFlag;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums.TradingMode;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums.TransactionCategory;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums.TransactionTypeAlgoIndicator;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums.TransactionTypeBenchmarkOrReferencePriceIndicator;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Message;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.TextView;

/**
 * Represents the ExecutedOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * An order has been executed in whole or in part
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutedOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Executed Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 8;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 20;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 21;

    /**
     * Where {@link #contraFirm()} starts, from the message's start.
     */
    public static final int CONTRA_FIRM_OFFSET = 25;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 29;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 30;

    /**
     * Where {@link #transactionTypeAlgoIndicator()} starts, from the message's start.
     */
    public static final int TRANSACTION_TYPE_ALGO_INDICATOR_OFFSET = 31;

    /**
     * Where {@link #liquidityAttributes()} starts, from the message's start.
     */
    public static final int LIQUIDITY_ATTRIBUTES_OFFSET = 32;

    /**
     * Where {@link #lastMarket()} starts, from the message's start.
     */
    public static final int LAST_MARKET_OFFSET = 33;

    /**
     * Where {@link #transactionTypeBenchmarkOrReferencePriceIndicator()} starts, from the message's start.
     */
    public static final int TRANSACTION_TYPE_BENCHMARK_OR_REFERENCE_PRICE_INDICATOR_OFFSET = 34;

    private final TextView contraFirmView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutedOrderMessage() {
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
     * Nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Sequence number, unique and strictly increasing for the day
     *
     * @return the value
     */
    public long userRefNum() {
        return Codec.getIntBE(buffer, offset + USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Incremental quantity executed
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price at which the shares executed
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of trade
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityFlagRaw()}
     */
    public LiquidityFlag liquidityFlag() {
        return LiquidityFlag.get(liquidityFlagRaw());
    }

    /**
     * The type of trade
     *
     * @return the value as it was sent
     */
    public char liquidityFlagRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Day unique match number
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Mpid of the counterparty
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraFirm() {
        return contraFirmView.wrap(buffer, offset + CONTRA_FIRM_OFFSET);
    }

    /**
     * The Mpid of the counterparty
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market model typology level 2
     *
     * @return the value, or null when the protocol declares none for {@link #tradingModeRaw()}
     */
    public TradingMode tradingMode() {
        return TradingMode.get(tradingModeRaw());
    }

    /**
     * Market model typology level 2
     *
     * @return the value as it was sent
     */
    public char tradingModeRaw() {
        return (char) (buffer.getByte(offset + TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * Market model typology level 3.1
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * Market model typology level 3.1
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Market model typology level 3.9
     *
     * @return the value, or null when the protocol declares none for {@link #transactionTypeAlgoIndicatorRaw()}
     */
    public TransactionTypeAlgoIndicator transactionTypeAlgoIndicator() {
        return TransactionTypeAlgoIndicator.get(transactionTypeAlgoIndicatorRaw());
    }

    /**
     * Market model typology level 3.9
     *
     * @return the value as it was sent
     */
    public char transactionTypeAlgoIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TYPE_ALGO_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Packed qualifier bits
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte liquidityAttributes() {
        return buffer.getByte(offset + LIQUIDITY_ATTRIBUTES_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 2 of {@link #liquidityAttributes()}
     */
    public int liquidityAttributesReserved() {
        return (int) (liquidityAttributes() & 0x7L);
    }

    /**
     * Liquidity Indicator
     *
     * @return bits 3 through 4 of {@link #liquidityAttributes()}
     */
    public int liquidityAttributesLiquidityIndicator() {
        return (int) ((liquidityAttributes() >>> 3) & 0x3L);
    }

    /**
     * Liquidity Internalized
     *
     * @return bit 5 of {@link #liquidityAttributes()}
     */
    public boolean liquidityAttributesLiquidityInternalized() {
        return ((liquidityAttributes() >>> 5) & 1L) != 0L;
    }

    /**
     * Liquidity Top Of Book
     *
     * @return bit 6 of {@link #liquidityAttributes()}
     */
    public boolean liquidityAttributesLiquidityTopOfBook() {
        return ((liquidityAttributes() >>> 6) & 1L) != 0L;
    }

    /**
     * Liquidity Self Trade
     *
     * @return bit 7 of {@link #liquidityAttributes()}
     */
    public boolean liquidityAttributesLiquiditySelfTrade() {
        return ((liquidityAttributes() >>> 7) & 1L) != 0L;
    }

    /**
     * The execution venue
     *
     * @return the value
     */
    public short lastMarket() {
        return (short) (buffer.getByte(offset + LAST_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Market model typology level 3.5
     *
     * @return the value, or null when the protocol declares none for {@link #transactionTypeBenchmarkOrReferencePriceIndicatorRaw()}
     */
    public TransactionTypeBenchmarkOrReferencePriceIndicator transactionTypeBenchmarkOrReferencePriceIndicator() {
        return TransactionTypeBenchmarkOrReferencePriceIndicator.get(transactionTypeBenchmarkOrReferencePriceIndicatorRaw());
    }

    /**
     * Market model typology level 3.5
     *
     * @return the value as it was sent
     */
    public char transactionTypeBenchmarkOrReferencePriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TYPE_BENCHMARK_OR_REFERENCE_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", executionPrice=").append(executionPrice());
        LiquidityFlag liquidityFlag = liquidityFlag();
        if (liquidityFlag == null) {
            builder.append(", liquidityFlag=").append(liquidityFlagRaw());
        }
        else {
            builder.append(", liquidityFlag=").append(liquidityFlag.name());
        }
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", contraFirm=").append(contraFirm());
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
        TransactionTypeAlgoIndicator transactionTypeAlgoIndicator = transactionTypeAlgoIndicator();
        if (transactionTypeAlgoIndicator == null) {
            builder.append(", transactionTypeAlgoIndicator=").append(transactionTypeAlgoIndicatorRaw());
        }
        else {
            builder.append(", transactionTypeAlgoIndicator=").append(transactionTypeAlgoIndicator.name());
        }
        builder.append(", liquidityAttributes=").append(liquidityAttributes());
        builder.append(", lastMarket=").append(lastMarket());
        TransactionTypeBenchmarkOrReferencePriceIndicator transactionTypeBenchmarkOrReferencePriceIndicator = transactionTypeBenchmarkOrReferencePriceIndicator();
        if (transactionTypeBenchmarkOrReferencePriceIndicator == null) {
            builder.append(", transactionTypeBenchmarkOrReferencePriceIndicator=").append(transactionTypeBenchmarkOrReferencePriceIndicatorRaw());
        }
        else {
            builder.append(", transactionTypeBenchmarkOrReferencePriceIndicator=").append(transactionTypeBenchmarkOrReferencePriceIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
