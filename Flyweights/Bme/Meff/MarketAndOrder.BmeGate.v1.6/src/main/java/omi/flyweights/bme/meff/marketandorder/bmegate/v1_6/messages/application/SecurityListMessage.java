package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.AdjustmentsRule;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.AdmissionRequestedByIssuer;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.CommodityDerivativeIndicator;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.ExerciseStyle;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.FlexibleIndicator;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LegSide1;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LegSide2;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LegSide3;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LegSide4;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LegSide5;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.LiquidInstrument;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.MaturityMonthYearIncrementUnits;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.PutOrCall;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.SelfMatchPrevention;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.SettlMethod;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.TradingObligation;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.XRollingClosingType;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.XRollingReferenceBuyerRate;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.XRollingReferenceSellerRate;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the SecurityListMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the server to provide the definition of one security. It shares the same layout as the Security List Update Report message, but with a different Message Type
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityListMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security List Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 713;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 12;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 16;

    /**
     * Where {@link #symbolIsin()} starts, from the message's start.
     */
    public static final int SYMBOL_ISIN_OFFSET = 38;

    /**
     * Where {@link #fisn()} starts, from the message's start.
     */
    public static final int FISN_OFFSET = 50;

    /**
     * Where {@link #issuerLei()} starts, from the message's start.
     */
    public static final int ISSUER_LEI_OFFSET = 85;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 105;

    /**
     * Where {@link #familyCode()} starts, from the message's start.
     */
    public static final int FAMILY_CODE_OFFSET = 107;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 112;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 118;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 120;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 124;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 128;

    /**
     * The decimal places of {@link #contractMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int CONTRACT_MULTIPLIER_DECIMALS = 4;

    /**
     * Where {@link #liSpre()} starts, from the message's start.
     */
    public static final int LI_SPRE_OFFSET = 136;

    /**
     * The decimal places of {@link #liSpre()}: its raw integer is the value times ten to this power.
     */
    public static final int LI_SPRE_DECIMALS = 4;

    /**
     * Where {@link #sstIpre()} starts, from the message's start.
     */
    public static final int SST_IPRE_OFFSET = 144;

    /**
     * The decimal places of {@link #sstIpre()}: its raw integer is the value times ten to this power.
     */
    public static final int SST_IPRE_DECIMALS = 4;

    /**
     * Where {@link #liSpost()} starts, from the message's start.
     */
    public static final int LI_SPOST_OFFSET = 152;

    /**
     * The decimal places of {@link #liSpost()}: its raw integer is the value times ten to this power.
     */
    public static final int LI_SPOST_DECIMALS = 4;

    /**
     * Where {@link #sstIpost()} starts, from the message's start.
     */
    public static final int SST_IPOST_OFFSET = 160;

    /**
     * The decimal places of {@link #sstIpost()}: its raw integer is the value times ten to this power.
     */
    public static final int SST_IPOST_DECIMALS = 4;

    /**
     * Where {@link #liquidInstrument()} starts, from the message's start.
     */
    public static final int LIQUID_INSTRUMENT_OFFSET = 168;

    /**
     * Where {@link #admissionRequestedByIssuer()} starts, from the message's start.
     */
    public static final int ADMISSION_REQUESTED_BY_ISSUER_OFFSET = 169;

    /**
     * Where {@link #minTradeVol()} starts, from the message's start.
     */
    public static final int MIN_TRADE_VOL_OFFSET = 170;

    /**
     * Where {@link #roundLot()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFSET = 174;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 178;

    /**
     * Where {@link #modalityMaskB()} starts, from the message's start.
     */
    public static final int MODALITY_MASK_B_OFFSET = 181;

    /**
     * Where {@link #securityDescription()} starts, from the message's start.
     */
    public static final int SECURITY_DESCRIPTION_OFFSET = 185;

    /**
     * Where {@link #tradingObligation()} starts, from the message's start.
     */
    public static final int TRADING_OBLIGATION_OFFSET = 265;

    /**
     * Where {@link #secDescription()} starts, from the message's start.
     */
    public static final int SEC_DESCRIPTION_OFFSET = 266;

    /**
     * Where {@link #underlyingAsset()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_OFFSET = 286;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 308;

    /**
     * Where {@link #maturityMonthYear()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_OFFSET = 320;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 328;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #strikeValue()} starts, from the message's start.
     */
    public static final int STRIKE_VALUE_OFFSET = 336;

    /**
     * The decimal places of {@link #strikeValue()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_VALUE_DECIMALS = 4;

    /**
     * Where {@link #optAttribute()} starts, from the message's start.
     */
    public static final int OPT_ATTRIBUTE_OFFSET = 344;

    /**
     * Where {@link #minPriceIncrement()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_OFFSET = 345;

    /**
     * The decimal places of {@link #minPriceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_DECIMALS = 6;

    /**
     * Where {@link #unitOfMeasure()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_OFFSET = 353;

    /**
     * Where {@link #settlMethod()} starts, from the message's start.
     */
    public static final int SETTL_METHOD_OFFSET = 373;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 374;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 375;

    /**
     * Where {@link #flexibleIndicator()} starts, from the message's start.
     */
    public static final int FLEXIBLE_INDICATOR_OFFSET = 376;

    /**
     * Where {@link #lastTradingDay()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DAY_OFFSET = 377;

    /**
     * Where {@link #numberOfDecimals()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_OFFSET = 381;

    /**
     * Where {@link #orderNumberOfDecimals()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OF_DECIMALS_OFFSET = 382;

    /**
     * Where {@link #adjustmentsRule()} starts, from the message's start.
     */
    public static final int ADJUSTMENTS_RULE_OFFSET = 383;

    /**
     * Where {@link #maximumOrderSize()} starts, from the message's start.
     */
    public static final int MAXIMUM_ORDER_SIZE_OFFSET = 384;

    /**
     * The decimal places of {@link #maximumOrderSize()}: its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_ORDER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #selfMatchPrevention()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_OFFSET = 392;

    /**
     * Where {@link #commodityDerivativeIndicator()} starts, from the message's start.
     */
    public static final int COMMODITY_DERIVATIVE_INDICATOR_OFFSET = 393;

    /**
     * Where {@link #stockWhenUnderlyingIsDividend()} starts, from the message's start.
     */
    public static final int STOCK_WHEN_UNDERLYING_IS_DIVIDEND_OFFSET = 394;

    /**
     * Where {@link #baseProduct()} starts, from the message's start.
     */
    public static final int BASE_PRODUCT_OFFSET = 416;

    /**
     * Where {@link #subProduct()} starts, from the message's start.
     */
    public static final int SUB_PRODUCT_OFFSET = 420;

    /**
     * Where {@link #furtherSubProduct()} starts, from the message's start.
     */
    public static final int FURTHER_SUB_PRODUCT_OFFSET = 424;

    /**
     * Where {@link #baseCurrency()} starts, from the message's start.
     */
    public static final int BASE_CURRENCY_OFFSET = 428;

    /**
     * Where {@link #quotedCurrency()} starts, from the message's start.
     */
    public static final int QUOTED_CURRENCY_OFFSET = 431;

    /**
     * Where {@link #maturityMonthYearIncrementUnits()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_INCREMENT_UNITS_OFFSET = 434;

    /**
     * Where {@link #startMaturityMonthYear()} starts, from the message's start.
     */
    public static final int START_MATURITY_MONTH_YEAR_OFFSET = 435;

    /**
     * Where {@link #endMaturityMonthYear()} starts, from the message's start.
     */
    public static final int END_MATURITY_MONTH_YEAR_OFFSET = 443;

    /**
     * Where {@link #maturityMonthYearIncrement()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_INCREMENT_OFFSET = 451;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 452;

    /**
     * Where {@link #underlyingIsin()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISIN_OFFSET = 474;

    /**
     * Where {@link #underlyingCurrency()} starts, from the message's start.
     */
    public static final int UNDERLYING_CURRENCY_OFFSET = 486;

    /**
     * Where {@link #underlyingSecurityIssuerLei()} starts, from the message's start.
     */
    public static final int UNDERLYING_SECURITY_ISSUER_LEI_OFFSET = 489;

    /**
     * Where {@link #xRollingClosingType()} starts, from the message's start.
     */
    public static final int X_ROLLING_CLOSING_TYPE_OFFSET = 509;

    /**
     * Where {@link #xRollingReferenceBuyerRate()} starts, from the message's start.
     */
    public static final int X_ROLLING_REFERENCE_BUYER_RATE_OFFSET = 510;

    /**
     * Where {@link #xRollingBuyerMarkup()} starts, from the message's start.
     */
    public static final int X_ROLLING_BUYER_MARKUP_OFFSET = 511;

    /**
     * The decimal places of {@link #xRollingBuyerMarkup()}: its raw integer is the value times ten to this power.
     */
    public static final int X_ROLLING_BUYER_MARKUP_DECIMALS = 4;

    /**
     * Where {@link #xRollingReferenceSellerRate()} starts, from the message's start.
     */
    public static final int X_ROLLING_REFERENCE_SELLER_RATE_OFFSET = 519;

    /**
     * Where {@link #xRollingSellerMarkup()} starts, from the message's start.
     */
    public static final int X_ROLLING_SELLER_MARKUP_OFFSET = 520;

    /**
     * The decimal places of {@link #xRollingSellerMarkup()}: its raw integer is the value times ten to this power.
     */
    public static final int X_ROLLING_SELLER_MARKUP_DECIMALS = 4;

    /**
     * Where {@link #xRollingDividendPercentage()} starts, from the message's start.
     */
    public static final int X_ROLLING_DIVIDEND_PERCENTAGE_OFFSET = 528;

    /**
     * The decimal places of {@link #xRollingDividendPercentage()}: its raw integer is the value times ten to this power.
     */
    public static final int X_ROLLING_DIVIDEND_PERCENTAGE_DECIMALS = 4;

    /**
     * Where {@link #xRollingDividendPayDateDiff()} starts, from the message's start.
     */
    public static final int X_ROLLING_DIVIDEND_PAY_DATE_DIFF_OFFSET = 536;

    /**
     * Where {@link #legSymbol1()} starts, from the message's start.
     */
    public static final int LEG_SYMBOL_1_OFFSET = 538;

    /**
     * Where {@link #legRatioQty1()} starts, from the message's start.
     */
    public static final int LEG_RATIO_QTY_1_OFFSET = 560;

    /**
     * Where {@link #legSide1()} starts, from the message's start.
     */
    public static final int LEG_SIDE_1_OFFSET = 564;

    /**
     * Where {@link #legPrice1()} starts, from the message's start.
     */
    public static final int LEG_PRICE_1_OFFSET = 565;

    /**
     * The decimal places of {@link #legPrice1()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_1_DECIMALS = 6;

    /**
     * Where {@link #legSymbol2()} starts, from the message's start.
     */
    public static final int LEG_SYMBOL_2_OFFSET = 573;

    /**
     * Where {@link #legRatioQty2()} starts, from the message's start.
     */
    public static final int LEG_RATIO_QTY_2_OFFSET = 595;

    /**
     * Where {@link #legSide2()} starts, from the message's start.
     */
    public static final int LEG_SIDE_2_OFFSET = 599;

    /**
     * Where {@link #legPrice2()} starts, from the message's start.
     */
    public static final int LEG_PRICE_2_OFFSET = 600;

    /**
     * The decimal places of {@link #legPrice2()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_2_DECIMALS = 6;

    /**
     * Where {@link #legSymbol3()} starts, from the message's start.
     */
    public static final int LEG_SYMBOL_3_OFFSET = 608;

    /**
     * Where {@link #legRatioQty3()} starts, from the message's start.
     */
    public static final int LEG_RATIO_QTY_3_OFFSET = 630;

    /**
     * Where {@link #legSide3()} starts, from the message's start.
     */
    public static final int LEG_SIDE_3_OFFSET = 634;

    /**
     * Where {@link #legPrice3()} starts, from the message's start.
     */
    public static final int LEG_PRICE_3_OFFSET = 635;

    /**
     * The decimal places of {@link #legPrice3()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_3_DECIMALS = 6;

    /**
     * Where {@link #legSymbol4()} starts, from the message's start.
     */
    public static final int LEG_SYMBOL_4_OFFSET = 643;

    /**
     * Where {@link #legRatioQty4()} starts, from the message's start.
     */
    public static final int LEG_RATIO_QTY_4_OFFSET = 665;

    /**
     * Where {@link #legSide4()} starts, from the message's start.
     */
    public static final int LEG_SIDE_4_OFFSET = 669;

    /**
     * Where {@link #legPrice4()} starts, from the message's start.
     */
    public static final int LEG_PRICE_4_OFFSET = 670;

    /**
     * The decimal places of {@link #legPrice4()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_4_DECIMALS = 6;

    /**
     * Where {@link #legSymbol5()} starts, from the message's start.
     */
    public static final int LEG_SYMBOL_5_OFFSET = 678;

    /**
     * Where {@link #legRatioQty5()} starts, from the message's start.
     */
    public static final int LEG_RATIO_QTY_5_OFFSET = 700;

    /**
     * Where {@link #legSide5()} starts, from the message's start.
     */
    public static final int LEG_SIDE_5_OFFSET = 704;

    /**
     * Where {@link #legPrice5()} starts, from the message's start.
     */
    public static final int LEG_PRICE_5_OFFSET = 705;

    /**
     * The decimal places of {@link #legPrice5()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_5_DECIMALS = 6;

    private final TextView marketIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketSegmentIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView symbolIsinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView fisnView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView issuerLeiView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView familyCodeView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityDescriptionView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView secDescriptionView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView underlyingAssetView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView securitySubTypeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView maturityMonthYearView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView unitOfMeasureView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView stockWhenUnderlyingIsDividendView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView baseProductView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView subProductView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView furtherSubProductView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView baseCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView quotedCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView startMaturityMonthYearView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView endMaturityMonthYearView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView underlyingSymbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView underlyingIsinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView underlyingCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView underlyingSecurityIssuerLeiView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView legSymbol1View = new TextView(22, (byte) '\u0000', false, true);

    private final TextView legSymbol2View = new TextView(22, (byte) '\u0000', false, true);

    private final TextView legSymbol3View = new TextView(22, (byte) '\u0000', false, true);

    private final TextView legSymbol4View = new TextView(22, (byte) '\u0000', false, true);

    private final TextView legSymbol5View = new TextView(22, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityListMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Operating MIC Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId() {
        return marketIdView.wrap(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Operating MIC Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Segment MIC Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentId() {
        return marketSegmentIdView.wrap(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Segment MIC Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketSegmentIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolIsin() {
        return symbolIsinView.wrap(buffer, offset + SYMBOL_ISIN_OFFSET);
    }

    /**
     * FISN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fisn() {
        return fisnView.wrap(buffer, offset + FISN_OFFSET);
    }

    /**
     * Issuer LEI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuerLei() {
        return issuerLeiView.wrap(buffer, offset + ISSUER_LEI_OFFSET);
    }

    /**
     * Underlying code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Underlying code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Family of instruments code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView familyCode() {
        return familyCodeView.wrap(buffer, offset + FAMILY_CODE_OFFSET);
    }

    /**
     * Family of instruments code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long familyCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + FAMILY_CODE_OFFSET);
    }

    /**
     * CFICode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * CFICode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * Security type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Security type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Expiration date
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * Date security issued
     *
     * @return the value
     */
    public int issueDate() {
        return Codec.getIntLE(buffer, offset + ISSUE_DATE_OFFSET);
    }

    /**
     * Conversion factor between price units and monetary units
     *
     * @return the raw integer, the value times ten to the power of CONTRACT_MULTIPLIER_DECIMALS
     */
    public long contractMultiplier() {
        return Codec.getLongLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * LIS pretransparency threshold
     *
     * @return the raw integer, the value times ten to the power of LI_SPRE_DECIMALS
     */
    public long liSpre() {
        return Codec.getLongLE(buffer, offset + LI_SPRE_OFFSET);
    }

    /**
     * SSTI pretransparency threshold
     *
     * @return the raw integer, the value times ten to the power of SST_IPRE_DECIMALS
     */
    public long sstIpre() {
        return Codec.getLongLE(buffer, offset + SST_IPRE_OFFSET);
    }

    /**
     * LIS posttransparency threshold
     *
     * @return the raw integer, the value times ten to the power of LI_SPOST_DECIMALS
     */
    public long liSpost() {
        return Codec.getLongLE(buffer, offset + LI_SPOST_OFFSET);
    }

    /**
     * SSTI posttransparency threshold
     *
     * @return the raw integer, the value times ten to the power of SST_IPOST_DECIMALS
     */
    public long sstIpost() {
        return Codec.getLongLE(buffer, offset + SST_IPOST_OFFSET);
    }

    /**
     * Liquid Instrument
     *
     * @return the value, or null when the protocol declares none for {@link #liquidInstrumentRaw()}
     */
    public LiquidInstrument liquidInstrument() {
        return LiquidInstrument.get(liquidInstrumentRaw());
    }

    /**
     * Liquid Instrument
     *
     * @return the value as it was sent
     */
    public short liquidInstrumentRaw() {
        return (short) (buffer.getByte(offset + LIQUID_INSTRUMENT_OFFSET) & 0xFF);
    }

    /**
     * Security request for admission to trading by the issuer
     *
     * @return the value, or null when the protocol declares none for {@link #admissionRequestedByIssuerRaw()}
     */
    public AdmissionRequestedByIssuer admissionRequestedByIssuer() {
        return AdmissionRequestedByIssuer.get(admissionRequestedByIssuerRaw());
    }

    /**
     * Security request for admission to trading by the issuer
     *
     * @return the value as it was sent
     */
    public short admissionRequestedByIssuerRaw() {
        return (short) (buffer.getByte(offset + ADMISSION_REQUESTED_BY_ISSUER_OFFSET) & 0xFF);
    }

    /**
     * Minimum Tradeable Volume
     *
     * @return the value
     */
    public long minTradeVol() {
        return Codec.getIntLE(buffer, offset + MIN_TRADE_VOL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lot Size
     *
     * @return the value
     */
    public long roundLot() {
        return Codec.getIntLE(buffer, offset + ROUND_LOT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Currency code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency code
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
     * Modality mask ∑ 2^(ModalityCode - 100) ModalityCode valid values are the TradingSessionID values listed in Table 25 - TradingSessionID in “BMEGate Codification Tables”
     *
     * @return the value
     */
    public long modalityMaskB() {
        return Codec.getIntLE(buffer, offset + MODALITY_MASK_B_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Description
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityDescription() {
        return securityDescriptionView.wrap(buffer, offset + SECURITY_DESCRIPTION_OFFSET);
    }

    /**
     * Trading obligation. Indicates whether the security has to be traded in a regulated exchange
     *
     * @return the value, or null when the protocol declares none for {@link #tradingObligationRaw()}
     */
    public TradingObligation tradingObligation() {
        return TradingObligation.get(tradingObligationRaw());
    }

    /**
     * Trading obligation. Indicates whether the security has to be traded in a regulated exchange
     *
     * @return the value as it was sent
     */
    public short tradingObligationRaw() {
        return (short) (buffer.getByte(offset + TRADING_OBLIGATION_OFFSET) & 0xFF);
    }

    /**
     * Underlying security description
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secDescription() {
        return secDescriptionView.wrap(buffer, offset + SEC_DESCRIPTION_OFFSET);
    }

    /**
     * Underlying Asset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAsset() {
        return underlyingAssetView.wrap(buffer, offset + UNDERLYING_ASSET_OFFSET);
    }

    /**
     * Strategy type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySubType() {
        return securitySubTypeView.wrap(buffer, offset + SECURITY_SUB_TYPE_OFFSET);
    }

    /**
     * Maturity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturityMonthYear() {
        return maturityMonthYearView.wrap(buffer, offset + MATURITY_MONTH_YEAR_OFFSET);
    }

    /**
     * Maturity
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityMonthYearRaw() {
        return Codec.getLongBE(buffer, offset + MATURITY_MONTH_YEAR_OFFSET);
    }

    /**
     * Exercise price. Only present for warrants
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Trading Unit. Number of shares for each security
     *
     * @return the raw integer, the value times ten to the power of STRIKE_VALUE_DECIMALS
     */
    public long strikeValue() {
        return Codec.getLongLE(buffer, offset + STRIKE_VALUE_OFFSET);
    }

    /**
     * Security version number, provided to support versioning of securities as a result of corporate actions or events
     *
     * @return the character
     */
    public char optAttribute() {
        return (char) (buffer.getByte(offset + OPT_ATTRIBUTE_OFFSET) & 0xFF);
    }

    /**
     * Minimum Price Increment
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_DECIMALS
     */
    public long minPriceIncrement() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_OFFSET);
    }

    /**
     * Unif of Measure
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView unitOfMeasure() {
        return unitOfMeasureView.wrap(buffer, offset + UNIT_OF_MEASURE_OFFSET);
    }

    /**
     * Settlement Method
     *
     * @return the value, or null when the protocol declares none for {@link #settlMethodRaw()}
     */
    public SettlMethod settlMethod() {
        return SettlMethod.get(settlMethodRaw());
    }

    /**
     * Settlement Method
     *
     * @return the value as it was sent
     */
    public char settlMethodRaw() {
        return (char) (buffer.getByte(offset + SETTL_METHOD_OFFSET) & 0xFF);
    }

    /**
     * Exercise Style (Options)
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * Exercise Style (Options)
     *
     * @return the value as it was sent
     */
    public char exerciseStyleRaw() {
        return (char) (buffer.getByte(offset + EXERCISE_STYLE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the contract is a put or a call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Indicates whether the contract is a put or a call
     *
     * @return the value as it was sent
     */
    public char putOrCallRaw() {
        return (char) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Flexible Expiry Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #flexibleIndicatorRaw()}
     */
    public FlexibleIndicator flexibleIndicator() {
        return FlexibleIndicator.get(flexibleIndicatorRaw());
    }

    /**
     * Flexible Expiry Indicator
     *
     * @return the value as it was sent
     */
    public char flexibleIndicatorRaw() {
        return (char) (buffer.getByte(offset + FLEXIBLE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Last Trading Day
     *
     * @return the value
     */
    public int lastTradingDay() {
        return Codec.getIntLE(buffer, offset + LAST_TRADING_DAY_OFFSET);
    }

    /**
     * Number of Decimals
     *
     * @return the value
     */
    public short numberOfDecimals() {
        return (short) (buffer.getByte(offset + NUMBER_OF_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * Number of Decimals in Order Entry
     *
     * @return the value
     */
    public short orderNumberOfDecimals() {
        return (short) (buffer.getByte(offset + ORDER_NUMBER_OF_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * Adjustments rule
     *
     * @return the value, or null when the protocol declares none for {@link #adjustmentsRuleRaw()}
     */
    public AdjustmentsRule adjustmentsRule() {
        return AdjustmentsRule.get(adjustmentsRuleRaw());
    }

    /**
     * Adjustments rule
     *
     * @return the value as it was sent
     */
    public char adjustmentsRuleRaw() {
        return (char) (buffer.getByte(offset + ADJUSTMENTS_RULE_OFFSET) & 0xFF);
    }

    /**
     * Nominal limit cap above which orders are not permitted
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_ORDER_SIZE_DECIMALS
     */
    public long maximumOrderSize() {
        return Codec.getLongLE(buffer, offset + MAXIMUM_ORDER_SIZE_OFFSET);
    }

    /**
     * Indicates whether the security admits self- match prevention
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionRaw()}
     */
    public SelfMatchPrevention selfMatchPrevention() {
        return SelfMatchPrevention.get(selfMatchPreventionRaw());
    }

    /**
     * Indicates whether the security admits self- match prevention
     *
     * @return the value as it was sent
     */
    public short selfMatchPreventionRaw() {
        return (short) (buffer.getByte(offset + SELF_MATCH_PREVENTION_OFFSET) & 0xFF);
    }

    /**
     * Commodity Derivative Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #commodityDerivativeIndicatorRaw()}
     */
    public CommodityDerivativeIndicator commodityDerivativeIndicator() {
        return CommodityDerivativeIndicator.get(commodityDerivativeIndicatorRaw());
    }

    /**
     * Commodity Derivative Indicator
     *
     * @return the value as it was sent
     */
    public char commodityDerivativeIndicatorRaw() {
        return (char) (buffer.getByte(offset + COMMODITY_DERIVATIVE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Stock when Underlying is a Dividend
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockWhenUnderlyingIsDividend() {
        return stockWhenUnderlyingIsDividendView.wrap(buffer, offset + STOCK_WHEN_UNDERLYING_IS_DIVIDEND_OFFSET);
    }

    /**
     * Base Product
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView baseProduct() {
        return baseProductView.wrap(buffer, offset + BASE_PRODUCT_OFFSET);
    }

    /**
     * Base Product
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long baseProductRaw() {
        return (Codec.getIntBE(buffer, offset + BASE_PRODUCT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * SubProduct
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subProduct() {
        return subProductView.wrap(buffer, offset + SUB_PRODUCT_OFFSET);
    }

    /**
     * SubProduct
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subProductRaw() {
        return (Codec.getIntBE(buffer, offset + SUB_PRODUCT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Further SubProduct
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView furtherSubProduct() {
        return furtherSubProductView.wrap(buffer, offset + FURTHER_SUB_PRODUCT_OFFSET);
    }

    /**
     * Further SubProduct
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long furtherSubProductRaw() {
        return (Codec.getIntBE(buffer, offset + FURTHER_SUB_PRODUCT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Base currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView baseCurrency() {
        return baseCurrencyView.wrap(buffer, offset + BASE_CURRENCY_OFFSET);
    }

    /**
     * Base currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long baseCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BASE_CURRENCY_OFFSET);
    }

    /**
     * Quoted currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quotedCurrency() {
        return quotedCurrencyView.wrap(buffer, offset + QUOTED_CURRENCY_OFFSET);
    }

    /**
     * Quoted currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quotedCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + QUOTED_CURRENCY_OFFSET);
    }

    /**
     * MaturityMonthYear Increment Units
     *
     * @return the value, or null when the protocol declares none for {@link #maturityMonthYearIncrementUnitsRaw()}
     */
    public MaturityMonthYearIncrementUnits maturityMonthYearIncrementUnits() {
        return MaturityMonthYearIncrementUnits.get(maturityMonthYearIncrementUnitsRaw());
    }

    /**
     * MaturityMonthYear Increment Units
     *
     * @return the value as it was sent
     */
    public char maturityMonthYearIncrementUnitsRaw() {
        return (char) (buffer.getByte(offset + MATURITY_MONTH_YEAR_INCREMENT_UNITS_OFFSET) & 0xFF);
    }

    /**
     * Maturity Interval Initial Date
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView startMaturityMonthYear() {
        return startMaturityMonthYearView.wrap(buffer, offset + START_MATURITY_MONTH_YEAR_OFFSET);
    }

    /**
     * Maturity Interval Initial Date
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long startMaturityMonthYearRaw() {
        return Codec.getLongBE(buffer, offset + START_MATURITY_MONTH_YEAR_OFFSET);
    }

    /**
     * Maturity Interval End Date
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView endMaturityMonthYear() {
        return endMaturityMonthYearView.wrap(buffer, offset + END_MATURITY_MONTH_YEAR_OFFSET);
    }

    /**
     * Maturity Interval End Date
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long endMaturityMonthYearRaw() {
        return Codec.getLongBE(buffer, offset + END_MATURITY_MONTH_YEAR_OFFSET);
    }

    /**
     * Number of MaturityMonthYear Increment Units
     *
     * @return the value
     */
    public short maturityMonthYearIncrement() {
        return (short) (buffer.getByte(offset + MATURITY_MONTH_YEAR_INCREMENT_OFFSET) & 0xFF);
    }

    /**
     * Underlying Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Underlying ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIsin() {
        return underlyingIsinView.wrap(buffer, offset + UNDERLYING_ISIN_OFFSET);
    }

    /**
     * Underlying Strike Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingCurrency() {
        return underlyingCurrencyView.wrap(buffer, offset + UNDERLYING_CURRENCY_OFFSET);
    }

    /**
     * Underlying Strike Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + UNDERLYING_CURRENCY_OFFSET);
    }

    /**
     * Underlying Security Issuer LEI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityIssuerLei() {
        return underlyingSecurityIssuerLeiView.wrap(buffer, offset + UNDERLYING_SECURITY_ISSUER_LEI_OFFSET);
    }

    /**
     * xRolling Closing Type
     *
     * @return the value, or null when the protocol declares none for {@link #xRollingClosingTypeRaw()}
     */
    public XRollingClosingType xRollingClosingType() {
        return XRollingClosingType.get(xRollingClosingTypeRaw());
    }

    /**
     * xRolling Closing Type
     *
     * @return the value as it was sent
     */
    public char xRollingClosingTypeRaw() {
        return (char) (buffer.getByte(offset + X_ROLLING_CLOSING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * xRolling reference financing buyer rate
     *
     * @return the value, or null when the protocol declares none for {@link #xRollingReferenceBuyerRateRaw()}
     */
    public XRollingReferenceBuyerRate xRollingReferenceBuyerRate() {
        return XRollingReferenceBuyerRate.get(xRollingReferenceBuyerRateRaw());
    }

    /**
     * xRolling reference financing buyer rate
     *
     * @return the value as it was sent
     */
    public char xRollingReferenceBuyerRateRaw() {
        return (char) (buffer.getByte(offset + X_ROLLING_REFERENCE_BUYER_RATE_OFFSET) & 0xFF);
    }

    /**
     * xRolling buyer rate markup
     *
     * @return the raw integer, the value times ten to the power of X_ROLLING_BUYER_MARKUP_DECIMALS
     */
    public long xRollingBuyerMarkup() {
        return Codec.getLongLE(buffer, offset + X_ROLLING_BUYER_MARKUP_OFFSET);
    }

    /**
     * xRolling reference financing seller rate
     *
     * @return the value, or null when the protocol declares none for {@link #xRollingReferenceSellerRateRaw()}
     */
    public XRollingReferenceSellerRate xRollingReferenceSellerRate() {
        return XRollingReferenceSellerRate.get(xRollingReferenceSellerRateRaw());
    }

    /**
     * xRolling reference financing seller rate
     *
     * @return the value as it was sent
     */
    public char xRollingReferenceSellerRateRaw() {
        return (char) (buffer.getByte(offset + X_ROLLING_REFERENCE_SELLER_RATE_OFFSET) & 0xFF);
    }

    /**
     * xRolling reference financing seller rate
     *
     * @return the raw integer, the value times ten to the power of X_ROLLING_SELLER_MARKUP_DECIMALS
     */
    public long xRollingSellerMarkup() {
        return Codec.getLongLE(buffer, offset + X_ROLLING_SELLER_MARKUP_OFFSET);
    }

    /**
     * xRolling Dividend payment percentage
     *
     * @return the raw integer, the value times ten to the power of X_ROLLING_DIVIDEND_PERCENTAGE_DECIMALS
     */
    public long xRollingDividendPercentage() {
        return Codec.getLongLE(buffer, offset + X_ROLLING_DIVIDEND_PERCENTAGE_OFFSET);
    }

    /**
     * xRolling Dividend Payment Date difference
     *
     * @return the value
     */
    public int xRollingDividendPayDateDiff() {
        return Codec.getShortLE(buffer, offset + X_ROLLING_DIVIDEND_PAY_DATE_DIFF_OFFSET) & 0xFFFF;
    }

    /**
     * Symbol in strategy or time spread
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol1() {
        return legSymbol1View.wrap(buffer, offset + LEG_SYMBOL_1_OFFSET);
    }

    /**
     * Ratio in strategy or time spread
     *
     * @return the value
     */
    public long legRatioQty1() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value, or null when the protocol declares none for {@link #legSide1Raw()}
     */
    public LegSide1 legSide1() {
        return LegSide1.get(legSide1Raw());
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value as it was sent
     */
    public char legSide1Raw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_1_OFFSET) & 0xFF);
    }

    /**
     * Price in strategy or time spread
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_1_DECIMALS
     */
    public long legPrice1() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_1_OFFSET);
    }

    /**
     * Symbol in strategy or time spread
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol2() {
        return legSymbol2View.wrap(buffer, offset + LEG_SYMBOL_2_OFFSET);
    }

    /**
     * Ratio in strategy or time spread
     *
     * @return the value
     */
    public long legRatioQty2() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value, or null when the protocol declares none for {@link #legSide2Raw()}
     */
    public LegSide2 legSide2() {
        return LegSide2.get(legSide2Raw());
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value as it was sent
     */
    public char legSide2Raw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_2_OFFSET) & 0xFF);
    }

    /**
     * Price in strategy or time spread
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_2_DECIMALS
     */
    public long legPrice2() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_2_OFFSET);
    }

    /**
     * Symbol in strategy or time spread
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol3() {
        return legSymbol3View.wrap(buffer, offset + LEG_SYMBOL_3_OFFSET);
    }

    /**
     * Ratio in strategy or time spread
     *
     * @return the value
     */
    public long legRatioQty3() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_3_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value, or null when the protocol declares none for {@link #legSide3Raw()}
     */
    public LegSide3 legSide3() {
        return LegSide3.get(legSide3Raw());
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value as it was sent
     */
    public char legSide3Raw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_3_OFFSET) & 0xFF);
    }

    /**
     * Price in strategy or time spread
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_3_DECIMALS
     */
    public long legPrice3() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_3_OFFSET);
    }

    /**
     * Symbol in strategy or time spread
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol4() {
        return legSymbol4View.wrap(buffer, offset + LEG_SYMBOL_4_OFFSET);
    }

    /**
     * Ratio in strategy or time spread
     *
     * @return the value
     */
    public long legRatioQty4() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_4_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value, or null when the protocol declares none for {@link #legSide4Raw()}
     */
    public LegSide4 legSide4() {
        return LegSide4.get(legSide4Raw());
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value as it was sent
     */
    public char legSide4Raw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_4_OFFSET) & 0xFF);
    }

    /**
     * Price in strategy or time spread
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_4_DECIMALS
     */
    public long legPrice4() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_4_OFFSET);
    }

    /**
     * Symbol in strategy or time spread
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSymbol5() {
        return legSymbol5View.wrap(buffer, offset + LEG_SYMBOL_5_OFFSET);
    }

    /**
     * Ratio in strategy or time spread
     *
     * @return the value
     */
    public long legRatioQty5() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_5_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value, or null when the protocol declares none for {@link #legSide5Raw()}
     */
    public LegSide5 legSide5() {
        return LegSide5.get(legSide5Raw());
    }

    /**
     * Side in strategy or time spread
     *
     * @return the value as it was sent
     */
    public char legSide5Raw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_5_OFFSET) & 0xFF);
    }

    /**
     * Price in strategy or time spread
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_5_DECIMALS
     */
    public long legPrice5() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_5_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", marketId=").append(marketId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolIsin=").append(symbolIsin());
        builder.append(", fisn=").append(fisn());
        builder.append(", issuerLei=").append(issuerLei());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", familyCode=").append(familyCode());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", securityType=").append(securityType());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", issueDate=").append(issueDate());
        builder.append(", contractMultiplier=").append(contractMultiplier());
        builder.append(", liSpre=").append(liSpre());
        builder.append(", sstIpre=").append(sstIpre());
        builder.append(", liSpost=").append(liSpost());
        builder.append(", sstIpost=").append(sstIpost());
        LiquidInstrument liquidInstrument = liquidInstrument();
        if (liquidInstrument == null) {
            builder.append(", liquidInstrument=").append(liquidInstrumentRaw());
        }
        else {
            builder.append(", liquidInstrument=").append(liquidInstrument.name());
        }
        AdmissionRequestedByIssuer admissionRequestedByIssuer = admissionRequestedByIssuer();
        if (admissionRequestedByIssuer == null) {
            builder.append(", admissionRequestedByIssuer=").append(admissionRequestedByIssuerRaw());
        }
        else {
            builder.append(", admissionRequestedByIssuer=").append(admissionRequestedByIssuer.name());
        }
        builder.append(", minTradeVol=").append(minTradeVol());
        builder.append(", roundLot=").append(roundLot());
        builder.append(", currency=").append(currency());
        builder.append(", modalityMaskB=").append(modalityMaskB());
        builder.append(", securityDescription=").append(securityDescription());
        TradingObligation tradingObligation = tradingObligation();
        if (tradingObligation == null) {
            builder.append(", tradingObligation=").append(tradingObligationRaw());
        }
        else {
            builder.append(", tradingObligation=").append(tradingObligation.name());
        }
        builder.append(", secDescription=").append(secDescription());
        builder.append(", underlyingAsset=").append(underlyingAsset());
        builder.append(", securitySubType=").append(securitySubType());
        builder.append(", maturityMonthYear=").append(maturityMonthYear());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", strikeValue=").append(strikeValue());
        builder.append(", optAttribute=").append(optAttribute());
        builder.append(", minPriceIncrement=").append(minPriceIncrement());
        builder.append(", unitOfMeasure=").append(unitOfMeasure());
        SettlMethod settlMethod = settlMethod();
        if (settlMethod == null) {
            builder.append(", settlMethod=").append(settlMethodRaw());
        }
        else {
            builder.append(", settlMethod=").append(settlMethod.name());
        }
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        FlexibleIndicator flexibleIndicator = flexibleIndicator();
        if (flexibleIndicator == null) {
            builder.append(", flexibleIndicator=").append(flexibleIndicatorRaw());
        }
        else {
            builder.append(", flexibleIndicator=").append(flexibleIndicator.name());
        }
        builder.append(", lastTradingDay=").append(lastTradingDay());
        builder.append(", numberOfDecimals=").append(numberOfDecimals());
        builder.append(", orderNumberOfDecimals=").append(orderNumberOfDecimals());
        AdjustmentsRule adjustmentsRule = adjustmentsRule();
        if (adjustmentsRule == null) {
            builder.append(", adjustmentsRule=").append(adjustmentsRuleRaw());
        }
        else {
            builder.append(", adjustmentsRule=").append(adjustmentsRule.name());
        }
        builder.append(", maximumOrderSize=").append(maximumOrderSize());
        SelfMatchPrevention selfMatchPrevention = selfMatchPrevention();
        if (selfMatchPrevention == null) {
            builder.append(", selfMatchPrevention=").append(selfMatchPreventionRaw());
        }
        else {
            builder.append(", selfMatchPrevention=").append(selfMatchPrevention.name());
        }
        CommodityDerivativeIndicator commodityDerivativeIndicator = commodityDerivativeIndicator();
        if (commodityDerivativeIndicator == null) {
            builder.append(", commodityDerivativeIndicator=").append(commodityDerivativeIndicatorRaw());
        }
        else {
            builder.append(", commodityDerivativeIndicator=").append(commodityDerivativeIndicator.name());
        }
        builder.append(", stockWhenUnderlyingIsDividend=").append(stockWhenUnderlyingIsDividend());
        builder.append(", baseProduct=").append(baseProduct());
        builder.append(", subProduct=").append(subProduct());
        builder.append(", furtherSubProduct=").append(furtherSubProduct());
        builder.append(", baseCurrency=").append(baseCurrency());
        builder.append(", quotedCurrency=").append(quotedCurrency());
        MaturityMonthYearIncrementUnits maturityMonthYearIncrementUnits = maturityMonthYearIncrementUnits();
        if (maturityMonthYearIncrementUnits == null) {
            builder.append(", maturityMonthYearIncrementUnits=").append(maturityMonthYearIncrementUnitsRaw());
        }
        else {
            builder.append(", maturityMonthYearIncrementUnits=").append(maturityMonthYearIncrementUnits.name());
        }
        builder.append(", startMaturityMonthYear=").append(startMaturityMonthYear());
        builder.append(", endMaturityMonthYear=").append(endMaturityMonthYear());
        builder.append(", maturityMonthYearIncrement=").append(maturityMonthYearIncrement());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", underlyingIsin=").append(underlyingIsin());
        builder.append(", underlyingCurrency=").append(underlyingCurrency());
        builder.append(", underlyingSecurityIssuerLei=").append(underlyingSecurityIssuerLei());
        XRollingClosingType xRollingClosingType = xRollingClosingType();
        if (xRollingClosingType == null) {
            builder.append(", xRollingClosingType=").append(xRollingClosingTypeRaw());
        }
        else {
            builder.append(", xRollingClosingType=").append(xRollingClosingType.name());
        }
        XRollingReferenceBuyerRate xRollingReferenceBuyerRate = xRollingReferenceBuyerRate();
        if (xRollingReferenceBuyerRate == null) {
            builder.append(", xRollingReferenceBuyerRate=").append(xRollingReferenceBuyerRateRaw());
        }
        else {
            builder.append(", xRollingReferenceBuyerRate=").append(xRollingReferenceBuyerRate.name());
        }
        builder.append(", xRollingBuyerMarkup=").append(xRollingBuyerMarkup());
        XRollingReferenceSellerRate xRollingReferenceSellerRate = xRollingReferenceSellerRate();
        if (xRollingReferenceSellerRate == null) {
            builder.append(", xRollingReferenceSellerRate=").append(xRollingReferenceSellerRateRaw());
        }
        else {
            builder.append(", xRollingReferenceSellerRate=").append(xRollingReferenceSellerRate.name());
        }
        builder.append(", xRollingSellerMarkup=").append(xRollingSellerMarkup());
        builder.append(", xRollingDividendPercentage=").append(xRollingDividendPercentage());
        builder.append(", xRollingDividendPayDateDiff=").append(xRollingDividendPayDateDiff());
        builder.append(", legSymbol1=").append(legSymbol1());
        builder.append(", legRatioQty1=").append(legRatioQty1());
        LegSide1 legSide1 = legSide1();
        if (legSide1 == null) {
            builder.append(", legSide1=").append(legSide1Raw());
        }
        else {
            builder.append(", legSide1=").append(legSide1.name());
        }
        builder.append(", legPrice1=").append(legPrice1());
        builder.append(", legSymbol2=").append(legSymbol2());
        builder.append(", legRatioQty2=").append(legRatioQty2());
        LegSide2 legSide2 = legSide2();
        if (legSide2 == null) {
            builder.append(", legSide2=").append(legSide2Raw());
        }
        else {
            builder.append(", legSide2=").append(legSide2.name());
        }
        builder.append(", legPrice2=").append(legPrice2());
        builder.append(", legSymbol3=").append(legSymbol3());
        builder.append(", legRatioQty3=").append(legRatioQty3());
        LegSide3 legSide3 = legSide3();
        if (legSide3 == null) {
            builder.append(", legSide3=").append(legSide3Raw());
        }
        else {
            builder.append(", legSide3=").append(legSide3.name());
        }
        builder.append(", legPrice3=").append(legPrice3());
        builder.append(", legSymbol4=").append(legSymbol4());
        builder.append(", legRatioQty4=").append(legRatioQty4());
        LegSide4 legSide4 = legSide4();
        if (legSide4 == null) {
            builder.append(", legSide4=").append(legSide4Raw());
        }
        else {
            builder.append(", legSide4=").append(legSide4.name());
        }
        builder.append(", legPrice4=").append(legPrice4());
        builder.append(", legSymbol5=").append(legSymbol5());
        builder.append(", legRatioQty5=").append(legRatioQty5());
        LegSide5 legSide5 = legSide5();
        if (legSide5 == null) {
            builder.append(", legSide5=").append(legSide5Raw());
        }
        else {
            builder.append(", legSide5=").append(legSide5.name());
        }
        builder.append(", legPrice5=").append(legPrice5());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
