package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums.BrokenTradeReason;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums.TradingMode;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums.TransactionCategory;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums.TransactionTypeAlgoIndicator;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Message;

/**
 * Represents the BrokenTradeMessage message from the OrderEntry protocol.
 *
 * <p>
 * An execution has been broken and cannot be reinstated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BrokenTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Broken Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 8;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 12;

    /**
     * Where {@link #brokenTradeReason()} starts, from the message's start.
     */
    public static final int BROKEN_TRADE_REASON_OFFSET = 16;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 17;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 18;

    /**
     * Where {@link #transactionTypeAlgoIndicator()} starts, from the message's start.
     */
    public static final int TRANSACTION_TYPE_ALGO_INDICATOR_OFFSET = 19;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BrokenTradeMessage() {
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
     * Day unique match number
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The reason the trade was broken
     *
     * @return the value, or null when the protocol declares none for {@link #brokenTradeReasonRaw()}
     */
    public BrokenTradeReason brokenTradeReason() {
        return BrokenTradeReason.get(brokenTradeReasonRaw());
    }

    /**
     * The reason the trade was broken
     *
     * @return the value as it was sent
     */
    public char brokenTradeReasonRaw() {
        return (char) (buffer.getByte(offset + BROKEN_TRADE_REASON_OFFSET) & 0xFF);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        builder.append(", matchNumber=").append(matchNumber());
        BrokenTradeReason brokenTradeReason = brokenTradeReason();
        if (brokenTradeReason == null) {
            builder.append(", brokenTradeReason=").append(brokenTradeReasonRaw());
        }
        else {
            builder.append(", brokenTradeReason=").append(brokenTradeReason.name());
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
        TransactionTypeAlgoIndicator transactionTypeAlgoIndicator = transactionTypeAlgoIndicator();
        if (transactionTypeAlgoIndicator == null) {
            builder.append(", transactionTypeAlgoIndicator=").append(transactionTypeAlgoIndicatorRaw());
        }
        else {
            builder.append(", transactionTypeAlgoIndicator=").append(transactionTypeAlgoIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
