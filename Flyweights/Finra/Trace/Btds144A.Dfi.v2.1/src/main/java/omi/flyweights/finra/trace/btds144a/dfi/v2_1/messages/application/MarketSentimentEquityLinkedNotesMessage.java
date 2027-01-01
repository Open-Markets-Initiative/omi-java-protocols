package omi.flyweights.finra.trace.btds144a.dfi.v2_1.messages.application;

import omi.flyweights.finra.trace.btds144a.dfi.v2_1.enums.MarketCenterOriginatorId;
import omi.flyweights.finra.trace.btds144a.dfi.v2_1.types.Codec;
import omi.flyweights.finra.trace.btds144a.dfi.v2_1.types.Flyweight;
import omi.flyweights.finra.trace.btds144a.dfi.v2_1.types.Message;

/**
 * Represents the MarketSentimentEquityLinkedNotesMessage message from the Btds144A protocol.
 *
 * <p>
 * End of day market sentiment aggregate data for equity linked notes
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketSentimentEquityLinkedNotesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Sentiment Equity Linked Notes Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 172;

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
     * Where {@link #totalNumberOfTransactionsAllSecurities()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_TRANSACTIONS_ALL_SECURITIES_OFFSET = 22;

    /**
     * Where {@link #totalSecuritiesTradedAllSecurities()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_ALL_SECURITIES_OFFSET = 28;

    /**
     * Where {@link #totalVolumeAllSecurities()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_ALL_SECURITIES_OFFSET = 34;

    /**
     * The decimal places of {@link #totalVolumeAllSecurities()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_ALL_SECURITIES_DECIMALS = 6;

    /**
     * Where {@link #totalNumberOfTransactionsCustomerBuy()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_TRANSACTIONS_CUSTOMER_BUY_OFFSET = 47;

    /**
     * Where {@link #totalSecuritiesTradedCustomerBuy()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_CUSTOMER_BUY_OFFSET = 53;

    /**
     * Where {@link #totalVolumeCustomerBuy()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_CUSTOMER_BUY_OFFSET = 59;

    /**
     * The decimal places of {@link #totalVolumeCustomerBuy()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_CUSTOMER_BUY_DECIMALS = 6;

    /**
     * Where {@link #totalNumberOfTransactionsCustomerSell()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_TRANSACTIONS_CUSTOMER_SELL_OFFSET = 72;

    /**
     * Where {@link #totalSecuritiesTradedCustomerSell()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_CUSTOMER_SELL_OFFSET = 78;

    /**
     * Where {@link #totalVolumeCustomerSell()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_CUSTOMER_SELL_OFFSET = 84;

    /**
     * The decimal places of {@link #totalVolumeCustomerSell()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_CUSTOMER_SELL_DECIMALS = 6;

    /**
     * Where {@link #totalNumberOfTransactionsAffiliateBuy()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_TRANSACTIONS_AFFILIATE_BUY_OFFSET = 97;

    /**
     * Where {@link #totalSecuritiesTradedAffiliateBuy()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_AFFILIATE_BUY_OFFSET = 103;

    /**
     * Where {@link #totalVolumeAffiliateBuy()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_AFFILIATE_BUY_OFFSET = 109;

    /**
     * The decimal places of {@link #totalVolumeAffiliateBuy()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_AFFILIATE_BUY_DECIMALS = 6;

    /**
     * Where {@link #totalNumberOfTransactionsAffiliateSell()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_TRANSACTIONS_AFFILIATE_SELL_OFFSET = 122;

    /**
     * Where {@link #totalSecuritiesTradedAffiliateSell()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_AFFILIATE_SELL_OFFSET = 128;

    /**
     * Where {@link #totalVolumeAffiliateSell()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_AFFILIATE_SELL_OFFSET = 134;

    /**
     * The decimal places of {@link #totalVolumeAffiliateSell()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_AFFILIATE_SELL_DECIMALS = 6;

    /**
     * Where {@link #totalNumberOfTransactionsInterDealer()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_TRANSACTIONS_INTER_DEALER_OFFSET = 147;

    /**
     * Where {@link #totalSecuritiesTradedInterDealer()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITIES_TRADED_INTER_DEALER_OFFSET = 153;

    /**
     * Where {@link #totalVolumeInterDealer()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_INTER_DEALER_OFFSET = 159;

    /**
     * The decimal places of {@link #totalVolumeInterDealer()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_INTER_DEALER_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketSentimentEquityLinkedNotesMessage() {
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
     * The total number of valid trades reported on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfTransactionsAllSecurities() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_ALL_SECURITIES_OFFSET, 6);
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
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_ALL_SECURITIES_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeAllSecurities() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_ALL_SECURITIES_OFFSET, 13, 6, true);
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfTransactionsCustomerBuy() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_CUSTOMER_BUY_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedCustomerBuy() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_CUSTOMER_BUY_OFFSET, 6);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_CUSTOMER_BUY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeCustomerBuy() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_CUSTOMER_BUY_OFFSET, 13, 6, true);
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfTransactionsCustomerSell() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_CUSTOMER_SELL_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedCustomerSell() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_CUSTOMER_SELL_OFFSET, 6);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_CUSTOMER_SELL_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeCustomerSell() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_CUSTOMER_SELL_OFFSET, 13, 6, true);
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfTransactionsAffiliateBuy() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_AFFILIATE_BUY_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedAffiliateBuy() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_AFFILIATE_BUY_OFFSET, 6);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_AFFILIATE_BUY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeAffiliateBuy() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_AFFILIATE_BUY_OFFSET, 13, 6, true);
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfTransactionsAffiliateSell() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_AFFILIATE_SELL_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedAffiliateSell() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_AFFILIATE_SELL_OFFSET, 6);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_AFFILIATE_SELL_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeAffiliateSell() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_AFFILIATE_SELL_OFFSET, 13, 6, true);
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfTransactionsInterDealer() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_INTER_DEALER_OFFSET, 6);
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecuritiesTradedInterDealer() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITIES_TRADED_INTER_DEALER_OFFSET, 6);
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_INTER_DEALER_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalVolumeInterDealer() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_INTER_DEALER_OFFSET, 13, 6, true);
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
        builder.append(", totalNumberOfTransactionsAllSecurities=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_ALL_SECURITIES_OFFSET, 6);
        builder.append(", totalSecuritiesTradedAllSecurities=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_ALL_SECURITIES_OFFSET, 6);
        builder.append(", totalVolumeAllSecurities=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_ALL_SECURITIES_OFFSET, 13);
        builder.append(", totalNumberOfTransactionsCustomerBuy=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_CUSTOMER_BUY_OFFSET, 6);
        builder.append(", totalSecuritiesTradedCustomerBuy=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_CUSTOMER_BUY_OFFSET, 6);
        builder.append(", totalVolumeCustomerBuy=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_CUSTOMER_BUY_OFFSET, 13);
        builder.append(", totalNumberOfTransactionsCustomerSell=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_CUSTOMER_SELL_OFFSET, 6);
        builder.append(", totalSecuritiesTradedCustomerSell=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_CUSTOMER_SELL_OFFSET, 6);
        builder.append(", totalVolumeCustomerSell=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_CUSTOMER_SELL_OFFSET, 13);
        builder.append(", totalNumberOfTransactionsAffiliateBuy=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_AFFILIATE_BUY_OFFSET, 6);
        builder.append(", totalSecuritiesTradedAffiliateBuy=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_AFFILIATE_BUY_OFFSET, 6);
        builder.append(", totalVolumeAffiliateBuy=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_AFFILIATE_BUY_OFFSET, 13);
        builder.append(", totalNumberOfTransactionsAffiliateSell=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_AFFILIATE_SELL_OFFSET, 6);
        builder.append(", totalSecuritiesTradedAffiliateSell=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_AFFILIATE_SELL_OFFSET, 6);
        builder.append(", totalVolumeAffiliateSell=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_AFFILIATE_SELL_OFFSET, 13);
        builder.append(", totalNumberOfTransactionsInterDealer=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_INTER_DEALER_OFFSET, 6);
        builder.append(", totalSecuritiesTradedInterDealer=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITIES_TRADED_INTER_DEALER_OFFSET, 6);
        builder.append(", totalVolumeInterDealer=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_INTER_DEALER_OFFSET, 13);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
