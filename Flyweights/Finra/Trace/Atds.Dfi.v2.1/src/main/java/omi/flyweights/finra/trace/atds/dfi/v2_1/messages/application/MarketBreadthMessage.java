package omi.flyweights.finra.trace.atds.dfi.v2_1.messages.application;

import omi.flyweights.finra.trace.atds.dfi.v2_1.enums.MarketCenterOriginatorId;
import omi.flyweights.finra.trace.atds.dfi.v2_1.types.Codec;
import omi.flyweights.finra.trace.atds.dfi.v2_1.types.Flyweight;
import omi.flyweights.finra.trace.atds.dfi.v2_1.types.Message;

/**
 * Represents the MarketBreadthMessage message from the Atds protocol.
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
     * Where {@link #totalSecuritiesTradedFreddieMac()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_FREDDIE_MAC_OFFSET = 28;

    /**
     * Where {@link #totalSecuritiesTradedFannieMae()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_FANNIE_MAE_OFFSET = 34;

    /**
     * Where {@link #totalSecuritiesTradedFhlb()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_FHLB_OFFSET = 40;

    /**
     * Where {@link #advancesAllSecurities()} starts, from the message's start.
     */
    public static final int ADVANCES_ALL_SECURITIES_OFFSET = 46;

    /**
     * Where {@link #advancesFreddieMac()} starts, from the message's start.
     */
    public static final int ADVANCES_FREDDIE_MAC_OFFSET = 52;

    /**
     * Where {@link #advancesFannieMae()} starts, from the message's start.
     */
    public static final int ADVANCES_FANNIE_MAE_OFFSET = 58;

    /**
     * Where {@link #advancesFhlb()} starts, from the message's start.
     */
    public static final int ADVANCES_FHLB_OFFSET = 64;

    /**
     * Where {@link #declinesAllSecurities()} starts, from the message's start.
     */
    public static final int DECLINES_ALL_SECURITIES_OFFSET = 70;

    /**
     * Where {@link #declinesFreddieMac()} starts, from the message's start.
     */
    public static final int DECLINES_FREDDIE_MAC_OFFSET = 76;

    /**
     * Where {@link #declinesFannieMae()} starts, from the message's start.
     */
    public static final int DECLINES_FANNIE_MAE_OFFSET = 82;

    /**
     * Where {@link #declinesFhlb()} starts, from the message's start.
     */
    public static final int DECLINES_FHLB_OFFSET = 88;

    /**
     * Where {@link #unchangedAllSecurities()} starts, from the message's start.
     */
    public static final int UNCHANGED_ALL_SECURITIES_OFFSET = 94;

    /**
     * Where {@link #unchangedFreddieMac()} starts, from the message's start.
     */
    public static final int UNCHANGED_FREDDIE_MAC_OFFSET = 100;

    /**
     * Where {@link #unchangedFannieMae()} starts, from the message's start.
     */
    public static final int UNCHANGED_FANNIE_MAE_OFFSET = 106;

    /**
     * Where {@link #unchangedFhlb()} starts, from the message's start.
     */
    public static final int UNCHANGED_FHLB_OFFSET = 112;

    /**
     * Where {@link #fiftyTwoWeekHighAllSecurities()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_HIGH_ALL_SECURITIES_OFFSET = 118;

    /**
     * Where {@link #fiftyTwoWeekHighFreddieMac()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_HIGH_FREDDIE_MAC_OFFSET = 124;

    /**
     * Where {@link #fiftyTwoWeekHighFannieMae()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_HIGH_FANNIE_MAE_OFFSET = 130;

    /**
     * Where {@link #fiftyTwoWeekHighFhlb()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_HIGH_FHLB_OFFSET = 136;

    /**
     * Where {@link #fiftyTwoWeekLowAllSecurities()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_LOW_ALL_SECURITIES_OFFSET = 142;

    /**
     * Where {@link #fiftyTwoWeekLowFreddieMac()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_LOW_FREDDIE_MAC_OFFSET = 148;

    /**
     * Where {@link #fiftyTwoWeekLowFannieMae()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_LOW_FANNIE_MAE_OFFSET = 154;

    /**
     * Where {@link #fiftyTwoWeekLowFhlb()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_LOW_FHLB_OFFSET = 160;

    /**
     * Where {@link #totalVolumeAllSecurities()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_ALL_SECURITIES_OFFSET = 166;

    /**
     * The decimal places of {@link #totalVolumeAllSecurities()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_ALL_SECURITIES_DECIMALS = 6;

    /**
     * Where {@link #totalVolumeFreddieMac()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_FREDDIE_MAC_OFFSET = 179;

    /**
     * The decimal places of {@link #totalVolumeFreddieMac()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_FREDDIE_MAC_DECIMALS = 6;

    /**
     * Where {@link #totalVolumeFannieMae()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_FANNIE_MAE_OFFSET = 192;

    /**
     * The decimal places of {@link #totalVolumeFannieMae()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_FANNIE_MAE_DECIMALS = 6;

    /**
     * Where {@link #totalVolumeFhlb()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_FHLB_OFFSET = 205;

    /**
     * The decimal places of {@link #totalVolumeFhlb()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_FHLB_DECIMALS = 6;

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
    public long totalSecuritiesTradedFreddieMac() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_FREDDIE_MAC_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedFannieMae() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_FANNIE_MAE_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedFhlb() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_FHLB_OFFSET, 6);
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
    public long advancesFreddieMac() {
        return Codec.getDigits(buffer, offset + ADVANCES_FREDDIE_MAC_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long advancesFannieMae() {
        return Codec.getDigits(buffer, offset + ADVANCES_FANNIE_MAE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long advancesFhlb() {
        return Codec.getDigits(buffer, offset + ADVANCES_FHLB_OFFSET, 6);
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
    public long declinesFreddieMac() {
        return Codec.getDigits(buffer, offset + DECLINES_FREDDIE_MAC_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long declinesFannieMae() {
        return Codec.getDigits(buffer, offset + DECLINES_FANNIE_MAE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long declinesFhlb() {
        return Codec.getDigits(buffer, offset + DECLINES_FHLB_OFFSET, 6);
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
    public long unchangedFreddieMac() {
        return Codec.getDigits(buffer, offset + UNCHANGED_FREDDIE_MAC_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long unchangedFannieMae() {
        return Codec.getDigits(buffer, offset + UNCHANGED_FANNIE_MAE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long unchangedFhlb() {
        return Codec.getDigits(buffer, offset + UNCHANGED_FHLB_OFFSET, 6);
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
    public long fiftyTwoWeekHighFreddieMac() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_HIGH_FREDDIE_MAC_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekHighFannieMae() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_HIGH_FANNIE_MAE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekHighFhlb() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_HIGH_FHLB_OFFSET, 6);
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
    public long fiftyTwoWeekLowFreddieMac() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_LOW_FREDDIE_MAC_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekLowFannieMae() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_LOW_FANNIE_MAE_OFFSET, 6);
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fiftyTwoWeekLowFhlb() {
        return Codec.getDigits(buffer, offset + FIFTY_TWO_WEEK_LOW_FHLB_OFFSET, 6);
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
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_FREDDIE_MAC_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeFreddieMac() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_FREDDIE_MAC_OFFSET, 13, 6, true);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_FANNIE_MAE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeFannieMae() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_FANNIE_MAE_OFFSET, 13, 6, true);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_FHLB_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeFhlb() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_FHLB_OFFSET, 13, 6, true);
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
        builder.append(", totalSecuritiesTradedFreddieMac=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_FREDDIE_MAC_OFFSET, 6);
        builder.append(", totalSecuritiesTradedFannieMae=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_FANNIE_MAE_OFFSET, 6);
        builder.append(", totalSecuritiesTradedFhlb=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_FHLB_OFFSET, 6);
        builder.append(", advancesAllSecurities=");
        Codec.appendText(builder, buffer, offset + ADVANCES_ALL_SECURITIES_OFFSET, 6);
        builder.append(", advancesFreddieMac=");
        Codec.appendText(builder, buffer, offset + ADVANCES_FREDDIE_MAC_OFFSET, 6);
        builder.append(", advancesFannieMae=");
        Codec.appendText(builder, buffer, offset + ADVANCES_FANNIE_MAE_OFFSET, 6);
        builder.append(", advancesFhlb=");
        Codec.appendText(builder, buffer, offset + ADVANCES_FHLB_OFFSET, 6);
        builder.append(", declinesAllSecurities=");
        Codec.appendText(builder, buffer, offset + DECLINES_ALL_SECURITIES_OFFSET, 6);
        builder.append(", declinesFreddieMac=");
        Codec.appendText(builder, buffer, offset + DECLINES_FREDDIE_MAC_OFFSET, 6);
        builder.append(", declinesFannieMae=");
        Codec.appendText(builder, buffer, offset + DECLINES_FANNIE_MAE_OFFSET, 6);
        builder.append(", declinesFhlb=");
        Codec.appendText(builder, buffer, offset + DECLINES_FHLB_OFFSET, 6);
        builder.append(", unchangedAllSecurities=");
        Codec.appendText(builder, buffer, offset + UNCHANGED_ALL_SECURITIES_OFFSET, 6);
        builder.append(", unchangedFreddieMac=");
        Codec.appendText(builder, buffer, offset + UNCHANGED_FREDDIE_MAC_OFFSET, 6);
        builder.append(", unchangedFannieMae=");
        Codec.appendText(builder, buffer, offset + UNCHANGED_FANNIE_MAE_OFFSET, 6);
        builder.append(", unchangedFhlb=");
        Codec.appendText(builder, buffer, offset + UNCHANGED_FHLB_OFFSET, 6);
        builder.append(", fiftyTwoWeekHighAllSecurities=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_HIGH_ALL_SECURITIES_OFFSET, 6);
        builder.append(", fiftyTwoWeekHighFreddieMac=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_HIGH_FREDDIE_MAC_OFFSET, 6);
        builder.append(", fiftyTwoWeekHighFannieMae=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_HIGH_FANNIE_MAE_OFFSET, 6);
        builder.append(", fiftyTwoWeekHighFhlb=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_HIGH_FHLB_OFFSET, 6);
        builder.append(", fiftyTwoWeekLowAllSecurities=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_LOW_ALL_SECURITIES_OFFSET, 6);
        builder.append(", fiftyTwoWeekLowFreddieMac=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_LOW_FREDDIE_MAC_OFFSET, 6);
        builder.append(", fiftyTwoWeekLowFannieMae=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_LOW_FANNIE_MAE_OFFSET, 6);
        builder.append(", fiftyTwoWeekLowFhlb=");
        Codec.appendText(builder, buffer, offset + FIFTY_TWO_WEEK_LOW_FHLB_OFFSET, 6);
        builder.append(", totalVolumeAllSecurities=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_ALL_SECURITIES_OFFSET, 13);
        builder.append(", totalVolumeFreddieMac=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_FREDDIE_MAC_OFFSET, 13);
        builder.append(", totalVolumeFannieMae=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_FANNIE_MAE_OFFSET, 13);
        builder.append(", totalVolumeFhlb=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_FHLB_OFFSET, 13);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
