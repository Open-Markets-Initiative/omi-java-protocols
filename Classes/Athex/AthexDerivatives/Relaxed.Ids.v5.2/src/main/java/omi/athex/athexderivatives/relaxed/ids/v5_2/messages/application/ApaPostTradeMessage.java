package omi.athex.athexderivatives.relaxed.ids.v5_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.CoafField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.DatfField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.DeferralIndicatorField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.DeliveryTypeField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.ExpiryDateField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.FulaField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.FulfField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.FuljField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.FulvField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.FwafField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.IdafField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.InstrumentClassificationField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.InstrumentFullNameField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.InstrumentIdField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.InstrumentIdTypeField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.LmtfField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.MaturityDateField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.NotationOfTheQuantityInMeasurementUnitField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.NotionalAmountField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.NotionalCurrencyField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.OptionExerciseStyleField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.OptionTypeField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.OtcPostTradeIndicatorField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.PriceCurrencyField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.PriceField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.PriceMultiplierField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.PriceNotationField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.QuantityCurrencyField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.QuantityField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.QuantityInMeasurementUnitField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.ReportStatusField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.StrikePriceCurrencyField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.StrikePriceField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.StrikePriceNotationField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.TermOfTheUnderlyingIndexField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.TradeIdField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.TradeIdIndicatorField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.TradingDateAndTimeField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.TransactionToBeClearedField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.TypeEmissionAllowanceField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.UnderlyingIndexNameField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.UnderlyingInstrumentCodeField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.VenueField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.VoloField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.fields.VolwField;
import omi.athex.athexderivatives.relaxed.ids.v5_2.types.Field;
import omi.athex.athexderivatives.relaxed.ids.v5_2.types.Message;
import omi.athex.athexderivatives.relaxed.ids.v5_2.types.PrintOptions;

/**
 * Represents the ApaPostTradeMessage message from the Relaxed protocol.
 *
 * <p>Transmitted whenever a trade is reported to the Ids subsystem, for the Athex Apa post trade transparency service required by Mifid II</p>
 */
public final class ApaPostTradeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'U';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 699;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Apa Post Trade Message";

    /**
     * Whether the report is new or a cancellation
     */
    private final ReportStatusField reportStatus = new ReportStatusField();

    /**
     * Date and time of the trade, expressed as Utc, which may be prior to the current trading date
     */
    private final TradingDateAndTimeField tradingDateAndTime = new TradingDateAndTimeField();

    /**
     * Which system assigned the Trade ID
     */
    private final TradeIdIndicatorField tradeIdIndicator = new TradeIdIndicatorField();

    /**
     * Identifier of the trade
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Market Identification Code of the Market the instrument belongs to, XOFF for over the counter or SINT for a systematic internaliser
     */
    private final VenueField venue = new VenueField();

    /**
     * Whether the transaction is to be cleared
     */
    private final TransactionToBeClearedField transactionToBeCleared = new TransactionToBeClearedField();

    /**
     * How the price is expressed
     */
    private final PriceNotationField priceNotation = new PriceNotationField();

    /**
     * Eighteen digits of which thirteen may be fraction digits when the price is a monetary value, ten when it is a percentage or a yield, and seventeen when it is basis points
     */
    private final PriceField price = new PriceField();

    /**
     * Currency the price is expressed in. Conditionally required.
     */
    private final PriceCurrencyField priceCurrency = new PriceCurrencyField();

    /**
     * Seventeen fraction digits when the quantity is a number of units, and five when it is a monetary or nominal value
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Currency the quantity is expressed in, and spaces when the Quantity expresses units. Conditionally required.
     */
    private final QuantityCurrencyField quantityCurrency = new QuantityCurrencyField();

    /**
     * TOCD for tons of carbon dioxide equivalent, or free text otherwise Conditionally required.
     */
    private final NotationOfTheQuantityInMeasurementUnitField notationOfTheQuantityInMeasurementUnit = new NotationOfTheQuantityInMeasurementUnitField();

    /**
     * Quantity expressed in the measurement unit. Conditionally required.
     */
    private final QuantityInMeasurementUnitField quantityInMeasurementUnit = new QuantityInMeasurementUnitField();

    /**
     * Notional amount of the trade. Conditionally required.
     */
    private final NotionalAmountField notionalAmount = new NotionalAmountField();

    /**
     * Currency the notional amount is expressed in. Conditionally required.
     */
    private final NotionalCurrencyField notionalCurrency = new NotionalCurrencyField();

    /**
     * Whether an Isin is available for the instrument
     */
    private final InstrumentIdTypeField instrumentIdType = new InstrumentIdTypeField();

    /**
     * Isin code of the instrument, as Iso 6166 defines it. Conditionally required.
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Full name of the instrument. Conditionally required.
     */
    private final InstrumentFullNameField instrumentFullName = new InstrumentFullNameField();

    /**
     * Iso 10962 Cfi code of the instrument
     */
    private final InstrumentClassificationField instrumentClassification = new InstrumentClassificationField();

    /**
     * Price multiplier of the instrument. Conditionally required.
     */
    private final PriceMultiplierField priceMultiplier = new PriceMultiplierField();

    /**
     * Isin code of the underlying instrument. Conditionally required.
     */
    private final UnderlyingInstrumentCodeField underlyingInstrumentCode = new UnderlyingInstrumentCodeField();

    /**
     * One of the index codes of section 5.1, or free text when the index name is not in that list Conditionally required.
     */
    private final UnderlyingIndexNameField underlyingIndexName = new UnderlyingIndexNameField();

    /**
     * Three digits of term followed by its unit, DAYS, WEEK, MNTH or YEAR Conditionally required.
     */
    private final TermOfTheUnderlyingIndexField termOfTheUnderlyingIndex = new TermOfTheUnderlyingIndexField();

    /**
     * Whether the option is a put or a call. Conditionally required.
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Thirteen fraction digits when the price is a monetary value, ten when it is a percentage or a yield, and seventeen when it is basis points Conditionally required.
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Currency the strike price is expressed in. Conditionally required.
     */
    private final StrikePriceCurrencyField strikePriceCurrency = new StrikePriceCurrencyField();

    /**
     * How the strike price is expressed. Conditionally required.
     */
    private final StrikePriceNotationField strikePriceNotation = new StrikePriceNotationField();

    /**
     * Exercise style of the option. Conditionally required.
     */
    private final OptionExerciseStyleField optionExerciseStyle = new OptionExerciseStyleField();

    /**
     * Maturity date of the instrument. Conditionally required.
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * Expiry date of the instrument. Conditionally required.
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * How the instrument settles. Conditionally required.
     */
    private final DeliveryTypeField deliveryType = new DeliveryTypeField();

    /**
     * Type of the emission allowance. Conditionally required.
     */
    private final TypeEmissionAllowanceField typeEmissionAllowance = new TypeEmissionAllowanceField();

    /**
     * Bitmap of one or more flags: bit 1 BENC benchmark, bit 2 ACTX agency cross, bit 3 LRGS large in scale, bit 4 ILQD illiquid instrument, bit 5 SIZE above specified size, bit 6 CANC cancellations, bit 7 AMND amendments, bit 8 SDIV special dividend, bit 9 RPRI price improvement, bit 10 DUPL duplicative, bit 11 TNCP not contributing to price discovery process, bit 12 TPAC package, bit 13 XFPH exchange for physical Conditionally required.
     */
    private final OtcPostTradeIndicatorField otcPostTradeIndicator = new OtcPostTradeIndicatorField();

    /**
     * Whether publication of the trade is deferred
     */
    private final DeferralIndicatorField deferralIndicator = new DeferralIndicatorField();

    /**
     * Mifid II deferral flag LMTF
     */
    private final LmtfField lmtf = new LmtfField();

    /**
     * Mifid II deferral flag FULF
     */
    private final FulfField fulf = new FulfField();

    /**
     * Mifid II deferral flag DATF
     */
    private final DatfField datf = new DatfField();

    /**
     * Mifid II deferral flag FULA
     */
    private final FulaField fula = new FulaField();

    /**
     * Mifid II deferral flag VOLO
     */
    private final VoloField volo = new VoloField();

    /**
     * Mifid II deferral flag FULV
     */
    private final FulvField fulv = new FulvField();

    /**
     * Mifid II deferral flag FWAF
     */
    private final FwafField fwaf = new FwafField();

    /**
     * Mifid II deferral flag FULJ
     */
    private final FuljField fulj = new FuljField();

    /**
     * Mifid II deferral flag IDAF
     */
    private final IdafField idaf = new IdafField();

    /**
     * Mifid II deferral flag VOLW
     */
    private final VolwField volw = new VolwField();

    /**
     * Mifid II deferral flag COAF
     */
    private final CoafField coaf = new CoafField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(reportStatus, tradingDateAndTime, tradeIdIndicator, tradeId, venue, transactionToBeCleared, priceNotation, price, priceCurrency, quantity, quantityCurrency, notationOfTheQuantityInMeasurementUnit, quantityInMeasurementUnit, notionalAmount, notionalCurrency, instrumentIdType, instrumentId, instrumentFullName, instrumentClassification, priceMultiplier, underlyingInstrumentCode, underlyingIndexName, termOfTheUnderlyingIndex, optionType, strikePrice, strikePriceCurrency, strikePriceNotation, optionExerciseStyle, maturityDate, expiryDate, deliveryType, typeEmissionAllowance, otcPostTradeIndicator, deferralIndicator, lmtf, fulf, datf, fula, volo, fulv, fwaf, fulj, idaf, volw, coaf);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Whether the report is new or a cancellation
     *
     * @return the ReportStatus field
     */
    public ReportStatusField reportStatus() {
        return reportStatus;
    }

    /**
     * Date and time of the trade, expressed as Utc, which may be prior to the current trading date
     *
     * @return the TradingDateAndTime field
     */
    public TradingDateAndTimeField tradingDateAndTime() {
        return tradingDateAndTime;
    }

    /**
     * Which system assigned the Trade ID
     *
     * @return the TradeIdIndicator field
     */
    public TradeIdIndicatorField tradeIdIndicator() {
        return tradeIdIndicator;
    }

    /**
     * Identifier of the trade
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Market Identification Code of the Market the instrument belongs to, XOFF for over the counter or SINT for a systematic internaliser
     *
     * @return the Venue field
     */
    public VenueField venue() {
        return venue;
    }

    /**
     * Whether the transaction is to be cleared
     *
     * @return the TransactionToBeCleared field
     */
    public TransactionToBeClearedField transactionToBeCleared() {
        return transactionToBeCleared;
    }

    /**
     * How the price is expressed
     *
     * @return the PriceNotation field
     */
    public PriceNotationField priceNotation() {
        return priceNotation;
    }

    /**
     * Eighteen digits of which thirteen may be fraction digits when the price is a monetary value, ten when it is a percentage or a yield, and seventeen when it is basis points
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Currency the price is expressed in. Conditionally required.
     *
     * @return the PriceCurrency field
     */
    public PriceCurrencyField priceCurrency() {
        return priceCurrency;
    }

    /**
     * Seventeen fraction digits when the quantity is a number of units, and five when it is a monetary or nominal value
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Currency the quantity is expressed in, and spaces when the Quantity expresses units. Conditionally required.
     *
     * @return the QuantityCurrency field
     */
    public QuantityCurrencyField quantityCurrency() {
        return quantityCurrency;
    }

    /**
     * TOCD for tons of carbon dioxide equivalent, or free text otherwise Conditionally required.
     *
     * @return the NotationOfTheQuantityInMeasurementUnit field
     */
    public NotationOfTheQuantityInMeasurementUnitField notationOfTheQuantityInMeasurementUnit() {
        return notationOfTheQuantityInMeasurementUnit;
    }

    /**
     * Quantity expressed in the measurement unit. Conditionally required.
     *
     * @return the QuantityInMeasurementUnit field
     */
    public QuantityInMeasurementUnitField quantityInMeasurementUnit() {
        return quantityInMeasurementUnit;
    }

    /**
     * Notional amount of the trade. Conditionally required.
     *
     * @return the NotionalAmount field
     */
    public NotionalAmountField notionalAmount() {
        return notionalAmount;
    }

    /**
     * Currency the notional amount is expressed in. Conditionally required.
     *
     * @return the NotionalCurrency field
     */
    public NotionalCurrencyField notionalCurrency() {
        return notionalCurrency;
    }

    /**
     * Whether an Isin is available for the instrument
     *
     * @return the InstrumentIdType field
     */
    public InstrumentIdTypeField instrumentIdType() {
        return instrumentIdType;
    }

    /**
     * Isin code of the instrument, as Iso 6166 defines it. Conditionally required.
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Full name of the instrument. Conditionally required.
     *
     * @return the InstrumentFullName field
     */
    public InstrumentFullNameField instrumentFullName() {
        return instrumentFullName;
    }

    /**
     * Iso 10962 Cfi code of the instrument
     *
     * @return the InstrumentClassification field
     */
    public InstrumentClassificationField instrumentClassification() {
        return instrumentClassification;
    }

    /**
     * Price multiplier of the instrument. Conditionally required.
     *
     * @return the PriceMultiplier field
     */
    public PriceMultiplierField priceMultiplier() {
        return priceMultiplier;
    }

    /**
     * Isin code of the underlying instrument. Conditionally required.
     *
     * @return the UnderlyingInstrumentCode field
     */
    public UnderlyingInstrumentCodeField underlyingInstrumentCode() {
        return underlyingInstrumentCode;
    }

    /**
     * One of the index codes of section 5.1, or free text when the index name is not in that list Conditionally required.
     *
     * @return the UnderlyingIndexName field
     */
    public UnderlyingIndexNameField underlyingIndexName() {
        return underlyingIndexName;
    }

    /**
     * Three digits of term followed by its unit, DAYS, WEEK, MNTH or YEAR Conditionally required.
     *
     * @return the TermOfTheUnderlyingIndex field
     */
    public TermOfTheUnderlyingIndexField termOfTheUnderlyingIndex() {
        return termOfTheUnderlyingIndex;
    }

    /**
     * Whether the option is a put or a call. Conditionally required.
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * Thirteen fraction digits when the price is a monetary value, ten when it is a percentage or a yield, and seventeen when it is basis points Conditionally required.
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Currency the strike price is expressed in. Conditionally required.
     *
     * @return the StrikePriceCurrency field
     */
    public StrikePriceCurrencyField strikePriceCurrency() {
        return strikePriceCurrency;
    }

    /**
     * How the strike price is expressed. Conditionally required.
     *
     * @return the StrikePriceNotation field
     */
    public StrikePriceNotationField strikePriceNotation() {
        return strikePriceNotation;
    }

    /**
     * Exercise style of the option. Conditionally required.
     *
     * @return the OptionExerciseStyle field
     */
    public OptionExerciseStyleField optionExerciseStyle() {
        return optionExerciseStyle;
    }

    /**
     * Maturity date of the instrument. Conditionally required.
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * Expiry date of the instrument. Conditionally required.
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * How the instrument settles. Conditionally required.
     *
     * @return the DeliveryType field
     */
    public DeliveryTypeField deliveryType() {
        return deliveryType;
    }

    /**
     * Type of the emission allowance. Conditionally required.
     *
     * @return the TypeEmissionAllowance field
     */
    public TypeEmissionAllowanceField typeEmissionAllowance() {
        return typeEmissionAllowance;
    }

    /**
     * Bitmap of one or more flags: bit 1 BENC benchmark, bit 2 ACTX agency cross, bit 3 LRGS large in scale, bit 4 ILQD illiquid instrument, bit 5 SIZE above specified size, bit 6 CANC cancellations, bit 7 AMND amendments, bit 8 SDIV special dividend, bit 9 RPRI price improvement, bit 10 DUPL duplicative, bit 11 TNCP not contributing to price discovery process, bit 12 TPAC package, bit 13 XFPH exchange for physical Conditionally required.
     *
     * @return the OtcPostTradeIndicator field
     */
    public OtcPostTradeIndicatorField otcPostTradeIndicator() {
        return otcPostTradeIndicator;
    }

    /**
     * Whether publication of the trade is deferred
     *
     * @return the DeferralIndicator field
     */
    public DeferralIndicatorField deferralIndicator() {
        return deferralIndicator;
    }

    /**
     * Mifid II deferral flag LMTF
     *
     * @return the Lmtf field
     */
    public LmtfField lmtf() {
        return lmtf;
    }

    /**
     * Mifid II deferral flag FULF
     *
     * @return the Fulf field
     */
    public FulfField fulf() {
        return fulf;
    }

    /**
     * Mifid II deferral flag DATF
     *
     * @return the Datf field
     */
    public DatfField datf() {
        return datf;
    }

    /**
     * Mifid II deferral flag FULA
     *
     * @return the Fula field
     */
    public FulaField fula() {
        return fula;
    }

    /**
     * Mifid II deferral flag VOLO
     *
     * @return the Volo field
     */
    public VoloField volo() {
        return volo;
    }

    /**
     * Mifid II deferral flag FULV
     *
     * @return the Fulv field
     */
    public FulvField fulv() {
        return fulv;
    }

    /**
     * Mifid II deferral flag FWAF
     *
     * @return the Fwaf field
     */
    public FwafField fwaf() {
        return fwaf;
    }

    /**
     * Mifid II deferral flag FULJ
     *
     * @return the Fulj field
     */
    public FuljField fulj() {
        return fulj;
    }

    /**
     * Mifid II deferral flag IDAF
     *
     * @return the Idaf field
     */
    public IdafField idaf() {
        return idaf;
    }

    /**
     * Mifid II deferral flag VOLW
     *
     * @return the Volw field
     */
    public VolwField volw() {
        return volw;
    }

    /**
     * Mifid II deferral flag COAF
     *
     * @return the Coaf field
     */
    public CoafField coaf() {
        return coaf;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!reportStatus.parse(data, cursor)) {
            return false;
        }
        cursor += ReportStatusField.BYTE_LENGTH;
        if (!tradingDateAndTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateAndTimeField.BYTE_LENGTH;
        if (!tradeIdIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdIndicatorField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!venue.parse(data, cursor)) {
            return false;
        }
        cursor += VenueField.BYTE_LENGTH;
        if (!transactionToBeCleared.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionToBeClearedField.BYTE_LENGTH;
        if (!priceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += PriceNotationField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!priceCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += PriceCurrencyField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!quantityCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityCurrencyField.BYTE_LENGTH;
        if (!notationOfTheQuantityInMeasurementUnit.parse(data, cursor)) {
            return false;
        }
        cursor += NotationOfTheQuantityInMeasurementUnitField.BYTE_LENGTH;
        if (!quantityInMeasurementUnit.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityInMeasurementUnitField.BYTE_LENGTH;
        if (!notionalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalAmountField.BYTE_LENGTH;
        if (!notionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalCurrencyField.BYTE_LENGTH;
        if (!instrumentIdType.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdTypeField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!instrumentFullName.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentFullNameField.BYTE_LENGTH;
        if (!instrumentClassification.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentClassificationField.BYTE_LENGTH;
        if (!priceMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += PriceMultiplierField.BYTE_LENGTH;
        if (!underlyingInstrumentCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingInstrumentCodeField.BYTE_LENGTH;
        if (!underlyingIndexName.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIndexNameField.BYTE_LENGTH;
        if (!termOfTheUnderlyingIndex.parse(data, cursor)) {
            return false;
        }
        cursor += TermOfTheUnderlyingIndexField.BYTE_LENGTH;
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!strikePriceCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceCurrencyField.BYTE_LENGTH;
        if (!strikePriceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceNotationField.BYTE_LENGTH;
        if (!optionExerciseStyle.parse(data, cursor)) {
            return false;
        }
        cursor += OptionExerciseStyleField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!expiryDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryDateField.BYTE_LENGTH;
        if (!deliveryType.parse(data, cursor)) {
            return false;
        }
        cursor += DeliveryTypeField.BYTE_LENGTH;
        if (!typeEmissionAllowance.parse(data, cursor)) {
            return false;
        }
        cursor += TypeEmissionAllowanceField.BYTE_LENGTH;
        if (!otcPostTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += OtcPostTradeIndicatorField.BYTE_LENGTH;
        if (!deferralIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += DeferralIndicatorField.BYTE_LENGTH;
        if (!lmtf.parse(data, cursor)) {
            return false;
        }
        cursor += LmtfField.BYTE_LENGTH;
        if (!fulf.parse(data, cursor)) {
            return false;
        }
        cursor += FulfField.BYTE_LENGTH;
        if (!datf.parse(data, cursor)) {
            return false;
        }
        cursor += DatfField.BYTE_LENGTH;
        if (!fula.parse(data, cursor)) {
            return false;
        }
        cursor += FulaField.BYTE_LENGTH;
        if (!volo.parse(data, cursor)) {
            return false;
        }
        cursor += VoloField.BYTE_LENGTH;
        if (!fulv.parse(data, cursor)) {
            return false;
        }
        cursor += FulvField.BYTE_LENGTH;
        if (!fwaf.parse(data, cursor)) {
            return false;
        }
        cursor += FwafField.BYTE_LENGTH;
        if (!fulj.parse(data, cursor)) {
            return false;
        }
        cursor += FuljField.BYTE_LENGTH;
        if (!idaf.parse(data, cursor)) {
            return false;
        }
        cursor += IdafField.BYTE_LENGTH;
        if (!volw.parse(data, cursor)) {
            return false;
        }
        cursor += VolwField.BYTE_LENGTH;
        return coaf.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = reportStatus.encode(data, cursor);
        cursor = tradingDateAndTime.encode(data, cursor);
        cursor = tradeIdIndicator.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = venue.encode(data, cursor);
        cursor = transactionToBeCleared.encode(data, cursor);
        cursor = priceNotation.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = priceCurrency.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = quantityCurrency.encode(data, cursor);
        cursor = notationOfTheQuantityInMeasurementUnit.encode(data, cursor);
        cursor = quantityInMeasurementUnit.encode(data, cursor);
        cursor = notionalAmount.encode(data, cursor);
        cursor = notionalCurrency.encode(data, cursor);
        cursor = instrumentIdType.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = instrumentFullName.encode(data, cursor);
        cursor = instrumentClassification.encode(data, cursor);
        cursor = priceMultiplier.encode(data, cursor);
        cursor = underlyingInstrumentCode.encode(data, cursor);
        cursor = underlyingIndexName.encode(data, cursor);
        cursor = termOfTheUnderlyingIndex.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = strikePriceCurrency.encode(data, cursor);
        cursor = strikePriceNotation.encode(data, cursor);
        cursor = optionExerciseStyle.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = deliveryType.encode(data, cursor);
        cursor = typeEmissionAllowance.encode(data, cursor);
        cursor = otcPostTradeIndicator.encode(data, cursor);
        cursor = deferralIndicator.encode(data, cursor);
        cursor = lmtf.encode(data, cursor);
        cursor = fulf.encode(data, cursor);
        cursor = datf.encode(data, cursor);
        cursor = fula.encode(data, cursor);
        cursor = volo.encode(data, cursor);
        cursor = fulv.encode(data, cursor);
        cursor = fwaf.encode(data, cursor);
        cursor = fulj.encode(data, cursor);
        cursor = idaf.encode(data, cursor);
        cursor = volw.encode(data, cursor);
        cursor = coaf.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "ReportStatus" -> Optional.of(reportStatus);
            case "TradingDateAndTime" -> Optional.of(tradingDateAndTime);
            case "TradeIdIndicator" -> Optional.of(tradeIdIndicator);
            case "TradeId" -> Optional.of(tradeId);
            case "Venue" -> Optional.of(venue);
            case "TransactionToBeCleared" -> Optional.of(transactionToBeCleared);
            case "PriceNotation" -> Optional.of(priceNotation);
            case "Price" -> Optional.of(price);
            case "PriceCurrency" -> Optional.of(priceCurrency);
            case "Quantity" -> Optional.of(quantity);
            case "QuantityCurrency" -> Optional.of(quantityCurrency);
            case "NotationOfTheQuantityInMeasurementUnit" -> Optional.of(notationOfTheQuantityInMeasurementUnit);
            case "QuantityInMeasurementUnit" -> Optional.of(quantityInMeasurementUnit);
            case "NotionalAmount" -> Optional.of(notionalAmount);
            case "NotionalCurrency" -> Optional.of(notionalCurrency);
            case "InstrumentIdType" -> Optional.of(instrumentIdType);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "InstrumentFullName" -> Optional.of(instrumentFullName);
            case "InstrumentClassification" -> Optional.of(instrumentClassification);
            case "PriceMultiplier" -> Optional.of(priceMultiplier);
            case "UnderlyingInstrumentCode" -> Optional.of(underlyingInstrumentCode);
            case "UnderlyingIndexName" -> Optional.of(underlyingIndexName);
            case "TermOfTheUnderlyingIndex" -> Optional.of(termOfTheUnderlyingIndex);
            case "OptionType" -> Optional.of(optionType);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "StrikePriceCurrency" -> Optional.of(strikePriceCurrency);
            case "StrikePriceNotation" -> Optional.of(strikePriceNotation);
            case "OptionExerciseStyle" -> Optional.of(optionExerciseStyle);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "ExpiryDate" -> Optional.of(expiryDate);
            case "DeliveryType" -> Optional.of(deliveryType);
            case "TypeEmissionAllowance" -> Optional.of(typeEmissionAllowance);
            case "OtcPostTradeIndicator" -> Optional.of(otcPostTradeIndicator);
            case "DeferralIndicator" -> Optional.of(deferralIndicator);
            case "Lmtf" -> Optional.of(lmtf);
            case "Fulf" -> Optional.of(fulf);
            case "Datf" -> Optional.of(datf);
            case "Fula" -> Optional.of(fula);
            case "Volo" -> Optional.of(volo);
            case "Fulv" -> Optional.of(fulv);
            case "Fwaf" -> Optional.of(fwaf);
            case "Fulj" -> Optional.of(fulj);
            case "Idaf" -> Optional.of(idaf);
            case "Volw" -> Optional.of(volw);
            case "Coaf" -> Optional.of(coaf);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ApaPostTradeMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApaPostTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
