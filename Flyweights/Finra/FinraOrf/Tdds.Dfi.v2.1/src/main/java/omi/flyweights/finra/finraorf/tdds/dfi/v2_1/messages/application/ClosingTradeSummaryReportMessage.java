package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.messages.application;

import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.ClosingPriceMarketCenter;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums.NetChangeDirection;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Codec;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Flyweight;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.Message;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_1.types.TextView;

/**
 * Represents the ClosingTradeSummaryReportMessage message from the Tdds protocol.
 *
 * <p>
 * The closing trade summary will reflect the daily high, low, and closing prices as well as the total volume for the security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClosingTradeSummaryReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Closing Trade Summary Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 114;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 8;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 10;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 14;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 16;

    /**
     * Where {@link #hour()} starts, from the message's start.
     */
    public static final int HOUR_OFFSET = 18;

    /**
     * Where {@link #minute()} starts, from the message's start.
     */
    public static final int MINUTE_OFFSET = 20;

    /**
     * Where {@link #second()} starts, from the message's start.
     */
    public static final int SECOND_OFFSET = 22;

    /**
     * Where {@link #fractionalSecond()} starts, from the message's start.
     */
    public static final int FRACTIONAL_SECOND_OFFSET = 24;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 33;

    /**
     * Where {@link #dailyHighPriceDenominator()} starts, from the message's start.
     */
    public static final int DAILY_HIGH_PRICE_DENOMINATOR_OFFSET = 47;

    /**
     * Where {@link #dailyHighPrice()} starts, from the message's start.
     */
    public static final int DAILY_HIGH_PRICE_OFFSET = 48;

    /**
     * Where {@link #dailyLowPriceDenominator()} starts, from the message's start.
     */
    public static final int DAILY_LOW_PRICE_DENOMINATOR_OFFSET = 60;

    /**
     * Where {@link #dailyLowPrice()} starts, from the message's start.
     */
    public static final int DAILY_LOW_PRICE_OFFSET = 61;

    /**
     * Where {@link #closingPriceMarketCenter()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_MARKET_CENTER_OFFSET = 73;

    /**
     * Where {@link #closingPriceDenominator()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_DENOMINATOR_OFFSET = 74;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 75;

    /**
     * Where {@link #netChangeDenominator()} starts, from the message's start.
     */
    public static final int NET_CHANGE_DENOMINATOR_OFFSET = 88;

    /**
     * Where {@link #netChangeAmount()} starts, from the message's start.
     */
    public static final int NET_CHANGE_AMOUNT_OFFSET = 89;

    /**
     * Where {@link #netChangeDirection()} starts, from the message's start.
     */
    public static final int NET_CHANGE_DIRECTION_OFFSET = 99;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 100;

    /**
     * Where {@link #totalSecurityVolume()} starts, from the message's start.
     */
    public static final int TOTAL_SECURITY_VOLUME_OFFSET = 103;

    private final TextView tradeIdentifierView = new TextView(8, (byte) ' ', false, true);

    private final TextView marketCenterOriginatorIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClosingTradeSummaryReportMessage() {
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
     * The minute of the hour the transaction occurred.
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
     * The smallest unit of seconds, up to nanoseconds, the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long fractionalSecond() {
        return Codec.getDigits(buffer, offset + FRACTIONAL_SECOND_OFFSET, 9);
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
     * The Closing Price Denominator field indicates the whole dollar and decimal digit composition of the Closing Price field
     *
     * @return the character
     */
    public char dailyHighPriceDenominator() {
        return (char) (buffer.getByte(offset + DAILY_HIGH_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * This Daily High Price field indicates the highest price at which the security traded during the session
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long dailyHighPrice() {
        return Codec.getDigits(buffer, offset + DAILY_HIGH_PRICE_OFFSET, 12);
    }

    /**
     * The Closing Price Denominator field indicates the whole dollar and decimal digit composition of the Closing Price field
     *
     * @return the character
     */
    public char dailyLowPriceDenominator() {
        return (char) (buffer.getByte(offset + DAILY_LOW_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * This Daily High Price field indicates the lowest price at which the security traded during the session
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long dailyLowPrice() {
        return Codec.getDigits(buffer, offset + DAILY_LOW_PRICE_OFFSET, 12);
    }

    /**
     * This field indicates the market center responsible for the closing price
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceMarketCenterRaw()}
     */
    public ClosingPriceMarketCenter closingPriceMarketCenter() {
        return ClosingPriceMarketCenter.get(closingPriceMarketCenterRaw());
    }

    /**
     * This field indicates the market center responsible for the closing price
     *
     * @return the value as it was sent
     */
    public char closingPriceMarketCenterRaw() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * The Closing Price Denominator field indicates the whole dollar and decimal digit composition of the Closing Price field
     *
     * @return the character
     */
    public char closingPriceDenominator() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * This Closing Price field reflects the final last sale eligible transaction reported to ORF for the security during the current business day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long closingPrice() {
        return Codec.getDigits(buffer, offset + CLOSING_PRICE_OFFSET, 12);
    }

    /**
     * The Net Change Denominator indicates the whole dollar and decimal digit composition of the Net Change Amount field
     *
     * @return the character
     */
    public char netChangeDenominator() {
        return (char) (buffer.getByte(offset + NET_CHANGE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * The Net Change Amount field reflects the absolute value of the difference between the current closing price and the adjusted previous day’s closing price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long netChangeAmount() {
        return Codec.getDigits(buffer, offset + NET_CHANGE_AMOUNT_OFFSET, 10);
    }

    /**
     * This field indicates the direction of net change field
     *
     * @return the value, or null when the protocol declares none for {@link #netChangeDirectionRaw()}
     */
    public NetChangeDirection netChangeDirection() {
        return NetChangeDirection.get(netChangeDirectionRaw());
    }

    /**
     * This field indicates the direction of net change field
     *
     * @return the value as it was sent
     */
    public char netChangeDirectionRaw() {
        return (char) (buffer.getByte(offset + NET_CHANGE_DIRECTION_OFFSET) & 0xFF);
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
     * This field reflects the total number of shares traded during the session for the given security
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalSecurityVolume() {
        return Codec.getDigits(buffer, offset + TOTAL_SECURITY_VOLUME_OFFSET, 11);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeIdentifier=").append(tradeIdentifier());
        builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId());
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
        builder.append(", fractionalSecond=");
        Codec.appendText(builder, buffer, offset + FRACTIONAL_SECOND_OFFSET, 9);
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", dailyHighPriceDenominator=").append(dailyHighPriceDenominator());
        builder.append(", dailyHighPrice=");
        Codec.appendText(builder, buffer, offset + DAILY_HIGH_PRICE_OFFSET, 12);
        builder.append(", dailyLowPriceDenominator=").append(dailyLowPriceDenominator());
        builder.append(", dailyLowPrice=");
        Codec.appendText(builder, buffer, offset + DAILY_LOW_PRICE_OFFSET, 12);
        ClosingPriceMarketCenter closingPriceMarketCenter = closingPriceMarketCenter();
        if (closingPriceMarketCenter == null) {
            builder.append(", closingPriceMarketCenter=").append(closingPriceMarketCenterRaw());
        }
        else {
            builder.append(", closingPriceMarketCenter=").append(closingPriceMarketCenter.name());
        }
        builder.append(", closingPriceDenominator=").append(closingPriceDenominator());
        builder.append(", closingPrice=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_OFFSET, 12);
        builder.append(", netChangeDenominator=").append(netChangeDenominator());
        builder.append(", netChangeAmount=");
        Codec.appendText(builder, buffer, offset + NET_CHANGE_AMOUNT_OFFSET, 10);
        NetChangeDirection netChangeDirection = netChangeDirection();
        if (netChangeDirection == null) {
            builder.append(", netChangeDirection=").append(netChangeDirectionRaw());
        }
        else {
            builder.append(", netChangeDirection=").append(netChangeDirection.name());
        }
        builder.append(", currency=").append(currency());
        builder.append(", totalSecurityVolume=");
        Codec.appendText(builder, buffer, offset + TOTAL_SECURITY_VOLUME_OFFSET, 11);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
