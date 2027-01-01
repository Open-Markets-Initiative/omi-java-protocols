package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.messages.application;

import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.AssetClass;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.DeliveryType;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.EffectiveDateOffset;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.InstrumentType;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.NotionalSchedule;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.RollConvention;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.StandardBusinessTerms;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.TradeType;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.TransactionToBeCleared;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.UnderlyingAssetType;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.types.Codec;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.types.Message;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.types.TextView;

/**
 * Represents the OtcTradeMessage message from the LastSale protocol.
 *
 * <p>
 * Relays over the counter and systematic internaliser trade transactions
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OtcTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Otc Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 175;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #instrumentIdentificationCodeType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET = 10;

    /**
     * Where {@link #instrumentIdentificationCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_OFFSET = 14;

    /**
     * Where {@link #agreementDate()} starts, from the message's start.
     */
    public static final int AGREEMENT_DATE_OFFSET = 26;

    /**
     * Where {@link #agreementTime()} starts, from the message's start.
     */
    public static final int AGREEMENT_TIME_OFFSET = 30;

    /**
     * Where {@link #priceOtc()} starts, from the message's start.
     */
    public static final int PRICE_OTC_OFFSET = 38;

    /**
     * Where {@link #priceFraction()} starts, from the message's start.
     */
    public static final int PRICE_FRACTION_OFFSET = 46;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 47;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 51;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 54;

    /**
     * Where {@link #quantityFraction()} starts, from the message's start.
     */
    public static final int QUANTITY_FRACTION_OFFSET = 62;

    /**
     * Where {@link #notationOfTheQuantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int NOTATION_OF_THE_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 63;

    /**
     * Where {@link #quantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 88;

    /**
     * Where {@link #quantityInMeasurementUnitFraction()} starts, from the message's start.
     */
    public static final int QUANTITY_IN_MEASUREMENT_UNIT_FRACTION_OFFSET = 96;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 97;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 101;

    /**
     * Where {@link #notionalAmountFraction()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_FRACTION_OFFSET = 109;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 110;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 113;

    /**
     * Where {@link #transactionIdentifierCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_IDENTIFIER_CODE_OFFSET = 117;

    /**
     * Where {@link #mmtTradeFlags()} starts, from the message's start.
     */
    public static final int MMT_TRADE_FLAGS_OFFSET = 127;

    /**
     * Where {@link #transactionToBeCleared()} starts, from the message's start.
     */
    public static final int TRANSACTION_TO_BE_CLEARED_OFFSET = 141;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 142;

    /**
     * Where {@link #thirdCountryTradingVenueOfExecution()} starts, from the message's start.
     */
    public static final int THIRD_COUNTRY_TRADING_VENUE_OF_EXECUTION_OFFSET = 143;

    /**
     * Where {@link #effectiveDate()} starts, from the message's start.
     */
    public static final int EFFECTIVE_DATE_OFFSET = 147;

    /**
     * Where {@link #effectiveDateOffset()} starts, from the message's start.
     */
    public static final int EFFECTIVE_DATE_OFFSET_OFFSET = 151;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 152;

    /**
     * Where {@link #assetClass()} starts, from the message's start.
     */
    public static final int ASSET_CLASS_OFFSET = 156;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 157;

    /**
     * Where {@link #underlyingAssetType()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_TYPE_OFFSET = 158;

    /**
     * Where {@link #deliveryType()} starts, from the message's start.
     */
    public static final int DELIVERY_TYPE_OFFSET = 159;

    /**
     * Where {@link #notionalSchedule()} starts, from the message's start.
     */
    public static final int NOTIONAL_SCHEDULE_OFFSET = 160;

    /**
     * Where {@link #underlyingReferenceRate()} starts, from the message's start.
     */
    public static final int UNDERLYING_REFERENCE_RATE_OFFSET = 161;

    /**
     * Where {@link #termOfUnderlyingReferenceRate()} starts, from the message's start.
     */
    public static final int TERM_OF_UNDERLYING_REFERENCE_RATE_OFFSET = 165;

    /**
     * Where {@link #contractualTerm()} starts, from the message's start.
     */
    public static final int CONTRACTUAL_TERM_OFFSET = 169;

    /**
     * Where {@link #standardBusinessTerms()} starts, from the message's start.
     */
    public static final int STANDARD_BUSINESS_TERMS_OFFSET = 173;

    /**
     * Where {@link #rollConvention()} starts, from the message's start.
     */
    public static final int ROLL_CONVENTION_OFFSET = 174;

    private final TextView instrumentIdentificationCodeTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentIdentificationCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView notationOfTheQuantityInMeasurementUnitView = new TextView(25, (byte) ' ', false, true);

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView notionalCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView typeView = new TextView(4, (byte) ' ', false, true);

    private final TextView transactionIdentifierCodeView = new TextView(10, (byte) ' ', false, true);

    private final TextView mmtTradeFlagsView = new TextView(14, (byte) ' ', false, true);

    private final TextView thirdCountryTradingVenueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingReferenceRateView = new TextView(4, (byte) ' ', false, true);

    private final TextView termOfUnderlyingReferenceRateView = new TextView(4, (byte) ' ', false, true);

    private final TextView contractualTermView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OtcTradeMessage() {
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
     * Nanoseconds since midnight, the publication time
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Type of instrument identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCodeType() {
        return instrumentIdentificationCodeTypeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET);
    }

    /**
     * Type of instrument identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentIdentificationCodeTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Code used to identify the financial instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCode() {
        return instrumentIdentificationCodeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * Date of agreement
     *
     * @return the value
     */
    public long agreementDate() {
        return Codec.getIntBE(buffer, offset + AGREEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of agreement
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long agreementTime() {
        return Codec.getLongBE(buffer, offset + AGREEMENT_TIME_OFFSET);
    }

    /**
     * Execution price with runtime decimal places
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long priceOtc() {
        return Codec.getLongBE(buffer, offset + PRICE_OTC_OFFSET);
    }

    /**
     * Number of fractional digits in Price
     *
     * @return the value
     */
    public short priceFraction() {
        return (short) (buffer.getByte(offset + PRICE_FRACTION_OFFSET) & 0xFF);
    }

    /**
     * How the price is expressed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * How the price is expressed
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceNotationRaw() {
        return (Codec.getIntBE(buffer, offset + PRICE_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Iso currency code of the price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCurrency() {
        return priceCurrencyView.wrap(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Iso currency code of the price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Execution quantity with runtime decimal places
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Number of fractional digits in Quantity
     *
     * @return the value
     */
    public short quantityFraction() {
        return (short) (buffer.getByte(offset + QUANTITY_FRACTION_OFFSET) & 0xFF);
    }

    /**
     * Measurement units the quantity is expressed in
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notationOfTheQuantityInMeasurementUnit() {
        return notationOfTheQuantityInMeasurementUnitView.wrap(buffer, offset + NOTATION_OF_THE_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * Quantity expressed in measurement units
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityInMeasurementUnit() {
        return Codec.getLongBE(buffer, offset + QUANTITY_IN_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * Number of fractional digits in Quantity in measurement unit
     *
     * @return the value
     */
    public short quantityInMeasurementUnitFraction() {
        return (short) (buffer.getByte(offset + QUANTITY_IN_MEASUREMENT_UNIT_FRACTION_OFFSET) & 0xFF);
    }

    /**
     * Mic code of the execution venue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfExecution() {
        return venueOfExecutionView.wrap(buffer, offset + VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Mic code of the execution venue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueOfExecutionRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_OF_EXECUTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Notional amount with runtime decimal places
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long notionalAmount() {
        return Codec.getLongBE(buffer, offset + NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * Number of fractional digits in Notional amount
     *
     * @return the value
     */
    public short notionalAmountFraction() {
        return (short) (buffer.getByte(offset + NOTIONAL_AMOUNT_FRACTION_OFFSET) & 0xFF);
    }

    /**
     * Iso currency code of the notional amount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * Iso currency code of the notional amount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long notionalCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * Emission allowance type, for emission allowance derivatives only
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView type() {
        return typeView.wrap(buffer, offset + TYPE_OFFSET);
    }

    /**
     * Emission allowance type, for emission allowance derivatives only
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long typeRaw() {
        return (Codec.getIntBE(buffer, offset + TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trade match id assigned to each trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionIdentifierCode() {
        return transactionIdentifierCodeView.wrap(buffer, offset + TRANSACTION_IDENTIFIER_CODE_OFFSET);
    }

    /**
     * Market model typology trade flags
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtTradeFlags() {
        return mmtTradeFlagsView.wrap(buffer, offset + MMT_TRADE_FLAGS_OFFSET);
    }

    /**
     * Whether the transaction is to be cleared
     *
     * @return the value, or null when the protocol declares none for {@link #transactionToBeClearedRaw()}
     */
    public TransactionToBeCleared transactionToBeCleared() {
        return TransactionToBeCleared.get(transactionToBeClearedRaw());
    }

    /**
     * Whether the transaction is to be cleared
     *
     * @return the value as it was sent
     */
    public char transactionToBeClearedRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TO_BE_CLEARED_OFFSET) & 0xFF);
    }

    /**
     * Type of negotiated trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Type of negotiated trade
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Mic code of a third country execution venue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView thirdCountryTradingVenueOfExecution() {
        return thirdCountryTradingVenueOfExecutionView.wrap(buffer, offset + THIRD_COUNTRY_TRADING_VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Mic code of a third country execution venue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long thirdCountryTradingVenueOfExecutionRaw() {
        return (Codec.getIntBE(buffer, offset + THIRD_COUNTRY_TRADING_VENUE_OF_EXECUTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Effective date of the derivative (YYYYMMDD)
     *
     * @return the value
     */
    public long effectiveDate() {
        return Codec.getIntBE(buffer, offset + EFFECTIVE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Whether the effective date is spot or forward
     *
     * @return the value, or null when the protocol declares none for {@link #effectiveDateOffsetRaw()}
     */
    public EffectiveDateOffset effectiveDateOffset() {
        return EffectiveDateOffset.get(effectiveDateOffsetRaw());
    }

    /**
     * Whether the effective date is spot or forward
     *
     * @return the value as it was sent
     */
    public char effectiveDateOffsetRaw() {
        return (char) (buffer.getByte(offset + EFFECTIVE_DATE_OFFSET_OFFSET) & 0xFF);
    }

    /**
     * Expiry date of the derivative (YYYYMMDD)
     *
     * @return the value
     */
    public long expiryDate() {
        return Codec.getIntBE(buffer, offset + EXPIRY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Asset class of the derivative
     *
     * @return the value, or null when the protocol declares none for {@link #assetClassRaw()}
     */
    public AssetClass assetClass() {
        return AssetClass.get(assetClassRaw());
    }

    /**
     * Asset class of the derivative
     *
     * @return the value as it was sent
     */
    public char assetClassRaw() {
        return (char) (buffer.getByte(offset + ASSET_CLASS_OFFSET) & 0xFF);
    }

    /**
     * Type of derivative instrument
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Type of derivative instrument
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Fixed or floating legs of the underlying asset
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingAssetTypeRaw()}
     */
    public UnderlyingAssetType underlyingAssetType() {
        return UnderlyingAssetType.get(underlyingAssetTypeRaw());
    }

    /**
     * Fixed or floating legs of the underlying asset
     *
     * @return the value as it was sent
     */
    public char underlyingAssetTypeRaw() {
        return (char) (buffer.getByte(offset + UNDERLYING_ASSET_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Physical or cash delivery
     *
     * @return the value, or null when the protocol declares none for {@link #deliveryTypeRaw()}
     */
    public DeliveryType deliveryType() {
        return DeliveryType.get(deliveryTypeRaw());
    }

    /**
     * Physical or cash delivery
     *
     * @return the value as it was sent
     */
    public char deliveryTypeRaw() {
        return (char) (buffer.getByte(offset + DELIVERY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * How the notional amount changes over the term
     *
     * @return the value, or null when the protocol declares none for {@link #notionalScheduleRaw()}
     */
    public NotionalSchedule notionalSchedule() {
        return NotionalSchedule.get(notionalScheduleRaw());
    }

    /**
     * How the notional amount changes over the term
     *
     * @return the value as it was sent
     */
    public char notionalScheduleRaw() {
        return (char) (buffer.getByte(offset + NOTIONAL_SCHEDULE_OFFSET) & 0xFF);
    }

    /**
     * Reference rate of the underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingReferenceRate() {
        return underlyingReferenceRateView.wrap(buffer, offset + UNDERLYING_REFERENCE_RATE_OFFSET);
    }

    /**
     * Reference rate of the underlying
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingReferenceRateRaw() {
        return (Codec.getIntBE(buffer, offset + UNDERLYING_REFERENCE_RATE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * One to three digits followed by a unit code D, W, M or Y, e.g. 1D, 2W, 3M, 1Y
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView termOfUnderlyingReferenceRate() {
        return termOfUnderlyingReferenceRateView.wrap(buffer, offset + TERM_OF_UNDERLYING_REFERENCE_RATE_OFFSET);
    }

    /**
     * One to three digits followed by a unit code D, W, M or Y, e.g. 1D, 2W, 3M, 1Y
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long termOfUnderlyingReferenceRateRaw() {
        return (Codec.getIntBE(buffer, offset + TERM_OF_UNDERLYING_REFERENCE_RATE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Contractual term of the derivative, a number followed by Y (years), e.g. 5Y
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractualTerm() {
        return contractualTermView.wrap(buffer, offset + CONTRACTUAL_TERM_OFFSET);
    }

    /**
     * Contractual term of the derivative, a number followed by Y (years), e.g. 5Y
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contractualTermRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRACTUAL_TERM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Whether the trade is on standard business terms
     *
     * @return the value, or null when the protocol declares none for {@link #standardBusinessTermsRaw()}
     */
    public StandardBusinessTerms standardBusinessTerms() {
        return StandardBusinessTerms.get(standardBusinessTermsRaw());
    }

    /**
     * Whether the trade is on standard business terms
     *
     * @return the value as it was sent
     */
    public char standardBusinessTermsRaw() {
        return (char) (buffer.getByte(offset + STANDARD_BUSINESS_TERMS_OFFSET) & 0xFF);
    }

    /**
     * Roll convention of the derivative
     *
     * @return the value, or null when the protocol declares none for {@link #rollConventionRaw()}
     */
    public RollConvention rollConvention() {
        return RollConvention.get(rollConventionRaw());
    }

    /**
     * Roll convention of the derivative
     *
     * @return the value as it was sent
     */
    public char rollConventionRaw() {
        return (char) (buffer.getByte(offset + ROLL_CONVENTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", instrumentIdentificationCodeType=").append(instrumentIdentificationCodeType());
        builder.append(", instrumentIdentificationCode=").append(instrumentIdentificationCode());
        builder.append(", agreementDate=").append(agreementDate());
        builder.append(", agreementTime=").append(Long.toUnsignedString(agreementTime()));
        builder.append(", priceOtc=").append(Long.toUnsignedString(priceOtc()));
        builder.append(", priceFraction=").append(priceFraction());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", quantityFraction=").append(quantityFraction());
        builder.append(", notationOfTheQuantityInMeasurementUnit=").append(notationOfTheQuantityInMeasurementUnit());
        builder.append(", quantityInMeasurementUnit=").append(Long.toUnsignedString(quantityInMeasurementUnit()));
        builder.append(", quantityInMeasurementUnitFraction=").append(quantityInMeasurementUnitFraction());
        builder.append(", venueOfExecution=").append(venueOfExecution());
        builder.append(", notionalAmount=").append(Long.toUnsignedString(notionalAmount()));
        builder.append(", notionalAmountFraction=").append(notionalAmountFraction());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", type=").append(type());
        builder.append(", transactionIdentifierCode=").append(transactionIdentifierCode());
        builder.append(", mmtTradeFlags=").append(mmtTradeFlags());
        TransactionToBeCleared transactionToBeCleared = transactionToBeCleared();
        if (transactionToBeCleared == null) {
            builder.append(", transactionToBeCleared=").append(transactionToBeClearedRaw());
        }
        else {
            builder.append(", transactionToBeCleared=").append(transactionToBeCleared.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", thirdCountryTradingVenueOfExecution=").append(thirdCountryTradingVenueOfExecution());
        builder.append(", effectiveDate=").append(effectiveDate());
        EffectiveDateOffset effectiveDateOffset = effectiveDateOffset();
        if (effectiveDateOffset == null) {
            builder.append(", effectiveDateOffset=").append(effectiveDateOffsetRaw());
        }
        else {
            builder.append(", effectiveDateOffset=").append(effectiveDateOffset.name());
        }
        builder.append(", expiryDate=").append(expiryDate());
        AssetClass assetClass = assetClass();
        if (assetClass == null) {
            builder.append(", assetClass=").append(assetClassRaw());
        }
        else {
            builder.append(", assetClass=").append(assetClass.name());
        }
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        UnderlyingAssetType underlyingAssetType = underlyingAssetType();
        if (underlyingAssetType == null) {
            builder.append(", underlyingAssetType=").append(underlyingAssetTypeRaw());
        }
        else {
            builder.append(", underlyingAssetType=").append(underlyingAssetType.name());
        }
        DeliveryType deliveryType = deliveryType();
        if (deliveryType == null) {
            builder.append(", deliveryType=").append(deliveryTypeRaw());
        }
        else {
            builder.append(", deliveryType=").append(deliveryType.name());
        }
        NotionalSchedule notionalSchedule = notionalSchedule();
        if (notionalSchedule == null) {
            builder.append(", notionalSchedule=").append(notionalScheduleRaw());
        }
        else {
            builder.append(", notionalSchedule=").append(notionalSchedule.name());
        }
        builder.append(", underlyingReferenceRate=").append(underlyingReferenceRate());
        builder.append(", termOfUnderlyingReferenceRate=").append(termOfUnderlyingReferenceRate());
        builder.append(", contractualTerm=").append(contractualTerm());
        StandardBusinessTerms standardBusinessTerms = standardBusinessTerms();
        if (standardBusinessTerms == null) {
            builder.append(", standardBusinessTerms=").append(standardBusinessTermsRaw());
        }
        else {
            builder.append(", standardBusinessTerms=").append(standardBusinessTerms.name());
        }
        RollConvention rollConvention = rollConvention();
        if (rollConvention == null) {
            builder.append(", rollConvention=").append(rollConventionRaw());
        }
        else {
            builder.append(", rollConvention=").append(rollConvention.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
