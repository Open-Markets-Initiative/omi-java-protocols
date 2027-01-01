package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.enums.FinalAskBidTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.TextView;

/**
 * Represents the DerivativesOrderFilledMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Derivatives Order Filled. Real-time trade prints with running totals for futures and options.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativesOrderFilledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivatives Order Filled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 168;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 8;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 10;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 12;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 24;

    /**
     * Where {@link #processingTimeOfTradingSystem()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET = 30;

    /**
     * Where {@link #tradingPrice()} starts, from the message's start.
     */
    public static final int TRADING_PRICE_OFFSET = 42;

    /**
     * Where {@link #tradingVolume()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_OFFSET = 51;

    /**
     * Where {@link #nearbyMonthContractTradingPrice()} starts, from the message's start.
     */
    public static final int NEARBY_MONTH_CONTRACT_TRADING_PRICE_OFFSET = 60;

    /**
     * Where {@link #distantMonthContractTradingPrice()} starts, from the message's start.
     */
    public static final int DISTANT_MONTH_CONTRACT_TRADING_PRICE_OFFSET = 69;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 78;

    /**
     * Where {@link #todaysHigh()} starts, from the message's start.
     */
    public static final int TODAYS_HIGH_OFFSET = 87;

    /**
     * Where {@link #todaysLow()} starts, from the message's start.
     */
    public static final int TODAYS_LOW_OFFSET = 96;

    /**
     * Where {@link #previousPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_PRICE_OFFSET = 105;

    /**
     * Where {@link #accumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VOLUME_OFFSET = 114;

    /**
     * Where {@link #accumulatedTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VALUE_OFFSET = 126;

    /**
     * The decimal places of {@link #accumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #finalAskBidTypeCode()} starts, from the message's start.
     */
    public static final int FINAL_ASK_BID_TYPE_CODE_OFFSET = 148;

    /**
     * Where {@link #upperLimitOfDynamicPriceRange()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_OF_DYNAMIC_PRICE_RANGE_OFFSET = 149;

    /**
     * Where {@link #lowerLimitOfDynamicPriceRange()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_OF_DYNAMIC_PRICE_RANGE_OFFSET = 158;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 167;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingPriceView = new TextView(9, (byte) '0', true, false);

    private final TextView nearbyMonthContractTradingPriceView = new TextView(9, (byte) '0', true, false);

    private final TextView distantMonthContractTradingPriceView = new TextView(9, (byte) '0', true, false);

    private final TextView openingPriceView = new TextView(9, (byte) '0', true, false);

    private final TextView todaysHighView = new TextView(9, (byte) '0', true, false);

    private final TextView todaysLowView = new TextView(9, (byte) '0', true, false);

    private final TextView previousPriceView = new TextView(9, (byte) '0', true, false);

    private final TextView upperLimitOfDynamicPriceRangeView = new TextView(9, (byte) '0', true, false);

    private final TextView lowerLimitOfDynamicPriceRangeView = new TextView(9, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativesOrderFilledMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardIdRaw() {
        return (Codec.getShortBE(buffer, offset + BOARD_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionIdRaw() {
        return (Codec.getShortBE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * HHMMSSuuuuuu.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long processingTimeOfTradingSystem() {
        return Codec.getClock(buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12, "hhiissffffff");
    }

    /**
     * The price at which a security is currently selling in the market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingPrice() {
        return tradingPriceView.wrap(buffer, offset + TRADING_PRICE_OFFSET);
    }

    /**
     * Trading volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingVolume() {
        return Codec.getDigits(buffer, offset + TRADING_VOLUME_OFFSET, 9);
    }

    /**
     * A trading price of nearby month (a component of a futures spread).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nearbyMonthContractTradingPrice() {
        return nearbyMonthContractTradingPriceView.wrap(buffer, offset + NEARBY_MONTH_CONTRACT_TRADING_PRICE_OFFSET);
    }

    /**
     * A trading price of distant month (a component of a futures spread).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView distantMonthContractTradingPrice() {
        return distantMonthContractTradingPriceView.wrap(buffer, offset + DISTANT_MONTH_CONTRACT_TRADING_PRICE_OFFSET);
    }

    /**
     * The first price that a security traded upon the opening of the regular session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView openingPrice() {
        return openingPriceView.wrap(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * The highest price at which an instrument traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView todaysHigh() {
        return todaysHighView.wrap(buffer, offset + TODAYS_HIGH_OFFSET);
    }

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView todaysLow() {
        return todaysLowView.wrap(buffer, offset + TODAYS_LOW_OFFSET);
    }

    /**
     * A trading price made right before the final trading price as of now but with a differenct value. E.g.) 10 am: 90 KRW, 10:10 a.m: 100 KRW, 10:20 a.m (now): 100 -&gt; the previous price is 90 KRW.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView previousPrice() {
        return previousPriceView.wrap(buffer, offset + PREVIOUS_PRICE_OFFSET);
    }

    /**
     * Accumulated Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Accumulated trading value Trading value=trading amount*trading price.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID.
     *
     * @return the value, or null when the protocol declares none for {@link #finalAskBidTypeCodeRaw()}
     */
    public FinalAskBidTypeCode finalAskBidTypeCode() {
        return FinalAskBidTypeCode.get(finalAskBidTypeCodeRaw());
    }

    /**
     * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID.
     *
     * @return the value as it was sent
     */
    public char finalAskBidTypeCodeRaw() {
        return (char) (buffer.getByte(offset + FINAL_ASK_BID_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Upper Limit of Dynamic Price Range.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperLimitOfDynamicPriceRange() {
        return upperLimitOfDynamicPriceRangeView.wrap(buffer, offset + UPPER_LIMIT_OF_DYNAMIC_PRICE_RANGE_OFFSET);
    }

    /**
     * Lower Limit of Dynamic Price Range.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerLimitOfDynamicPriceRange() {
        return lowerLimitOfDynamicPriceRangeView.wrap(buffer, offset + LOWER_LIMIT_OF_DYNAMIC_PRICE_RANGE_OFFSET);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", boardId=").append(boardId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        builder.append(", tradingPrice=").append(tradingPrice());
        builder.append(", tradingVolume=");
        Codec.appendText(builder, buffer, offset + TRADING_VOLUME_OFFSET, 9);
        builder.append(", nearbyMonthContractTradingPrice=").append(nearbyMonthContractTradingPrice());
        builder.append(", distantMonthContractTradingPrice=").append(distantMonthContractTradingPrice());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", todaysHigh=").append(todaysHigh());
        builder.append(", todaysLow=").append(todaysLow());
        builder.append(", previousPrice=").append(previousPrice());
        builder.append(", accumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        FinalAskBidTypeCode finalAskBidTypeCode = finalAskBidTypeCode();
        if (finalAskBidTypeCode == null) {
            builder.append(", finalAskBidTypeCode=").append(finalAskBidTypeCodeRaw());
        }
        else {
            builder.append(", finalAskBidTypeCode=").append(finalAskBidTypeCode.name());
        }
        builder.append(", upperLimitOfDynamicPriceRange=").append(upperLimitOfDynamicPriceRange());
        builder.append(", lowerLimitOfDynamicPriceRange=").append(lowerLimitOfDynamicPriceRange());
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
