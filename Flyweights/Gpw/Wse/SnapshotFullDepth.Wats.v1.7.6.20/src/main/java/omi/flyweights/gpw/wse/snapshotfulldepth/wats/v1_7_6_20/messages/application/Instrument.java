package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.BondCouponType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.Currency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ExerciseType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.IsLeverage;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.IssuerRegCountry;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MarketModelType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.NominalCurrency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.NominalValueType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.OptionType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.PriceExpressionType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ProductIdentificationType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ProductSubtype;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ProductType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.SettlementType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.Status;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.StrikePriceCurrency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.UsIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the Instrument message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Definition of a financial instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Instrument extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 699;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 4;

    /**
     * Where {@link #productSubtype()} starts, from the message's start.
     */
    public static final int PRODUCT_SUBTYPE_OFFSET = 5;

    /**
     * Where {@link #firstTradingDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_DATE_OFFSET = 6;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 10;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 14;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 18;

    /**
     * Where {@link #icebergMinValue()} starts, from the message's start.
     */
    public static final int ICEBERG_MIN_VALUE_OFFSET = 20;

    /**
     * The decimal places of {@link #icebergMinValue()}: its raw integer is the value times ten to this power.
     */
    public static final int ICEBERG_MIN_VALUE_DECIMALS = 2;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 28;

    /**
     * Where {@link #priceExpressionType()} starts, from the message's start.
     */
    public static final int PRICE_EXPRESSION_TYPE_OFFSET = 32;

    /**
     * Where {@link #calendarId()} starts, from the message's start.
     */
    public static final int CALENDAR_ID_OFFSET = 33;

    /**
     * Where {@link #marketStructureId()} starts, from the message's start.
     */
    public static final int MARKET_STRUCTURE_ID_OFFSET = 37;

    /**
     * Where {@link #tickTableId()} starts, from the message's start.
     */
    public static final int TICK_TABLE_ID_OFFSET = 41;

    /**
     * Where {@link #referenceInstrumentId()} starts, from the message's start.
     */
    public static final int REFERENCE_INSTRUMENT_ID_OFFSET = 45;

    /**
     * Where {@link #collarGroupId()} starts, from the message's start.
     */
    public static final int COLLAR_GROUP_ID_OFFSET = 49;

    /**
     * Where {@link #tradingScheduleId()} starts, from the message's start.
     */
    public static final int TRADING_SCHEDULE_ID_OFFSET = 53;

    /**
     * Where {@link #description()} starts, from the message's start.
     */
    public static final int DESCRIPTION_OFFSET = 57;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 121;

    /**
     * Where {@link #nominalValue()} starts, from the message's start.
     */
    public static final int NOMINAL_VALUE_OFFSET = 125;

    /**
     * The decimal places of {@link #nominalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int NOMINAL_VALUE_DECIMALS = 8;

    /**
     * Where {@link #nominalValueType()} starts, from the message's start.
     */
    public static final int NOMINAL_VALUE_TYPE_OFFSET = 133;

    /**
     * Where {@link #multiplier()} starts, from the message's start.
     */
    public static final int MULTIPLIER_OFFSET = 134;

    /**
     * The decimal places of {@link #multiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int MULTIPLIER_DECIMALS = 8;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 142;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #strikePriceCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_CURRENCY_OFFSET = 150;

    /**
     * Where {@link #productIdentification()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_OFFSET = 152;

    /**
     * Where {@link #productIdentificationType()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_TYPE_OFFSET = 182;

    /**
     * Where {@link #settlementCalendarId()} starts, from the message's start.
     */
    public static final int SETTLEMENT_CALENDAR_ID_OFFSET = 183;

    /**
     * Where {@link #bondCouponType()} starts, from the message's start.
     */
    public static final int BOND_COUPON_TYPE_OFFSET = 187;

    /**
     * Where {@link #preTradeCheckMinPrice()} starts, from the message's start.
     */
    public static final int PRE_TRADE_CHECK_MIN_PRICE_OFFSET = 188;

    /**
     * The decimal places of {@link #preTradeCheckMinPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRE_TRADE_CHECK_MIN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #preTradeCheckMaxPrice()} starts, from the message's start.
     */
    public static final int PRE_TRADE_CHECK_MAX_PRICE_OFFSET = 196;

    /**
     * The decimal places of {@link #preTradeCheckMaxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRE_TRADE_CHECK_MAX_PRICE_DECIMALS = 8;

    /**
     * Where {@link #preTradeCheckMinQuantity()} starts, from the message's start.
     */
    public static final int PRE_TRADE_CHECK_MIN_QUANTITY_OFFSET = 204;

    /**
     * Where {@link #preTradeCheckMaxQuantity()} starts, from the message's start.
     */
    public static final int PRE_TRADE_CHECK_MAX_QUANTITY_OFFSET = 212;

    /**
     * Where {@link #preTradeCheckMaxValue()} starts, from the message's start.
     */
    public static final int PRE_TRADE_CHECK_MAX_VALUE_OFFSET = 220;

    /**
     * The decimal places of {@link #preTradeCheckMaxValue()}: its raw integer is the value times ten to this power.
     */
    public static final int PRE_TRADE_CHECK_MAX_VALUE_DECIMALS = 2;

    /**
     * Where {@link #preTradeCheckMinValue()} starts, from the message's start.
     */
    public static final int PRE_TRADE_CHECK_MIN_VALUE_OFFSET = 228;

    /**
     * The decimal places of {@link #preTradeCheckMinValue()}: its raw integer is the value times ten to this power.
     */
    public static final int PRE_TRADE_CHECK_MIN_VALUE_DECIMALS = 2;

    /**
     * Where {@link #liquidity()} starts, from the message's start.
     */
    public static final int LIQUIDITY_OFFSET = 236;

    /**
     * Where {@link #marketModelType()} starts, from the message's start.
     */
    public static final int MARKET_MODEL_TYPE_OFFSET = 237;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 238;

    /**
     * Where {@link #issuerRegCountry()} starts, from the message's start.
     */
    public static final int ISSUER_REG_COUNTRY_OFFSET = 388;

    /**
     * Where {@link #underlyingInstrumentId()} starts, from the message's start.
     */
    public static final int UNDERLYING_INSTRUMENT_ID_OFFSET = 390;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 394;

    /**
     * Where {@link #cfi()} starts, from the message's start.
     */
    public static final int CFI_OFFSET = 414;

    /**
     * Where {@link #fisn()} starts, from the message's start.
     */
    public static final int FISN_OFFSET = 420;

    /**
     * Where {@link #issueSize()} starts, from the message's start.
     */
    public static final int ISSUE_SIZE_OFFSET = 455;

    /**
     * Where {@link #nominalCurrency()} starts, from the message's start.
     */
    public static final int NOMINAL_CURRENCY_OFFSET = 463;

    /**
     * Where {@link #usIndicator()} starts, from the message's start.
     */
    public static final int US_INDICATOR_OFFSET = 465;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 466;

    /**
     * Where {@link #versionNumber()} starts, from the message's start.
     */
    public static final int VERSION_NUMBER_OFFSET = 470;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 471;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 472;

    /**
     * Where {@link #exerciseType()} starts, from the message's start.
     */
    public static final int EXERCISE_TYPE_OFFSET = 473;

    /**
     * Where {@link #productName()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_OFFSET = 474;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 524;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 532;

    /**
     * Where {@link #initialPhaseId()} starts, from the message's start.
     */
    public static final int INITIAL_PHASE_ID_OFFSET = 533;

    /**
     * Where {@link #thresholdMax()} starts, from the message's start.
     */
    public static final int THRESHOLD_MAX_OFFSET = 537;

    /**
     * The decimal places of {@link #thresholdMax()}: its raw integer is the value times ten to this power.
     */
    public static final int THRESHOLD_MAX_DECIMALS = 8;

    /**
     * Where {@link #thresholdMin()} starts, from the message's start.
     */
    public static final int THRESHOLD_MIN_OFFSET = 545;

    /**
     * The decimal places of {@link #thresholdMin()}: its raw integer is the value times ten to this power.
     */
    public static final int THRESHOLD_MIN_DECIMALS = 8;

    /**
     * Where {@link #isLeverage()} starts, from the message's start.
     */
    public static final int IS_LEVERAGE_OFFSET = 553;

    /**
     * Where {@link #accruedInterestValue()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_VALUE_OFFSET = 554;

    /**
     * The decimal places of {@link #accruedInterestValue()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_VALUE_DECIMALS = 8;

    /**
     * Where {@link #kid()} starts, from the message's start.
     */
    public static final int KID_OFFSET = 562;

    /**
     * Where {@link #kidIssueDate()} starts, from the message's start.
     */
    public static final int KID_ISSUE_DATE_OFFSET = 690;

    /**
     * Where {@link #valueAtRisk()} starts, from the message's start.
     */
    public static final int VALUE_AT_RISK_OFFSET = 694;

    /**
     * Where {@link #externalUnderlyingId()} starts, from the message's start.
     */
    public static final int EXTERNAL_UNDERLYING_ID_OFFSET = 695;

    private final TextView descriptionView = new TextView(64, (byte) ' ', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    private final TextView productIdentificationView = new TextView(30, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(150, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(20, (byte) ' ', false, true);

    private final TextView cfiView = new TextView(6, (byte) ' ', false, true);

    private final TextView fisnView = new TextView(35, (byte) ' ', false, true);

    private final TextView productNameView = new TextView(50, (byte) ' ', false, true);

    private final TextView kidView = new TextView(128, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Instrument() {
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
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of the product
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * Type of the product
     *
     * @return the value as it was sent
     */
    public short productTypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Subtype of the product
     *
     * @return the value, or null when the protocol declares none for {@link #productSubtypeRaw()}
     */
    public ProductSubtype productSubtype() {
        return ProductSubtype.get(productSubtypeRaw());
    }

    /**
     * Subtype of the product
     *
     * @return the value as it was sent
     */
    public short productSubtypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_SUBTYPE_OFFSET) & 0xFF);
    }

    /**
     * First trading day of the financial instrument
     *
     * @return the value
     */
    public long firstTradingDate() {
        return Codec.getIntLE(buffer, offset + FIRST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last trading day of the financial instrument
     *
     * @return the value
     */
    public long lastTradingDate() {
        return Codec.getIntLE(buffer, offset + LAST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference to financial product definition
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading currency (e.g
     *
     * @return the value, or null when the protocol declares none for {@link #currencyRaw()}
     */
    public Currency currency() {
        return Currency.get(currencyRaw());
    }

    /**
     * Trading currency (e.g
     *
     * @return the value as it was sent
     */
    public int currencyRaw() {
        return Codec.getShortLE(buffer, offset + CURRENCY_OFFSET) & 0xFFFF;
    }

    /**
     * Minimum iceberg order value
     *
     * @return the raw integer, the value times ten to the power of ICEBERG_MIN_VALUE_DECIMALS
     */
    public long icebergMinValue() {
        return Codec.getLongLE(buffer, offset + ICEBERG_MIN_VALUE_OFFSET);
    }

    /**
     * Lot size for the instrument
     *
     * @return the value
     */
    public long lotSize() {
        return Codec.getIntLE(buffer, offset + LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price expression type for the financial instrument
     *
     * @return the value, or null when the protocol declares none for {@link #priceExpressionTypeRaw()}
     */
    public PriceExpressionType priceExpressionType() {
        return PriceExpressionType.get(priceExpressionTypeRaw());
    }

    /**
     * Price expression type for the financial instrument
     *
     * @return the value as it was sent
     */
    public short priceExpressionTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_EXPRESSION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Calendar ID
     *
     * @return the value
     */
    public long calendarId() {
        return Codec.getIntLE(buffer, offset + CALENDAR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the financial instrument’s market segment
     *
     * @return the value
     */
    public long marketStructureId() {
        return Codec.getIntLE(buffer, offset + MARKET_STRUCTURE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tick table ID
     *
     * @return the value
     */
    public long tickTableId() {
        return Codec.getIntLE(buffer, offset + TICK_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of reference instrument
     *
     * @return the value
     */
    public long referenceInstrumentId() {
        return Codec.getIntLE(buffer, offset + REFERENCE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Collar group ID
     *
     * @return the value
     */
    public long collarGroupId() {
        return Codec.getIntLE(buffer, offset + COLLAR_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading schedule ID
     *
     * @return the value
     */
    public long tradingScheduleId() {
        return Codec.getIntLE(buffer, offset + TRADING_SCHEDULE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Financial instrument code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView description() {
        return descriptionView.wrap(buffer, offset + DESCRIPTION_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Nominal value of the financial instrument
     *
     * @return the raw integer, the value times ten to the power of NOMINAL_VALUE_DECIMALS
     */
    public long nominalValue() {
        return Codec.getLongLE(buffer, offset + NOMINAL_VALUE_OFFSET);
    }

    /**
     * Type of the product's nominal value (no nominal, constant or unknown)
     *
     * @return the value, or null when the protocol declares none for {@link #nominalValueTypeRaw()}
     */
    public NominalValueType nominalValueType() {
        return NominalValueType.get(nominalValueTypeRaw());
    }

    /**
     * Type of the product's nominal value (no nominal, constant or unknown)
     *
     * @return the value as it was sent
     */
    public short nominalValueTypeRaw() {
        return (short) (buffer.getByte(offset + NOMINAL_VALUE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Product value multiplier
     *
     * @return the raw integer, the value times ten to the power of MULTIPLIER_DECIMALS
     */
    public long multiplier() {
        return Codec.getLongLE(buffer, offset + MULTIPLIER_OFFSET);
    }

    /**
     * Product strike price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Strike Price Currency
     *
     * @return the value, or null when the protocol declares none for {@link #strikePriceCurrencyRaw()}
     */
    public StrikePriceCurrency strikePriceCurrency() {
        return StrikePriceCurrency.get(strikePriceCurrencyRaw());
    }

    /**
     * Strike Price Currency
     *
     * @return the value as it was sent
     */
    public int strikePriceCurrencyRaw() {
        return Codec.getShortLE(buffer, offset + STRIKE_PRICE_CURRENCY_OFFSET) & 0xFFFF;
    }

    /**
     * Product identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productIdentification() {
        return productIdentificationView.wrap(buffer, offset + PRODUCT_IDENTIFICATION_OFFSET);
    }

    /**
     * Product identification type
     *
     * @return the value, or null when the protocol declares none for {@link #productIdentificationTypeRaw()}
     */
    public ProductIdentificationType productIdentificationType() {
        return ProductIdentificationType.get(productIdentificationTypeRaw());
    }

    /**
     * Product identification type
     *
     * @return the value as it was sent
     */
    public short productIdentificationTypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_IDENTIFICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Settlement calendar ID
     *
     * @return the value
     */
    public long settlementCalendarId() {
        return Codec.getIntLE(buffer, offset + SETTLEMENT_CALENDAR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Coupon type for a bond
     *
     * @return the value, or null when the protocol declares none for {@link #bondCouponTypeRaw()}
     */
    public BondCouponType bondCouponType() {
        return BondCouponType.get(bondCouponTypeRaw());
    }

    /**
     * Coupon type for a bond
     *
     * @return the value as it was sent
     */
    public short bondCouponTypeRaw() {
        return (short) (buffer.getByte(offset + BOND_COUPON_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Minimum order price for pre-trade check
     *
     * @return the raw integer, the value times ten to the power of PRE_TRADE_CHECK_MIN_PRICE_DECIMALS
     */
    public long preTradeCheckMinPrice() {
        return Codec.getLongLE(buffer, offset + PRE_TRADE_CHECK_MIN_PRICE_OFFSET);
    }

    /**
     * Maximum order price for pre-trade check
     *
     * @return the raw integer, the value times ten to the power of PRE_TRADE_CHECK_MAX_PRICE_DECIMALS
     */
    public long preTradeCheckMaxPrice() {
        return Codec.getLongLE(buffer, offset + PRE_TRADE_CHECK_MAX_PRICE_OFFSET);
    }

    /**
     * Minimum volume for pre-trade check
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long preTradeCheckMinQuantity() {
        return Codec.getLongLE(buffer, offset + PRE_TRADE_CHECK_MIN_QUANTITY_OFFSET);
    }

    /**
     * Maximum volume for pre-trade check
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long preTradeCheckMaxQuantity() {
        return Codec.getLongLE(buffer, offset + PRE_TRADE_CHECK_MAX_QUANTITY_OFFSET);
    }

    /**
     * Maximum value for pre-trade check
     *
     * @return the raw integer, the value times ten to the power of PRE_TRADE_CHECK_MAX_VALUE_DECIMALS
     */
    public long preTradeCheckMaxValue() {
        return Codec.getLongLE(buffer, offset + PRE_TRADE_CHECK_MAX_VALUE_OFFSET);
    }

    /**
     * Minimum value for pre-trade check
     *
     * @return the raw integer, the value times ten to the power of PRE_TRADE_CHECK_MIN_VALUE_DECIMALS
     */
    public long preTradeCheckMinValue() {
        return Codec.getLongLE(buffer, offset + PRE_TRADE_CHECK_MIN_VALUE_OFFSET);
    }

    /**
     * Liquidity flag, true - liquid, false - Illiquid
     *
     * @return the value
     */
    public short liquidity() {
        return (short) (buffer.getByte(offset + LIQUIDITY_OFFSET) & 0xFF);
    }

    /**
     * Market model type
     *
     * @return the value, or null when the protocol declares none for {@link #marketModelTypeRaw()}
     */
    public MarketModelType marketModelType() {
        return MarketModelType.get(marketModelTypeRaw());
    }

    /**
     * Market model type
     *
     * @return the value as it was sent
     */
    public short marketModelTypeRaw() {
        return (short) (buffer.getByte(offset + MARKET_MODEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Name of the issuer
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Identifier of the country of the registration
     *
     * @return the value, or null when the protocol declares none for {@link #issuerRegCountryRaw()}
     */
    public IssuerRegCountry issuerRegCountry() {
        return IssuerRegCountry.get(issuerRegCountryRaw());
    }

    /**
     * Identifier of the country of the registration
     *
     * @return the value as it was sent
     */
    public int issuerRegCountryRaw() {
        return Codec.getShortLE(buffer, offset + ISSUER_REG_COUNTRY_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the underlying instrument
     *
     * @return the value
     */
    public long underlyingInstrumentId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * CFI (Classification of Financial Instrument) code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfi() {
        return cfiView.wrap(buffer, offset + CFI_OFFSET);
    }

    /**
     * CFI (Classification of Financial Instrument) code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_OFFSET);
    }

    /**
     * Product FISN (Financial Instrument Short Name) code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fisn() {
        return fisnView.wrap(buffer, offset + FISN_OFFSET);
    }

    /**
     * Size of the issue (depends on the issue size type)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long issueSize() {
        return Codec.getLongLE(buffer, offset + ISSUE_SIZE_OFFSET);
    }

    /**
     * Nominal currency
     *
     * @return the value, or null when the protocol declares none for {@link #nominalCurrencyRaw()}
     */
    public NominalCurrency nominalCurrency() {
        return NominalCurrency.get(nominalCurrencyRaw());
    }

    /**
     * Nominal currency
     *
     * @return the value as it was sent
     */
    public int nominalCurrencyRaw() {
        return Codec.getShortLE(buffer, offset + NOMINAL_CURRENCY_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the us indicator
     *
     * @return the value, or null when the protocol declares none for {@link #usIndicatorRaw()}
     */
    public UsIndicator usIndicator() {
        return UsIndicator.get(usIndicatorRaw());
    }

    /**
     * Identifier of the us indicator
     *
     * @return the value as it was sent
     */
    public short usIndicatorRaw() {
        return (short) (buffer.getByte(offset + US_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Expiration date
     *
     * @return the value
     */
    public long expiryDate() {
        return Codec.getIntLE(buffer, offset + EXPIRY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Version of the derivative
     *
     * @return the value
     */
    public short versionNumber() {
        return (short) (buffer.getByte(offset + VERSION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Identifier of settlement type
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Identifier of settlement type
     *
     * @return the value as it was sent
     */
    public short settlementTypeRaw() {
        return (short) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifier of option type
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Identifier of option type
     *
     * @return the value as it was sent
     */
    public short optionTypeRaw() {
        return (short) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifier of exercise style
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseTypeRaw()}
     */
    public ExerciseType exerciseType() {
        return ExerciseType.get(exerciseTypeRaw());
    }

    /**
     * Identifier of exercise style
     *
     * @return the value as it was sent
     */
    public short exerciseTypeRaw() {
        return (short) (buffer.getByte(offset + EXERCISE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Product name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * Reference price
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Instrument status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Instrument status
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Id of starting phase for the instrument
     *
     * @return the value
     */
    public long initialPhaseId() {
        return Codec.getIntLE(buffer, offset + INITIAL_PHASE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * upper threshold for leveraged instruments
     *
     * @return the raw integer, the value times ten to the power of THRESHOLD_MAX_DECIMALS
     */
    public long thresholdMax() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_MAX_OFFSET);
    }

    /**
     * lower threshold for leveraged instruments
     *
     * @return the raw integer, the value times ten to the power of THRESHOLD_MIN_DECIMALS
     */
    public long thresholdMin() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_MIN_OFFSET);
    }

    /**
     * Identifier of leverage instruments
     *
     * @return the value, or null when the protocol declares none for {@link #isLeverageRaw()}
     */
    public IsLeverage isLeverage() {
        return IsLeverage.get(isLeverageRaw());
    }

    /**
     * Identifier of leverage instruments
     *
     * @return the value as it was sent
     */
    public short isLeverageRaw() {
        return (short) (buffer.getByte(offset + IS_LEVERAGE_OFFSET) & 0xFF);
    }

    /**
     * Accrued iterest value of the instrument
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_VALUE_DECIMALS
     */
    public long accruedInterestValue() {
        return Codec.getLongLE(buffer, offset + ACCRUED_INTEREST_VALUE_OFFSET);
    }

    /**
     * KID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView kid() {
        return kidView.wrap(buffer, offset + KID_OFFSET);
    }

    /**
     * KID issue date
     *
     * @return the value
     */
    public long kidIssueDate() {
        return Codec.getIntLE(buffer, offset + KID_ISSUE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value at risk
     *
     * @return the value
     */
    public short valueAtRisk() {
        return (short) (buffer.getByte(offset + VALUE_AT_RISK_OFFSET) & 0xFF);
    }

    /**
     * External underlying ID
     *
     * @return the value
     */
    public long externalUnderlyingId() {
        return Codec.getIntLE(buffer, offset + EXTERNAL_UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        ProductType productType = productType();
        if (productType == null) {
            builder.append(", productType=").append(productTypeRaw());
        }
        else {
            builder.append(", productType=").append(productType.name());
        }
        ProductSubtype productSubtype = productSubtype();
        if (productSubtype == null) {
            builder.append(", productSubtype=").append(productSubtypeRaw());
        }
        else {
            builder.append(", productSubtype=").append(productSubtype.name());
        }
        builder.append(", firstTradingDate=").append(firstTradingDate());
        builder.append(", lastTradingDate=").append(lastTradingDate());
        builder.append(", productId=").append(productId());
        Currency currency = currency();
        if (currency == null) {
            builder.append(", currency=").append(currencyRaw());
        }
        else {
            builder.append(", currency=").append(currency.name());
        }
        builder.append(", icebergMinValue=").append(icebergMinValue());
        builder.append(", lotSize=").append(lotSize());
        PriceExpressionType priceExpressionType = priceExpressionType();
        if (priceExpressionType == null) {
            builder.append(", priceExpressionType=").append(priceExpressionTypeRaw());
        }
        else {
            builder.append(", priceExpressionType=").append(priceExpressionType.name());
        }
        builder.append(", calendarId=").append(calendarId());
        builder.append(", marketStructureId=").append(marketStructureId());
        builder.append(", tickTableId=").append(tickTableId());
        builder.append(", referenceInstrumentId=").append(referenceInstrumentId());
        builder.append(", collarGroupId=").append(collarGroupId());
        builder.append(", tradingScheduleId=").append(tradingScheduleId());
        builder.append(", description=").append(description());
        builder.append(", mic=").append(mic());
        builder.append(", nominalValue=").append(nominalValue());
        NominalValueType nominalValueType = nominalValueType();
        if (nominalValueType == null) {
            builder.append(", nominalValueType=").append(nominalValueTypeRaw());
        }
        else {
            builder.append(", nominalValueType=").append(nominalValueType.name());
        }
        builder.append(", multiplier=").append(multiplier());
        builder.append(", strikePrice=").append(strikePrice());
        StrikePriceCurrency strikePriceCurrency = strikePriceCurrency();
        if (strikePriceCurrency == null) {
            builder.append(", strikePriceCurrency=").append(strikePriceCurrencyRaw());
        }
        else {
            builder.append(", strikePriceCurrency=").append(strikePriceCurrency.name());
        }
        builder.append(", productIdentification=").append(productIdentification());
        ProductIdentificationType productIdentificationType = productIdentificationType();
        if (productIdentificationType == null) {
            builder.append(", productIdentificationType=").append(productIdentificationTypeRaw());
        }
        else {
            builder.append(", productIdentificationType=").append(productIdentificationType.name());
        }
        builder.append(", settlementCalendarId=").append(settlementCalendarId());
        BondCouponType bondCouponType = bondCouponType();
        if (bondCouponType == null) {
            builder.append(", bondCouponType=").append(bondCouponTypeRaw());
        }
        else {
            builder.append(", bondCouponType=").append(bondCouponType.name());
        }
        builder.append(", preTradeCheckMinPrice=").append(preTradeCheckMinPrice());
        builder.append(", preTradeCheckMaxPrice=").append(preTradeCheckMaxPrice());
        builder.append(", preTradeCheckMinQuantity=").append(Long.toUnsignedString(preTradeCheckMinQuantity()));
        builder.append(", preTradeCheckMaxQuantity=").append(Long.toUnsignedString(preTradeCheckMaxQuantity()));
        builder.append(", preTradeCheckMaxValue=").append(preTradeCheckMaxValue());
        builder.append(", preTradeCheckMinValue=").append(preTradeCheckMinValue());
        builder.append(", liquidity=").append(liquidity());
        MarketModelType marketModelType = marketModelType();
        if (marketModelType == null) {
            builder.append(", marketModelType=").append(marketModelTypeRaw());
        }
        else {
            builder.append(", marketModelType=").append(marketModelType.name());
        }
        builder.append(", issuer=").append(issuer());
        IssuerRegCountry issuerRegCountry = issuerRegCountry();
        if (issuerRegCountry == null) {
            builder.append(", issuerRegCountry=").append(issuerRegCountryRaw());
        }
        else {
            builder.append(", issuerRegCountry=").append(issuerRegCountry.name());
        }
        builder.append(", underlyingInstrumentId=").append(underlyingInstrumentId());
        builder.append(", productCode=").append(productCode());
        builder.append(", cfi=").append(cfi());
        builder.append(", fisn=").append(fisn());
        builder.append(", issueSize=").append(Long.toUnsignedString(issueSize()));
        NominalCurrency nominalCurrency = nominalCurrency();
        if (nominalCurrency == null) {
            builder.append(", nominalCurrency=").append(nominalCurrencyRaw());
        }
        else {
            builder.append(", nominalCurrency=").append(nominalCurrency.name());
        }
        UsIndicator usIndicator = usIndicator();
        if (usIndicator == null) {
            builder.append(", usIndicator=").append(usIndicatorRaw());
        }
        else {
            builder.append(", usIndicator=").append(usIndicator.name());
        }
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", versionNumber=").append(versionNumber());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        ExerciseType exerciseType = exerciseType();
        if (exerciseType == null) {
            builder.append(", exerciseType=").append(exerciseTypeRaw());
        }
        else {
            builder.append(", exerciseType=").append(exerciseType.name());
        }
        builder.append(", productName=").append(productName());
        builder.append(", referencePrice=").append(referencePrice());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", initialPhaseId=").append(initialPhaseId());
        builder.append(", thresholdMax=").append(thresholdMax());
        builder.append(", thresholdMin=").append(thresholdMin());
        IsLeverage isLeverage = isLeverage();
        if (isLeverage == null) {
            builder.append(", isLeverage=").append(isLeverageRaw());
        }
        else {
            builder.append(", isLeverage=").append(isLeverage.name());
        }
        builder.append(", accruedInterestValue=").append(accruedInterestValue());
        builder.append(", kid=").append(kid());
        builder.append(", kidIssueDate=").append(kidIssueDate());
        builder.append(", valueAtRisk=").append(valueAtRisk());
        builder.append(", externalUnderlyingId=").append(externalUnderlyingId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
