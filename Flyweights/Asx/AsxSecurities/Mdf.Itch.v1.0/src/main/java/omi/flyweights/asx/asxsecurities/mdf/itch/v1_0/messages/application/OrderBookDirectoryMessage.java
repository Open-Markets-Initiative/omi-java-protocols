package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Deliverable;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.ExternallyPriceSourced;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.FinancialProduct;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.ForeignOwnershipRestriction;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.OptionStyle;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.OptionType;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.PriceUnit;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Primary;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Status;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.TestOrderBook;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Tradable;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.TextView;

/**
 * Represents the OrderBookDirectoryMessage message from the Mdf protocol.
 *
 * <p>
 * Disseminated at the start of each trading day for all active securities, including halted securities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 366;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 9;

    /**
     * Where {@link #longName()} starts, from the message's start.
     */
    public static final int LONG_NAME_OFFSET = 41;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 73;

    /**
     * Where {@link #assetName()} starts, from the message's start.
     */
    public static final int ASSET_NAME_OFFSET = 85;

    /**
     * Where {@link #financialProduct()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_OFFSET = 117;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 118;

    /**
     * Where {@link #numberOfDecimalsInPrice()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_PRICE_OFFSET = 121;

    /**
     * Where {@link #numberOfDecimalsInNominalValue()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET = 123;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 125;

    /**
     * Where {@link #nominalValue()} starts, from the message's start.
     */
    public static final int NOMINAL_VALUE_OFFSET = 129;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 137;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 138;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 142;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 150;

    /**
     * Where {@link #numberOfDecimalsInStrikePrice()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_STRIKE_PRICE_OFFSET = 154;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 156;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 157;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 161;

    /**
     * Where {@link #numberOfDecimalsIn()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_OFFSET = 165;

    /**
     * Where {@link #sectorCode()} starts, from the message's start.
     */
    public static final int SECTOR_CODE_OFFSET = 167;

    /**
     * Where {@link #numberOfTradableEquities()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADABLE_EQUITIES_OFFSET = 171;

    /**
     * Where {@link #numberOfOutstandingEquities()} starts, from the message's start.
     */
    public static final int NUMBER_OF_OUTSTANDING_EQUITIES_OFFSET = 179;

    /**
     * Where {@link #lastTradedDate()} starts, from the message's start.
     */
    public static final int LAST_TRADED_DATE_OFFSET = 187;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 191;

    /**
     * Where {@link #multiplier()} starts, from the message's start.
     */
    public static final int MULTIPLIER_OFFSET = 199;

    /**
     * Where {@link #decimalsInMultiplier()} starts, from the message's start.
     */
    public static final int DECIMALS_IN_MULTIPLIER_OFFSET = 207;

    /**
     * Where {@link #minOrderQuantity()} starts, from the message's start.
     */
    public static final int MIN_ORDER_QUANTITY_OFFSET = 209;

    /**
     * Where {@link #maxOrderQuantity()} starts, from the message's start.
     */
    public static final int MAX_ORDER_QUANTITY_OFFSET = 217;

    /**
     * Where {@link #numberOfSettlementDays()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SETTLEMENT_DAYS_OFFSET = 225;

    /**
     * Where {@link #primary()} starts, from the message's start.
     */
    public static final int PRIMARY_OFFSET = 229;

    /**
     * Where {@link #testOrderBook()} starts, from the message's start.
     */
    public static final int TEST_ORDER_BOOK_OFFSET = 230;

    /**
     * Where {@link #aliasName()} starts, from the message's start.
     */
    public static final int ALIAS_NAME_OFFSET = 231;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 263;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 267;

    /**
     * Where {@link #externallyPriceSourced()} starts, from the message's start.
     */
    public static final int EXTERNALLY_PRICE_SOURCED_OFFSET = 268;

    /**
     * Where {@link #deliverable()} starts, from the message's start.
     */
    public static final int DELIVERABLE_OFFSET = 269;

    /**
     * Where {@link #priceUnit()} starts, from the message's start.
     */
    public static final int PRICE_UNIT_OFFSET = 270;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 271;

    /**
     * Where {@link #foreignOwnershipRestriction()} starts, from the message's start.
     */
    public static final int FOREIGN_OWNERSHIP_RESTRICTION_OFFSET = 303;

    /**
     * Where {@link #lastTradingTime()} starts, from the message's start.
     */
    public static final int LAST_TRADING_TIME_OFFSET = 304;

    /**
     * Where {@link #optionStyle()} starts, from the message's start.
     */
    public static final int OPTION_STYLE_OFFSET = 310;

    /**
     * Where {@link #minimumValueForInitialTradeReport()} starts, from the message's start.
     */
    public static final int MINIMUM_VALUE_FOR_INITIAL_TRADE_REPORT_OFFSET = 311;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 319;

    /**
     * Where {@link #upperLevelSeries()} starts, from the message's start.
     */
    public static final int UPPER_LEVEL_SERIES_OFFSET = 325;

    /**
     * Where {@link #upperSeriesLevelOrderBookId()} starts, from the message's start.
     */
    public static final int UPPER_SERIES_LEVEL_ORDER_BOOK_ID_OFFSET = 357;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 361;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 365;

    private final TextView symbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView longNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView assetNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView sectorCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView aliasNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(32, (byte) ' ', false, true);

    private final TextView lastTradingTimeView = new TextView(6, (byte) ' ', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) ' ', false, true);

    private final TextView upperLevelSeriesView = new TextView(32, (byte) ' ', false, true);

    private final TextView instrumentTypeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookDirectoryMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Is always zero
     *
     * @return the value
     */
    public short partitionId() {
        return (short) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * Orderbook symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Human-readable long name of orderbook
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longName() {
        return longNameView.wrap(buffer, offset + LONG_NAME_OFFSET);
    }

    /**
     * ISIN code identifying security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Is currently always set to N/A
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView assetName() {
        return assetNameView.wrap(buffer, offset + ASSET_NAME_OFFSET);
    }

    /**
     * Financial product
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Financial product
     *
     * @return the value as it was sent
     */
    public short financialProductRaw() {
        return (short) (buffer.getByte(offset + FINANCIAL_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * Trading currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Trading currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * This value defines the number of decimals used in price for this order book.
     *
     * @return the value
     */
    public int numberOfDecimalsInPrice() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * This value defines the number of decimals in Nominal Value.
     *
     * @return the value
     */
    public int numberOfDecimalsInNominalValue() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the quantity that represents a round lot for the issue.
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nominal value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nominalValue() {
        return Codec.getLongBE(buffer, offset + NOMINAL_VALUE_OFFSET);
    }

    /**
     * Number of legs. Only applicable for combination instruments
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * ID of the Underlying instrument (Underlying Order Book ID)
     *
     * @return the value
     */
    public long commodityCode() {
        return Codec.getIntBE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Only applicable for derivative instruments
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Date of expiration. 0 for instruments that do not have an Expiration date
     *
     * @return the value
     */
    public long expirationDate() {
        return Codec.getIntBE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This value defines the number of decimals used in Strike Price for this order book.
     *
     * @return the value
     */
    public int numberOfDecimalsInStrikePrice() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_STRIKE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Option type
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Option type
     *
     * @return the value as it was sent
     */
    public short optionTypeRaw() {
        return (short) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Market ID
     *
     * @return the value
     */
    public long marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exchange code
     *
     * @return the value
     */
    public long exchangeId() {
        return Codec.getIntBE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Currently not in use
     *
     * @return the value
     */
    public int numberOfDecimalsIn() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_OFFSET) & 0xFFFF;
    }

    /**
     * Sector Code (Currently set to N/A)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sectorCode() {
        return sectorCodeView.wrap(buffer, offset + SECTOR_CODE_OFFSET);
    }

    /**
     * Sector Code (Currently set to N/A)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sectorCodeRaw() {
        return (Codec.getIntBE(buffer, offset + SECTOR_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The number of shares/equities held by all shareholders (Currently set to 0)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long numberOfTradableEquities() {
        return Codec.getLongBE(buffer, offset + NUMBER_OF_TRADABLE_EQUITIES_OFFSET);
    }

    /**
     * The number of shares/equities available for trading at the exchange, also called floating shares (Currently set to 0).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long numberOfOutstandingEquities() {
        return Codec.getLongBE(buffer, offset + NUMBER_OF_OUTSTANDING_EQUITIES_OFFSET);
    }

    /**
     * This is the last date the asset can be traded.
     *
     * @return the value
     */
    public long lastTradedDate() {
        return Codec.getIntBE(buffer, offset + LAST_TRADED_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of Underlying Assets one unit of the derivatives contract is based on.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long contractMultiplier() {
        return Codec.getLongBE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * Specifies the ratio or multiply factor used to convert from contracts to shares.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long multiplier() {
        return Codec.getLongBE(buffer, offset + MULTIPLIER_OFFSET);
    }

    /**
     * The number of decimals used for Multiplier or Contract Multiplier.
     *
     * @return the value
     */
    public int decimalsInMultiplier() {
        return Codec.getShortBE(buffer, offset + DECIMALS_IN_MULTIPLIER_OFFSET) & 0xFFFF;
    }

    /**
     * For ASX this will be set to 1
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minOrderQuantity() {
        return Codec.getLongBE(buffer, offset + MIN_ORDER_QUANTITY_OFFSET);
    }

    /**
     * For ASX this is the Max value for the field
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxOrderQuantity() {
        return Codec.getLongBE(buffer, offset + MAX_ORDER_QUANTITY_OFFSET);
    }

    /**
     * The number of settlement days applicable for trades in this order book
     *
     * @return the value
     */
    public long numberOfSettlementDays() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_SETTLEMENT_DAYS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Primary Order Book
     *
     * @return the value, or null when the protocol declares none for {@link #primaryRaw()}
     */
    public Primary primary() {
        return Primary.get(primaryRaw());
    }

    /**
     * Primary Order Book
     *
     * @return the value as it was sent
     */
    public short primaryRaw() {
        return (short) (buffer.getByte(offset + PRIMARY_OFFSET) & 0xFF);
    }

    /**
     * Test Order Book
     *
     * @return the value, or null when the protocol declares none for {@link #testOrderBookRaw()}
     */
    public TestOrderBook testOrderBook() {
        return TestOrderBook.get(testOrderBookRaw());
    }

    /**
     * Test Order Book
     *
     * @return the value as it was sent
     */
    public short testOrderBookRaw() {
        return (short) (buffer.getByte(offset + TEST_ORDER_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Alias name of orderbook. The Square Bracket Value from the LongName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aliasName() {
        return aliasNameView.wrap(buffer, offset + ALIAS_NAME_OFFSET);
    }

    /**
     * The settlement date
     *
     * @return the value
     */
    public long settlementDate() {
        return Codec.getIntBE(buffer, offset + SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tradable
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Tradable
     *
     * @return the value as it was sent
     */
    public short tradableRaw() {
        return (short) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the Item is externally priced
     *
     * @return the value, or null when the protocol declares none for {@link #externallyPriceSourcedRaw()}
     */
    public ExternallyPriceSourced externallyPriceSourced() {
        return ExternallyPriceSourced.get(externallyPriceSourcedRaw());
    }

    /**
     * Indicates if the Item is externally priced
     *
     * @return the value as it was sent
     */
    public short externallyPriceSourcedRaw() {
        return (short) (buffer.getByte(offset + EXTERNALLY_PRICE_SOURCED_OFFSET) & 0xFF);
    }

    /**
     * Defines if a series can be delivered or not (cash settlement)
     *
     * @return the value, or null when the protocol declares none for {@link #deliverableRaw()}
     */
    public Deliverable deliverable() {
        return Deliverable.get(deliverableRaw());
    }

    /**
     * Defines if a series can be delivered or not (cash settlement)
     *
     * @return the value as it was sent
     */
    public short deliverableRaw() {
        return (short) (buffer.getByte(offset + DELIVERABLE_OFFSET) & 0xFF);
    }

    /**
     * Price unit
     *
     * @return the value, or null when the protocol declares none for {@link #priceUnitRaw()}
     */
    public PriceUnit priceUnit() {
        return PriceUnit.get(priceUnitRaw());
    }

    /**
     * Price unit
     *
     * @return the value as it was sent
     */
    public short priceUnitRaw() {
        return (short) (buffer.getByte(offset + PRICE_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Issuer of underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Foreign ownership restriction. Incorporated outside country.
     *
     * @return the value, or null when the protocol declares none for {@link #foreignOwnershipRestrictionRaw()}
     */
    public ForeignOwnershipRestriction foreignOwnershipRestriction() {
        return ForeignOwnershipRestriction.get(foreignOwnershipRestrictionRaw());
    }

    /**
     * Foreign ownership restriction. Incorporated outside country.
     *
     * @return the value as it was sent
     */
    public short foreignOwnershipRestrictionRaw() {
        return (short) (buffer.getByte(offset + FOREIGN_OWNERSHIP_RESTRICTION_OFFSET) & 0xFF);
    }

    /**
     * Used in conjunction with Last Traded Date. Set to null if no Last Trading time
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastTradingTime() {
        return lastTradingTimeView.wrap(buffer, offset + LAST_TRADING_TIME_OFFSET);
    }

    /**
     * Used in conjunction with Last Traded Date. Set to null if no Last Trading time
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long lastTradingTimeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + LAST_TRADING_TIME_OFFSET);
    }

    /**
     * The Execution Style
     *
     * @return the value, or null when the protocol declares none for {@link #optionStyleRaw()}
     */
    public OptionStyle optionStyle() {
        return OptionStyle.get(optionStyleRaw());
    }

    /**
     * The Execution Style
     *
     * @return the value as it was sent
     */
    public short optionStyleRaw() {
        return (short) (buffer.getByte(offset + OPTION_STYLE_OFFSET) & 0xFF);
    }

    /**
     * The required minimum trade value for initial trade reports.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minimumValueForInitialTradeReport() {
        return Codec.getLongBE(buffer, offset + MINIMUM_VALUE_FOR_INITIAL_TRADE_REPORT_OFFSET);
    }

    /**
     * Currently it is set to blank. 6 Letter Code in line with the ISO Standard for Classification of Financial Instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * Currently it is set to blank. 6 Letter Code in line with the ISO Standard for Classification of Financial Instruments.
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
     * The Upper-Level series. Only populated for instruments that have an Underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperLevelSeries() {
        return upperLevelSeriesView.wrap(buffer, offset + UPPER_LEVEL_SERIES_OFFSET);
    }

    /**
     * The Order Book ID of the Upper-Level series. Zero otherwise.
     *
     * @return the value
     */
    public long upperSeriesLevelOrderBookId() {
        return Codec.getIntBE(buffer, offset + UPPER_SERIES_LEVEL_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The four-letter instrument Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentType() {
        return instrumentTypeView.wrap(buffer, offset + INSTRUMENT_TYPE_OFFSET);
    }

    /**
     * The four-letter instrument Type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Status of the Instrument
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Status of the Instrument
     *
     * @return the value as it was sent
     */
    public char statusRaw() {
        return (char) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", partitionId=").append(partitionId());
        builder.append(", symbol=").append(symbol());
        builder.append(", longName=").append(longName());
        builder.append(", isin=").append(isin());
        builder.append(", assetName=").append(assetName());
        FinancialProduct financialProduct = financialProduct();
        if (financialProduct == null) {
            builder.append(", financialProduct=").append(financialProductRaw());
        }
        else {
            builder.append(", financialProduct=").append(financialProduct.name());
        }
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", numberOfDecimalsInPrice=").append(numberOfDecimalsInPrice());
        builder.append(", numberOfDecimalsInNominalValue=").append(numberOfDecimalsInNominalValue());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", nominalValue=").append(Long.toUnsignedString(nominalValue()));
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", commodityCode=").append(commodityCode());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", expirationDate=").append(expirationDate());
        builder.append(", numberOfDecimalsInStrikePrice=").append(numberOfDecimalsInStrikePrice());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", marketId=").append(marketId());
        builder.append(", exchangeId=").append(exchangeId());
        builder.append(", numberOfDecimalsIn=").append(numberOfDecimalsIn());
        builder.append(", sectorCode=").append(sectorCode());
        builder.append(", numberOfTradableEquities=").append(Long.toUnsignedString(numberOfTradableEquities()));
        builder.append(", numberOfOutstandingEquities=").append(Long.toUnsignedString(numberOfOutstandingEquities()));
        builder.append(", lastTradedDate=").append(lastTradedDate());
        builder.append(", contractMultiplier=").append(Long.toUnsignedString(contractMultiplier()));
        builder.append(", multiplier=").append(Long.toUnsignedString(multiplier()));
        builder.append(", decimalsInMultiplier=").append(decimalsInMultiplier());
        builder.append(", minOrderQuantity=").append(Long.toUnsignedString(minOrderQuantity()));
        builder.append(", maxOrderQuantity=").append(Long.toUnsignedString(maxOrderQuantity()));
        builder.append(", numberOfSettlementDays=").append(numberOfSettlementDays());
        Primary primary = primary();
        if (primary == null) {
            builder.append(", primary=").append(primaryRaw());
        }
        else {
            builder.append(", primary=").append(primary.name());
        }
        TestOrderBook testOrderBook = testOrderBook();
        if (testOrderBook == null) {
            builder.append(", testOrderBook=").append(testOrderBookRaw());
        }
        else {
            builder.append(", testOrderBook=").append(testOrderBook.name());
        }
        builder.append(", aliasName=").append(aliasName());
        builder.append(", settlementDate=").append(settlementDate());
        Tradable tradable = tradable();
        if (tradable == null) {
            builder.append(", tradable=").append(tradableRaw());
        }
        else {
            builder.append(", tradable=").append(tradable.name());
        }
        ExternallyPriceSourced externallyPriceSourced = externallyPriceSourced();
        if (externallyPriceSourced == null) {
            builder.append(", externallyPriceSourced=").append(externallyPriceSourcedRaw());
        }
        else {
            builder.append(", externallyPriceSourced=").append(externallyPriceSourced.name());
        }
        Deliverable deliverable = deliverable();
        if (deliverable == null) {
            builder.append(", deliverable=").append(deliverableRaw());
        }
        else {
            builder.append(", deliverable=").append(deliverable.name());
        }
        PriceUnit priceUnit = priceUnit();
        if (priceUnit == null) {
            builder.append(", priceUnit=").append(priceUnitRaw());
        }
        else {
            builder.append(", priceUnit=").append(priceUnit.name());
        }
        builder.append(", issuer=").append(issuer());
        ForeignOwnershipRestriction foreignOwnershipRestriction = foreignOwnershipRestriction();
        if (foreignOwnershipRestriction == null) {
            builder.append(", foreignOwnershipRestriction=").append(foreignOwnershipRestrictionRaw());
        }
        else {
            builder.append(", foreignOwnershipRestriction=").append(foreignOwnershipRestriction.name());
        }
        builder.append(", lastTradingTime=").append(lastTradingTime());
        OptionStyle optionStyle = optionStyle();
        if (optionStyle == null) {
            builder.append(", optionStyle=").append(optionStyleRaw());
        }
        else {
            builder.append(", optionStyle=").append(optionStyle.name());
        }
        builder.append(", minimumValueForInitialTradeReport=").append(Long.toUnsignedString(minimumValueForInitialTradeReport()));
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", upperLevelSeries=").append(upperLevelSeries());
        builder.append(", upperSeriesLevelOrderBookId=").append(upperSeriesLevelOrderBookId());
        builder.append(", instrumentType=").append(instrumentType());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
