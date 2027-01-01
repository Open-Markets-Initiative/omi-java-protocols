package omi.flyweights.finra.trace.spds144a.dfi.v2_0.messages.application;

import omi.flyweights.finra.trace.spds144a.dfi.v2_0.enums.MarketCenterOriginatorId;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.types.Codec;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.types.Flyweight;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.types.Message;
import omi.flyweights.finra.trace.spds144a.dfi.v2_0.types.TextView;

/**
 * Represents the DailyTradeSummaryMessage message from the Spds144A protocol.
 *
 * <p>
 * Price summary disseminated for each security that traded during the normal trading hours
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DailyTradeSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Daily Trade Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 95;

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
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 22;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 36;

    /**
     * Where {@link #bsym()} starts, from the message's start.
     */
    public static final int BSYM_OFFSET = 45;

    /**
     * Where {@link #subProductType()} starts, from the message's start.
     */
    public static final int SUB_PRODUCT_TYPE_OFFSET = 57;

    /**
     * Where {@link #dailyHighPrice()} starts, from the message's start.
     */
    public static final int DAILY_HIGH_PRICE_OFFSET = 62;

    /**
     * The decimal places of {@link #dailyHighPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DAILY_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #dailyLowPrice()} starts, from the message's start.
     */
    public static final int DAILY_LOW_PRICE_OFFSET = 73;

    /**
     * The decimal places of {@link #dailyLowPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DAILY_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #dailyClosePrice()} starts, from the message's start.
     */
    public static final int DAILY_CLOSE_PRICE_OFFSET = 84;

    /**
     * The decimal places of {@link #dailyClosePrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DAILY_CLOSE_PRICE_DECIMALS = 6;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView cusipView = new TextView(9, (byte) ' ', false, true);

    private final TextView bsymView = new TextView(12, (byte) ' ', false, true);

    private final TextView subProductTypeView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DailyTradeSummaryMessage() {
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
     * The security symbol assigned by Finra for Trace trade reporting purposes
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The universal identifier for the specific security assigned by Standard and Poor's Cusip Service Bureau
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * The Bloomberg identifier for the specific security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bsym() {
        return bsymView.wrap(buffer, offset + BSYM_OFFSET);
    }

    /**
     * Identifies the type of securitized product security traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subProductType() {
        return subProductTypeView.wrap(buffer, offset + SUB_PRODUCT_TYPE_OFFSET);
    }

    /**
     * Identifies the type of securitized product security traded
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subProductTypeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SUB_PRODUCT_TYPE_OFFSET);
    }

    /**
     * The high price reported for the specific security for the day
     *
     * @return the raw integer, the value times ten to the power of DAILY_HIGH_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long dailyHighPrice() {
        return Codec.getTextDecimal(buffer, offset + DAILY_HIGH_PRICE_OFFSET, 11, 6, true);
    }

    /**
     * The low price reported for the specific security for the day
     *
     * @return the raw integer, the value times ten to the power of DAILY_LOW_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long dailyLowPrice() {
        return Codec.getTextDecimal(buffer, offset + DAILY_LOW_PRICE_OFFSET, 11, 6, true);
    }

    /**
     * The closing price reported for the specific security for the day
     *
     * @return the raw integer, the value times ten to the power of DAILY_CLOSE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long dailyClosePrice() {
        return Codec.getTextDecimal(buffer, offset + DAILY_CLOSE_PRICE_OFFSET, 11, 6, true);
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
        builder.append(", symbol=").append(symbol());
        builder.append(", cusip=").append(cusip());
        builder.append(", bsym=").append(bsym());
        builder.append(", subProductType=").append(subProductType());
        builder.append(", dailyHighPrice=");
        Codec.appendText(builder, buffer, offset + DAILY_HIGH_PRICE_OFFSET, 11);
        builder.append(", dailyLowPrice=");
        Codec.appendText(builder, buffer, offset + DAILY_LOW_PRICE_OFFSET, 11);
        builder.append(", dailyClosePrice=");
        Codec.appendText(builder, buffer, offset + DAILY_CLOSE_PRICE_OFFSET, 11);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
