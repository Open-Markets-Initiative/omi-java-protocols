package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application;

import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.AsOfIndicator;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.LastSalePriceMarketCenter;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.PriceChangeIndicator;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.ReportFunction;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.SaleConditionLevel;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.SaleConditionLevel3;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.SaleConditionLevel4;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Codec;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Flyweight;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Message;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.TextView;

/**
 * Represents the TradeCancelErrorMessage message from the Tdds protocol.
 *
 * <p>
 * This message is used to notify TDDS customers if a trade report entered during the current business day, or up to the past three business days, has been canceled
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelErrorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Error Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 162;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 8;

    /**
     * Where {@link #datetimeYear()} starts, from the message's start.
     */
    public static final int DATETIME_YEAR_OFFSET = 10;

    /**
     * Where {@link #datetimeMonth()} starts, from the message's start.
     */
    public static final int DATETIME_MONTH_OFFSET = 14;

    /**
     * Where {@link #datetimeDay()} starts, from the message's start.
     */
    public static final int DATETIME_DAY_OFFSET = 16;

    /**
     * Where {@link #datetimeHour()} starts, from the message's start.
     */
    public static final int DATETIME_HOUR_OFFSET = 18;

    /**
     * Where {@link #datetimeMinute()} starts, from the message's start.
     */
    public static final int DATETIME_MINUTE_OFFSET = 20;

    /**
     * Where {@link #datetimeSecond()} starts, from the message's start.
     */
    public static final int DATETIME_SECOND_OFFSET = 22;

    /**
     * Where {@link #datetimeFractionalSecond()} starts, from the message's start.
     */
    public static final int DATETIME_FRACTIONAL_SECOND_OFFSET = 24;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 33;

    /**
     * Where {@link #originalDisseminationDateYear()} starts, from the message's start.
     */
    public static final int ORIGINAL_DISSEMINATION_DATE_YEAR_OFFSET = 47;

    /**
     * Where {@link #originalDisseminationDateMonth()} starts, from the message's start.
     */
    public static final int ORIGINAL_DISSEMINATION_DATE_MONTH_OFFSET = 51;

    /**
     * Where {@link #originalDisseminationDateDay()} starts, from the message's start.
     */
    public static final int ORIGINAL_DISSEMINATION_DATE_DAY_OFFSET = 53;

    /**
     * Where {@link #reportFunction()} starts, from the message's start.
     */
    public static final int REPORT_FUNCTION_OFFSET = 55;

    /**
     * Where {@link #reportVolume()} starts, from the message's start.
     */
    public static final int REPORT_VOLUME_OFFSET = 56;

    /**
     * Where {@link #tradePriceDenominator()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_DENOMINATOR_OFFSET = 64;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 65;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 77;

    /**
     * Where {@link #asOfIndicator()} starts, from the message's start.
     */
    public static final int AS_OF_INDICATOR_OFFSET = 80;

    /**
     * Where {@link #executionDatetimeYear()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_YEAR_OFFSET = 81;

    /**
     * Where {@link #executionDatetimeMonth()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_MONTH_OFFSET = 85;

    /**
     * Where {@link #executionDatetimeDay()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_DAY_OFFSET = 87;

    /**
     * Where {@link #executionDatetimeHour()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_HOUR_OFFSET = 89;

    /**
     * Where {@link #executionDatetimeMinute()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_MINUTE_OFFSET = 91;

    /**
     * Where {@link #executionDatetimeSecond()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_SECOND_OFFSET = 93;

    /**
     * Where {@link #executionDatetimeFractionalSecond()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_FRACTIONAL_SECOND_OFFSET = 95;

    /**
     * Where {@link #saleConditionLevel1()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_LEVEL_1_OFFSET = 104;

    /**
     * Where {@link #saleConditionLevel2()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_LEVEL_2_OFFSET = 105;

    /**
     * Where {@link #saleConditionLevel3()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_LEVEL_3_OFFSET = 106;

    /**
     * Where {@link #saleConditionLevel4()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_LEVEL_4_OFFSET = 107;

    /**
     * Where {@link #sellersSaleDays()} starts, from the message's start.
     */
    public static final int SELLERS_SALE_DAYS_OFFSET = 108;

    /**
     * Where {@link #highPriceDenominator()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_DENOMINATOR_OFFSET = 110;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 111;

    /**
     * Where {@link #lowPriceDenominator()} starts, from the message's start.
     */
    public static final int LOW_PRICE_DENOMINATOR_OFFSET = 123;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 124;

    /**
     * Where {@link #lastSalePriceDenominator()} starts, from the message's start.
     */
    public static final int LAST_SALE_PRICE_DENOMINATOR_OFFSET = 136;

    /**
     * Where {@link #lastSalePrice()} starts, from the message's start.
     */
    public static final int LAST_SALE_PRICE_OFFSET = 137;

    /**
     * Where {@link #lastSalePriceMarketCenter()} starts, from the message's start.
     */
    public static final int LAST_SALE_PRICE_MARKET_CENTER_OFFSET = 149;

    /**
     * Where {@link #totalSecurityVolume()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITY_VOLUME_OFFSET = 150;

    /**
     * Where {@link #priceChangeIndicator()} starts, from the message's start.
     */
    public static final int PRICE_CHANGE_INDICATOR_OFFSET = 161;

    private final TextView tradeIdentifierView = new TextView(8, (byte) ' ', false, true);

    private final TextView marketCenterOriginatorIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView tradePriceView = new TextView(12, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelErrorMessage() {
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
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeIdentifier() {
        return tradeIdentifierView.wrap(buffer, offset + TRADE_IDENTIFIER_OFFSET);
    }

    /**
     * An identifier for tracking trades
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradeIdentifierRaw() {
        return Codec.getLongBE(buffer, offset + TRADE_IDENTIFIER_OFFSET);
    }

    /**
     * This field indicates the market center or system that originated the message that follows
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketCenterOriginatorId() {
        return marketCenterOriginatorIdView.wrap(buffer, offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET);
    }

    /**
     * This field indicates the market center or system that originated the message that follows
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketCenterOriginatorIdRaw() {
        return (Codec.getShortBE(buffer, offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeYear() {
        return Codec.getDigits(buffer, offset + DATETIME_YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeMonth() {
        return Codec.getDigits(buffer, offset + DATETIME_MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeDay() {
        return Codec.getDigits(buffer, offset + DATETIME_DAY_OFFSET, 2);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeHour() {
        return Codec.getDigits(buffer, offset + DATETIME_HOUR_OFFSET, 2);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeMinute() {
        return Codec.getDigits(buffer, offset + DATETIME_MINUTE_OFFSET, 2);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeSecond() {
        return Codec.getDigits(buffer, offset + DATETIME_SECOND_OFFSET, 2);
    }

    /**
     * The smallest unit of seconds, up to nanoseconds, the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long datetimeFractionalSecond() {
        return Codec.getDigits(buffer, offset + DATETIME_FRACTIONAL_SECOND_OFFSET, 9);
    }

    /**
     * This Security Symbol field indicates the security identifier assigned by FINRA for a given security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originalDisseminationDateYear() {
        return Codec.getDigits(buffer, offset + ORIGINAL_DISSEMINATION_DATE_YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originalDisseminationDateMonth() {
        return Codec.getDigits(buffer, offset + ORIGINAL_DISSEMINATION_DATE_MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originalDisseminationDateDay() {
        return Codec.getDigits(buffer, offset + ORIGINAL_DISSEMINATION_DATE_DAY_OFFSET, 2);
    }

    /**
     * This Function field denotes if the original trade report is being cancelled or was reported in error
     *
     * @return the value, or null when the protocol declares none for {@link #reportFunctionRaw()}
     */
    public ReportFunction reportFunction() {
        return ReportFunction.get(reportFunctionRaw());
    }

    /**
     * This Function field denotes if the original trade report is being cancelled or was reported in error
     *
     * @return the value as it was sent
     */
    public char reportFunctionRaw() {
        return (char) (buffer.getByte(offset + REPORT_FUNCTION_OFFSET) & 0xFF);
    }

    /**
     * This field denotes the number of shares reported in the current Trade Report
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long reportVolume() {
        return Codec.getDigits(buffer, offset + REPORT_VOLUME_OFFSET, 8);
    }

    /**
     * This field denotes the whole dollar and decimal digit composition for the Trade Price field
     *
     * @return the character
     */
    public char tradePriceDenominator() {
        return (char) (buffer.getByte(offset + TRADE_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * This field indicates the trade price for the current transaction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradePrice() {
        return tradePriceView.wrap(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * This field indicates the currency in which the trade transaction was reported
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * This field indicates the currency in which the trade transaction was reported
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * This field will be populated if the transaction being reported is an As/Of trade, Reversal, Cancel or Correction from a prior business day
     *
     * @return the value, or null when the protocol declares none for {@link #asOfIndicatorRaw()}
     */
    public AsOfIndicator asOfIndicator() {
        return AsOfIndicator.get(asOfIndicatorRaw());
    }

    /**
     * This field will be populated if the transaction being reported is an As/Of trade, Reversal, Cancel or Correction from a prior business day
     *
     * @return the value as it was sent
     */
    public char asOfIndicatorRaw() {
        return (char) (buffer.getByte(offset + AS_OF_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executionDatetimeYear() {
        return Codec.getDigits(buffer, offset + EXECUTION_DATETIME_YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executionDatetimeMonth() {
        return Codec.getDigits(buffer, offset + EXECUTION_DATETIME_MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executionDatetimeDay() {
        return Codec.getDigits(buffer, offset + EXECUTION_DATETIME_DAY_OFFSET, 2);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executionDatetimeHour() {
        return Codec.getDigits(buffer, offset + EXECUTION_DATETIME_HOUR_OFFSET, 2);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executionDatetimeMinute() {
        return Codec.getDigits(buffer, offset + EXECUTION_DATETIME_MINUTE_OFFSET, 2);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executionDatetimeSecond() {
        return Codec.getDigits(buffer, offset + EXECUTION_DATETIME_SECOND_OFFSET, 2);
    }

    /**
     * The smallest unit of seconds, up to nanoseconds, the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executionDatetimeFractionalSecond() {
        return Codec.getDigits(buffer, offset + EXECUTION_DATETIME_FRACTIONAL_SECOND_OFFSET, 9);
    }

    /**
     * This field is used to denote the sale condition associated with a trade transaction
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionLevel1Raw()}
     */
    public SaleConditionLevel saleConditionLevel1() {
        return SaleConditionLevel.get(saleConditionLevel1Raw());
    }

    /**
     * This field is used to denote the sale condition associated with a trade transaction
     *
     * @return the value as it was sent
     */
    public char saleConditionLevel1Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_LEVEL_1_OFFSET) & 0xFF);
    }

    /**
     * This field is reserved and may be used in the future.
     *
     * @return the character
     */
    public char saleConditionLevel2() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_LEVEL_2_OFFSET) & 0xFF);
    }

    /**
     * This field is used to denote the sale condition associated with a trade transaction
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionLevel3Raw()}
     */
    public SaleConditionLevel3 saleConditionLevel3() {
        return SaleConditionLevel3.get(saleConditionLevel3Raw());
    }

    /**
     * This field is used to denote the sale condition associated with a trade transaction
     *
     * @return the value as it was sent
     */
    public char saleConditionLevel3Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_LEVEL_3_OFFSET) & 0xFF);
    }

    /**
     * This field is used to denote the sale condition associated with a trade transaction
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionLevel4Raw()}
     */
    public SaleConditionLevel4 saleConditionLevel4() {
        return SaleConditionLevel4.get(saleConditionLevel4Raw());
    }

    /**
     * This field is used to denote the sale condition associated with a trade transaction
     *
     * @return the value as it was sent
     */
    public char saleConditionLevel4Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_LEVEL_4_OFFSET) & 0xFF);
    }

    /**
     * this field will reflect the number of days that may elapse before delivery of the stock
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellersSaleDays() {
        return Codec.getDigits(buffer, offset + SELLERS_SALE_DAYS_OFFSET, 2);
    }

    /**
     * The High Price Denominator indicates the whole dollar and decimal digit composition of the High Price field
     *
     * @return the character
     */
    public char highPriceDenominator() {
        return (char) (buffer.getByte(offset + HIGH_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * The High Price field indicates the highest price at which the security traded up to the current point in the trading session
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long highPrice() {
        return Codec.getDigits(buffer, offset + HIGH_PRICE_OFFSET, 12);
    }

    /**
     * The Low Price Denominator field indicates the whole dollar and decimal digit composition of the Low Price field
     *
     * @return the character
     */
    public char lowPriceDenominator() {
        return (char) (buffer.getByte(offset + LOW_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * The Low Price field indicates the lowest price at which the security traded up to the current point in the trading session
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lowPrice() {
        return Codec.getDigits(buffer, offset + LOW_PRICE_OFFSET, 12);
    }

    /**
     * The Last Sale Price Denominator field indicates the whole dollar and decimal digit composition of the Last Sale Price field
     *
     * @return the character
     */
    public char lastSalePriceDenominator() {
        return (char) (buffer.getByte(offset + LAST_SALE_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * This Last Sale Price field indicates the current last sale price for the given security
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastSalePrice() {
        return Codec.getDigits(buffer, offset + LAST_SALE_PRICE_OFFSET, 12);
    }

    /**
     * This field indicates the market center responsible for the closing price
     *
     * @return the value, or null when the protocol declares none for {@link #lastSalePriceMarketCenterRaw()}
     */
    public LastSalePriceMarketCenter lastSalePriceMarketCenter() {
        return LastSalePriceMarketCenter.get(lastSalePriceMarketCenterRaw());
    }

    /**
     * This field indicates the market center responsible for the closing price
     *
     * @return the value as it was sent
     */
    public char lastSalePriceMarketCenterRaw() {
        return (char) (buffer.getByte(offset + LAST_SALE_PRICE_MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * This field reflects the total number of shares traded during the session for the given security
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecurityVolume() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITY_VOLUME_OFFSET, 11);
    }

    /**
     * The Price Change Indicator field indicates if the high, low, and/or last sale prices were impacted by the current trade transaction.
     *
     * @return the value, or null when the protocol declares none for {@link #priceChangeIndicatorRaw()}
     */
    public PriceChangeIndicator priceChangeIndicator() {
        return PriceChangeIndicator.get(priceChangeIndicatorRaw());
    }

    /**
     * The Price Change Indicator field indicates if the high, low, and/or last sale prices were impacted by the current trade transaction.
     *
     * @return the value as it was sent
     */
    public char priceChangeIndicatorRaw() {
        return (char) (buffer.getByte(offset + PRICE_CHANGE_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeIdentifier=").append(tradeIdentifier());
        builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId());
        builder.append(", datetimeYear=");
        Codec.appendText(builder, buffer, offset + DATETIME_YEAR_OFFSET, 4);
        builder.append(", datetimeMonth=");
        Codec.appendText(builder, buffer, offset + DATETIME_MONTH_OFFSET, 2);
        builder.append(", datetimeDay=");
        Codec.appendText(builder, buffer, offset + DATETIME_DAY_OFFSET, 2);
        builder.append(", datetimeHour=");
        Codec.appendText(builder, buffer, offset + DATETIME_HOUR_OFFSET, 2);
        builder.append(", datetimeMinute=");
        Codec.appendText(builder, buffer, offset + DATETIME_MINUTE_OFFSET, 2);
        builder.append(", datetimeSecond=");
        Codec.appendText(builder, buffer, offset + DATETIME_SECOND_OFFSET, 2);
        builder.append(", datetimeFractionalSecond=");
        Codec.appendText(builder, buffer, offset + DATETIME_FRACTIONAL_SECOND_OFFSET, 9);
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", originalDisseminationDateYear=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_DISSEMINATION_DATE_YEAR_OFFSET, 4);
        builder.append(", originalDisseminationDateMonth=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_DISSEMINATION_DATE_MONTH_OFFSET, 2);
        builder.append(", originalDisseminationDateDay=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_DISSEMINATION_DATE_DAY_OFFSET, 2);
        ReportFunction reportFunction = reportFunction();
        if (reportFunction == null) {
            builder.append(", reportFunction=").append(reportFunctionRaw());
        }
        else {
            builder.append(", reportFunction=").append(reportFunction.name());
        }
        builder.append(", reportVolume=");
        Codec.appendText(builder, buffer, offset + REPORT_VOLUME_OFFSET, 8);
        builder.append(", tradePriceDenominator=").append(tradePriceDenominator());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", currency=").append(currency());
        AsOfIndicator asOfIndicator = asOfIndicator();
        if (asOfIndicator == null) {
            builder.append(", asOfIndicator=").append(asOfIndicatorRaw());
        }
        else {
            builder.append(", asOfIndicator=").append(asOfIndicator.name());
        }
        builder.append(", executionDatetimeYear=");
        Codec.appendText(builder, buffer, offset + EXECUTION_DATETIME_YEAR_OFFSET, 4);
        builder.append(", executionDatetimeMonth=");
        Codec.appendText(builder, buffer, offset + EXECUTION_DATETIME_MONTH_OFFSET, 2);
        builder.append(", executionDatetimeDay=");
        Codec.appendText(builder, buffer, offset + EXECUTION_DATETIME_DAY_OFFSET, 2);
        builder.append(", executionDatetimeHour=");
        Codec.appendText(builder, buffer, offset + EXECUTION_DATETIME_HOUR_OFFSET, 2);
        builder.append(", executionDatetimeMinute=");
        Codec.appendText(builder, buffer, offset + EXECUTION_DATETIME_MINUTE_OFFSET, 2);
        builder.append(", executionDatetimeSecond=");
        Codec.appendText(builder, buffer, offset + EXECUTION_DATETIME_SECOND_OFFSET, 2);
        builder.append(", executionDatetimeFractionalSecond=");
        Codec.appendText(builder, buffer, offset + EXECUTION_DATETIME_FRACTIONAL_SECOND_OFFSET, 9);
        SaleConditionLevel saleConditionLevel1 = saleConditionLevel1();
        if (saleConditionLevel1 == null) {
            builder.append(", saleConditionLevel1=").append(saleConditionLevel1Raw());
        }
        else {
            builder.append(", saleConditionLevel1=").append(saleConditionLevel1.name());
        }
        builder.append(", saleConditionLevel2=").append(saleConditionLevel2());
        SaleConditionLevel3 saleConditionLevel3 = saleConditionLevel3();
        if (saleConditionLevel3 == null) {
            builder.append(", saleConditionLevel3=").append(saleConditionLevel3Raw());
        }
        else {
            builder.append(", saleConditionLevel3=").append(saleConditionLevel3.name());
        }
        SaleConditionLevel4 saleConditionLevel4 = saleConditionLevel4();
        if (saleConditionLevel4 == null) {
            builder.append(", saleConditionLevel4=").append(saleConditionLevel4Raw());
        }
        else {
            builder.append(", saleConditionLevel4=").append(saleConditionLevel4.name());
        }
        builder.append(", sellersSaleDays=");
        Codec.appendText(builder, buffer, offset + SELLERS_SALE_DAYS_OFFSET, 2);
        builder.append(", highPriceDenominator=").append(highPriceDenominator());
        builder.append(", highPrice=");
        Codec.appendText(builder, buffer, offset + HIGH_PRICE_OFFSET, 12);
        builder.append(", lowPriceDenominator=").append(lowPriceDenominator());
        builder.append(", lowPrice=");
        Codec.appendText(builder, buffer, offset + LOW_PRICE_OFFSET, 12);
        builder.append(", lastSalePriceDenominator=").append(lastSalePriceDenominator());
        builder.append(", lastSalePrice=");
        Codec.appendText(builder, buffer, offset + LAST_SALE_PRICE_OFFSET, 12);
        LastSalePriceMarketCenter lastSalePriceMarketCenter = lastSalePriceMarketCenter();
        if (lastSalePriceMarketCenter == null) {
            builder.append(", lastSalePriceMarketCenter=").append(lastSalePriceMarketCenterRaw());
        }
        else {
            builder.append(", lastSalePriceMarketCenter=").append(lastSalePriceMarketCenter.name());
        }
        builder.append(", totalSecurityVolume=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITY_VOLUME_OFFSET, 11);
        PriceChangeIndicator priceChangeIndicator = priceChangeIndicator();
        if (priceChangeIndicator == null) {
            builder.append(", priceChangeIndicator=").append(priceChangeIndicatorRaw());
        }
        else {
            builder.append(", priceChangeIndicator=").append(priceChangeIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
