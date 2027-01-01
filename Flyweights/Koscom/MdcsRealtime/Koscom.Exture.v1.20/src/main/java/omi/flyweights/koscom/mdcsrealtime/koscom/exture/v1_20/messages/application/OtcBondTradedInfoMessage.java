package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the OtcBondTradedInfoMessage message from the Koscom protocol.
 *
 * <p>
 * OTC Bond Traded Information. Reports today's or prior-day trading history with volume, pretax unit price, yield, settlement date, and FX category.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OtcBondTradedInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Otc Bond Traded Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 105;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #subcategory()} starts, from the message's start.
     */
    public static final int SUBCATEGORY_OFFSET = 12;

    /**
     * Where {@link #tradingDate()} starts, from the message's start.
     */
    public static final int TRADING_DATE_OFFSET = 14;

    /**
     * Where {@link #registeredTime()} starts, from the message's start.
     */
    public static final int REGISTERED_TIME_OFFSET = 22;

    /**
     * Where {@link #processCategory()} starts, from the message's start.
     */
    public static final int PROCESS_CATEGORY_OFFSET = 28;

    /**
     * Where {@link #registeredNumber()} starts, from the message's start.
     */
    public static final int REGISTERED_NUMBER_OFFSET = 29;

    /**
     * Where {@link #originallyRegisteredNumber()} starts, from the message's start.
     */
    public static final int ORIGINALLY_REGISTERED_NUMBER_OFFSET = 37;

    /**
     * Where {@link #tradingTypeCategory()} starts, from the message's start.
     */
    public static final int TRADING_TYPE_CATEGORY_OFFSET = 45;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 46;

    /**
     * Where {@link #pretaxUnitPrice()} starts, from the message's start.
     */
    public static final int PRETAX_UNIT_PRICE_OFFSET = 62;

    /**
     * The decimal places of {@link #pretaxUnitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRETAX_UNIT_PRICE_DECIMALS = 2;

    /**
     * Where {@link #pretaxYield()} starts, from the message's start.
     */
    public static final int PRETAX_YIELD_OFFSET = 70;

    /**
     * The decimal places of {@link #pretaxYield()}: its raw integer is the value times ten to this power.
     */
    public static final int PRETAX_YIELD_DECIMALS = 5;

    /**
     * Where {@link #settlementDateOtc()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OTC_OFFSET = 78;

    /**
     * Where {@link #marketBaseRate()} starts, from the message's start.
     */
    public static final int MARKET_BASE_RATE_OFFSET = 86;

    /**
     * The decimal places of {@link #marketBaseRate()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_BASE_RATE_DECIMALS = 5;

    /**
     * Where {@link #fxCategory()} starts, from the message's start.
     */
    public static final int FX_CATEGORY_OFFSET = 94;

    /**
     * Where {@link #basedFx()} starts, from the message's start.
     */
    public static final int BASED_FX_OFFSET = 95;

    /**
     * The decimal places of {@link #basedFx()}: its raw integer is the value times ten to this power.
     */
    public static final int BASED_FX_DECIMALS = 4;

    /**
     * Where {@link #tradingCategory()} starts, from the message's start.
     */
    public static final int TRADING_CATEGORY_OFFSET = 103;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 104;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView subcategoryView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OtcBondTradedInfoMessage() {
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
     * 51:Today's Trading History in OTC 52:Previous Day's Trading History in OTC 53:Omitted Info. in past OTC Trading History 54:Changed/Canceled Info. in past OTC Trading History.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subcategory() {
        return subcategoryView.wrap(buffer, offset + SUBCATEGORY_OFFSET);
    }

    /**
     * 51:Today's Trading History in OTC 52:Previous Day's Trading History in OTC 53:Omitted Info. in past OTC Trading History 54:Changed/Canceled Info. in past OTC Trading History.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subcategoryRaw() {
        return (Codec.getShortBE(buffer, offset + SUBCATEGORY_OFFSET) & 0xFFFFL);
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
    public long registeredTime() {
        return Codec.getClock(buffer, offset + REGISTERED_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * 1:Normal 2:Amended 3:Cancel.
     *
     * @return the character
     */
    public char processCategory() {
        return (char) (buffer.getByte(offset + PROCESS_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Registered Number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long registeredNumber() {
        return Codec.getDigits(buffer, offset + REGISTERED_NUMBER_OFFSET, 8);
    }

    /**
     * 0:Normal Originally Registered Number:Change/Cancel.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originallyRegisteredNumber() {
        return Codec.getDigits(buffer, offset + ORIGINALLY_REGISTERED_NUMBER_OFFSET, 8);
    }

    /**
     * 1:Self-dealings 2:Cross Trading 3:Brokerage 9:Other.
     *
     * @return the character
     */
    public char tradingTypeCategory() {
        return (char) (buffer.getByte(offset + TRADING_TYPE_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Unit: 1 KRW, 1 USD, 1 YEN, 1 EURO, 1 CNY, 1 GBP, 1 HKD, 1 AUD, 1 SGD, miscellaneous.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long volume() {
        return Codec.getDigits(buffer, offset + VOLUME_OFFSET, 16);
    }

    /**
     * 999999V99(Unit:1 KRW, 1 USD, 1YEN, 1 EURO, 1CNY, 1GBP, 1HKD, 1AUD, 1SGD, miscellaneous).
     *
     * @return the raw integer, the value times ten to the power of PRETAX_UNIT_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long pretaxUnitPrice() {
        return Codec.getTextDecimal(buffer, offset + PRETAX_UNIT_PRICE_OFFSET, 8, 2, false);
    }

    /**
     * 999V99999.
     *
     * @return the raw integer, the value times ten to the power of PRETAX_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long pretaxYield() {
        return Codec.getTextDecimal(buffer, offset + PRETAX_YIELD_OFFSET, 8, 5, false);
    }

    /**
     * YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long settlementDateOtc() {
        return Codec.getClock(buffer, offset + SETTLEMENT_DATE_OTC_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 999V99999, FRN.
     *
     * @return the raw integer, the value times ten to the power of MARKET_BASE_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long marketBaseRate() {
        return Codec.getTextDecimal(buffer, offset + MARKET_BASE_RATE_OFFSET, 8, 5, false);
    }

    /**
     * 1:KRW 2:USD 3:YEN 4:EURO 5:CNY 6:GBP 7:HKD 8:AUD 9:SGD 0:miscellaneous.
     *
     * @return the character
     */
    public char fxCategory() {
        return (char) (buffer.getByte(offset + FX_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * 9999V9999(KRW/USD, KRW/YEN, KRW/EURO, KRW/CNY, KRW/GBP, KRW/HKD, KRW/AUD, KRW/SGD, KRW/miscellaneous).
     *
     * @return the raw integer, the value times ten to the power of BASED_FX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long basedFx() {
        return Codec.getTextDecimal(buffer, offset + BASED_FX_OFFSET, 8, 4, false);
    }

    /**
     * 2:Brokerage 4:Direct Participant.
     *
     * @return the character
     */
    public char tradingCategory() {
        return (char) (buffer.getByte(offset + TRADING_CATEGORY_OFFSET) & 0xFF);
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
        builder.append(", subcategory=").append(subcategory());
        builder.append(", tradingDate=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_OFFSET, 8);
        builder.append(", registeredTime=");
        Codec.appendText(builder, buffer, offset + REGISTERED_TIME_OFFSET, 6);
        builder.append(", processCategory=").append(processCategory());
        builder.append(", registeredNumber=");
        Codec.appendText(builder, buffer, offset + REGISTERED_NUMBER_OFFSET, 8);
        builder.append(", originallyRegisteredNumber=");
        Codec.appendText(builder, buffer, offset + ORIGINALLY_REGISTERED_NUMBER_OFFSET, 8);
        builder.append(", tradingTypeCategory=").append(tradingTypeCategory());
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 16);
        builder.append(", pretaxUnitPrice=");
        Codec.appendText(builder, buffer, offset + PRETAX_UNIT_PRICE_OFFSET, 8);
        builder.append(", pretaxYield=");
        Codec.appendText(builder, buffer, offset + PRETAX_YIELD_OFFSET, 8);
        builder.append(", settlementDateOtc=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_DATE_OTC_OFFSET, 8);
        builder.append(", marketBaseRate=");
        Codec.appendText(builder, buffer, offset + MARKET_BASE_RATE_OFFSET, 8);
        builder.append(", fxCategory=").append(fxCategory());
        builder.append(", basedFx=");
        Codec.appendText(builder, buffer, offset + BASED_FX_OFFSET, 8);
        builder.append(", tradingCategory=").append(tradingCategory());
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
