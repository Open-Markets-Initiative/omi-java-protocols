package omi.euronext.optiq.marketdatagateway.sbe.v5_16.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.ApaOriginField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtAgencyCrossTradeIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtAlgorithmicIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtBenchmarkIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtContributiontoPriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtDuplicativeIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtMarketMechanismField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtModificationIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtNegotiationIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtOffBookAutomatedIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtPostTradeDeferralField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtPublicationModeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtSpecialDividendIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtTradingModeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EfficientMmtTransactionCategoryField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EmmField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.EventTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.LongTradeReferenceField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MdSeqNumField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidClearingFlagField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidCurrencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidEmissionAllowanceTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidInstrumentIdOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidInstrumentIdTypeOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidNotionalAmountField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidPriceNotationField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidPriceOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidQtyInMsrmtUnitNotationField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidQuantityField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidQuantityMeasurementUnitField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.MifidTransactionIdField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.NotionalCurrencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.OriginalReportTimestampField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.PriceMultiplierDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.PriceMultiplierField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.PublicationDateTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.TradeReferenceField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.TradeTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.TradeUniqueIdentifierField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.TradingDateTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.fields.VenueField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.types.Message;
import omi.euronext.optiq.marketdatagateway.sbe.v5_16.types.PrintOptions;

/**
 * Represents the ApaFullTradeInformationMessage message from the MarketDataGateway protocol.
 *
 * <p>APAFullTradeInformationMessage</p>
 */
public final class ApaFullTradeInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 405;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Apa Full Trade Information Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumField mdSeqNum = new MdSeqNumField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * eventTime
     */
    private final EventTimeField eventTime = new EventTimeField();

    /**
     * tradingDateTime
     */
    private final TradingDateTimeField tradingDateTime = new TradingDateTimeField();

    /**
     * publicationDateTime
     */
    private final PublicationDateTimeField publicationDateTime = new PublicationDateTimeField();

    /**
     * tradeType
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * mifidInstrumentIdType
     */
    private final MifidInstrumentIdTypeOptionalField mifidInstrumentIdTypeOptional = new MifidInstrumentIdTypeOptionalField();

    /**
     * mifidInstrumentID
     */
    private final MifidInstrumentIdOptionalField mifidInstrumentIdOptional = new MifidInstrumentIdOptionalField();

    /**
     * miFIDTransactionID
     */
    private final MifidTransactionIdField mifidTransactionId = new MifidTransactionIdField();

    /**
     * mifidPrice
     */
    private final MifidPriceOptionalField mifidPriceOptional = new MifidPriceOptionalField();

    /**
     * mifidQuantity
     */
    private final MifidQuantityField mifidQuantity = new MifidQuantityField();

    /**
     * mifidPriceNotation
     */
    private final MifidPriceNotationField mifidPriceNotation = new MifidPriceNotationField();

    /**
     * mifidCurrency
     */
    private final MifidCurrencyField mifidCurrency = new MifidCurrencyField();

    /**
     * miFIDQtyinMsrmtUnitNotation
     */
    private final MifidQtyInMsrmtUnitNotationField mifidQtyInMsrmtUnitNotation = new MifidQtyInMsrmtUnitNotationField();

    /**
     * mifidQuantityMeasurementUnit
     */
    private final MifidQuantityMeasurementUnitField mifidQuantityMeasurementUnit = new MifidQuantityMeasurementUnitField();

    /**
     * miFIDNotionalAmount
     */
    private final MifidNotionalAmountField mifidNotionalAmount = new MifidNotionalAmountField();

    /**
     * notionalCurrency
     */
    private final NotionalCurrencyField notionalCurrency = new NotionalCurrencyField();

    /**
     * miFIDClearingFlag
     */
    private final MifidClearingFlagField mifidClearingFlag = new MifidClearingFlagField();

    /**
     * efficientMMTMarketMechanism
     */
    private final EfficientMmtMarketMechanismField efficientMmtMarketMechanism = new EfficientMmtMarketMechanismField();

    /**
     * efficientMMTTradingMode
     */
    private final EfficientMmtTradingModeField efficientMmtTradingMode = new EfficientMmtTradingModeField();

    /**
     * efficientMMTTransactionCategory
     */
    private final EfficientMmtTransactionCategoryField efficientMmtTransactionCategory = new EfficientMmtTransactionCategoryField();

    /**
     * efficientMMTNegotiationIndicator
     */
    private final EfficientMmtNegotiationIndicatorField efficientMmtNegotiationIndicator = new EfficientMmtNegotiationIndicatorField();

    /**
     * efficientMMTAgencyCrossTradeIndicator
     */
    private final EfficientMmtAgencyCrossTradeIndicatorField efficientMmtAgencyCrossTradeIndicator = new EfficientMmtAgencyCrossTradeIndicatorField();

    /**
     * efficientMMTModificationIndicator
     */
    private final EfficientMmtModificationIndicatorField efficientMmtModificationIndicator = new EfficientMmtModificationIndicatorField();

    /**
     * efficientMMTBenchmarkIndicator
     */
    private final EfficientMmtBenchmarkIndicatorField efficientMmtBenchmarkIndicator = new EfficientMmtBenchmarkIndicatorField();

    /**
     * efficientMMTSpecialDividendIndicator
     */
    private final EfficientMmtSpecialDividendIndicatorField efficientMmtSpecialDividendIndicator = new EfficientMmtSpecialDividendIndicatorField();

    /**
     * efficientMMTOffBookAutomatedIndicator
     */
    private final EfficientMmtOffBookAutomatedIndicatorField efficientMmtOffBookAutomatedIndicator = new EfficientMmtOffBookAutomatedIndicatorField();

    /**
     * efficientMMTContributiontoPrice
     */
    private final EfficientMmtContributiontoPriceField efficientMmtContributiontoPrice = new EfficientMmtContributiontoPriceField();

    /**
     * efficientMMTAlgorithmicIndicator
     */
    private final EfficientMmtAlgorithmicIndicatorField efficientMmtAlgorithmicIndicator = new EfficientMmtAlgorithmicIndicatorField();

    /**
     * efficientMMTPublicationMode
     */
    private final EfficientMmtPublicationModeField efficientMmtPublicationMode = new EfficientMmtPublicationModeField();

    /**
     * efficientMMTPostTradeDeferral
     */
    private final EfficientMmtPostTradeDeferralField efficientMmtPostTradeDeferral = new EfficientMmtPostTradeDeferralField();

    /**
     * efficientMMTDuplicativeIndicator
     */
    private final EfficientMmtDuplicativeIndicatorField efficientMmtDuplicativeIndicator = new EfficientMmtDuplicativeIndicatorField();

    /**
     * tradeReference
     */
    private final TradeReferenceField tradeReference = new TradeReferenceField();

    /**
     * originalReportTimestamp
     */
    private final OriginalReportTimestampField originalReportTimestamp = new OriginalReportTimestampField();

    /**
     * priceMultiplier
     */
    private final PriceMultiplierField priceMultiplier = new PriceMultiplierField();

    /**
     * priceMultiplierDecimals
     */
    private final PriceMultiplierDecimalsField priceMultiplierDecimals = new PriceMultiplierDecimalsField();

    /**
     * venue
     */
    private final VenueField venue = new VenueField();

    /**
     * miFIDEmissionAllowanceType
     */
    private final MifidEmissionAllowanceTypeField mifidEmissionAllowanceType = new MifidEmissionAllowanceTypeField();

    /**
     * longTradeReference
     */
    private final LongTradeReferenceField longTradeReference = new LongTradeReferenceField();

    /**
     * aPAOrigin
     */
    private final ApaOriginField apaOrigin = new ApaOriginField();

    /**
     * tradeUniqueIdentifier
     */
    private final TradeUniqueIdentifierField tradeUniqueIdentifier = new TradeUniqueIdentifierField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNum, rebroadcastIndicator, emm, eventTime, tradingDateTime, publicationDateTime, tradeType, mifidInstrumentIdTypeOptional, mifidInstrumentIdOptional, mifidTransactionId, mifidPriceOptional, mifidQuantity, mifidPriceNotation, mifidCurrency, mifidQtyInMsrmtUnitNotation, mifidQuantityMeasurementUnit, mifidNotionalAmount, notionalCurrency, mifidClearingFlag, efficientMmtMarketMechanism, efficientMmtTradingMode, efficientMmtTransactionCategory, efficientMmtNegotiationIndicator, efficientMmtAgencyCrossTradeIndicator, efficientMmtModificationIndicator, efficientMmtBenchmarkIndicator, efficientMmtSpecialDividendIndicator, efficientMmtOffBookAutomatedIndicator, efficientMmtContributiontoPrice, efficientMmtAlgorithmicIndicator, efficientMmtPublicationMode, efficientMmtPostTradeDeferral, efficientMmtDuplicativeIndicator, tradeReference, originalReportTimestamp, priceMultiplier, priceMultiplierDecimals, venue, mifidEmissionAllowanceType, longTradeReference, apaOrigin, tradeUniqueIdentifier);

    private byte[] buffer;

    private boolean decoded;

    /**
     * mDSeqNum
     *
     * @return the MdSeqNum field
     */
    public MdSeqNumField mdSeqNum() {
        return mdSeqNum;
    }

    /**
     * rebroadcastIndicator
     *
     * @return the RebroadcastIndicator field
     */
    public RebroadcastIndicatorField rebroadcastIndicator() {
        return rebroadcastIndicator;
    }

    /**
     * eMM
     *
     * @return the Emm field
     */
    public EmmField emm() {
        return emm;
    }

    /**
     * eventTime
     *
     * @return the EventTime field
     */
    public EventTimeField eventTime() {
        return eventTime;
    }

    /**
     * tradingDateTime
     *
     * @return the TradingDateTime field
     */
    public TradingDateTimeField tradingDateTime() {
        return tradingDateTime;
    }

    /**
     * publicationDateTime
     *
     * @return the PublicationDateTime field
     */
    public PublicationDateTimeField publicationDateTime() {
        return publicationDateTime;
    }

    /**
     * tradeType
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * mifidInstrumentIdType
     *
     * @return the MifidInstrumentIdTypeOptional field
     */
    public MifidInstrumentIdTypeOptionalField mifidInstrumentIdTypeOptional() {
        return mifidInstrumentIdTypeOptional;
    }

    /**
     * mifidInstrumentID
     *
     * @return the MifidInstrumentIdOptional field
     */
    public MifidInstrumentIdOptionalField mifidInstrumentIdOptional() {
        return mifidInstrumentIdOptional;
    }

    /**
     * miFIDTransactionID
     *
     * @return the MifidTransactionId field
     */
    public MifidTransactionIdField mifidTransactionId() {
        return mifidTransactionId;
    }

    /**
     * mifidPrice
     *
     * @return the MifidPriceOptional field
     */
    public MifidPriceOptionalField mifidPriceOptional() {
        return mifidPriceOptional;
    }

    /**
     * mifidQuantity
     *
     * @return the MifidQuantity field
     */
    public MifidQuantityField mifidQuantity() {
        return mifidQuantity;
    }

    /**
     * mifidPriceNotation
     *
     * @return the MifidPriceNotation field
     */
    public MifidPriceNotationField mifidPriceNotation() {
        return mifidPriceNotation;
    }

    /**
     * mifidCurrency
     *
     * @return the MifidCurrency field
     */
    public MifidCurrencyField mifidCurrency() {
        return mifidCurrency;
    }

    /**
     * miFIDQtyinMsrmtUnitNotation
     *
     * @return the MifidQtyInMsrmtUnitNotation field
     */
    public MifidQtyInMsrmtUnitNotationField mifidQtyInMsrmtUnitNotation() {
        return mifidQtyInMsrmtUnitNotation;
    }

    /**
     * mifidQuantityMeasurementUnit
     *
     * @return the MifidQuantityMeasurementUnit field
     */
    public MifidQuantityMeasurementUnitField mifidQuantityMeasurementUnit() {
        return mifidQuantityMeasurementUnit;
    }

    /**
     * miFIDNotionalAmount
     *
     * @return the MifidNotionalAmount field
     */
    public MifidNotionalAmountField mifidNotionalAmount() {
        return mifidNotionalAmount;
    }

    /**
     * notionalCurrency
     *
     * @return the NotionalCurrency field
     */
    public NotionalCurrencyField notionalCurrency() {
        return notionalCurrency;
    }

    /**
     * miFIDClearingFlag
     *
     * @return the MifidClearingFlag field
     */
    public MifidClearingFlagField mifidClearingFlag() {
        return mifidClearingFlag;
    }

    /**
     * efficientMMTMarketMechanism
     *
     * @return the EfficientMmtMarketMechanism field
     */
    public EfficientMmtMarketMechanismField efficientMmtMarketMechanism() {
        return efficientMmtMarketMechanism;
    }

    /**
     * efficientMMTTradingMode
     *
     * @return the EfficientMmtTradingMode field
     */
    public EfficientMmtTradingModeField efficientMmtTradingMode() {
        return efficientMmtTradingMode;
    }

    /**
     * efficientMMTTransactionCategory
     *
     * @return the EfficientMmtTransactionCategory field
     */
    public EfficientMmtTransactionCategoryField efficientMmtTransactionCategory() {
        return efficientMmtTransactionCategory;
    }

    /**
     * efficientMMTNegotiationIndicator
     *
     * @return the EfficientMmtNegotiationIndicator field
     */
    public EfficientMmtNegotiationIndicatorField efficientMmtNegotiationIndicator() {
        return efficientMmtNegotiationIndicator;
    }

    /**
     * efficientMMTAgencyCrossTradeIndicator
     *
     * @return the EfficientMmtAgencyCrossTradeIndicator field
     */
    public EfficientMmtAgencyCrossTradeIndicatorField efficientMmtAgencyCrossTradeIndicator() {
        return efficientMmtAgencyCrossTradeIndicator;
    }

    /**
     * efficientMMTModificationIndicator
     *
     * @return the EfficientMmtModificationIndicator field
     */
    public EfficientMmtModificationIndicatorField efficientMmtModificationIndicator() {
        return efficientMmtModificationIndicator;
    }

    /**
     * efficientMMTBenchmarkIndicator
     *
     * @return the EfficientMmtBenchmarkIndicator field
     */
    public EfficientMmtBenchmarkIndicatorField efficientMmtBenchmarkIndicator() {
        return efficientMmtBenchmarkIndicator;
    }

    /**
     * efficientMMTSpecialDividendIndicator
     *
     * @return the EfficientMmtSpecialDividendIndicator field
     */
    public EfficientMmtSpecialDividendIndicatorField efficientMmtSpecialDividendIndicator() {
        return efficientMmtSpecialDividendIndicator;
    }

    /**
     * efficientMMTOffBookAutomatedIndicator
     *
     * @return the EfficientMmtOffBookAutomatedIndicator field
     */
    public EfficientMmtOffBookAutomatedIndicatorField efficientMmtOffBookAutomatedIndicator() {
        return efficientMmtOffBookAutomatedIndicator;
    }

    /**
     * efficientMMTContributiontoPrice
     *
     * @return the EfficientMmtContributiontoPrice field
     */
    public EfficientMmtContributiontoPriceField efficientMmtContributiontoPrice() {
        return efficientMmtContributiontoPrice;
    }

    /**
     * efficientMMTAlgorithmicIndicator
     *
     * @return the EfficientMmtAlgorithmicIndicator field
     */
    public EfficientMmtAlgorithmicIndicatorField efficientMmtAlgorithmicIndicator() {
        return efficientMmtAlgorithmicIndicator;
    }

    /**
     * efficientMMTPublicationMode
     *
     * @return the EfficientMmtPublicationMode field
     */
    public EfficientMmtPublicationModeField efficientMmtPublicationMode() {
        return efficientMmtPublicationMode;
    }

    /**
     * efficientMMTPostTradeDeferral
     *
     * @return the EfficientMmtPostTradeDeferral field
     */
    public EfficientMmtPostTradeDeferralField efficientMmtPostTradeDeferral() {
        return efficientMmtPostTradeDeferral;
    }

    /**
     * efficientMMTDuplicativeIndicator
     *
     * @return the EfficientMmtDuplicativeIndicator field
     */
    public EfficientMmtDuplicativeIndicatorField efficientMmtDuplicativeIndicator() {
        return efficientMmtDuplicativeIndicator;
    }

    /**
     * tradeReference
     *
     * @return the TradeReference field
     */
    public TradeReferenceField tradeReference() {
        return tradeReference;
    }

    /**
     * originalReportTimestamp
     *
     * @return the OriginalReportTimestamp field
     */
    public OriginalReportTimestampField originalReportTimestamp() {
        return originalReportTimestamp;
    }

    /**
     * priceMultiplier
     *
     * @return the PriceMultiplier field
     */
    public PriceMultiplierField priceMultiplier() {
        return priceMultiplier;
    }

    /**
     * priceMultiplierDecimals
     *
     * @return the PriceMultiplierDecimals field
     */
    public PriceMultiplierDecimalsField priceMultiplierDecimals() {
        return priceMultiplierDecimals;
    }

    /**
     * venue
     *
     * @return the Venue field
     */
    public VenueField venue() {
        return venue;
    }

    /**
     * miFIDEmissionAllowanceType
     *
     * @return the MifidEmissionAllowanceType field
     */
    public MifidEmissionAllowanceTypeField mifidEmissionAllowanceType() {
        return mifidEmissionAllowanceType;
    }

    /**
     * longTradeReference
     *
     * @return the LongTradeReference field
     */
    public LongTradeReferenceField longTradeReference() {
        return longTradeReference;
    }

    /**
     * aPAOrigin
     *
     * @return the ApaOrigin field
     */
    public ApaOriginField apaOrigin() {
        return apaOrigin;
    }

    /**
     * tradeUniqueIdentifier
     *
     * @return the TradeUniqueIdentifier field
     */
    public TradeUniqueIdentifierField tradeUniqueIdentifier() {
        return tradeUniqueIdentifier;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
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
        return Optional.ofNullable(eventTime.value());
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
        if (!mdSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MdSeqNumField.BYTE_LENGTH;
        if (!rebroadcastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RebroadcastIndicatorField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!eventTime.parse(data, cursor)) {
            return false;
        }
        cursor += EventTimeField.BYTE_LENGTH;
        if (!tradingDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateTimeField.BYTE_LENGTH;
        if (!publicationDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += PublicationDateTimeField.BYTE_LENGTH;
        if (!tradeType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTypeField.BYTE_LENGTH;
        if (!mifidInstrumentIdTypeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MifidInstrumentIdTypeOptionalField.BYTE_LENGTH;
        if (!mifidInstrumentIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MifidInstrumentIdOptionalField.BYTE_LENGTH;
        if (!mifidTransactionId.parse(data, cursor)) {
            return false;
        }
        cursor += MifidTransactionIdField.BYTE_LENGTH;
        if (!mifidPriceOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MifidPriceOptionalField.BYTE_LENGTH;
        if (!mifidQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MifidQuantityField.BYTE_LENGTH;
        if (!mifidPriceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += MifidPriceNotationField.BYTE_LENGTH;
        if (!mifidCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += MifidCurrencyField.BYTE_LENGTH;
        if (!mifidQtyInMsrmtUnitNotation.parse(data, cursor)) {
            return false;
        }
        cursor += MifidQtyInMsrmtUnitNotationField.BYTE_LENGTH;
        if (!mifidQuantityMeasurementUnit.parse(data, cursor)) {
            return false;
        }
        cursor += MifidQuantityMeasurementUnitField.BYTE_LENGTH;
        if (!mifidNotionalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += MifidNotionalAmountField.BYTE_LENGTH;
        if (!notionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalCurrencyField.BYTE_LENGTH;
        if (!mifidClearingFlag.parse(data, cursor)) {
            return false;
        }
        cursor += MifidClearingFlagField.BYTE_LENGTH;
        if (!efficientMmtMarketMechanism.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtMarketMechanismField.BYTE_LENGTH;
        if (!efficientMmtTradingMode.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtTradingModeField.BYTE_LENGTH;
        if (!efficientMmtTransactionCategory.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtTransactionCategoryField.BYTE_LENGTH;
        if (!efficientMmtNegotiationIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtNegotiationIndicatorField.BYTE_LENGTH;
        if (!efficientMmtAgencyCrossTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtAgencyCrossTradeIndicatorField.BYTE_LENGTH;
        if (!efficientMmtModificationIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtModificationIndicatorField.BYTE_LENGTH;
        if (!efficientMmtBenchmarkIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtBenchmarkIndicatorField.BYTE_LENGTH;
        if (!efficientMmtSpecialDividendIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtSpecialDividendIndicatorField.BYTE_LENGTH;
        if (!efficientMmtOffBookAutomatedIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtOffBookAutomatedIndicatorField.BYTE_LENGTH;
        if (!efficientMmtContributiontoPrice.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtContributiontoPriceField.BYTE_LENGTH;
        if (!efficientMmtAlgorithmicIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtAlgorithmicIndicatorField.BYTE_LENGTH;
        if (!efficientMmtPublicationMode.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtPublicationModeField.BYTE_LENGTH;
        if (!efficientMmtPostTradeDeferral.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtPostTradeDeferralField.BYTE_LENGTH;
        if (!efficientMmtDuplicativeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EfficientMmtDuplicativeIndicatorField.BYTE_LENGTH;
        if (!tradeReference.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReferenceField.BYTE_LENGTH;
        if (!originalReportTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalReportTimestampField.BYTE_LENGTH;
        if (!priceMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += PriceMultiplierField.BYTE_LENGTH;
        if (!priceMultiplierDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += PriceMultiplierDecimalsField.BYTE_LENGTH;
        if (!venue.parse(data, cursor)) {
            return false;
        }
        cursor += VenueField.BYTE_LENGTH;
        if (!mifidEmissionAllowanceType.parse(data, cursor)) {
            return false;
        }
        cursor += MifidEmissionAllowanceTypeField.BYTE_LENGTH;
        if (!longTradeReference.parse(data, cursor)) {
            return false;
        }
        cursor += LongTradeReferenceField.BYTE_LENGTH;
        if (!apaOrigin.parse(data, cursor)) {
            return false;
        }
        cursor += ApaOriginField.BYTE_LENGTH;
        return tradeUniqueIdentifier.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mdSeqNum.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = eventTime.encode(data, cursor);
        cursor = tradingDateTime.encode(data, cursor);
        cursor = publicationDateTime.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        cursor = mifidInstrumentIdTypeOptional.encode(data, cursor);
        cursor = mifidInstrumentIdOptional.encode(data, cursor);
        cursor = mifidTransactionId.encode(data, cursor);
        cursor = mifidPriceOptional.encode(data, cursor);
        cursor = mifidQuantity.encode(data, cursor);
        cursor = mifidPriceNotation.encode(data, cursor);
        cursor = mifidCurrency.encode(data, cursor);
        cursor = mifidQtyInMsrmtUnitNotation.encode(data, cursor);
        cursor = mifidQuantityMeasurementUnit.encode(data, cursor);
        cursor = mifidNotionalAmount.encode(data, cursor);
        cursor = notionalCurrency.encode(data, cursor);
        cursor = mifidClearingFlag.encode(data, cursor);
        cursor = efficientMmtMarketMechanism.encode(data, cursor);
        cursor = efficientMmtTradingMode.encode(data, cursor);
        cursor = efficientMmtTransactionCategory.encode(data, cursor);
        cursor = efficientMmtNegotiationIndicator.encode(data, cursor);
        cursor = efficientMmtAgencyCrossTradeIndicator.encode(data, cursor);
        cursor = efficientMmtModificationIndicator.encode(data, cursor);
        cursor = efficientMmtBenchmarkIndicator.encode(data, cursor);
        cursor = efficientMmtSpecialDividendIndicator.encode(data, cursor);
        cursor = efficientMmtOffBookAutomatedIndicator.encode(data, cursor);
        cursor = efficientMmtContributiontoPrice.encode(data, cursor);
        cursor = efficientMmtAlgorithmicIndicator.encode(data, cursor);
        cursor = efficientMmtPublicationMode.encode(data, cursor);
        cursor = efficientMmtPostTradeDeferral.encode(data, cursor);
        cursor = efficientMmtDuplicativeIndicator.encode(data, cursor);
        cursor = tradeReference.encode(data, cursor);
        cursor = originalReportTimestamp.encode(data, cursor);
        cursor = priceMultiplier.encode(data, cursor);
        cursor = priceMultiplierDecimals.encode(data, cursor);
        cursor = venue.encode(data, cursor);
        cursor = mifidEmissionAllowanceType.encode(data, cursor);
        cursor = longTradeReference.encode(data, cursor);
        cursor = apaOrigin.encode(data, cursor);
        cursor = tradeUniqueIdentifier.encode(data, cursor);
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
            case "MdSeqNum" -> Optional.of(mdSeqNum);
            case "RebroadcastIndicator" -> Optional.of(rebroadcastIndicator);
            case "Emm" -> Optional.of(emm);
            case "EventTime" -> Optional.of(eventTime);
            case "TradingDateTime" -> Optional.of(tradingDateTime);
            case "PublicationDateTime" -> Optional.of(publicationDateTime);
            case "TradeType" -> Optional.of(tradeType);
            case "MifidInstrumentIdTypeOptional" -> Optional.of(mifidInstrumentIdTypeOptional);
            case "MifidInstrumentIdOptional" -> Optional.of(mifidInstrumentIdOptional);
            case "MifidTransactionId" -> Optional.of(mifidTransactionId);
            case "MifidPriceOptional" -> Optional.of(mifidPriceOptional);
            case "MifidQuantity" -> Optional.of(mifidQuantity);
            case "MifidPriceNotation" -> Optional.of(mifidPriceNotation);
            case "MifidCurrency" -> Optional.of(mifidCurrency);
            case "MifidQtyInMsrmtUnitNotation" -> Optional.of(mifidQtyInMsrmtUnitNotation);
            case "MifidQuantityMeasurementUnit" -> Optional.of(mifidQuantityMeasurementUnit);
            case "MifidNotionalAmount" -> Optional.of(mifidNotionalAmount);
            case "NotionalCurrency" -> Optional.of(notionalCurrency);
            case "MifidClearingFlag" -> Optional.of(mifidClearingFlag);
            case "EfficientMmtMarketMechanism" -> Optional.of(efficientMmtMarketMechanism);
            case "EfficientMmtTradingMode" -> Optional.of(efficientMmtTradingMode);
            case "EfficientMmtTransactionCategory" -> Optional.of(efficientMmtTransactionCategory);
            case "EfficientMmtNegotiationIndicator" -> Optional.of(efficientMmtNegotiationIndicator);
            case "EfficientMmtAgencyCrossTradeIndicator" -> Optional.of(efficientMmtAgencyCrossTradeIndicator);
            case "EfficientMmtModificationIndicator" -> Optional.of(efficientMmtModificationIndicator);
            case "EfficientMmtBenchmarkIndicator" -> Optional.of(efficientMmtBenchmarkIndicator);
            case "EfficientMmtSpecialDividendIndicator" -> Optional.of(efficientMmtSpecialDividendIndicator);
            case "EfficientMmtOffBookAutomatedIndicator" -> Optional.of(efficientMmtOffBookAutomatedIndicator);
            case "EfficientMmtContributiontoPrice" -> Optional.of(efficientMmtContributiontoPrice);
            case "EfficientMmtAlgorithmicIndicator" -> Optional.of(efficientMmtAlgorithmicIndicator);
            case "EfficientMmtPublicationMode" -> Optional.of(efficientMmtPublicationMode);
            case "EfficientMmtPostTradeDeferral" -> Optional.of(efficientMmtPostTradeDeferral);
            case "EfficientMmtDuplicativeIndicator" -> Optional.of(efficientMmtDuplicativeIndicator);
            case "TradeReference" -> Optional.of(tradeReference);
            case "OriginalReportTimestamp" -> Optional.of(originalReportTimestamp);
            case "PriceMultiplier" -> Optional.of(priceMultiplier);
            case "PriceMultiplierDecimals" -> Optional.of(priceMultiplierDecimals);
            case "Venue" -> Optional.of(venue);
            case "MifidEmissionAllowanceType" -> Optional.of(mifidEmissionAllowanceType);
            case "LongTradeReference" -> Optional.of(longTradeReference);
            case "ApaOrigin" -> Optional.of(apaOrigin);
            case "TradeUniqueIdentifier" -> Optional.of(tradeUniqueIdentifier);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ApaFullTradeInformationMessage message)) {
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
        if (!(other instanceof ApaFullTradeInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
