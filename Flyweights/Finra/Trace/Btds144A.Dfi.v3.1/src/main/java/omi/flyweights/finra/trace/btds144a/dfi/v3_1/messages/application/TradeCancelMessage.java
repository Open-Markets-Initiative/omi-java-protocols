package omi.flyweights.finra.trace.btds144a.dfi.v3_1.messages.application;

import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.AsOfIndicator;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.AtsIndicator;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.ChangeIndicator;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.ContraPartyType;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.HighYieldDirection;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.LastSaleYieldDirection;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.LowYieldDirection;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.MarketCenterOriginatorId;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.QuantityIndicator;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.Remuneration;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.ReportFunction;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.ReportingPartyType;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.SaleCondition3;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.SaleCondition4;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.Side;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.SpecialPriceIndicator;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.WhenIssuedIndicator;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums.YieldDirection;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.types.Codec;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.types.Flyweight;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.types.Message;
import omi.flyweights.finra.trace.btds144a.dfi.v3_1.types.TextView;

/**
 * Represents the TradeCancelMessage message from the Btds144A protocol.
 *
 * <p>
 * Used to notify subscribers that a trade report entered during the current business day, or up to the past 19 business days, has been cancelled
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 233;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 7;

    /**
     * Where {@link #datetimeYear()} starts, from the message's start.
     */
    public static final int DATETIME_YEAR_OFFSET = 8;

    /**
     * Where {@link #datetimeMonth()} starts, from the message's start.
     */
    public static final int DATETIME_MONTH_OFFSET = 12;

    /**
     * Where {@link #datetimeDay()} starts, from the message's start.
     */
    public static final int DATETIME_DAY_OFFSET = 14;

    /**
     * Where {@link #datetimeHour()} starts, from the message's start.
     */
    public static final int DATETIME_HOUR_OFFSET = 16;

    /**
     * Where {@link #datetimeMinute()} starts, from the message's start.
     */
    public static final int DATETIME_MINUTE_OFFSET = 18;

    /**
     * Where {@link #datetimeSecond()} starts, from the message's start.
     */
    public static final int DATETIME_SECOND_OFFSET = 20;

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
     * Where {@link #originalDisseminationDateYear()} starts, from the message's start.
     */
    public static final int ORIGINAL_DISSEMINATION_DATE_YEAR_OFFSET = 62;

    /**
     * Where {@link #originalDisseminationDateMonth()} starts, from the message's start.
     */
    public static final int ORIGINAL_DISSEMINATION_DATE_MONTH_OFFSET = 66;

    /**
     * Where {@link #originalDisseminationDateDay()} starts, from the message's start.
     */
    public static final int ORIGINAL_DISSEMINATION_DATE_DAY_OFFSET = 68;

    /**
     * Where {@link #originalTradeIdentifier()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_IDENTIFIER_OFFSET = 70;

    /**
     * Where {@link #reportFunction()} starts, from the message's start.
     */
    public static final int REPORT_FUNCTION_OFFSET = 77;

    /**
     * Where {@link #quantityIndicator()} starts, from the message's start.
     */
    public static final int QUANTITY_INDICATOR_OFFSET = 78;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 79;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 93;

    /**
     * The decimal places of {@link #price()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #remuneration()} starts, from the message's start.
     */
    public static final int REMUNERATION_OFFSET = 104;

    /**
     * Where {@link #specialPriceIndicator()} starts, from the message's start.
     */
    public static final int SPECIAL_PRICE_INDICATOR_OFFSET = 105;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 106;

    /**
     * Where {@link #asOfIndicator()} starts, from the message's start.
     */
    public static final int AS_OF_INDICATOR_OFFSET = 107;

    /**
     * Where {@link #executionDatetimeYear()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_YEAR_OFFSET = 108;

    /**
     * Where {@link #executionDatetimeMonth()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_MONTH_OFFSET = 112;

    /**
     * Where {@link #executionDatetimeDay()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_DAY_OFFSET = 114;

    /**
     * Where {@link #executionDatetimeHour()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_HOUR_OFFSET = 116;

    /**
     * Where {@link #executionDatetimeMinute()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_MINUTE_OFFSET = 118;

    /**
     * Where {@link #executionDatetimeSecond()} starts, from the message's start.
     */
    public static final int EXECUTION_DATETIME_SECOND_OFFSET = 120;

    /**
     * Where {@link #futureUse()} starts, from the message's start.
     */
    public static final int FUTURE_USE_OFFSET = 122;

    /**
     * Where {@link #saleCondition3()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_3_OFFSET = 124;

    /**
     * Where {@link #saleCondition4()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_4_OFFSET = 125;

    /**
     * Where {@link #settlementDateYear()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_YEAR_OFFSET = 126;

    /**
     * Where {@link #settlementDateMonth()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_MONTH_OFFSET = 130;

    /**
     * Where {@link #settlementDateDay()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_DAY_OFFSET = 132;

    /**
     * Where {@link #yieldDirection()} starts, from the message's start.
     */
    public static final int YIELD_DIRECTION_OFFSET = 134;

    /**
     * Where {@link #yield()} starts, from the message's start.
     */
    public static final int YIELD_OFFSET = 135;

    /**
     * The decimal places of {@link #yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int YIELD_DECIMALS = 6;

    /**
     * Where {@link #whenIssuedIndicator()} starts, from the message's start.
     */
    public static final int WHEN_ISSUED_INDICATOR_OFFSET = 148;

    /**
     * Where {@link #reportingPartyType()} starts, from the message's start.
     */
    public static final int REPORTING_PARTY_TYPE_OFFSET = 149;

    /**
     * Where {@link #contraPartyType()} starts, from the message's start.
     */
    public static final int CONTRA_PARTY_TYPE_OFFSET = 150;

    /**
     * Where {@link #atsIndicator()} starts, from the message's start.
     */
    public static final int ATS_INDICATOR_OFFSET = 151;

    /**
     * Where {@link #allocations()} starts, from the message's start.
     */
    public static final int ALLOCATIONS_OFFSET = 152;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 157;

    /**
     * The decimal places of {@link #highPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #highYieldDirection()} starts, from the message's start.
     */
    public static final int HIGH_YIELD_DIRECTION_OFFSET = 168;

    /**
     * Where {@link #highYield()} starts, from the message's start.
     */
    public static final int HIGH_YIELD_OFFSET = 169;

    /**
     * The decimal places of {@link #highYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int HIGH_YIELD_DECIMALS = 6;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 182;

    /**
     * The decimal places of {@link #lowPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lowYieldDirection()} starts, from the message's start.
     */
    public static final int LOW_YIELD_DIRECTION_OFFSET = 193;

    /**
     * Where {@link #lowYield()} starts, from the message's start.
     */
    public static final int LOW_YIELD_OFFSET = 194;

    /**
     * The decimal places of {@link #lowYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LOW_YIELD_DECIMALS = 6;

    /**
     * Where {@link #lastSalePrice()} starts, from the message's start.
     */
    public static final int LAST_SALE_PRICE_OFFSET = 207;

    /**
     * The decimal places of {@link #lastSalePrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LAST_SALE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lastSaleYieldDirection()} starts, from the message's start.
     */
    public static final int LAST_SALE_YIELD_DIRECTION_OFFSET = 218;

    /**
     * Where {@link #lastSaleYield()} starts, from the message's start.
     */
    public static final int LAST_SALE_YIELD_OFFSET = 219;

    /**
     * The decimal places of {@link #lastSaleYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LAST_SALE_YIELD_DECIMALS = 6;

    /**
     * Where {@link #changeIndicator()} starts, from the message's start.
     */
    public static final int CHANGE_INDICATOR_OFFSET = 232;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView cusipView = new TextView(9, (byte) ' ', false, true);

    private final TextView bsymView = new TextView(12, (byte) ' ', false, true);

    private final TextView subProductTypeView = new TextView(5, (byte) ' ', false, true);

    private final TextView quantityView = new TextView(14, (byte) ' ', false, true);

    private final TextView futureUseView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelMessage() {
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
     * The minute of the hour the transaction occurred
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
     * The bond issue symbol as assigned by Finra for Trace trade reporting purposes
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The universal identifier for the specific bond as assigned by the Cusip Service Bureau
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * The Bloomberg identifier for the specific corporate bond
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bsym() {
        return bsymView.wrap(buffer, offset + BSYM_OFFSET);
    }

    /**
     * Identifies the type of debt security traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subProductType() {
        return subProductTypeView.wrap(buffer, offset + SUB_PRODUCT_TYPE_OFFSET);
    }

    /**
     * Identifies the type of debt security traded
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
     * Indicates the id of the original outbound message for the transaction being reversed
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originalTradeIdentifier() {
        return Codec.getDigits(buffer, offset + ORIGINAL_TRADE_IDENTIFIER_OFFSET, 7);
    }

    /**
     * Indicates if the transaction being disseminated is being taken out
     *
     * @return the value, or null when the protocol declares none for {@link #reportFunctionRaw()}
     */
    public ReportFunction reportFunction() {
        return ReportFunction.get(reportFunctionRaw());
    }

    /**
     * Indicates if the transaction being disseminated is being taken out
     *
     * @return the value as it was sent
     */
    public char reportFunctionRaw() {
        return (char) (buffer.getByte(offset + REPORT_FUNCTION_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the quantity reported is actual or estimated
     *
     * @return the value, or null when the protocol declares none for {@link #quantityIndicatorRaw()}
     */
    public QuantityIndicator quantityIndicator() {
        return QuantityIndicator.get(quantityIndicatorRaw());
    }

    /**
     * Indicates if the quantity reported is actual or estimated
     *
     * @return the value as it was sent
     */
    public char quantityIndicatorRaw() {
        return (char) (buffer.getByte(offset + QUANTITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The par value volume of the transaction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantity() {
        return quantityView.wrap(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The bond price inclusive of any commission, mark-ups, and/or mark-downs reported by the sell-side firm
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 11, 6, true);
    }

    /**
     * Identifies if the reported trade price includes remuneration
     *
     * @return the value, or null when the protocol declares none for {@link #remunerationRaw()}
     */
    public Remuneration remuneration() {
        return Remuneration.get(remunerationRaw());
    }

    /**
     * Identifies if the reported trade price includes remuneration
     *
     * @return the value as it was sent
     */
    public char remunerationRaw() {
        return (char) (buffer.getByte(offset + REMUNERATION_OFFSET) & 0xFF);
    }

    /**
     * Indicates the existence of a special trade condition that impacted the execution price
     *
     * @return the value, or null when the protocol declares none for {@link #specialPriceIndicatorRaw()}
     */
    public SpecialPriceIndicator specialPriceIndicator() {
        return SpecialPriceIndicator.get(specialPriceIndicatorRaw());
    }

    /**
     * Indicates the existence of a special trade condition that impacted the execution price
     *
     * @return the value as it was sent
     */
    public char specialPriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the side from the reporting party's perspective
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Identifies the side from the reporting party's perspective
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Populated if the transaction being reported is an As/Of trade, Reversal, Cancel or Correction from a prior business day
     *
     * @return the value, or null when the protocol declares none for {@link #asOfIndicatorRaw()}
     */
    public AsOfIndicator asOfIndicator() {
        return AsOfIndicator.get(asOfIndicatorRaw());
    }

    /**
     * Populated if the transaction being reported is an As/Of trade, Reversal, Cancel or Correction from a prior business day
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
     * The minute of the hour the transaction occurred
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
     * Reserved for future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futureUse() {
        return futureUseView.wrap(buffer, offset + FUTURE_USE_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long futureUseRaw() {
        return (Codec.getShortBE(buffer, offset + FUTURE_USE_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates if there are any special conditions or modifiers applicable to the trade transaction
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition3Raw()}
     */
    public SaleCondition3 saleCondition3() {
        return SaleCondition3.get(saleCondition3Raw());
    }

    /**
     * Indicates if there are any special conditions or modifiers applicable to the trade transaction
     *
     * @return the value as it was sent
     */
    public char saleCondition3Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_3_OFFSET) & 0xFF);
    }

    /**
     * Describes a second sale condition that is applicable to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition4Raw()}
     */
    public SaleCondition4 saleCondition4() {
        return SaleCondition4.get(saleCondition4Raw());
    }

    /**
     * Describes a second sale condition that is applicable to the trade
     *
     * @return the value as it was sent
     */
    public char saleCondition4Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_4_OFFSET) & 0xFF);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long settlementDateYear() {
        return Codec.getDigits(buffer, offset + SETTLEMENT_DATE_YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long settlementDateMonth() {
        return Codec.getDigits(buffer, offset + SETTLEMENT_DATE_MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long settlementDateDay() {
        return Codec.getDigits(buffer, offset + SETTLEMENT_DATE_DAY_OFFSET, 2);
    }

    /**
     * Indicates the yield direction for the subsequent Yield field
     *
     * @return the value, or null when the protocol declares none for {@link #yieldDirectionRaw()}
     */
    public YieldDirection yieldDirection() {
        return YieldDirection.get(yieldDirectionRaw());
    }

    /**
     * Indicates the yield direction for the subsequent Yield field
     *
     * @return the value as it was sent
     */
    public char yieldDirectionRaw() {
        return (char) (buffer.getByte(offset + YIELD_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Indicates the effective rate of return earned on a security
     *
     * @return the raw integer, the value times ten to the power of YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long yield() {
        return Codec.getTextDecimal(buffer, offset + YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Indicates if the issue is trading on a when issued basis
     *
     * @return the value, or null when the protocol declares none for {@link #whenIssuedIndicatorRaw()}
     */
    public WhenIssuedIndicator whenIssuedIndicator() {
        return WhenIssuedIndicator.get(whenIssuedIndicatorRaw());
    }

    /**
     * Indicates if the issue is trading on a when issued basis
     *
     * @return the value as it was sent
     */
    public char whenIssuedIndicatorRaw() {
        return (char) (buffer.getByte(offset + WHEN_ISSUED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the type of entity that reported the trade
     *
     * @return the value, or null when the protocol declares none for {@link #reportingPartyTypeRaw()}
     */
    public ReportingPartyType reportingPartyType() {
        return ReportingPartyType.get(reportingPartyTypeRaw());
    }

    /**
     * Identifies the type of entity that reported the trade
     *
     * @return the value as it was sent
     */
    public char reportingPartyTypeRaw() {
        return (char) (buffer.getByte(offset + REPORTING_PARTY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the type of contra party which the reported trade was executed against
     *
     * @return the value, or null when the protocol declares none for {@link #contraPartyTypeRaw()}
     */
    public ContraPartyType contraPartyType() {
        return ContraPartyType.get(contraPartyTypeRaw());
    }

    /**
     * Identifies the type of contra party which the reported trade was executed against
     *
     * @return the value as it was sent
     */
    public char contraPartyTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRA_PARTY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Populated if the transaction being reported is an Ats execution
     *
     * @return the value, or null when the protocol declares none for {@link #atsIndicatorRaw()}
     */
    public AtsIndicator atsIndicator() {
        return AtsIndicator.get(atsIndicatorRaw());
    }

    /**
     * Populated if the transaction being reported is an Ats execution
     *
     * @return the value as it was sent
     */
    public char atsIndicatorRaw() {
        return (char) (buffer.getByte(offset + ATS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The reported number of managed accounts to which the trade quantity is allocated, 00000 when none is reported
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long allocations() {
        return Codec.getDigits(buffer, offset + ALLOCATIONS_OFFSET, 5);
    }

    /**
     * The current highest price for which the specified bond issue was traded for the current day
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long highPrice() {
        return Codec.getTextDecimal(buffer, offset + HIGH_PRICE_OFFSET, 11, 6, true);
    }

    /**
     * Indicates the yield direction for the High Price Yield field
     *
     * @return the value, or null when the protocol declares none for {@link #highYieldDirectionRaw()}
     */
    public HighYieldDirection highYieldDirection() {
        return HighYieldDirection.get(highYieldDirectionRaw());
    }

    /**
     * Indicates the yield direction for the High Price Yield field
     *
     * @return the value as it was sent
     */
    public char highYieldDirectionRaw() {
        return (char) (buffer.getByte(offset + HIGH_YIELD_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * The yield associated with the high price of the day
     *
     * @return the raw integer, the value times ten to the power of HIGH_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long highYield() {
        return Codec.getTextDecimal(buffer, offset + HIGH_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * The current low price for which the specified bond issue was traded for the day
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long lowPrice() {
        return Codec.getTextDecimal(buffer, offset + LOW_PRICE_OFFSET, 11, 6, true);
    }

    /**
     * Indicates the yield direction for the Low Price field
     *
     * @return the value, or null when the protocol declares none for {@link #lowYieldDirectionRaw()}
     */
    public LowYieldDirection lowYieldDirection() {
        return LowYieldDirection.get(lowYieldDirectionRaw());
    }

    /**
     * Indicates the yield direction for the Low Price field
     *
     * @return the value as it was sent
     */
    public char lowYieldDirectionRaw() {
        return (char) (buffer.getByte(offset + LOW_YIELD_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * The yield associated with the low price of the day
     *
     * @return the raw integer, the value times ten to the power of LOW_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long lowYield() {
        return Codec.getTextDecimal(buffer, offset + LOW_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * The last sale price reported for the specific bond for the day
     *
     * @return the raw integer, the value times ten to the power of LAST_SALE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long lastSalePrice() {
        return Codec.getTextDecimal(buffer, offset + LAST_SALE_PRICE_OFFSET, 11, 6, true);
    }

    /**
     * Indicates the yield direction for the Last Sale Yield field
     *
     * @return the value, or null when the protocol declares none for {@link #lastSaleYieldDirectionRaw()}
     */
    public LastSaleYieldDirection lastSaleYieldDirection() {
        return LastSaleYieldDirection.get(lastSaleYieldDirectionRaw());
    }

    /**
     * Indicates the yield direction for the Last Sale Yield field
     *
     * @return the value as it was sent
     */
    public char lastSaleYieldDirectionRaw() {
        return (char) (buffer.getByte(offset + LAST_SALE_YIELD_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * The yield associated with the last price of the day
     *
     * @return the raw integer, the value times ten to the power of LAST_SALE_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long lastSaleYield() {
        return Codec.getTextDecimal(buffer, offset + LAST_SALE_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Describes the price change(s) that the transaction caused for the issue traded
     *
     * @return the value, or null when the protocol declares none for {@link #changeIndicatorRaw()}
     */
    public ChangeIndicator changeIndicator() {
        return ChangeIndicator.get(changeIndicatorRaw());
    }

    /**
     * Describes the price change(s) that the transaction caused for the issue traded
     *
     * @return the value as it was sent
     */
    public char changeIndicatorRaw() {
        return (char) (buffer.getByte(offset + CHANGE_INDICATOR_OFFSET) & 0xFF);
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
        builder.append(", symbol=").append(symbol());
        builder.append(", cusip=").append(cusip());
        builder.append(", bsym=").append(bsym());
        builder.append(", subProductType=").append(subProductType());
        builder.append(", originalDisseminationDateYear=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_DISSEMINATION_DATE_YEAR_OFFSET, 4);
        builder.append(", originalDisseminationDateMonth=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_DISSEMINATION_DATE_MONTH_OFFSET, 2);
        builder.append(", originalDisseminationDateDay=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_DISSEMINATION_DATE_DAY_OFFSET, 2);
        builder.append(", originalTradeIdentifier=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_TRADE_IDENTIFIER_OFFSET, 7);
        ReportFunction reportFunction = reportFunction();
        if (reportFunction == null) {
            builder.append(", reportFunction=").append(reportFunctionRaw());
        }
        else {
            builder.append(", reportFunction=").append(reportFunction.name());
        }
        QuantityIndicator quantityIndicator = quantityIndicator();
        if (quantityIndicator == null) {
            builder.append(", quantityIndicator=").append(quantityIndicatorRaw());
        }
        else {
            builder.append(", quantityIndicator=").append(quantityIndicator.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 11);
        Remuneration remuneration = remuneration();
        if (remuneration == null) {
            builder.append(", remuneration=").append(remunerationRaw());
        }
        else {
            builder.append(", remuneration=").append(remuneration.name());
        }
        SpecialPriceIndicator specialPriceIndicator = specialPriceIndicator();
        if (specialPriceIndicator == null) {
            builder.append(", specialPriceIndicator=").append(specialPriceIndicatorRaw());
        }
        else {
            builder.append(", specialPriceIndicator=").append(specialPriceIndicator.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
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
        builder.append(", futureUse=").append(futureUse());
        SaleCondition3 saleCondition3 = saleCondition3();
        if (saleCondition3 == null) {
            builder.append(", saleCondition3=").append(saleCondition3Raw());
        }
        else {
            builder.append(", saleCondition3=").append(saleCondition3.name());
        }
        SaleCondition4 saleCondition4 = saleCondition4();
        if (saleCondition4 == null) {
            builder.append(", saleCondition4=").append(saleCondition4Raw());
        }
        else {
            builder.append(", saleCondition4=").append(saleCondition4.name());
        }
        builder.append(", settlementDateYear=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_DATE_YEAR_OFFSET, 4);
        builder.append(", settlementDateMonth=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_DATE_MONTH_OFFSET, 2);
        builder.append(", settlementDateDay=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_DATE_DAY_OFFSET, 2);
        YieldDirection yieldDirection = yieldDirection();
        if (yieldDirection == null) {
            builder.append(", yieldDirection=").append(yieldDirectionRaw());
        }
        else {
            builder.append(", yieldDirection=").append(yieldDirection.name());
        }
        builder.append(", yield=");
        Codec.appendText(builder, buffer, offset + YIELD_OFFSET, 13);
        WhenIssuedIndicator whenIssuedIndicator = whenIssuedIndicator();
        if (whenIssuedIndicator == null) {
            builder.append(", whenIssuedIndicator=").append(whenIssuedIndicatorRaw());
        }
        else {
            builder.append(", whenIssuedIndicator=").append(whenIssuedIndicator.name());
        }
        ReportingPartyType reportingPartyType = reportingPartyType();
        if (reportingPartyType == null) {
            builder.append(", reportingPartyType=").append(reportingPartyTypeRaw());
        }
        else {
            builder.append(", reportingPartyType=").append(reportingPartyType.name());
        }
        ContraPartyType contraPartyType = contraPartyType();
        if (contraPartyType == null) {
            builder.append(", contraPartyType=").append(contraPartyTypeRaw());
        }
        else {
            builder.append(", contraPartyType=").append(contraPartyType.name());
        }
        AtsIndicator atsIndicator = atsIndicator();
        if (atsIndicator == null) {
            builder.append(", atsIndicator=").append(atsIndicatorRaw());
        }
        else {
            builder.append(", atsIndicator=").append(atsIndicator.name());
        }
        builder.append(", allocations=");
        Codec.appendText(builder, buffer, offset + ALLOCATIONS_OFFSET, 5);
        builder.append(", highPrice=");
        Codec.appendText(builder, buffer, offset + HIGH_PRICE_OFFSET, 11);
        HighYieldDirection highYieldDirection = highYieldDirection();
        if (highYieldDirection == null) {
            builder.append(", highYieldDirection=").append(highYieldDirectionRaw());
        }
        else {
            builder.append(", highYieldDirection=").append(highYieldDirection.name());
        }
        builder.append(", highYield=");
        Codec.appendText(builder, buffer, offset + HIGH_YIELD_OFFSET, 13);
        builder.append(", lowPrice=");
        Codec.appendText(builder, buffer, offset + LOW_PRICE_OFFSET, 11);
        LowYieldDirection lowYieldDirection = lowYieldDirection();
        if (lowYieldDirection == null) {
            builder.append(", lowYieldDirection=").append(lowYieldDirectionRaw());
        }
        else {
            builder.append(", lowYieldDirection=").append(lowYieldDirection.name());
        }
        builder.append(", lowYield=");
        Codec.appendText(builder, buffer, offset + LOW_YIELD_OFFSET, 13);
        builder.append(", lastSalePrice=");
        Codec.appendText(builder, buffer, offset + LAST_SALE_PRICE_OFFSET, 11);
        LastSaleYieldDirection lastSaleYieldDirection = lastSaleYieldDirection();
        if (lastSaleYieldDirection == null) {
            builder.append(", lastSaleYieldDirection=").append(lastSaleYieldDirectionRaw());
        }
        else {
            builder.append(", lastSaleYieldDirection=").append(lastSaleYieldDirection.name());
        }
        builder.append(", lastSaleYield=");
        Codec.appendText(builder, buffer, offset + LAST_SALE_YIELD_OFFSET, 13);
        ChangeIndicator changeIndicator = changeIndicator();
        if (changeIndicator == null) {
            builder.append(", changeIndicator=").append(changeIndicatorRaw());
        }
        else {
            builder.append(", changeIndicator=").append(changeIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
