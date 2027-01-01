package omi.flyweights.finra.trace.btds144a.dfi.v2_1.messages.application;

import omi.flyweights.finra.trace.btds144a.dfi.v2_1.enums.MarketCenterOriginatorId;
import omi.flyweights.finra.trace.btds144a.dfi.v2_1.types.Codec;
import omi.flyweights.finra.trace.btds144a.dfi.v2_1.types.Flyweight;
import omi.flyweights.finra.trace.btds144a.dfi.v2_1.types.Message;

/**
 * Represents the MarketBreadthMessage message from the Btds144A protocol.
 *
 * <p>
 * End of day market breadth aggregate data for Trace eligible publicly traded securities
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketBreadthMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Breadth Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 218;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 7;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 8;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 12;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 14;

    /**
     * Where {@link #hour()} starts, from the message's start.
     */
    public static final int HOUR_OFFSET = 16;

    /**
     * Where {@link #minute()} starts, from the message's start.
     */
    public static final int MINUTE_OFFSET = 18;

    /**
     * Where {@link #second()} starts, from the message's start.
     */
    public static final int SECOND_OFFSET = 20;

    /**
     * Where {@link #totalSecuritiesTradedAllSecurities()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_ALL_SECURITIES_OFFSET = 22;

    /**
     * Where {@link #totalSecuritiesTradedInvestmentGrade()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_INVESTMENT_GRADE_OFFSET = 28;

    /**
     * Where {@link #totalSecuritiesTradedHighYield()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_HIGH_YIELD_OFFSET = 34;

    /**
     * Where {@link #totalSecuritiesTradedConvertibles()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_CONVERTIBLES_OFFSET = 40;

    /**
     * Where {@link #advancesAllSecurities()} starts, from the message's start.
     */
    public static final int ADVANCES_ALL_SECURITIES_OFFSET = 46;

    /**
     * Where {@link #advancesInvestmentGrade()} starts, from the message's start.
     */
    public static final int ADVANCES_INVESTMENT_GRADE_OFFSET = 52;

    /**
     * Where {@link #advancesHighYield()} starts, from the message's start.
     */
    public static final int ADVANCES_HIGH_YIELD_OFFSET = 58;

    /**
     * Where {@link #advancesConvertibles()} starts, from the message's start.
     */
    public static final int ADVANCES_CONVERTIBLES_OFFSET = 64;

    /**
     * Where {@link #declinesAllSecurities()} starts, from the message's start.
     */
    public static final int DECLINES_ALL_SECURITIES_OFFSET = 70;

    /**
     * Where {@link #declinesInvestmentGrade()} starts, from the message's start.
     */
    public static final int DECLINES_INVESTMENT_GRADE_OFFSET = 76;

    /**
     * Where {@link #declinesHighYield()} starts, from the message's start.
     */
    public static final int DECLINES_HIGH_YIELD_OFFSET = 82;

    /**
     * Where {@link #declinesConvertibles()} starts, from the message's start.
     */
    public static final int DECLINES_CONVERTIBLES_OFFSET = 88;

    /**
     * Where {@link #unchangedAllSecurities()} starts, from the message's start.
     */
    public static final int UNCHANGED_ALL_SECURITIES_OFFSET = 94;

    /**
     * Where {@link #unchangedInvestmentGrade()} starts, from the message's start.
     */
    public static final int UNCHANGED_INVESTMENT_GRADE_OFFSET = 100;

    /**
     * Where {@link #unchangedHighYield()} starts, from the message's start.
     */
    public static final int UNCHANGED_HIGH_YIELD_OFFSET = 106;

    /**
     * Where {@link #unchangedConvertibles()} starts, from the message's start.
     */
    public static final int UNCHANGED_CONVERTIBLES_OFFSET = 112;

    /**
     * Where {@link #fiftyTwoWeekHighAllSecurities()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_HIGH_ALL_SECURITIES_OFFSET = 118;

    /**
     * Where {@link #fiftyTwoWeekHighInvestmentGrade()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_HIGH_INVESTMENT_GRADE_OFFSET = 124;

    /**
     * Where {@link #fiftyTwoWeekHighHighYield()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_HIGH_HIGH_YIELD_OFFSET = 130;

    /**
     * Where {@link #fiftyTwoWeekHighConvertibles()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_HIGH_CONVERTIBLES_OFFSET = 136;

    /**
     * Where {@link #fiftyTwoWeekLowAllSecurities()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_LOW_ALL_SECURITIES_OFFSET = 142;

    /**
     * Where {@link #fiftyTwoWeekLowInvestmentGrade()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_LOW_INVESTMENT_GRADE_OFFSET = 148;

    /**
     * Where {@link #fiftyTwoWeekLowHighYield()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_LOW_HIGH_YIELD_OFFSET = 154;

    /**
     * Where {@link #fiftyTwoWeekLowConvertibles()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_LOW_CONVERTIBLES_OFFSET = 160;

    /**
     * Where {@link #totalVolumeAllSecurities()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_ALL_SECURITIES_OFFSET = 166;

    /**
     * The decimal places of {@link #totalVolumeAllSecurities()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_ALL_SECURITIES_DECIMALS = 6;

    /**
     * Where {@link #totalVolumeInvestmentGrade()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_INVESTMENT_GRADE_OFFSET = 179;

    /**
     * The decimal places of {@link #totalVolumeInvestmentGrade()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_INVESTMENT_GRADE_DECIMALS = 6;

    /**
     * Where {@link #totalVolumeHighYield()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_HIGH_YIELD_OFFSET = 192;

    /**
     * The decimal places of {@link #totalVolumeHighYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_HIGH_YIELD_DECIMALS = 6;

    /**
     * Where {@link #totalVolumeConvertibles()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_CONVERTIBLES_OFFSET = 205;

    /**
     * The decimal places of {@link #totalVolumeConvertibles()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_CONVERTIBLES_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketBreadthMessage() {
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
     * An identifier for tracking trades
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeIdentifier() {
        return Codec.getDigits(buffer, offset + TRADE_IDENTIFIER_OFFSET, 7);
    }

    /**
     * Indicates the market center or exchange that originated the message
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId marketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(marketCenterOriginatorIdRaw());
    }

    /**
     * Indicates the market center or exchange that originated the message
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFF);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long year() {
        return Codec.getDigits(buffer, offset + YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long month() {
        return Codec.getDigits(buffer, offset + MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long day() {
        return Codec.getDigits(buffer, offset + DAY_OFFSET, 2);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long hour() {
        return Codec.getDigits(buffer, offset + HOUR_OFFSET, 2);
    }

    /**
     * The minute of the hour the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long minute() {
        return Codec.getDigits(buffer, offset + MINUTE_OFFSET, 2);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long second() {
        return Codec.getDigits(buffer, offset + SECOND_OFFSET, 2);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedAllSecurities() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_ALL_SECURITIES_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedInvestmentGrade() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_INVESTMENT_GRADE_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedHighYield() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_HIGH_YIELD_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedConvertibles() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_CONVERTIBLES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long advancesAllSecurities() {
        return Codec.getDigits(buffer, offset + ADVANCES_ALL_SECURITIES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long advancesInvestmentGrade() {
        return Codec.getDigits(buffer, offset + ADVANCES_INVESTMENT_GRADE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long advancesHighYield() {
        return Codec.getDigits(buffer, offset + ADVANCES_HIGH_YIELD_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long advancesConvertibles() {
        return Codec.getDigits(buffer, offset + ADVANCES_CONVERTIBLES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long declinesAllSecurities() {
        return Codec.getDigits(buffer, offset + DECLINES_ALL_SECURITIES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long declinesInvestmentGrade() {
        return Codec.getDigits(buffer, offset + DECLINES_INVESTMENT_GRADE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long declinesHighYield() {
        return Codec.getDigits(buffer, offset + DECLINES_HIGH_YIELD_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long declinesConvertibles() {
        return Codec.getDigits(buffer, offset + DECLINES_CONVERTIBLES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long unchangedAllSecurities() {
        return Codec.getDigits(buffer, offset + UNCHANGED_ALL_SECURITIES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long unchangedInvestmentGrade() {
        return Codec.getDigits(buffer, offset + UNCHANGED_INVESTMENT_GRADE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long unchangedHighYield() {
        return Codec.getDigits(buffer, offset + UNCHANGED_HIGH_YIELD_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long unchangedConvertibles() {
        return Codec.getDigits(buffer, offset + UNCHANGED_CONVERTIBLES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekHighAllSecurities() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_HIGH_ALL_SECURITIES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekHighInvestmentGrade() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_HIGH_INVESTMENT_GRADE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekHighHighYield() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_HIGH_HIGH_YIELD_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekHighConvertibles() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_HIGH_CONVERTIBLES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekLowAllSecurities() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_LOW_ALL_SECURITIES_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekLowInvestmentGrade() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_LOW_INVESTMENT_GRADE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekLowHighYield() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_LOW_HIGH_YIELD_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekLowConvertibles() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_LOW_CONVERTIBLES_OFFSET, 6);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_ALL_SECURITIES_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeAllSecurities() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_ALL_SECURITIES_OFFSET, 13, 6, true);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_INVESTMENT_GRADE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeInvestmentGrade() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_INVESTMENT_GRADE_OFFSET, 13, 6, true);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_HIGH_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeHighYield() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_HIGH_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_CONVERTIBLES_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeConvertibles() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_CONVERTIBLES_OFFSET, 13, 6, true);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeIdentifier=");
        Codec.appendText(builder, buffer, offset + TRADE_IDENTIFIER_OFFSET, 7);
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
        builder.append(", year=");
        Codec.appendText(builder, buffer, offset + YEAR_OFFSET, 4);
        builder.append(", month=");
        Codec.appendText(builder, buffer, offset + MONTH_OFFSET, 2);
        builder.append(", day=");
        Codec.appendText(builder, buffer, offset + DAY_OFFSET, 2);
        builder.append(", hour=");
        Codec.appendText(builder, buffer, offset + HOUR_OFFSET, 2);
        builder.append(", minute=");
        Codec.appendText(builder, buffer, offset + MINUTE_OFFSET, 2);
        builder.append(", second=");
        Codec.appendText(builder, buffer, offset + SECOND_OFFSET, 2);
        builder.append(", totalSecuritiesTradedAllSecurities=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_ALL_SECURITIES_OFFSET, 6);
        builder.append(", totalSecuritiesTradedInvestmentGrade=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_INVESTMENT_GRADE_OFFSET, 6);
        builder.append(", totalSecuritiesTradedHighYield=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_HIGH_YIELD_OFFSET, 6);
        builder.append(", totalSecuritiesTradedConvertibles=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_CONVERTIBLES_OFFSET, 6);
        builder.append(", advancesAllSecurities=");
        Codec.appendText(builder, buffer, offset + ADVANCES_ALL_SECURITIES_OFFSET, 6);
        builder.append(", advancesInvestmentGrade=");
        Codec.appendText(builder, buffer, offset + ADVANCES_INVESTMENT_GRADE_OFFSET, 6);
        builder.append(", advancesHighYield=");
        Codec.appendText(builder, buffer, offset + ADVANCES_HIGH_YIELD_OFFSET, 6);
        builder.append(", advancesConvertibles=");
        Codec.appendText(builder, buffer, offset + ADVANCES_CONVERTIBLES_OFFSET, 6);
        builder.append(", declinesAllSecurities=");
        Codec.appendText(builder, buffer, offset + DECLINES_ALL_SECURITIES_OFFSET, 6);
        builder.append(", declinesInvestmentGrade=");
        Codec.appendText(builder, buffer, offset + DECLINES_INVESTMENT_GRADE_OFFSET, 6);
        builder.append(", declinesHighYield=");
        Codec.appendText(builder, buffer, offset + DECLINES_HIGH_YIELD_OFFSET, 6);
        builder.append(", declinesConvertibles=");
        Codec.appendText(builder, buffer, offset + DECLINES_CONVERTIBLES_OFFSET, 6);
        builder.append(", unchangedAllSecurities=");
        Codec.appendText(builder, buffer, offset + UNCHANGED_ALL_SECURITIES_OFFSET, 6);
        builder.append(", unchangedInvestmentGrade=");
        Codec.appendText(builder, buffer, offset + UNCHANGED_INVESTMENT_GRADE_OFFSET, 6);
        builder.append(", unchangedHighYield=");
        Codec.appendText(builder, buffer, offset + UNCHANGED_HIGH_YIELD_OFFSET, 6);
        builder.append(", unchangedConvertibles=");
        Codec.appendText(builder, buffer, offset + UNCHANGED_CONVERTIBLES_OFFSET, 6);
        builder.append(", fiftyTwoWeekHighAllSecurities=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_HIGH_ALL_SECURITIES_OFFSET, 6);
        builder.append(", fiftyTwoWeekHighInvestmentGrade=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_HIGH_INVESTMENT_GRADE_OFFSET, 6);
        builder.append(", fiftyTwoWeekHighHighYield=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_HIGH_HIGH_YIELD_OFFSET, 6);
        builder.append(", fiftyTwoWeekHighConvertibles=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_HIGH_CONVERTIBLES_OFFSET, 6);
        builder.append(", fiftyTwoWeekLowAllSecurities=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_LOW_ALL_SECURITIES_OFFSET, 6);
        builder.append(", fiftyTwoWeekLowInvestmentGrade=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_LOW_INVESTMENT_GRADE_OFFSET, 6);
        builder.append(", fiftyTwoWeekLowHighYield=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_LOW_HIGH_YIELD_OFFSET, 6);
        builder.append(", fiftyTwoWeekLowConvertibles=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_LOW_CONVERTIBLES_OFFSET, 6);
        builder.append(", totalVolumeAllSecurities=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_ALL_SECURITIES_OFFSET, 13);
        builder.append(", totalVolumeInvestmentGrade=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_INVESTMENT_GRADE_OFFSET, 13);
        builder.append(", totalVolumeHighYield=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_HIGH_YIELD_OFFSET, 13);
        builder.append(", totalVolumeConvertibles=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_CONVERTIBLES_OFFSET, 13);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
