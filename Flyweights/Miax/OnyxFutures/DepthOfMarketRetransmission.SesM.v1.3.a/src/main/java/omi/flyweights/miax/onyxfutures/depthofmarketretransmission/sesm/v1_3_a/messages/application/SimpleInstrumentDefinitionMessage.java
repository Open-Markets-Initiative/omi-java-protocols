package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.messages.application;

import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.Currency;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.InstrumentIdSource;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.InstrumentListingStatus;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.InstrumentType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.MatchAlgorithm;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.OptionExpirationType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.OptionStrikeCurrency;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.OptionType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.SettlementCurrency;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.SettlementPriceTypeCalcMethod;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.TradingCollarVariationType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.UnderlyingAssetType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Codec;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Message;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.TextView;

/**
 * Represents the SimpleInstrumentDefinitionMessage message from the DepthOfMarketRetransmission protocol.
 *
 * <p>
 * Simple Instrument Definition
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Instrument Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 138;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #underlyingAssetType()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_TYPE_OFFSET = 12;

    /**
     * Where {@link #underlyingAssetAlphanumeric()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_ALPHANUMERIC_OFFSET = 13;

    /**
     * Where {@link #productGroupCodeAlphanumeric()} starts, from the message's start.
     */
    public static final int PRODUCT_GROUP_CODE_ALPHANUMERIC_OFFSET = 17;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 23;

    /**
     * Where {@link #instrumentIdSource()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_SOURCE_OFFSET = 27;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 28;

    /**
     * Where {@link #instrumentListingStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_LISTING_STATUS_OFFSET = 29;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 33;

    /**
     * Where {@link #settlementCurrency()} starts, from the message's start.
     */
    public static final int SETTLEMENT_CURRENCY_OFFSET = 34;

    /**
     * Where {@link #matchAlgorithm()} starts, from the message's start.
     */
    public static final int MATCH_ALGORITHM_OFFSET = 35;

    /**
     * Where {@link #minimumSize()} starts, from the message's start.
     */
    public static final int MINIMUM_SIZE_OFFSET = 36;

    /**
     * Where {@link #maximumSize()} starts, from the message's start.
     */
    public static final int MAXIMUM_SIZE_OFFSET = 40;

    /**
     * Where {@link #tick()} starts, from the message's start.
     */
    public static final int TICK_OFFSET = 44;

    /**
     * The decimal places of {@link #tick()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_DECIMALS = 9;

    /**
     * Where {@link #unitOfMeasure()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_OFFSET = 52;

    /**
     * Where {@link #unitOfMeasureQuantity()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_QUANTITY_OFFSET = 57;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 61;

    /**
     * The decimal places of {@link #settlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #settlementPriceTypeCalcMethod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_TYPE_CALC_METHOD_OFFSET = 69;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 70;

    /**
     * Where {@link #openInterestQuantity()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_QUANTITY_OFFSET = 74;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 78;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 86;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #tradingCollarVariationType()} starts, from the message's start.
     */
    public static final int TRADING_COLLAR_VARIATION_TYPE_OFFSET = 94;

    /**
     * Where {@link #tradingCollarVariation()} starts, from the message's start.
     */
    public static final int TRADING_COLLAR_VARIATION_OFFSET = 95;

    /**
     * The decimal places of {@link #tradingCollarVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADING_COLLAR_VARIATION_DECIMALS = 9;

    /**
     * Where {@link #contractDate()} starts, from the message's start.
     */
    public static final int CONTRACT_DATE_OFFSET = 103;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 107;

    /**
     * Where {@link #valuationDate()} starts, from the message's start.
     */
    public static final int VALUATION_DATE_OFFSET = 109;

    /**
     * Where {@link #firstTradeDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADE_DATE_OFFSET = 111;

    /**
     * Where {@link #lastTradeDate()} starts, from the message's start.
     */
    public static final int LAST_TRADE_DATE_OFFSET = 113;

    /**
     * Where {@link #firstNoticeDate()} starts, from the message's start.
     */
    public static final int FIRST_NOTICE_DATE_OFFSET = 115;

    /**
     * Where {@link #lastNoticeDate()} starts, from the message's start.
     */
    public static final int LAST_NOTICE_DATE_OFFSET = 117;

    /**
     * Where {@link #firstDeliveryDate()} starts, from the message's start.
     */
    public static final int FIRST_DELIVERY_DATE_OFFSET = 119;

    /**
     * Where {@link #lastDeliveryDate()} starts, from the message's start.
     */
    public static final int LAST_DELIVERY_DATE_OFFSET = 121;

    /**
     * Where {@link #optionStrikePrice()} starts, from the message's start.
     */
    public static final int OPTION_STRIKE_PRICE_OFFSET = 123;

    /**
     * The decimal places of {@link #optionStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPTION_STRIKE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #optionStrikeCurrency()} starts, from the message's start.
     */
    public static final int OPTION_STRIKE_CURRENCY_OFFSET = 131;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 132;

    /**
     * Where {@link #optionExpirationType()} starts, from the message's start.
     */
    public static final int OPTION_EXPIRATION_TYPE_OFFSET = 133;

    /**
     * Where {@link #underlyingFutureInstrumentId()} starts, from the message's start.
     */
    public static final int UNDERLYING_FUTURE_INSTRUMENT_ID_OFFSET = 134;

    private final TextView underlyingAssetAlphanumericView = new TextView(4, (byte) ' ', false, true);

    private final TextView productGroupCodeAlphanumericView = new TextView(6, (byte) ' ', false, true);

    private final TextView exchangeView = new TextView(4, (byte) ' ', false, true);

    private final TextView unitOfMeasureView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleInstrumentDefinitionMessage() {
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
     * Matching Engine time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Unique numeric ID assigned by MIAX Futures Onyx for a Simple instrument and is permanent for the life of a Simple instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying Asset Type of this instrument:
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingAssetTypeRaw()}
     */
    public UnderlyingAssetType underlyingAssetType() {
        return UnderlyingAssetType.get(underlyingAssetTypeRaw());
    }

    /**
     * Underlying Asset Type of this instrument:
     *
     * @return the value as it was sent
     */
    public char underlyingAssetTypeRaw() {
        return (char) (buffer.getByte(offset + UNDERLYING_ASSET_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Underlying Asset Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetAlphanumeric() {
        return underlyingAssetAlphanumericView.wrap(buffer, offset + UNDERLYING_ASSET_ALPHANUMERIC_OFFSET);
    }

    /**
     * Underlying Asset Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingAssetAlphanumericRaw() {
        return (Codec.getIntBE(buffer, offset + UNDERLYING_ASSET_ALPHANUMERIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Product Group Code: e.g.: MWE for Hard Red Spring Wheat Standard Deliverable (5000 Bushels)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productGroupCodeAlphanumeric() {
        return productGroupCodeAlphanumericView.wrap(buffer, offset + PRODUCT_GROUP_CODE_ALPHANUMERIC_OFFSET);
    }

    /**
     * Product Group Code: e.g.: MWE for Hard Red Spring Wheat Standard Deliverable (5000 Bushels)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productGroupCodeAlphanumericRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRODUCT_GROUP_CODE_ALPHANUMERIC_OFFSET);
    }

    /**
     * Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchange() {
        return exchangeView.wrap(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeRaw() {
        return (Codec.getIntBE(buffer, offset + EXCHANGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether the Instrument ID has been assigned by the exchange or from an external industry source
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentIdSourceRaw()}
     */
    public InstrumentIdSource instrumentIdSource() {
        return InstrumentIdSource.get(instrumentIdSourceRaw());
    }

    /**
     * Indicates whether the Instrument ID has been assigned by the exchange or from an external industry source
     *
     * @return the value as it was sent
     */
    public char instrumentIdSourceRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Instrument Type
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Instrument Type
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument Listing Status
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentListingStatusRaw()}
     */
    public InstrumentListingStatus instrumentListingStatus() {
        return InstrumentListingStatus.get(instrumentListingStatusRaw());
    }

    /**
     * Instrument Listing Status
     *
     * @return the value as it was sent
     */
    public char instrumentListingStatusRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_LISTING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The currency in which all Futures Instruments of the Futures Product will trade
     *
     * @return the value, or null when the protocol declares none for {@link #currencyRaw()}
     */
    public Currency currency() {
        return Currency.get(currencyRaw());
    }

    /**
     * The currency in which all Futures Instruments of the Futures Product will trade
     *
     * @return the value as it was sent
     */
    public char currencyRaw() {
        return (char) (buffer.getByte(offset + CURRENCY_OFFSET) & 0xFF);
    }

    /**
     * The Currency in which the Product settles
     *
     * @return the value, or null when the protocol declares none for {@link #settlementCurrencyRaw()}
     */
    public SettlementCurrency settlementCurrency() {
        return SettlementCurrency.get(settlementCurrencyRaw());
    }

    /**
     * The Currency in which the Product settles
     *
     * @return the value as it was sent
     */
    public char settlementCurrencyRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_CURRENCY_OFFSET) & 0xFF);
    }

    /**
     * The allocation model used by the MIAX Futures Onyx Trading Platform for the Product
     *
     * @return the value, or null when the protocol declares none for {@link #matchAlgorithmRaw()}
     */
    public MatchAlgorithm matchAlgorithm() {
        return MatchAlgorithm.get(matchAlgorithmRaw());
    }

    /**
     * The allocation model used by the MIAX Futures Onyx Trading Platform for the Product
     *
     * @return the value as it was sent
     */
    public char matchAlgorithmRaw() {
        return (char) (buffer.getByte(offset + MATCH_ALGORITHM_OFFSET) & 0xFF);
    }

    /**
     * Minimum Order Size
     *
     * @return the value
     */
    public long minimumSize() {
        return Codec.getIntLE(buffer, offset + MINIMUM_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Maximum Order Size
     *
     * @return the value
     */
    public long maximumSize() {
        return Codec.getIntLE(buffer, offset + MAXIMUM_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Entry Price Tick of the Product
     *
     * @return the raw integer, the value times ten to the power of TICK_DECIMALS
     */
    public long tick() {
        return Codec.getLongLE(buffer, offset + TICK_OFFSET);
    }

    /**
     * Individual unit of the Deliverable of the Underlying Asset associated with the Futures Contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView unitOfMeasure() {
        return unitOfMeasureView.wrap(buffer, offset + UNIT_OF_MEASURE_OFFSET);
    }

    /**
     * Individual unit of the Deliverable of the Underlying Asset associated with the Futures Contract
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long unitOfMeasureRaw() {
        return Codec.getUnsigned5BE(buffer, offset + UNIT_OF_MEASURE_OFFSET);
    }

    /**
     * The quantity of the Underlying Asset that is required for the Deliverable associated with the Futures Contract
     *
     * @return the value
     */
    public long unitOfMeasureQuantity() {
        return Codec.getIntLE(buffer, offset + UNIT_OF_MEASURE_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The previous day
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_DECIMALS
     */
    public long settlementPrice() {
        return Codec.getLongLE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Actual or Theoretical Settlement Price Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #settlementPriceTypeCalcMethodRaw()}
     */
    public SettlementPriceTypeCalcMethod settlementPriceTypeCalcMethod() {
        return SettlementPriceTypeCalcMethod.get(settlementPriceTypeCalcMethodRaw());
    }

    /**
     * Actual or Theoretical Settlement Price Indicator
     *
     * @return the value as it was sent
     */
    public char settlementPriceTypeCalcMethodRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_PRICE_TYPE_CALC_METHOD_OFFSET) & 0xFF);
    }

    /**
     * The aggregate amount of volume that has traded from the prior Trading Day
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getIntLE(buffer, offset + TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The amount of aggregate open contracts in a Simple Instrument
     *
     * @return the value
     */
    public long openInterestQuantity() {
        return Codec.getIntLE(buffer, offset + OPEN_INTEREST_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Upper Band of the Daily Trading Limit of a Futures Product
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * The Lower Band of the Daily Trading Limit of a Futures Product
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * Trading Collar Variation Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCollarVariationTypeRaw()}
     */
    public TradingCollarVariationType tradingCollarVariationType() {
        return TradingCollarVariationType.get(tradingCollarVariationTypeRaw());
    }

    /**
     * Trading Collar Variation Type
     *
     * @return the value as it was sent
     */
    public char tradingCollarVariationTypeRaw() {
        return (char) (buffer.getByte(offset + TRADING_COLLAR_VARIATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The Dollar Value or Percentage Value used in the calculation of the Trading Collar
     *
     * @return the raw integer, the value times ten to the power of TRADING_COLLAR_VARIATION_DECIMALS
     */
    public long tradingCollarVariation() {
        return Codec.getLongLE(buffer, offset + TRADING_COLLAR_VARIATION_OFFSET);
    }

    /**
     * The Contract Date will be assigned to each Simple Instrument
     *
     * @return the value
     */
    public long contractDate() {
        return Codec.getIntLE(buffer, offset + CONTRACT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Maturity Date is the expiration date of a Simple Instrument
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getShortLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * The date that the Final Settlement Price will be calculated for purposes of Simple Instrument expiration
     *
     * @return the value
     */
    public int valuationDate() {
        return Codec.getShortLE(buffer, offset + VALUATION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * First Trade Date will be the Trading Date that the Simple Instrument is initially made available for Trading on MIAX Futures Onyx
     *
     * @return the value
     */
    public int firstTradeDate() {
        return Codec.getShortLE(buffer, offset + FIRST_TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Last Trade Date will be the Maturity Date of the Simple Instrument
     *
     * @return the value
     */
    public int lastTradeDate() {
        return Codec.getShortLE(buffer, offset + LAST_TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Last business date of the month preceding the month of the Maturity Date of the Simple Instrument
     *
     * @return the value
     */
    public int firstNoticeDate() {
        return Codec.getShortLE(buffer, offset + FIRST_NOTICE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Last Notice Date will be the business day preceding the Last Delivery Date of the Simple Instrument
     *
     * @return the value
     */
    public int lastNoticeDate() {
        return Codec.getShortLE(buffer, offset + LAST_NOTICE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * First Delivery Date will be the first business day of the month of the Maturity Date of the Simple Instrument
     *
     * @return the value
     */
    public int firstDeliveryDate() {
        return Codec.getShortLE(buffer, offset + FIRST_DELIVERY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Last Delivery Date will be the seventh business day following the Last Trading Date of the Simple Instrument
     *
     * @return the value
     */
    public int lastDeliveryDate() {
        return Codec.getShortLE(buffer, offset + LAST_DELIVERY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * NULL when Instrument Type not equal to
     *
     * @return the raw integer, the value times ten to the power of OPTION_STRIKE_PRICE_DECIMALS
     */
    public long optionStrikePrice() {
        return Codec.getLongLE(buffer, offset + OPTION_STRIKE_PRICE_OFFSET);
    }

    /**
     * Option Strike Currency
     *
     * @return the value, or null when the protocol declares none for {@link #optionStrikeCurrencyRaw()}
     */
    public OptionStrikeCurrency optionStrikeCurrency() {
        return OptionStrikeCurrency.get(optionStrikeCurrencyRaw());
    }

    /**
     * Option Strike Currency
     *
     * @return the value as it was sent
     */
    public char optionStrikeCurrencyRaw() {
        return (char) (buffer.getByte(offset + OPTION_STRIKE_CURRENCY_OFFSET) & 0xFF);
    }

    /**
     * Option Type
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Option Type
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Option Expiration Type
     *
     * @return the value, or null when the protocol declares none for {@link #optionExpirationTypeRaw()}
     */
    public OptionExpirationType optionExpirationType() {
        return OptionExpirationType.get(optionExpirationTypeRaw());
    }

    /**
     * Option Expiration Type
     *
     * @return the value as it was sent
     */
    public char optionExpirationTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_EXPIRATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The Instrument ID of the Futures Instrument that is the Underlying Asset of the Options on Futures , TAS, or BTIC, Instrument Value of 0 when Instrument Type is
     *
     * @return the value
     */
    public long underlyingFutureInstrumentId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_FUTURE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrumentId=").append(instrumentId());
        UnderlyingAssetType underlyingAssetType = underlyingAssetType();
        if (underlyingAssetType == null) {
            builder.append(", underlyingAssetType=").append(underlyingAssetTypeRaw());
        }
        else {
            builder.append(", underlyingAssetType=").append(underlyingAssetType.name());
        }
        builder.append(", underlyingAssetAlphanumeric=").append(underlyingAssetAlphanumeric());
        builder.append(", productGroupCodeAlphanumeric=").append(productGroupCodeAlphanumeric());
        builder.append(", exchange=").append(exchange());
        InstrumentIdSource instrumentIdSource = instrumentIdSource();
        if (instrumentIdSource == null) {
            builder.append(", instrumentIdSource=").append(instrumentIdSourceRaw());
        }
        else {
            builder.append(", instrumentIdSource=").append(instrumentIdSource.name());
        }
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        InstrumentListingStatus instrumentListingStatus = instrumentListingStatus();
        if (instrumentListingStatus == null) {
            builder.append(", instrumentListingStatus=").append(instrumentListingStatusRaw());
        }
        else {
            builder.append(", instrumentListingStatus=").append(instrumentListingStatus.name());
        }
        Currency currency = currency();
        if (currency == null) {
            builder.append(", currency=").append(currencyRaw());
        }
        else {
            builder.append(", currency=").append(currency.name());
        }
        SettlementCurrency settlementCurrency = settlementCurrency();
        if (settlementCurrency == null) {
            builder.append(", settlementCurrency=").append(settlementCurrencyRaw());
        }
        else {
            builder.append(", settlementCurrency=").append(settlementCurrency.name());
        }
        MatchAlgorithm matchAlgorithm = matchAlgorithm();
        if (matchAlgorithm == null) {
            builder.append(", matchAlgorithm=").append(matchAlgorithmRaw());
        }
        else {
            builder.append(", matchAlgorithm=").append(matchAlgorithm.name());
        }
        builder.append(", minimumSize=").append(minimumSize());
        builder.append(", maximumSize=").append(maximumSize());
        builder.append(", tick=").append(tick());
        builder.append(", unitOfMeasure=").append(unitOfMeasure());
        builder.append(", unitOfMeasureQuantity=").append(unitOfMeasureQuantity());
        builder.append(", settlementPrice=").append(settlementPrice());
        SettlementPriceTypeCalcMethod settlementPriceTypeCalcMethod = settlementPriceTypeCalcMethod();
        if (settlementPriceTypeCalcMethod == null) {
            builder.append(", settlementPriceTypeCalcMethod=").append(settlementPriceTypeCalcMethodRaw());
        }
        else {
            builder.append(", settlementPriceTypeCalcMethod=").append(settlementPriceTypeCalcMethod.name());
        }
        builder.append(", totalVolume=").append(totalVolume());
        builder.append(", openInterestQuantity=").append(openInterestQuantity());
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        TradingCollarVariationType tradingCollarVariationType = tradingCollarVariationType();
        if (tradingCollarVariationType == null) {
            builder.append(", tradingCollarVariationType=").append(tradingCollarVariationTypeRaw());
        }
        else {
            builder.append(", tradingCollarVariationType=").append(tradingCollarVariationType.name());
        }
        builder.append(", tradingCollarVariation=").append(tradingCollarVariation());
        builder.append(", contractDate=").append(contractDate());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", valuationDate=").append(valuationDate());
        builder.append(", firstTradeDate=").append(firstTradeDate());
        builder.append(", lastTradeDate=").append(lastTradeDate());
        builder.append(", firstNoticeDate=").append(firstNoticeDate());
        builder.append(", lastNoticeDate=").append(lastNoticeDate());
        builder.append(", firstDeliveryDate=").append(firstDeliveryDate());
        builder.append(", lastDeliveryDate=").append(lastDeliveryDate());
        builder.append(", optionStrikePrice=").append(optionStrikePrice());
        OptionStrikeCurrency optionStrikeCurrency = optionStrikeCurrency();
        if (optionStrikeCurrency == null) {
            builder.append(", optionStrikeCurrency=").append(optionStrikeCurrencyRaw());
        }
        else {
            builder.append(", optionStrikeCurrency=").append(optionStrikeCurrency.name());
        }
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        OptionExpirationType optionExpirationType = optionExpirationType();
        if (optionExpirationType == null) {
            builder.append(", optionExpirationType=").append(optionExpirationTypeRaw());
        }
        else {
            builder.append(", optionExpirationType=").append(optionExpirationType.name());
        }
        builder.append(", underlyingFutureInstrumentId=").append(underlyingFutureInstrumentId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
