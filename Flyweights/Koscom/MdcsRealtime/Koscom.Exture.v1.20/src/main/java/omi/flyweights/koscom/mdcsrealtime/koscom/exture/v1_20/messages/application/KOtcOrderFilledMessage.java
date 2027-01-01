package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.ComparedToPreviousDayType;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the KOtcOrderFilledMessage message from the Koscom protocol.
 *
 * <p>
 * K-OTC Order Filled. Trade prints with running totals, high/low, weighted average price, and previous-day comparison.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KOtcOrderFilledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "K Otc Order Filled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 245;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #dataSeqNumber()} starts, from the message's start.
     */
    public static final int DATA_SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #tradingNumber()} starts, from the message's start.
     */
    public static final int TRADING_NUMBER_OFFSET = 20;

    /**
     * Where {@link #tradingPrice()} starts, from the message's start.
     */
    public static final int TRADING_PRICE_OFFSET = 26;

    /**
     * Where {@link #tradingVolumeShort()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_SHORT_OFFSET = 35;

    /**
     * Where {@link #tradingTime()} starts, from the message's start.
     */
    public static final int TRADING_TIME_OFFSET = 45;

    /**
     * Where {@link #askQuoteNumber()} starts, from the message's start.
     */
    public static final int ASK_QUOTE_NUMBER_OFFSET = 51;

    /**
     * Where {@link #bidQuoteNumber()} starts, from the message's start.
     */
    public static final int BID_QUOTE_NUMBER_OFFSET = 57;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 63;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 72;

    /**
     * Where {@link #weightedAverageStockPrice()} starts, from the message's start.
     */
    public static final int WEIGHTED_AVERAGE_STOCK_PRICE_OFFSET = 81;

    /**
     * Where {@link #totalTradingAccumulatedVolume()} starts, from the message's start.
     */
    public static final int TOTAL_TRADING_ACCUMULATED_VOLUME_OFFSET = 90;

    /**
     * Where {@link #totalTradingAccumulatedValue()} starts, from the message's start.
     */
    public static final int TOTAL_TRADING_ACCUMULATED_VALUE_OFFSET = 102;

    /**
     * Where {@link #totalRemainingQuantityOfAsk()} starts, from the message's start.
     */
    public static final int TOTAL_REMAINING_QUANTITY_OF_ASK_OFFSET = 116;

    /**
     * Where {@link #totalRemainingQuantityOfBid()} starts, from the message's start.
     */
    public static final int TOTAL_REMAINING_QUANTITY_OF_BID_OFFSET = 126;

    /**
     * Where {@link #bestAskOrder()} starts, from the message's start.
     */
    public static final int BEST_ASK_ORDER_OFFSET = 136;

    /**
     * Where {@link #remainingQuantityOfBestAskOrder()} starts, from the message's start.
     */
    public static final int REMAINING_QUANTITY_OF_BEST_ASK_ORDER_OFFSET = 145;

    /**
     * Where {@link #bestBidOrder()} starts, from the message's start.
     */
    public static final int BEST_BID_ORDER_OFFSET = 155;

    /**
     * Where {@link #remainingQuantityOfBestBidOrder()} starts, from the message's start.
     */
    public static final int REMAINING_QUANTITY_OF_BEST_BID_ORDER_OFFSET = 164;

    /**
     * Where {@link #comparedToPreviousDayType()} starts, from the message's start.
     */
    public static final int COMPARED_TO_PREVIOUS_DAY_TYPE_OFFSET = 174;

    /**
     * Where {@link #comparedToPreviousDay()} starts, from the message's start.
     */
    public static final int COMPARED_TO_PREVIOUS_DAY_OFFSET = 175;

    /**
     * Where {@link #tradingPriceCompareRemainingQuantityOfAsk()} starts, from the message's start.
     */
    public static final int TRADING_PRICE_COMPARE_REMAINING_QUANTITY_OF_ASK_OFFSET = 184;

    /**
     * Where {@link #tradingPriceCompareRemainingQuantityOfBid()} starts, from the message's start.
     */
    public static final int TRADING_PRICE_COMPARE_REMAINING_QUANTITY_OF_BID_OFFSET = 194;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 244;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView comparedToPreviousDayView = new TextView(9, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KOtcOrderFilledMessage() {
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
     * Standard Code(ISIN) ISIN ← ETN Symbol Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Transmission seq. number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long dataSeqNumber() {
        return Codec.getDigits(buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
    }

    /**
     * Trading number for each issue.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingNumber() {
        return Codec.getDigits(buffer, offset + TRADING_NUMBER_OFFSET, 6);
    }

    /**
     * Trading price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingPrice() {
        return Codec.getDigits(buffer, offset + TRADING_PRICE_OFFSET, 9);
    }

    /**
     * Trading volume for each issue.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingVolumeShort() {
        return Codec.getDigits(buffer, offset + TRADING_VOLUME_SHORT_OFFSET, 10);
    }

    /**
     * Trading time.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradingTime() {
        return Codec.getClock(buffer, offset + TRADING_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * quote number for each issue.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askQuoteNumber() {
        return Codec.getDigits(buffer, offset + ASK_QUOTE_NUMBER_OFFSET, 6);
    }

    /**
     * quote number for each issue.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidQuoteNumber() {
        return Codec.getDigits(buffer, offset + BID_QUOTE_NUMBER_OFFSET, 6);
    }

    /**
     * High price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long highPrice() {
        return Codec.getDigits(buffer, offset + HIGH_PRICE_OFFSET, 9);
    }

    /**
     * Low price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lowPrice() {
        return Codec.getDigits(buffer, offset + LOW_PRICE_OFFSET, 9);
    }

    /**
     * Weighted average stock price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long weightedAverageStockPrice() {
        return Codec.getDigits(buffer, offset + WEIGHTED_AVERAGE_STOCK_PRICE_OFFSET, 9);
    }

    /**
     * Total trading accumulated Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalTradingAccumulatedVolume() {
        return Codec.getDigits(buffer, offset + TOTAL_TRADING_ACCUMULATED_VOLUME_OFFSET, 12);
    }

    /**
     * Total trading accumulated value.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalTradingAccumulatedValue() {
        return Codec.getDigits(buffer, offset + TOTAL_TRADING_ACCUMULATED_VALUE_OFFSET, 14);
    }

    /**
     * Total remaining quantity of ask.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalRemainingQuantityOfAsk() {
        return Codec.getDigits(buffer, offset + TOTAL_REMAINING_QUANTITY_OF_ASK_OFFSET, 10);
    }

    /**
     * Total remaining quantity of bid.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalRemainingQuantityOfBid() {
        return Codec.getDigits(buffer, offset + TOTAL_REMAINING_QUANTITY_OF_BID_OFFSET, 10);
    }

    /**
     * Best ask order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bestAskOrder() {
        return Codec.getDigits(buffer, offset + BEST_ASK_ORDER_OFFSET, 9);
    }

    /**
     * Remaining quantity of best ask order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long remainingQuantityOfBestAskOrder() {
        return Codec.getDigits(buffer, offset + REMAINING_QUANTITY_OF_BEST_ASK_ORDER_OFFSET, 10);
    }

    /**
     * Best bid order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bestBidOrder() {
        return Codec.getDigits(buffer, offset + BEST_BID_ORDER_OFFSET, 9);
    }

    /**
     * Remaining quantity of Best bid order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long remainingQuantityOfBestBidOrder() {
        return Codec.getDigits(buffer, offset + REMAINING_QUANTITY_OF_BEST_BID_ORDER_OFFSET, 10);
    }

    /**
     * +: up -: down space: steadiness.
     *
     * @return the value, or null when the protocol declares none for {@link #comparedToPreviousDayTypeRaw()}
     */
    public ComparedToPreviousDayType comparedToPreviousDayType() {
        return ComparedToPreviousDayType.get(comparedToPreviousDayTypeRaw());
    }

    /**
     * +: up -: down space: steadiness.
     *
     * @return the value as it was sent
     */
    public char comparedToPreviousDayTypeRaw() {
        return (char) (buffer.getByte(offset + COMPARED_TO_PREVIOUS_DAY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Compared to previous day.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView comparedToPreviousDay() {
        return comparedToPreviousDayView.wrap(buffer, offset + COMPARED_TO_PREVIOUS_DAY_OFFSET);
    }

    /**
     * Trading price compare remaining quantity of ask.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingPriceCompareRemainingQuantityOfAsk() {
        return Codec.getDigits(buffer, offset + TRADING_PRICE_COMPARE_REMAINING_QUANTITY_OF_ASK_OFFSET, 10);
    }

    /**
     * Trading price compare remaining quantity of bid.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingPriceCompareRemainingQuantityOfBid() {
        return Codec.getDigits(buffer, offset + TRADING_PRICE_COMPARE_REMAINING_QUANTITY_OF_BID_OFFSET, 10);
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isin=").append(isin());
        builder.append(", dataSeqNumber=");
        Codec.appendText(builder, buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
        builder.append(", tradingNumber=");
        Codec.appendText(builder, buffer, offset + TRADING_NUMBER_OFFSET, 6);
        builder.append(", tradingPrice=");
        Codec.appendText(builder, buffer, offset + TRADING_PRICE_OFFSET, 9);
        builder.append(", tradingVolumeShort=");
        Codec.appendText(builder, buffer, offset + TRADING_VOLUME_SHORT_OFFSET, 10);
        builder.append(", tradingTime=");
        Codec.appendText(builder, buffer, offset + TRADING_TIME_OFFSET, 6);
        builder.append(", askQuoteNumber=");
        Codec.appendText(builder, buffer, offset + ASK_QUOTE_NUMBER_OFFSET, 6);
        builder.append(", bidQuoteNumber=");
        Codec.appendText(builder, buffer, offset + BID_QUOTE_NUMBER_OFFSET, 6);
        builder.append(", highPrice=");
        Codec.appendText(builder, buffer, offset + HIGH_PRICE_OFFSET, 9);
        builder.append(", lowPrice=");
        Codec.appendText(builder, buffer, offset + LOW_PRICE_OFFSET, 9);
        builder.append(", weightedAverageStockPrice=");
        Codec.appendText(builder, buffer, offset + WEIGHTED_AVERAGE_STOCK_PRICE_OFFSET, 9);
        builder.append(", totalTradingAccumulatedVolume=");
        Codec.appendText(builder, buffer, offset + TOTAL_TRADING_ACCUMULATED_VOLUME_OFFSET, 12);
        builder.append(", totalTradingAccumulatedValue=");
        Codec.appendText(builder, buffer, offset + TOTAL_TRADING_ACCUMULATED_VALUE_OFFSET, 14);
        builder.append(", totalRemainingQuantityOfAsk=");
        Codec.appendText(builder, buffer, offset + TOTAL_REMAINING_QUANTITY_OF_ASK_OFFSET, 10);
        builder.append(", totalRemainingQuantityOfBid=");
        Codec.appendText(builder, buffer, offset + TOTAL_REMAINING_QUANTITY_OF_BID_OFFSET, 10);
        builder.append(", bestAskOrder=");
        Codec.appendText(builder, buffer, offset + BEST_ASK_ORDER_OFFSET, 9);
        builder.append(", remainingQuantityOfBestAskOrder=");
        Codec.appendText(builder, buffer, offset + REMAINING_QUANTITY_OF_BEST_ASK_ORDER_OFFSET, 10);
        builder.append(", bestBidOrder=");
        Codec.appendText(builder, buffer, offset + BEST_BID_ORDER_OFFSET, 9);
        builder.append(", remainingQuantityOfBestBidOrder=");
        Codec.appendText(builder, buffer, offset + REMAINING_QUANTITY_OF_BEST_BID_ORDER_OFFSET, 10);
        ComparedToPreviousDayType comparedToPreviousDayType = comparedToPreviousDayType();
        if (comparedToPreviousDayType == null) {
            builder.append(", comparedToPreviousDayType=").append(comparedToPreviousDayTypeRaw());
        }
        else {
            builder.append(", comparedToPreviousDayType=").append(comparedToPreviousDayType.name());
        }
        builder.append(", comparedToPreviousDay=").append(comparedToPreviousDay());
        builder.append(", tradingPriceCompareRemainingQuantityOfAsk=");
        Codec.appendText(builder, buffer, offset + TRADING_PRICE_COMPARE_REMAINING_QUANTITY_OF_ASK_OFFSET, 10);
        builder.append(", tradingPriceCompareRemainingQuantityOfBid=");
        Codec.appendText(builder, buffer, offset + TRADING_PRICE_COMPARE_REMAINING_QUANTITY_OF_BID_OFFSET, 10);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
