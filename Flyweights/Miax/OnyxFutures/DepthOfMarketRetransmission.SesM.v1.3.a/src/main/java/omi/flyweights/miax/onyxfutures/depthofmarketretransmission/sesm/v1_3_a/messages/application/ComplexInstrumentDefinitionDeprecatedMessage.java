package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.messages.application;

import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.Currency;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.InstrumentIdSource;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.InstrumentType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.MatchAlgorithm;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.SettlementCurrency;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.SpreadType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.TradingCollarVariationType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.UnderlyingAssetType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.groups.DeprecatedInstrumentLegEntry;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.groups.DeprecatedInstrumentLegList;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Codec;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Message;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.TextView;

/**
 * Represents the ComplexInstrumentDefinitionDeprecatedMessage message from the DepthOfMarketRetransmission protocol.
 *
 * <p>
 * Complex Instrument Definition (deprecated)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexInstrumentDefinitionDeprecatedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Instrument Definition Deprecated Message";

    /**
     * The least length of the message in bytes, with no Deprecated Instrument Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 84;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrumentIdFormerlyKnownAsStrategyId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_FORMERLY_KNOWN_AS_STRATEGY_ID_OFFSET = 8;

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
     * Where {@link #spreadType()} starts, from the message's start.
     */
    public static final int SPREAD_TYPE_OFFSET = 23;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 24;

    /**
     * Where {@link #instrumentIdSource()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_SOURCE_OFFSET = 28;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 29;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 30;

    /**
     * Where {@link #settlementCurrency()} starts, from the message's start.
     */
    public static final int SETTLEMENT_CURRENCY_OFFSET = 31;

    /**
     * Where {@link #matchAlgorithm()} starts, from the message's start.
     */
    public static final int MATCH_ALGORITHM_OFFSET = 32;

    /**
     * Where {@link #minimumSize()} starts, from the message's start.
     */
    public static final int MINIMUM_SIZE_OFFSET = 33;

    /**
     * Where {@link #maximumSize()} starts, from the message's start.
     */
    public static final int MAXIMUM_SIZE_OFFSET = 37;

    /**
     * Where {@link #tick()} starts, from the message's start.
     */
    public static final int TICK_OFFSET = 41;

    /**
     * The decimal places of {@link #tick()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_DECIMALS = 9;

    /**
     * Where {@link #unitOfMeasure()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_OFFSET = 49;

    /**
     * Where {@link #unitOfMeasureQuantity()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_QUANTITY_OFFSET = 54;

    /**
     * Where {@link #tradingCollarVariationType()} starts, from the message's start.
     */
    public static final int TRADING_COLLAR_VARIATION_TYPE_OFFSET = 58;

    /**
     * Where {@link #tradingCollarVariation()} starts, from the message's start.
     */
    public static final int TRADING_COLLAR_VARIATION_OFFSET = 59;

    /**
     * The decimal places of {@link #tradingCollarVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADING_COLLAR_VARIATION_DECIMALS = 9;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 83;

    /**
     * Where {@link #deprecatedInstrumentLeg()} starts, from the message's start.
     */
    public static final int DEPRECATED_INSTRUMENT_LEG_OFFSET = 84;

    private final TextView underlyingAssetAlphanumericView = new TextView(4, (byte) ' ', false, true);

    private final TextView productGroupCodeAlphanumericView = new TextView(6, (byte) ' ', false, true);

    private final TextView exchangeView = new TextView(4, (byte) ' ', false, true);

    private final TextView unitOfMeasureView = new TextView(5, (byte) ' ', false, true);

    private final DeprecatedInstrumentLegList deprecatedInstrumentLegList = new DeprecatedInstrumentLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexInstrumentDefinitionDeprecatedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Deprecated Instrument Leg entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = DEPRECATED_INSTRUMENT_LEG_OFFSET + (long) numberOfLegs() * DeprecatedInstrumentLegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Unique ID assigned by MIAX Futures Onyx for a Complex instrument and is permanent for the life of an instrument
     *
     * @return the value
     */
    public long instrumentIdFormerlyKnownAsStrategyId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_FORMERLY_KNOWN_AS_STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Spread Type
     *
     * @return the value, or null when the protocol declares none for {@link #spreadTypeRaw()}
     */
    public SpreadType spreadType() {
        return SpreadType.get(spreadTypeRaw());
    }

    /**
     * Spread Type
     *
     * @return the value as it was sent
     */
    public char spreadTypeRaw() {
        return (char) (buffer.getByte(offset + SPREAD_TYPE_OFFSET) & 0xFF);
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
     * Number of strategy legs
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Complex Strategy Number of Legs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public DeprecatedInstrumentLegList deprecatedInstrumentLeg() {
        return deprecatedInstrumentLegList.wrap(buffer, offset + DEPRECATED_INSTRUMENT_LEG_OFFSET, (int) numberOfLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrumentIdFormerlyKnownAsStrategyId=").append(instrumentIdFormerlyKnownAsStrategyId());
        UnderlyingAssetType underlyingAssetType = underlyingAssetType();
        if (underlyingAssetType == null) {
            builder.append(", underlyingAssetType=").append(underlyingAssetTypeRaw());
        }
        else {
            builder.append(", underlyingAssetType=").append(underlyingAssetType.name());
        }
        builder.append(", underlyingAssetAlphanumeric=").append(underlyingAssetAlphanumeric());
        builder.append(", productGroupCodeAlphanumeric=").append(productGroupCodeAlphanumeric());
        SpreadType spreadType = spreadType();
        if (spreadType == null) {
            builder.append(", spreadType=").append(spreadTypeRaw());
        }
        else {
            builder.append(", spreadType=").append(spreadType.name());
        }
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
        TradingCollarVariationType tradingCollarVariationType = tradingCollarVariationType();
        if (tradingCollarVariationType == null) {
            builder.append(", tradingCollarVariationType=").append(tradingCollarVariationTypeRaw());
        }
        else {
            builder.append(", tradingCollarVariationType=").append(tradingCollarVariationType.name());
        }
        builder.append(", tradingCollarVariation=").append(tradingCollarVariation());
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", deprecatedInstrumentLeg=[");
        DeprecatedInstrumentLegList entries = deprecatedInstrumentLeg();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
