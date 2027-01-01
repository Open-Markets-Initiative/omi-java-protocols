package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.ChangeFromPreviousDaySign;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.DataType;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.TextView;

/**
 * Represents the ExternalGoldSpotClosingPriceMessage message from the Commodities protocol.
 *
 * <p>
 * External Gold Spot (Closing Price) (IFMSRID0036) — Commodities A CMD variant. NESTED-BRANCH NOTE: TR-CODE M200G is shared with the Real-time variant (IFMSRID0035); the Data Type field (field 3) discriminates between Closing Price and Real-time. The loader will need an inner Branch on Data Type once the nested-Branch shape is settled. Real-time variant deferred.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExternalGoldSpotClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "External Gold Spot Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 120;

    /**
     * Where {@link #dataType()} starts, from the message's start.
     */
    public static final int DATA_TYPE_OFFSET = 0;

    /**
     * Where {@link #jobCodeSymbol()} starts, from the message's start.
     */
    public static final int JOB_CODE_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #tradingDate()} starts, from the message's start.
     */
    public static final int TRADING_DATE_OFFSET = 17;

    /**
     * Where {@link #tradingTime()} starts, from the message's start.
     */
    public static final int TRADING_TIME_OFFSET = 25;

    /**
     * Where {@link #openingPriceShort()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_SHORT_OFFSET = 31;

    /**
     * The decimal places of {@link #openingPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_SHORT_DECIMALS = 3;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 3;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 3;

    /**
     * Where {@link #closingPriceShort()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_SHORT_OFFSET = 58;

    /**
     * The decimal places of {@link #closingPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_SHORT_DECIMALS = 3;

    /**
     * Where {@link #changeFromPreviousDaySign()} starts, from the message's start.
     */
    public static final int CHANGE_FROM_PREVIOUS_DAY_SIGN_OFFSET = 67;

    /**
     * Where {@link #changeFromPreviousDay()} starts, from the message's start.
     */
    public static final int CHANGE_FROM_PREVIOUS_DAY_OFFSET = 68;

    /**
     * The decimal places of {@link #changeFromPreviousDay()}: its raw integer is the value times ten to this power.
     */
    public static final int CHANGE_FROM_PREVIOUS_DAY_DECIMALS = 2;

    /**
     * Where {@link #fluctuatingRate()} starts, from the message's start.
     */
    public static final int FLUCTUATING_RATE_OFFSET = 77;

    /**
     * The decimal places of {@link #fluctuatingRate()}: its raw integer is the value times ten to this power.
     */
    public static final int FLUCTUATING_RATE_DECIMALS = 2;

    /**
     * Where {@link #bidQuote()} starts, from the message's start.
     */
    public static final int BID_QUOTE_OFFSET = 86;

    /**
     * The decimal places of {@link #bidQuote()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_QUOTE_DECIMALS = 3;

    /**
     * Where {@link #askQuote()} starts, from the message's start.
     */
    public static final int ASK_QUOTE_OFFSET = 95;

    /**
     * The decimal places of {@link #askQuote()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_QUOTE_DECIMALS = 3;

    /**
     * Where {@link #currencyCodeLong()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_LONG_OFFSET = 104;

    /**
     * Where {@link #conversionBasicExchangeRate()} starts, from the message's start.
     */
    public static final int CONVERSION_BASIC_EXCHANGE_RATE_OFFSET = 110;

    /**
     * The decimal places of {@link #conversionBasicExchangeRate()}: its raw integer is the value times ten to this power.
     */
    public static final int CONVERSION_BASIC_EXCHANGE_RATE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 119;

    private final TextView jobCodeSymbolView = new TextView(16, (byte) ' ', false, true);

    private final TextView currencyCodeLongView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExternalGoldSpotClosingPriceMessage() {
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
     * 1 : Real-Time 2 : Closing price.
     *
     * @return the value, or null when the protocol declares none for {@link #dataTypeRaw()}
     */
    public DataType dataType() {
        return DataType.get(dataTypeRaw());
    }

    /**
     * 1 : Real-Time 2 : Closing price.
     *
     * @return the value as it was sent
     */
    public char dataTypeRaw() {
        return (char) (buffer.getByte(offset + DATA_TYPE_OFFSET) & 0xFF);
    }

    /**
     * "GOLDUSDOZ " or "GOLDKRWGR ".
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView jobCodeSymbol() {
        return jobCodeSymbolView.wrap(buffer, offset + JOB_CODE_SYMBOL_OFFSET);
    }

    /**
     * YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradingDate() {
        return Codec.getClock(buffer, offset + TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * HHMMSS.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradingTime() {
        return Codec.getClock(buffer, offset + TRADING_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long openingPriceShort() {
        return Codec.getTextDecimal(buffer, offset + OPENING_PRICE_SHORT_OFFSET, 9, 3, false);
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long highPrice() {
        return Codec.getTextDecimal(buffer, offset + HIGH_PRICE_OFFSET, 9, 3, false);
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lowPrice() {
        return Codec.getTextDecimal(buffer, offset + LOW_PRICE_OFFSET, 9, 3, false);
    }

    /**
     * Average Price of Bid/Ask Quote 999999V999 ex) : " 1209855".
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long closingPriceShort() {
        return Codec.getTextDecimal(buffer, offset + CLOSING_PRICE_SHORT_OFFSET, 9, 3, false);
    }

    /**
     * +' : up ' ' : steady '-' : down.
     *
     * @return the value, or null when the protocol declares none for {@link #changeFromPreviousDaySignRaw()}
     */
    public ChangeFromPreviousDaySign changeFromPreviousDaySign() {
        return ChangeFromPreviousDaySign.get(changeFromPreviousDaySignRaw());
    }

    /**
     * +' : up ' ' : steady '-' : down.
     *
     * @return the value as it was sent
     */
    public char changeFromPreviousDaySignRaw() {
        return (char) (buffer.getByte(offset + CHANGE_FROM_PREVIOUS_DAY_SIGN_OFFSET) & 0xFF);
    }

    /**
     * 999999V99 ex) : " 1471".
     *
     * @return the raw integer, the value times ten to the power of CHANGE_FROM_PREVIOUS_DAY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long changeFromPreviousDay() {
        return Codec.getTextDecimal(buffer, offset + CHANGE_FROM_PREVIOUS_DAY_OFFSET, 9, 2, false);
    }

    /**
     * +999999V99 ex1) +1% = " +100" ex2) : -1% = " -100" ex3) : 0% = " 0".
     *
     * @return the raw integer, the value times ten to the power of FLUCTUATING_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long fluctuatingRate() {
        return Codec.getTextDecimal(buffer, offset + FLUCTUATING_RATE_OFFSET, 9, 2, false);
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the raw integer, the value times ten to the power of BID_QUOTE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidQuote() {
        return Codec.getTextDecimal(buffer, offset + BID_QUOTE_OFFSET, 9, 3, false);
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the raw integer, the value times ten to the power of ASK_QUOTE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askQuote() {
        return Codec.getTextDecimal(buffer, offset + ASK_QUOTE_OFFSET, 9, 3, false);
    }

    /**
     * Provided only in case of "USDKRW" - GOLDKRWGR.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyCodeLong() {
        return currencyCodeLongView.wrap(buffer, offset + CURRENCY_CODE_LONG_OFFSET);
    }

    /**
     * Provided only in case of "USDKRW" - GOLDKRWGR.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyCodeLongRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CURRENCY_CODE_LONG_OFFSET);
    }

    /**
     * Provided only in case of "USDKRW" - GOLDKRWGR ex) : " 1209855".
     *
     * @return the raw integer, the value times ten to the power of CONVERSION_BASIC_EXCHANGE_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long conversionBasicExchangeRate() {
        return Codec.getTextDecimal(buffer, offset + CONVERSION_BASIC_EXCHANGE_RATE_OFFSET, 9, 3, false);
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
        DataType dataType = dataType();
        if (dataType == null) {
            builder.append("dataType=").append(dataTypeRaw());
        }
        else {
            builder.append("dataType=").append(dataType.name());
        }
        builder.append(", jobCodeSymbol=").append(jobCodeSymbol());
        builder.append(", tradingDate=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_OFFSET, 8);
        builder.append(", tradingTime=");
        Codec.appendText(builder, buffer, offset + TRADING_TIME_OFFSET, 6);
        builder.append(", openingPriceShort=");
        Codec.appendText(builder, buffer, offset + OPENING_PRICE_SHORT_OFFSET, 9);
        builder.append(", highPrice=");
        Codec.appendText(builder, buffer, offset + HIGH_PRICE_OFFSET, 9);
        builder.append(", lowPrice=");
        Codec.appendText(builder, buffer, offset + LOW_PRICE_OFFSET, 9);
        builder.append(", closingPriceShort=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_SHORT_OFFSET, 9);
        ChangeFromPreviousDaySign changeFromPreviousDaySign = changeFromPreviousDaySign();
        if (changeFromPreviousDaySign == null) {
            builder.append(", changeFromPreviousDaySign=").append(changeFromPreviousDaySignRaw());
        }
        else {
            builder.append(", changeFromPreviousDaySign=").append(changeFromPreviousDaySign.name());
        }
        builder.append(", changeFromPreviousDay=");
        Codec.appendText(builder, buffer, offset + CHANGE_FROM_PREVIOUS_DAY_OFFSET, 9);
        builder.append(", fluctuatingRate=");
        Codec.appendText(builder, buffer, offset + FLUCTUATING_RATE_OFFSET, 9);
        builder.append(", bidQuote=");
        Codec.appendText(builder, buffer, offset + BID_QUOTE_OFFSET, 9);
        builder.append(", askQuote=");
        Codec.appendText(builder, buffer, offset + ASK_QUOTE_OFFSET, 9);
        builder.append(", currencyCodeLong=").append(currencyCodeLong());
        builder.append(", conversionBasicExchangeRate=");
        Codec.appendText(builder, buffer, offset + CONVERSION_BASIC_EXCHANGE_RATE_OFFSET, 9);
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
