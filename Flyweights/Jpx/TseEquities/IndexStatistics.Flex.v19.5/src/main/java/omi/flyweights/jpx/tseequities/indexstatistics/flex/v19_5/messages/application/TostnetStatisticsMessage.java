package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.FourthTradingVolumeturnoverUnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.SecondTradingVolumeturnoverUnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.ThirdTradingVolumeturnoverUnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.TradingVolumeTurnoverUnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the TostnetStatisticsMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, the quantities traded on the ToSTNeT and other information will be set. This data appears as part of a statistics message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TostnetStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "ToSTNeT Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 146;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #outputTime()} starts, from the message's start.
     */
    public static final int OUTPUT_TIME_OFFSET = 2;

    /**
     * Where {@link #otherClassificationFlag()} starts, from the message's start.
     */
    public static final int OTHER_CLASSIFICATION_FLAG_OFFSET = 8;

    /**
     * Where {@link #tradingVolumeTradingVolumeTurnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET = 10;

    /**
     * Where {@link #tradingVolumeSingleIssueTransaction()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_SINGLE_ISSUE_TRANSACTION_OFFSET = 11;

    /**
     * Where {@link #tradingVolumeSecondTradingVolumeturnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_SECOND_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET = 25;

    /**
     * Where {@link #tradingVolumeClosingPriceTransaction()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_CLOSING_PRICE_TRANSACTION_OFFSET = 26;

    /**
     * Where {@link #tradingVolumeThirdTradingVolumeturnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_THIRD_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET = 40;

    /**
     * Where {@link #tradingVolumeBasketTransaction()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_BASKET_TRANSACTION_OFFSET = 41;

    /**
     * Where {@link #tradingVolumeFourthTradingVolumeturnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_FOURTH_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET = 55;

    /**
     * Where {@link #aggregateTradingVolume()} starts, from the message's start.
     */
    public static final int AGGREGATE_TRADING_VOLUME_OFFSET = 56;

    /**
     * Where {@link #turnoverTradingVolumeTurnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TURNOVER_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET = 70;

    /**
     * Where {@link #turnoverSingleIssueTransaction()} starts, from the message's start.
     */
    public static final int TURNOVER_SINGLE_ISSUE_TRANSACTION_OFFSET = 71;

    /**
     * Where {@link #turnoverSecondTradingVolumeturnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TURNOVER_SECOND_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET = 85;

    /**
     * Where {@link #turnoverClosingPriceTransaction()} starts, from the message's start.
     */
    public static final int TURNOVER_CLOSING_PRICE_TRANSACTION_OFFSET = 86;

    /**
     * Where {@link #turnoverThirdTradingVolumeturnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TURNOVER_THIRD_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET = 100;

    /**
     * Where {@link #turnoverBasketTransaction()} starts, from the message's start.
     */
    public static final int TURNOVER_BASKET_TRANSACTION_OFFSET = 101;

    /**
     * Where {@link #turnoverFourthTradingVolumeturnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TURNOVER_FOURTH_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET = 115;

    /**
     * Where {@link #aggregateTurnover()} starts, from the message's start.
     */
    public static final int AGGREGATE_TURNOVER_OFFSET = 116;

    /**
     * Where {@link #singleIssueTransactionCount()} starts, from the message's start.
     */
    public static final int SINGLE_ISSUE_TRANSACTION_COUNT_OFFSET = 130;

    /**
     * Where {@link #basketTransactionCount()} starts, from the message's start.
     */
    public static final int BASKET_TRANSACTION_COUNT_OFFSET = 138;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView otherClassificationFlagView = new TextView(2, (byte) ' ', true, true);

    private final TextView tradingVolumeSingleIssueTransactionView = new TextView(14, (byte) ' ', true, true);

    private final TextView tradingVolumeClosingPriceTransactionView = new TextView(14, (byte) ' ', true, true);

    private final TextView tradingVolumeBasketTransactionView = new TextView(14, (byte) ' ', true, true);

    private final TextView aggregateTradingVolumeView = new TextView(14, (byte) ' ', true, true);

    private final TextView turnoverSingleIssueTransactionView = new TextView(14, (byte) ' ', true, true);

    private final TextView turnoverClosingPriceTransactionView = new TextView(14, (byte) ' ', true, true);

    private final TextView turnoverBasketTransactionView = new TextView(14, (byte) ' ', true, true);

    private final TextView aggregateTurnoverView = new TextView(14, (byte) ' ', true, true);

    private final TextView singleIssueTransactionCountView = new TextView(8, (byte) ' ', true, true);

    private final TextView basketTransactionCountView = new TextView(8, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TostnetStatisticsMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the time of computation.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long outputTime() {
        return Codec.getClock(buffer, offset + OUTPUT_TIME_OFFSET, 6, "hhii");
    }

    /**
     * Identifies the classifications that are not included in the issue classification codes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView otherClassificationFlag() {
        return otherClassificationFlagView.wrap(buffer, offset + OTHER_CLASSIFICATION_FLAG_OFFSET);
    }

    /**
     * Identifies the classifications that are not included in the issue classification codes.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long otherClassificationFlagRaw() {
        return (Codec.getShortBE(buffer, offset + OTHER_CLASSIFICATION_FLAG_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingVolumeTradingVolumeTurnoverUnitFlagRaw()}
     */
    public TradingVolumeTurnoverUnitFlag tradingVolumeTradingVolumeTurnoverUnitFlag() {
        return TradingVolumeTurnoverUnitFlag.get(tradingVolumeTradingVolumeTurnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char tradingVolumeTradingVolumeTurnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TRADING_VOLUME_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the total of trading volumes for single-issue transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVolumeSingleIssueTransaction() {
        return tradingVolumeSingleIssueTransactionView.wrap(buffer, offset + TRADING_VOLUME_SINGLE_ISSUE_TRANSACTION_OFFSET);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingVolumeSecondTradingVolumeturnoverUnitFlagRaw()}
     */
    public SecondTradingVolumeturnoverUnitFlag tradingVolumeSecondTradingVolumeturnoverUnitFlag() {
        return SecondTradingVolumeturnoverUnitFlag.get(tradingVolumeSecondTradingVolumeturnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char tradingVolumeSecondTradingVolumeturnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TRADING_VOLUME_SECOND_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the total of trading volumes for closing price transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVolumeClosingPriceTransaction() {
        return tradingVolumeClosingPriceTransactionView.wrap(buffer, offset + TRADING_VOLUME_CLOSING_PRICE_TRANSACTION_OFFSET);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingVolumeThirdTradingVolumeturnoverUnitFlagRaw()}
     */
    public ThirdTradingVolumeturnoverUnitFlag tradingVolumeThirdTradingVolumeturnoverUnitFlag() {
        return ThirdTradingVolumeturnoverUnitFlag.get(tradingVolumeThirdTradingVolumeturnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char tradingVolumeThirdTradingVolumeturnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TRADING_VOLUME_THIRD_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the total of trading volumes for basket transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVolumeBasketTransaction() {
        return tradingVolumeBasketTransactionView.wrap(buffer, offset + TRADING_VOLUME_BASKET_TRANSACTION_OFFSET);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingVolumeFourthTradingVolumeturnoverUnitFlagRaw()}
     */
    public FourthTradingVolumeturnoverUnitFlag tradingVolumeFourthTradingVolumeturnoverUnitFlag() {
        return FourthTradingVolumeturnoverUnitFlag.get(tradingVolumeFourthTradingVolumeturnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char tradingVolumeFourthTradingVolumeturnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TRADING_VOLUME_FOURTH_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the aggregate of trading volume for transactions conducted on ToSTNeT.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aggregateTradingVolume() {
        return aggregateTradingVolumeView.wrap(buffer, offset + AGGREGATE_TRADING_VOLUME_OFFSET);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #turnoverTradingVolumeTurnoverUnitFlagRaw()}
     */
    public TradingVolumeTurnoverUnitFlag turnoverTradingVolumeTurnoverUnitFlag() {
        return TradingVolumeTurnoverUnitFlag.get(turnoverTradingVolumeTurnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char turnoverTradingVolumeTurnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TURNOVER_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the total of trading volumes for single-issue transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView turnoverSingleIssueTransaction() {
        return turnoverSingleIssueTransactionView.wrap(buffer, offset + TURNOVER_SINGLE_ISSUE_TRANSACTION_OFFSET);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #turnoverSecondTradingVolumeturnoverUnitFlagRaw()}
     */
    public SecondTradingVolumeturnoverUnitFlag turnoverSecondTradingVolumeturnoverUnitFlag() {
        return SecondTradingVolumeturnoverUnitFlag.get(turnoverSecondTradingVolumeturnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char turnoverSecondTradingVolumeturnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TURNOVER_SECOND_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the total of trading volumes for closing price transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView turnoverClosingPriceTransaction() {
        return turnoverClosingPriceTransactionView.wrap(buffer, offset + TURNOVER_CLOSING_PRICE_TRANSACTION_OFFSET);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #turnoverThirdTradingVolumeturnoverUnitFlagRaw()}
     */
    public ThirdTradingVolumeturnoverUnitFlag turnoverThirdTradingVolumeturnoverUnitFlag() {
        return ThirdTradingVolumeturnoverUnitFlag.get(turnoverThirdTradingVolumeturnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char turnoverThirdTradingVolumeturnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TURNOVER_THIRD_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the total of trading volumes for basket transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView turnoverBasketTransaction() {
        return turnoverBasketTransactionView.wrap(buffer, offset + TURNOVER_BASKET_TRANSACTION_OFFSET);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #turnoverFourthTradingVolumeturnoverUnitFlagRaw()}
     */
    public FourthTradingVolumeturnoverUnitFlag turnoverFourthTradingVolumeturnoverUnitFlag() {
        return FourthTradingVolumeturnoverUnitFlag.get(turnoverFourthTradingVolumeturnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char turnoverFourthTradingVolumeturnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TURNOVER_FOURTH_TRADING_VOLUMETURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the aggregate of turnovers for transactions conducted on the ToSTNeT.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aggregateTurnover() {
        return aggregateTurnoverView.wrap(buffer, offset + AGGREGATE_TURNOVER_OFFSET);
    }

    /**
     * Indicates the number of single-issue transactions. Unit: transaction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView singleIssueTransactionCount() {
        return singleIssueTransactionCountView.wrap(buffer, offset + SINGLE_ISSUE_TRANSACTION_COUNT_OFFSET);
    }

    /**
     * Indicates the number of single-issue transactions. Unit: transaction
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long singleIssueTransactionCountRaw() {
        return Codec.getLongBE(buffer, offset + SINGLE_ISSUE_TRANSACTION_COUNT_OFFSET);
    }

    /**
     * Indicates the number of basket transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basketTransactionCount() {
        return basketTransactionCountView.wrap(buffer, offset + BASKET_TRANSACTION_COUNT_OFFSET);
    }

    /**
     * Indicates the number of basket transactions.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long basketTransactionCountRaw() {
        return Codec.getLongBE(buffer, offset + BASKET_TRANSACTION_COUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", outputTime=");
        Codec.appendText(builder, buffer, offset + OUTPUT_TIME_OFFSET, 6);
        builder.append(", otherClassificationFlag=").append(otherClassificationFlag());
        TradingVolumeTurnoverUnitFlag tradingVolumeTradingVolumeTurnoverUnitFlag = tradingVolumeTradingVolumeTurnoverUnitFlag();
        if (tradingVolumeTradingVolumeTurnoverUnitFlag == null) {
            builder.append(", tradingVolumeTradingVolumeTurnoverUnitFlag=").append(tradingVolumeTradingVolumeTurnoverUnitFlagRaw());
        }
        else {
            builder.append(", tradingVolumeTradingVolumeTurnoverUnitFlag=").append(tradingVolumeTradingVolumeTurnoverUnitFlag.name());
        }
        builder.append(", tradingVolumeSingleIssueTransaction=").append(tradingVolumeSingleIssueTransaction());
        SecondTradingVolumeturnoverUnitFlag tradingVolumeSecondTradingVolumeturnoverUnitFlag = tradingVolumeSecondTradingVolumeturnoverUnitFlag();
        if (tradingVolumeSecondTradingVolumeturnoverUnitFlag == null) {
            builder.append(", tradingVolumeSecondTradingVolumeturnoverUnitFlag=").append(tradingVolumeSecondTradingVolumeturnoverUnitFlagRaw());
        }
        else {
            builder.append(", tradingVolumeSecondTradingVolumeturnoverUnitFlag=").append(tradingVolumeSecondTradingVolumeturnoverUnitFlag.name());
        }
        builder.append(", tradingVolumeClosingPriceTransaction=").append(tradingVolumeClosingPriceTransaction());
        ThirdTradingVolumeturnoverUnitFlag tradingVolumeThirdTradingVolumeturnoverUnitFlag = tradingVolumeThirdTradingVolumeturnoverUnitFlag();
        if (tradingVolumeThirdTradingVolumeturnoverUnitFlag == null) {
            builder.append(", tradingVolumeThirdTradingVolumeturnoverUnitFlag=").append(tradingVolumeThirdTradingVolumeturnoverUnitFlagRaw());
        }
        else {
            builder.append(", tradingVolumeThirdTradingVolumeturnoverUnitFlag=").append(tradingVolumeThirdTradingVolumeturnoverUnitFlag.name());
        }
        builder.append(", tradingVolumeBasketTransaction=").append(tradingVolumeBasketTransaction());
        FourthTradingVolumeturnoverUnitFlag tradingVolumeFourthTradingVolumeturnoverUnitFlag = tradingVolumeFourthTradingVolumeturnoverUnitFlag();
        if (tradingVolumeFourthTradingVolumeturnoverUnitFlag == null) {
            builder.append(", tradingVolumeFourthTradingVolumeturnoverUnitFlag=").append(tradingVolumeFourthTradingVolumeturnoverUnitFlagRaw());
        }
        else {
            builder.append(", tradingVolumeFourthTradingVolumeturnoverUnitFlag=").append(tradingVolumeFourthTradingVolumeturnoverUnitFlag.name());
        }
        builder.append(", aggregateTradingVolume=").append(aggregateTradingVolume());
        TradingVolumeTurnoverUnitFlag turnoverTradingVolumeTurnoverUnitFlag = turnoverTradingVolumeTurnoverUnitFlag();
        if (turnoverTradingVolumeTurnoverUnitFlag == null) {
            builder.append(", turnoverTradingVolumeTurnoverUnitFlag=").append(turnoverTradingVolumeTurnoverUnitFlagRaw());
        }
        else {
            builder.append(", turnoverTradingVolumeTurnoverUnitFlag=").append(turnoverTradingVolumeTurnoverUnitFlag.name());
        }
        builder.append(", turnoverSingleIssueTransaction=").append(turnoverSingleIssueTransaction());
        SecondTradingVolumeturnoverUnitFlag turnoverSecondTradingVolumeturnoverUnitFlag = turnoverSecondTradingVolumeturnoverUnitFlag();
        if (turnoverSecondTradingVolumeturnoverUnitFlag == null) {
            builder.append(", turnoverSecondTradingVolumeturnoverUnitFlag=").append(turnoverSecondTradingVolumeturnoverUnitFlagRaw());
        }
        else {
            builder.append(", turnoverSecondTradingVolumeturnoverUnitFlag=").append(turnoverSecondTradingVolumeturnoverUnitFlag.name());
        }
        builder.append(", turnoverClosingPriceTransaction=").append(turnoverClosingPriceTransaction());
        ThirdTradingVolumeturnoverUnitFlag turnoverThirdTradingVolumeturnoverUnitFlag = turnoverThirdTradingVolumeturnoverUnitFlag();
        if (turnoverThirdTradingVolumeturnoverUnitFlag == null) {
            builder.append(", turnoverThirdTradingVolumeturnoverUnitFlag=").append(turnoverThirdTradingVolumeturnoverUnitFlagRaw());
        }
        else {
            builder.append(", turnoverThirdTradingVolumeturnoverUnitFlag=").append(turnoverThirdTradingVolumeturnoverUnitFlag.name());
        }
        builder.append(", turnoverBasketTransaction=").append(turnoverBasketTransaction());
        FourthTradingVolumeturnoverUnitFlag turnoverFourthTradingVolumeturnoverUnitFlag = turnoverFourthTradingVolumeturnoverUnitFlag();
        if (turnoverFourthTradingVolumeturnoverUnitFlag == null) {
            builder.append(", turnoverFourthTradingVolumeturnoverUnitFlag=").append(turnoverFourthTradingVolumeturnoverUnitFlagRaw());
        }
        else {
            builder.append(", turnoverFourthTradingVolumeturnoverUnitFlag=").append(turnoverFourthTradingVolumeturnoverUnitFlag.name());
        }
        builder.append(", aggregateTurnover=").append(aggregateTurnover());
        builder.append(", singleIssueTransactionCount=").append(singleIssueTransactionCount());
        builder.append(", basketTransactionCount=").append(basketTransactionCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
