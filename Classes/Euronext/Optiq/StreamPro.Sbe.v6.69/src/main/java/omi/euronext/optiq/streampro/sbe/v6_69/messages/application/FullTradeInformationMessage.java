package omi.euronext.optiq.streampro.sbe.v6_69.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.BlockTradeCodeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.CurrencyCoefficientField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.EffectiveDateIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.EmmField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.EndTimeVwapField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.EvaluatedPriceField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.EventTimeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MarketOfReferenceMicField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MdSeqNumField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MessagePriceNotationField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MiFidClearingFlagField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MiFidEmissionAllowanceTypeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MiFidNotionalAmountField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MiFidQtyinMsrmtUnitNotationField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MifidCurrencyField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MifidExecutionIdField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MifidInstrumentIdField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MifidInstrumentIdTypeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MifidPriceField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MifidPriceNotationField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MifidQuantityField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MifidQuantityMeasurementUnitField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MissingPriceField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtAgencyCrossTradeIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtAlgorithmicIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtBenchmarkIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtContingentTransactionIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtContributiontoPriceField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtDuplicativeIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtMarketMechanismField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtModificationIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtNegotiationIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtOffBookAutomatedIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtPortfolioTransactionIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtPostTradeDeferralField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtPreTradeTransparencyWaiverRelatedtoSizeandScaleField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtPublicationModeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtPublicationModeIlliquidField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtPublicationModeSizeSpecificField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtSpecialDividendIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtTradingModeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.MmtTransactionCategoryField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.NotionalCurrencyField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.OriginalReportTimestampField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.PostTradeDeferralFlagsField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.PriceMultiplierDecimalsField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.PriceMultiplierField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.PublicationDateTimeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.RepoSettlementDateField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.SettlementDateField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.StartTimeVwapField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.SymbolIndexOptionalField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.TradeQualifierField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.TradeReferenceField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.TradeTypeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.TradeUniqueIdentifierField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.TradingDateTimeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.TransactionTypeField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.TransparencyIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.VenueField;
import omi.euronext.optiq.streampro.sbe.v6_69.fields.VenueofPublicationField;
import omi.euronext.optiq.streampro.sbe.v6_69.structs.FullTradeInformationMessageCommercialFullTradeInfoGroups;
import omi.euronext.optiq.streampro.sbe.v6_69.types.Field;
import omi.euronext.optiq.streampro.sbe.v6_69.types.Message;
import omi.euronext.optiq.streampro.sbe.v6_69.types.PrintOptions;

/**
 * Represents the FullTradeInformationMessage message from the StreamPro protocol.
 *
 * <p>FullTradeInformationMessage</p>
 */
public final class FullTradeInformationMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 454;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Full Trade Information Message";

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
     * symbolIndex
     */
    private final SymbolIndexOptionalField symbolIndexOptional = new SymbolIndexOptionalField();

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
    private final MifidInstrumentIdTypeField mifidInstrumentIdType = new MifidInstrumentIdTypeField();

    /**
     * mifidInstrumentID
     */
    private final MifidInstrumentIdField mifidInstrumentId = new MifidInstrumentIdField();

    /**
     * mifidExecutionID
     */
    private final MifidExecutionIdField mifidExecutionId = new MifidExecutionIdField();

    /**
     * mifidPrice
     */
    private final MifidPriceField mifidPrice = new MifidPriceField();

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
    private final MiFidQtyinMsrmtUnitNotationField miFidQtyinMsrmtUnitNotation = new MiFidQtyinMsrmtUnitNotationField();

    /**
     * mifidQuantityMeasurementUnit
     */
    private final MifidQuantityMeasurementUnitField mifidQuantityMeasurementUnit = new MifidQuantityMeasurementUnitField();

    /**
     * miFIDNotionalAmount
     */
    private final MiFidNotionalAmountField miFidNotionalAmount = new MiFidNotionalAmountField();

    /**
     * notionalCurrency
     */
    private final NotionalCurrencyField notionalCurrency = new NotionalCurrencyField();

    /**
     * miFIDClearingFlag
     */
    private final MiFidClearingFlagField miFidClearingFlag = new MiFidClearingFlagField();

    /**
     * mMTMarketMechanism
     */
    private final MmtMarketMechanismField mmtMarketMechanism = new MmtMarketMechanismField();

    /**
     * mMTTradingMode
     */
    private final MmtTradingModeField mmtTradingMode = new MmtTradingModeField();

    /**
     * mMTTransactionCategory
     */
    private final MmtTransactionCategoryField mmtTransactionCategory = new MmtTransactionCategoryField();

    /**
     * mMTNegotiationIndicator
     */
    private final MmtNegotiationIndicatorField mmtNegotiationIndicator = new MmtNegotiationIndicatorField();

    /**
     * mMTAgencyCrossTradeIndicator
     */
    private final MmtAgencyCrossTradeIndicatorField mmtAgencyCrossTradeIndicator = new MmtAgencyCrossTradeIndicatorField();

    /**
     * mMTModificationIndicator
     */
    private final MmtModificationIndicatorField mmtModificationIndicator = new MmtModificationIndicatorField();

    /**
     * mMTBenchmarkIndicator
     */
    private final MmtBenchmarkIndicatorField mmtBenchmarkIndicator = new MmtBenchmarkIndicatorField();

    /**
     * mMTSpecialDividendIndicator
     */
    private final MmtSpecialDividendIndicatorField mmtSpecialDividendIndicator = new MmtSpecialDividendIndicatorField();

    /**
     * mMTOffBookAutomatedIndicator
     */
    private final MmtOffBookAutomatedIndicatorField mmtOffBookAutomatedIndicator = new MmtOffBookAutomatedIndicatorField();

    /**
     * mMTContributiontoPrice
     */
    private final MmtContributiontoPriceField mmtContributiontoPrice = new MmtContributiontoPriceField();

    /**
     * mMTAlgorithmicIndicator
     */
    private final MmtAlgorithmicIndicatorField mmtAlgorithmicIndicator = new MmtAlgorithmicIndicatorField();

    /**
     * mMTPublicationMode
     */
    private final MmtPublicationModeField mmtPublicationMode = new MmtPublicationModeField();

    /**
     * mMTPostTradeDeferral
     */
    private final MmtPostTradeDeferralField mmtPostTradeDeferral = new MmtPostTradeDeferralField();

    /**
     * mMTDuplicativeIndicator
     */
    private final MmtDuplicativeIndicatorField mmtDuplicativeIndicator = new MmtDuplicativeIndicatorField();

    /**
     * TradeQualifier_set bit set
     */
    private final TradeQualifierField tradeQualifier = new TradeQualifierField();

    /**
     * transactionType
     */
    private final TransactionTypeField transactionType = new TransactionTypeField();

    /**
     * effectiveDateIndicator
     */
    private final EffectiveDateIndicatorField effectiveDateIndicator = new EffectiveDateIndicatorField();

    /**
     * blockTradeCode
     */
    private final BlockTradeCodeField blockTradeCode = new BlockTradeCodeField();

    /**
     * tradeReference
     */
    private final TradeReferenceField tradeReference = new TradeReferenceField();

    /**
     * originalReportTimestamp
     */
    private final OriginalReportTimestampField originalReportTimestamp = new OriginalReportTimestampField();

    /**
     * transparencyIndicator
     */
    private final TransparencyIndicatorField transparencyIndicator = new TransparencyIndicatorField();

    /**
     * currencyCoefficient
     */
    private final CurrencyCoefficientField currencyCoefficient = new CurrencyCoefficientField();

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
     * startTimeVwap
     */
    private final StartTimeVwapField startTimeVwap = new StartTimeVwapField();

    /**
     * endTimeVwap
     */
    private final EndTimeVwapField endTimeVwap = new EndTimeVwapField();

    /**
     * miFIDEmissionAllowanceType
     */
    private final MiFidEmissionAllowanceTypeField miFidEmissionAllowanceType = new MiFidEmissionAllowanceTypeField();

    /**
     * marketOfReferenceMIC
     */
    private final MarketOfReferenceMicField marketOfReferenceMic = new MarketOfReferenceMicField();

    /**
     * evaluatedPrice
     */
    private final EvaluatedPriceField evaluatedPrice = new EvaluatedPriceField();

    /**
     * messagePriceNotation
     */
    private final MessagePriceNotationField messagePriceNotation = new MessagePriceNotationField();

    /**
     * settlementDate
     */
    private final SettlementDateField settlementDate = new SettlementDateField();

    /**
     * repoSettlementDate
     */
    private final RepoSettlementDateField repoSettlementDate = new RepoSettlementDateField();

    /**
     * tradeUniqueIdentifier
     */
    private final TradeUniqueIdentifierField tradeUniqueIdentifier = new TradeUniqueIdentifierField();

    /**
     * missingPrice
     */
    private final MissingPriceField missingPrice = new MissingPriceField();

    /**
     * mMTPreTradeTransparencyWaiverRelatedtoSizeandScale
     */
    private final MmtPreTradeTransparencyWaiverRelatedtoSizeandScaleField mmtPreTradeTransparencyWaiverRelatedtoSizeandScale = new MmtPreTradeTransparencyWaiverRelatedtoSizeandScaleField();

    /**
     * mMTPortfolioTransactionIndicator
     */
    private final MmtPortfolioTransactionIndicatorField mmtPortfolioTransactionIndicator = new MmtPortfolioTransactionIndicatorField();

    /**
     * mMTContingentTransactionIndicator
     */
    private final MmtContingentTransactionIndicatorField mmtContingentTransactionIndicator = new MmtContingentTransactionIndicatorField();

    /**
     * mMTPublicationModeIlliquid
     */
    private final MmtPublicationModeIlliquidField mmtPublicationModeIlliquid = new MmtPublicationModeIlliquidField();

    /**
     * mMTPublicationModeSizeSpecific
     */
    private final MmtPublicationModeSizeSpecificField mmtPublicationModeSizeSpecific = new MmtPublicationModeSizeSpecificField();

    /**
     * venueofPublication
     */
    private final VenueofPublicationField venueofPublication = new VenueofPublicationField();

    /**
     * postTradeDeferralFlags
     */
    private final PostTradeDeferralFlagsField postTradeDeferralFlags = new PostTradeDeferralFlagsField();

    /**
     * CommercialFullTradeInfo Block
     */
    private final FullTradeInformationMessageCommercialFullTradeInfoGroups fullTradeInformationMessageCommercialFullTradeInfoGroups = new FullTradeInformationMessageCommercialFullTradeInfoGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNum, rebroadcastIndicator, emm, eventTime, symbolIndexOptional, tradingDateTime, publicationDateTime, tradeType, mifidInstrumentIdType, mifidInstrumentId, mifidExecutionId, mifidPrice, mifidQuantity, mifidPriceNotation, mifidCurrency, miFidQtyinMsrmtUnitNotation, mifidQuantityMeasurementUnit, miFidNotionalAmount, notionalCurrency, miFidClearingFlag, mmtMarketMechanism, mmtTradingMode, mmtTransactionCategory, mmtNegotiationIndicator, mmtAgencyCrossTradeIndicator, mmtModificationIndicator, mmtBenchmarkIndicator, mmtSpecialDividendIndicator, mmtOffBookAutomatedIndicator, mmtContributiontoPrice, mmtAlgorithmicIndicator, mmtPublicationMode, mmtPostTradeDeferral, mmtDuplicativeIndicator, tradeQualifier, transactionType, effectiveDateIndicator, blockTradeCode, tradeReference, originalReportTimestamp, transparencyIndicator, currencyCoefficient, priceMultiplier, priceMultiplierDecimals, venue, startTimeVwap, endTimeVwap, miFidEmissionAllowanceType, marketOfReferenceMic, evaluatedPrice, messagePriceNotation, settlementDate, repoSettlementDate, tradeUniqueIdentifier, missingPrice, mmtPreTradeTransparencyWaiverRelatedtoSizeandScale, mmtPortfolioTransactionIndicator, mmtContingentTransactionIndicator, mmtPublicationModeIlliquid, mmtPublicationModeSizeSpecific, venueofPublication, postTradeDeferralFlags);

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
     * symbolIndex
     *
     * @return the SymbolIndexOptional field
     */
    public SymbolIndexOptionalField symbolIndexOptional() {
        return symbolIndexOptional;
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
     * @return the MifidInstrumentIdType field
     */
    public MifidInstrumentIdTypeField mifidInstrumentIdType() {
        return mifidInstrumentIdType;
    }

    /**
     * mifidInstrumentID
     *
     * @return the MifidInstrumentId field
     */
    public MifidInstrumentIdField mifidInstrumentId() {
        return mifidInstrumentId;
    }

    /**
     * mifidExecutionID
     *
     * @return the MifidExecutionId field
     */
    public MifidExecutionIdField mifidExecutionId() {
        return mifidExecutionId;
    }

    /**
     * mifidPrice
     *
     * @return the MifidPrice field
     */
    public MifidPriceField mifidPrice() {
        return mifidPrice;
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
     * @return the MiFidQtyinMsrmtUnitNotation field
     */
    public MiFidQtyinMsrmtUnitNotationField miFidQtyinMsrmtUnitNotation() {
        return miFidQtyinMsrmtUnitNotation;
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
     * @return the MiFidNotionalAmount field
     */
    public MiFidNotionalAmountField miFidNotionalAmount() {
        return miFidNotionalAmount;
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
     * @return the MiFidClearingFlag field
     */
    public MiFidClearingFlagField miFidClearingFlag() {
        return miFidClearingFlag;
    }

    /**
     * mMTMarketMechanism
     *
     * @return the MmtMarketMechanism field
     */
    public MmtMarketMechanismField mmtMarketMechanism() {
        return mmtMarketMechanism;
    }

    /**
     * mMTTradingMode
     *
     * @return the MmtTradingMode field
     */
    public MmtTradingModeField mmtTradingMode() {
        return mmtTradingMode;
    }

    /**
     * mMTTransactionCategory
     *
     * @return the MmtTransactionCategory field
     */
    public MmtTransactionCategoryField mmtTransactionCategory() {
        return mmtTransactionCategory;
    }

    /**
     * mMTNegotiationIndicator
     *
     * @return the MmtNegotiationIndicator field
     */
    public MmtNegotiationIndicatorField mmtNegotiationIndicator() {
        return mmtNegotiationIndicator;
    }

    /**
     * mMTAgencyCrossTradeIndicator
     *
     * @return the MmtAgencyCrossTradeIndicator field
     */
    public MmtAgencyCrossTradeIndicatorField mmtAgencyCrossTradeIndicator() {
        return mmtAgencyCrossTradeIndicator;
    }

    /**
     * mMTModificationIndicator
     *
     * @return the MmtModificationIndicator field
     */
    public MmtModificationIndicatorField mmtModificationIndicator() {
        return mmtModificationIndicator;
    }

    /**
     * mMTBenchmarkIndicator
     *
     * @return the MmtBenchmarkIndicator field
     */
    public MmtBenchmarkIndicatorField mmtBenchmarkIndicator() {
        return mmtBenchmarkIndicator;
    }

    /**
     * mMTSpecialDividendIndicator
     *
     * @return the MmtSpecialDividendIndicator field
     */
    public MmtSpecialDividendIndicatorField mmtSpecialDividendIndicator() {
        return mmtSpecialDividendIndicator;
    }

    /**
     * mMTOffBookAutomatedIndicator
     *
     * @return the MmtOffBookAutomatedIndicator field
     */
    public MmtOffBookAutomatedIndicatorField mmtOffBookAutomatedIndicator() {
        return mmtOffBookAutomatedIndicator;
    }

    /**
     * mMTContributiontoPrice
     *
     * @return the MmtContributiontoPrice field
     */
    public MmtContributiontoPriceField mmtContributiontoPrice() {
        return mmtContributiontoPrice;
    }

    /**
     * mMTAlgorithmicIndicator
     *
     * @return the MmtAlgorithmicIndicator field
     */
    public MmtAlgorithmicIndicatorField mmtAlgorithmicIndicator() {
        return mmtAlgorithmicIndicator;
    }

    /**
     * mMTPublicationMode
     *
     * @return the MmtPublicationMode field
     */
    public MmtPublicationModeField mmtPublicationMode() {
        return mmtPublicationMode;
    }

    /**
     * mMTPostTradeDeferral
     *
     * @return the MmtPostTradeDeferral field
     */
    public MmtPostTradeDeferralField mmtPostTradeDeferral() {
        return mmtPostTradeDeferral;
    }

    /**
     * mMTDuplicativeIndicator
     *
     * @return the MmtDuplicativeIndicator field
     */
    public MmtDuplicativeIndicatorField mmtDuplicativeIndicator() {
        return mmtDuplicativeIndicator;
    }

    /**
     * TradeQualifier_set bit set
     *
     * @return the TradeQualifier field
     */
    public TradeQualifierField tradeQualifier() {
        return tradeQualifier;
    }

    /**
     * transactionType
     *
     * @return the TransactionType field
     */
    public TransactionTypeField transactionType() {
        return transactionType;
    }

    /**
     * effectiveDateIndicator
     *
     * @return the EffectiveDateIndicator field
     */
    public EffectiveDateIndicatorField effectiveDateIndicator() {
        return effectiveDateIndicator;
    }

    /**
     * blockTradeCode
     *
     * @return the BlockTradeCode field
     */
    public BlockTradeCodeField blockTradeCode() {
        return blockTradeCode;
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
     * transparencyIndicator
     *
     * @return the TransparencyIndicator field
     */
    public TransparencyIndicatorField transparencyIndicator() {
        return transparencyIndicator;
    }

    /**
     * currencyCoefficient
     *
     * @return the CurrencyCoefficient field
     */
    public CurrencyCoefficientField currencyCoefficient() {
        return currencyCoefficient;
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
     * startTimeVwap
     *
     * @return the StartTimeVwap field
     */
    public StartTimeVwapField startTimeVwap() {
        return startTimeVwap;
    }

    /**
     * endTimeVwap
     *
     * @return the EndTimeVwap field
     */
    public EndTimeVwapField endTimeVwap() {
        return endTimeVwap;
    }

    /**
     * miFIDEmissionAllowanceType
     *
     * @return the MiFidEmissionAllowanceType field
     */
    public MiFidEmissionAllowanceTypeField miFidEmissionAllowanceType() {
        return miFidEmissionAllowanceType;
    }

    /**
     * marketOfReferenceMIC
     *
     * @return the MarketOfReferenceMic field
     */
    public MarketOfReferenceMicField marketOfReferenceMic() {
        return marketOfReferenceMic;
    }

    /**
     * evaluatedPrice
     *
     * @return the EvaluatedPrice field
     */
    public EvaluatedPriceField evaluatedPrice() {
        return evaluatedPrice;
    }

    /**
     * messagePriceNotation
     *
     * @return the MessagePriceNotation field
     */
    public MessagePriceNotationField messagePriceNotation() {
        return messagePriceNotation;
    }

    /**
     * settlementDate
     *
     * @return the SettlementDate field
     */
    public SettlementDateField settlementDate() {
        return settlementDate;
    }

    /**
     * repoSettlementDate
     *
     * @return the RepoSettlementDate field
     */
    public RepoSettlementDateField repoSettlementDate() {
        return repoSettlementDate;
    }

    /**
     * tradeUniqueIdentifier
     *
     * @return the TradeUniqueIdentifier field
     */
    public TradeUniqueIdentifierField tradeUniqueIdentifier() {
        return tradeUniqueIdentifier;
    }

    /**
     * missingPrice
     *
     * @return the MissingPrice field
     */
    public MissingPriceField missingPrice() {
        return missingPrice;
    }

    /**
     * mMTPreTradeTransparencyWaiverRelatedtoSizeandScale
     *
     * @return the MmtPreTradeTransparencyWaiverRelatedtoSizeandScale field
     */
    public MmtPreTradeTransparencyWaiverRelatedtoSizeandScaleField mmtPreTradeTransparencyWaiverRelatedtoSizeandScale() {
        return mmtPreTradeTransparencyWaiverRelatedtoSizeandScale;
    }

    /**
     * mMTPortfolioTransactionIndicator
     *
     * @return the MmtPortfolioTransactionIndicator field
     */
    public MmtPortfolioTransactionIndicatorField mmtPortfolioTransactionIndicator() {
        return mmtPortfolioTransactionIndicator;
    }

    /**
     * mMTContingentTransactionIndicator
     *
     * @return the MmtContingentTransactionIndicator field
     */
    public MmtContingentTransactionIndicatorField mmtContingentTransactionIndicator() {
        return mmtContingentTransactionIndicator;
    }

    /**
     * mMTPublicationModeIlliquid
     *
     * @return the MmtPublicationModeIlliquid field
     */
    public MmtPublicationModeIlliquidField mmtPublicationModeIlliquid() {
        return mmtPublicationModeIlliquid;
    }

    /**
     * mMTPublicationModeSizeSpecific
     *
     * @return the MmtPublicationModeSizeSpecific field
     */
    public MmtPublicationModeSizeSpecificField mmtPublicationModeSizeSpecific() {
        return mmtPublicationModeSizeSpecific;
    }

    /**
     * venueofPublication
     *
     * @return the VenueofPublication field
     */
    public VenueofPublicationField venueofPublication() {
        return venueofPublication;
    }

    /**
     * postTradeDeferralFlags
     *
     * @return the PostTradeDeferralFlags field
     */
    public PostTradeDeferralFlagsField postTradeDeferralFlags() {
        return postTradeDeferralFlags;
    }

    /**
     * CommercialFullTradeInfo Block
     *
     * @return the FullTradeInformationMessageCommercialFullTradeInfoGroups record
     */
    public FullTradeInformationMessageCommercialFullTradeInfoGroups fullTradeInformationMessageCommercialFullTradeInfoGroups() {
        return fullTradeInformationMessageCommercialFullTradeInfoGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + fullTradeInformationMessageCommercialFullTradeInfoGroups.byteLength() - FullTradeInformationMessageCommercialFullTradeInfoGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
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
        if (!symbolIndexOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexOptionalField.BYTE_LENGTH;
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
        if (!mifidInstrumentIdType.parse(data, cursor)) {
            return false;
        }
        cursor += MifidInstrumentIdTypeField.BYTE_LENGTH;
        if (!mifidInstrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += MifidInstrumentIdField.BYTE_LENGTH;
        if (!mifidExecutionId.parse(data, cursor)) {
            return false;
        }
        cursor += MifidExecutionIdField.BYTE_LENGTH;
        if (!mifidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MifidPriceField.BYTE_LENGTH;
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
        if (!miFidQtyinMsrmtUnitNotation.parse(data, cursor)) {
            return false;
        }
        cursor += MiFidQtyinMsrmtUnitNotationField.BYTE_LENGTH;
        if (!mifidQuantityMeasurementUnit.parse(data, cursor)) {
            return false;
        }
        cursor += MifidQuantityMeasurementUnitField.BYTE_LENGTH;
        if (!miFidNotionalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += MiFidNotionalAmountField.BYTE_LENGTH;
        if (!notionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalCurrencyField.BYTE_LENGTH;
        if (!miFidClearingFlag.parse(data, cursor)) {
            return false;
        }
        cursor += MiFidClearingFlagField.BYTE_LENGTH;
        if (!mmtMarketMechanism.parse(data, cursor)) {
            return false;
        }
        cursor += MmtMarketMechanismField.BYTE_LENGTH;
        if (!mmtTradingMode.parse(data, cursor)) {
            return false;
        }
        cursor += MmtTradingModeField.BYTE_LENGTH;
        if (!mmtTransactionCategory.parse(data, cursor)) {
            return false;
        }
        cursor += MmtTransactionCategoryField.BYTE_LENGTH;
        if (!mmtNegotiationIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtNegotiationIndicatorField.BYTE_LENGTH;
        if (!mmtAgencyCrossTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtAgencyCrossTradeIndicatorField.BYTE_LENGTH;
        if (!mmtModificationIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtModificationIndicatorField.BYTE_LENGTH;
        if (!mmtBenchmarkIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtBenchmarkIndicatorField.BYTE_LENGTH;
        if (!mmtSpecialDividendIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtSpecialDividendIndicatorField.BYTE_LENGTH;
        if (!mmtOffBookAutomatedIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtOffBookAutomatedIndicatorField.BYTE_LENGTH;
        if (!mmtContributiontoPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MmtContributiontoPriceField.BYTE_LENGTH;
        if (!mmtAlgorithmicIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtAlgorithmicIndicatorField.BYTE_LENGTH;
        if (!mmtPublicationMode.parse(data, cursor)) {
            return false;
        }
        cursor += MmtPublicationModeField.BYTE_LENGTH;
        if (!mmtPostTradeDeferral.parse(data, cursor)) {
            return false;
        }
        cursor += MmtPostTradeDeferralField.BYTE_LENGTH;
        if (!mmtDuplicativeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtDuplicativeIndicatorField.BYTE_LENGTH;
        if (!tradeQualifier.parse(data, cursor)) {
            return false;
        }
        cursor += TradeQualifierField.BYTE_LENGTH;
        if (!transactionType.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionTypeField.BYTE_LENGTH;
        if (!effectiveDateIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveDateIndicatorField.BYTE_LENGTH;
        if (!blockTradeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BlockTradeCodeField.BYTE_LENGTH;
        if (!tradeReference.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReferenceField.BYTE_LENGTH;
        if (!originalReportTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalReportTimestampField.BYTE_LENGTH;
        if (!transparencyIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TransparencyIndicatorField.BYTE_LENGTH;
        if (!currencyCoefficient.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyCoefficientField.BYTE_LENGTH;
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
        if (!startTimeVwap.parse(data, cursor)) {
            return false;
        }
        cursor += StartTimeVwapField.BYTE_LENGTH;
        if (!endTimeVwap.parse(data, cursor)) {
            return false;
        }
        cursor += EndTimeVwapField.BYTE_LENGTH;
        if (!miFidEmissionAllowanceType.parse(data, cursor)) {
            return false;
        }
        cursor += MiFidEmissionAllowanceTypeField.BYTE_LENGTH;
        if (!marketOfReferenceMic.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOfReferenceMicField.BYTE_LENGTH;
        if (!evaluatedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += EvaluatedPriceField.BYTE_LENGTH;
        if (!messagePriceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += MessagePriceNotationField.BYTE_LENGTH;
        if (!settlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDateField.BYTE_LENGTH;
        if (!repoSettlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += RepoSettlementDateField.BYTE_LENGTH;
        if (!tradeUniqueIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += TradeUniqueIdentifierField.BYTE_LENGTH;
        if (!missingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MissingPriceField.BYTE_LENGTH;
        if (!mmtPreTradeTransparencyWaiverRelatedtoSizeandScale.parse(data, cursor)) {
            return false;
        }
        cursor += MmtPreTradeTransparencyWaiverRelatedtoSizeandScaleField.BYTE_LENGTH;
        if (!mmtPortfolioTransactionIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtPortfolioTransactionIndicatorField.BYTE_LENGTH;
        if (!mmtContingentTransactionIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtContingentTransactionIndicatorField.BYTE_LENGTH;
        if (!mmtPublicationModeIlliquid.parse(data, cursor)) {
            return false;
        }
        cursor += MmtPublicationModeIlliquidField.BYTE_LENGTH;
        if (!mmtPublicationModeSizeSpecific.parse(data, cursor)) {
            return false;
        }
        cursor += MmtPublicationModeSizeSpecificField.BYTE_LENGTH;
        if (!venueofPublication.parse(data, cursor)) {
            return false;
        }
        cursor += VenueofPublicationField.BYTE_LENGTH;
        if (!postTradeDeferralFlags.parse(data, cursor)) {
            return false;
        }
        cursor += PostTradeDeferralFlagsField.BYTE_LENGTH;
        if (!fullTradeInformationMessageCommercialFullTradeInfoGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += fullTradeInformationMessageCommercialFullTradeInfoGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = mdSeqNum.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = eventTime.encode(data, cursor);
        cursor = symbolIndexOptional.encode(data, cursor);
        cursor = tradingDateTime.encode(data, cursor);
        cursor = publicationDateTime.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        cursor = mifidInstrumentIdType.encode(data, cursor);
        cursor = mifidInstrumentId.encode(data, cursor);
        cursor = mifidExecutionId.encode(data, cursor);
        cursor = mifidPrice.encode(data, cursor);
        cursor = mifidQuantity.encode(data, cursor);
        cursor = mifidPriceNotation.encode(data, cursor);
        cursor = mifidCurrency.encode(data, cursor);
        cursor = miFidQtyinMsrmtUnitNotation.encode(data, cursor);
        cursor = mifidQuantityMeasurementUnit.encode(data, cursor);
        cursor = miFidNotionalAmount.encode(data, cursor);
        cursor = notionalCurrency.encode(data, cursor);
        cursor = miFidClearingFlag.encode(data, cursor);
        cursor = mmtMarketMechanism.encode(data, cursor);
        cursor = mmtTradingMode.encode(data, cursor);
        cursor = mmtTransactionCategory.encode(data, cursor);
        cursor = mmtNegotiationIndicator.encode(data, cursor);
        cursor = mmtAgencyCrossTradeIndicator.encode(data, cursor);
        cursor = mmtModificationIndicator.encode(data, cursor);
        cursor = mmtBenchmarkIndicator.encode(data, cursor);
        cursor = mmtSpecialDividendIndicator.encode(data, cursor);
        cursor = mmtOffBookAutomatedIndicator.encode(data, cursor);
        cursor = mmtContributiontoPrice.encode(data, cursor);
        cursor = mmtAlgorithmicIndicator.encode(data, cursor);
        cursor = mmtPublicationMode.encode(data, cursor);
        cursor = mmtPostTradeDeferral.encode(data, cursor);
        cursor = mmtDuplicativeIndicator.encode(data, cursor);
        cursor = tradeQualifier.encode(data, cursor);
        cursor = transactionType.encode(data, cursor);
        cursor = effectiveDateIndicator.encode(data, cursor);
        cursor = blockTradeCode.encode(data, cursor);
        cursor = tradeReference.encode(data, cursor);
        cursor = originalReportTimestamp.encode(data, cursor);
        cursor = transparencyIndicator.encode(data, cursor);
        cursor = currencyCoefficient.encode(data, cursor);
        cursor = priceMultiplier.encode(data, cursor);
        cursor = priceMultiplierDecimals.encode(data, cursor);
        cursor = venue.encode(data, cursor);
        cursor = startTimeVwap.encode(data, cursor);
        cursor = endTimeVwap.encode(data, cursor);
        cursor = miFidEmissionAllowanceType.encode(data, cursor);
        cursor = marketOfReferenceMic.encode(data, cursor);
        cursor = evaluatedPrice.encode(data, cursor);
        cursor = messagePriceNotation.encode(data, cursor);
        cursor = settlementDate.encode(data, cursor);
        cursor = repoSettlementDate.encode(data, cursor);
        cursor = tradeUniqueIdentifier.encode(data, cursor);
        cursor = missingPrice.encode(data, cursor);
        cursor = mmtPreTradeTransparencyWaiverRelatedtoSizeandScale.encode(data, cursor);
        cursor = mmtPortfolioTransactionIndicator.encode(data, cursor);
        cursor = mmtContingentTransactionIndicator.encode(data, cursor);
        cursor = mmtPublicationModeIlliquid.encode(data, cursor);
        cursor = mmtPublicationModeSizeSpecific.encode(data, cursor);
        cursor = venueofPublication.encode(data, cursor);
        cursor = postTradeDeferralFlags.encode(data, cursor);
        cursor = fullTradeInformationMessageCommercialFullTradeInfoGroups.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        fullTradeInformationMessageCommercialFullTradeInfoGroups.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return fullTradeInformationMessageCommercialFullTradeInfoGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!fullTradeInformationMessageCommercialFullTradeInfoGroups.isValid()) {
            return false;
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
        if (!mdSeqNum.isDecoded()) {
            return Optional.of(mdSeqNum);
        }
        if (!rebroadcastIndicator.isDecoded()) {
            return Optional.of(rebroadcastIndicator);
        }
        if (!emm.isDecoded()) {
            return Optional.of(emm);
        }
        if (!eventTime.isDecoded()) {
            return Optional.of(eventTime);
        }
        if (!symbolIndexOptional.isDecoded()) {
            return Optional.of(symbolIndexOptional);
        }
        if (!tradingDateTime.isDecoded()) {
            return Optional.of(tradingDateTime);
        }
        if (!publicationDateTime.isDecoded()) {
            return Optional.of(publicationDateTime);
        }
        if (!tradeType.isDecoded()) {
            return Optional.of(tradeType);
        }
        if (!mifidInstrumentIdType.isDecoded()) {
            return Optional.of(mifidInstrumentIdType);
        }
        if (!mifidInstrumentId.isDecoded()) {
            return Optional.of(mifidInstrumentId);
        }
        if (!mifidExecutionId.isDecoded()) {
            return Optional.of(mifidExecutionId);
        }
        if (!mifidPrice.isDecoded()) {
            return Optional.of(mifidPrice);
        }
        if (!mifidQuantity.isDecoded()) {
            return Optional.of(mifidQuantity);
        }
        if (!mifidPriceNotation.isDecoded()) {
            return Optional.of(mifidPriceNotation);
        }
        if (!mifidCurrency.isDecoded()) {
            return Optional.of(mifidCurrency);
        }
        if (!miFidQtyinMsrmtUnitNotation.isDecoded()) {
            return Optional.of(miFidQtyinMsrmtUnitNotation);
        }
        if (!mifidQuantityMeasurementUnit.isDecoded()) {
            return Optional.of(mifidQuantityMeasurementUnit);
        }
        if (!miFidNotionalAmount.isDecoded()) {
            return Optional.of(miFidNotionalAmount);
        }
        if (!notionalCurrency.isDecoded()) {
            return Optional.of(notionalCurrency);
        }
        if (!miFidClearingFlag.isDecoded()) {
            return Optional.of(miFidClearingFlag);
        }
        if (!mmtMarketMechanism.isDecoded()) {
            return Optional.of(mmtMarketMechanism);
        }
        if (!mmtTradingMode.isDecoded()) {
            return Optional.of(mmtTradingMode);
        }
        if (!mmtTransactionCategory.isDecoded()) {
            return Optional.of(mmtTransactionCategory);
        }
        if (!mmtNegotiationIndicator.isDecoded()) {
            return Optional.of(mmtNegotiationIndicator);
        }
        if (!mmtAgencyCrossTradeIndicator.isDecoded()) {
            return Optional.of(mmtAgencyCrossTradeIndicator);
        }
        if (!mmtModificationIndicator.isDecoded()) {
            return Optional.of(mmtModificationIndicator);
        }
        if (!mmtBenchmarkIndicator.isDecoded()) {
            return Optional.of(mmtBenchmarkIndicator);
        }
        if (!mmtSpecialDividendIndicator.isDecoded()) {
            return Optional.of(mmtSpecialDividendIndicator);
        }
        if (!mmtOffBookAutomatedIndicator.isDecoded()) {
            return Optional.of(mmtOffBookAutomatedIndicator);
        }
        if (!mmtContributiontoPrice.isDecoded()) {
            return Optional.of(mmtContributiontoPrice);
        }
        if (!mmtAlgorithmicIndicator.isDecoded()) {
            return Optional.of(mmtAlgorithmicIndicator);
        }
        if (!mmtPublicationMode.isDecoded()) {
            return Optional.of(mmtPublicationMode);
        }
        if (!mmtPostTradeDeferral.isDecoded()) {
            return Optional.of(mmtPostTradeDeferral);
        }
        if (!mmtDuplicativeIndicator.isDecoded()) {
            return Optional.of(mmtDuplicativeIndicator);
        }
        if (!tradeQualifier.isDecoded()) {
            return Optional.of(tradeQualifier);
        }
        if (!transactionType.isDecoded()) {
            return Optional.of(transactionType);
        }
        if (!effectiveDateIndicator.isDecoded()) {
            return Optional.of(effectiveDateIndicator);
        }
        if (!blockTradeCode.isDecoded()) {
            return Optional.of(blockTradeCode);
        }
        if (!tradeReference.isDecoded()) {
            return Optional.of(tradeReference);
        }
        if (!originalReportTimestamp.isDecoded()) {
            return Optional.of(originalReportTimestamp);
        }
        if (!transparencyIndicator.isDecoded()) {
            return Optional.of(transparencyIndicator);
        }
        if (!currencyCoefficient.isDecoded()) {
            return Optional.of(currencyCoefficient);
        }
        if (!priceMultiplier.isDecoded()) {
            return Optional.of(priceMultiplier);
        }
        if (!priceMultiplierDecimals.isDecoded()) {
            return Optional.of(priceMultiplierDecimals);
        }
        if (!venue.isDecoded()) {
            return Optional.of(venue);
        }
        if (!startTimeVwap.isDecoded()) {
            return Optional.of(startTimeVwap);
        }
        if (!endTimeVwap.isDecoded()) {
            return Optional.of(endTimeVwap);
        }
        if (!miFidEmissionAllowanceType.isDecoded()) {
            return Optional.of(miFidEmissionAllowanceType);
        }
        if (!marketOfReferenceMic.isDecoded()) {
            return Optional.of(marketOfReferenceMic);
        }
        if (!evaluatedPrice.isDecoded()) {
            return Optional.of(evaluatedPrice);
        }
        if (!messagePriceNotation.isDecoded()) {
            return Optional.of(messagePriceNotation);
        }
        if (!settlementDate.isDecoded()) {
            return Optional.of(settlementDate);
        }
        if (!repoSettlementDate.isDecoded()) {
            return Optional.of(repoSettlementDate);
        }
        if (!tradeUniqueIdentifier.isDecoded()) {
            return Optional.of(tradeUniqueIdentifier);
        }
        if (!missingPrice.isDecoded()) {
            return Optional.of(missingPrice);
        }
        if (!mmtPreTradeTransparencyWaiverRelatedtoSizeandScale.isDecoded()) {
            return Optional.of(mmtPreTradeTransparencyWaiverRelatedtoSizeandScale);
        }
        if (!mmtPortfolioTransactionIndicator.isDecoded()) {
            return Optional.of(mmtPortfolioTransactionIndicator);
        }
        if (!mmtContingentTransactionIndicator.isDecoded()) {
            return Optional.of(mmtContingentTransactionIndicator);
        }
        if (!mmtPublicationModeIlliquid.isDecoded()) {
            return Optional.of(mmtPublicationModeIlliquid);
        }
        if (!mmtPublicationModeSizeSpecific.isDecoded()) {
            return Optional.of(mmtPublicationModeSizeSpecific);
        }
        if (!venueofPublication.isDecoded()) {
            return Optional.of(venueofPublication);
        }
        if (!postTradeDeferralFlags.isDecoded()) {
            return Optional.of(postTradeDeferralFlags);
        }
        if (!fullTradeInformationMessageCommercialFullTradeInfoGroups.isDecoded()) {
            return fullTradeInformationMessageCommercialFullTradeInfoGroups.failedAt();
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
            case "SymbolIndexOptional" -> Optional.of(symbolIndexOptional);
            case "TradingDateTime" -> Optional.of(tradingDateTime);
            case "PublicationDateTime" -> Optional.of(publicationDateTime);
            case "TradeType" -> Optional.of(tradeType);
            case "MifidInstrumentIdType" -> Optional.of(mifidInstrumentIdType);
            case "MifidInstrumentId" -> Optional.of(mifidInstrumentId);
            case "MifidExecutionId" -> Optional.of(mifidExecutionId);
            case "MifidPrice" -> Optional.of(mifidPrice);
            case "MifidQuantity" -> Optional.of(mifidQuantity);
            case "MifidPriceNotation" -> Optional.of(mifidPriceNotation);
            case "MifidCurrency" -> Optional.of(mifidCurrency);
            case "MiFidQtyinMsrmtUnitNotation" -> Optional.of(miFidQtyinMsrmtUnitNotation);
            case "MifidQuantityMeasurementUnit" -> Optional.of(mifidQuantityMeasurementUnit);
            case "MiFidNotionalAmount" -> Optional.of(miFidNotionalAmount);
            case "NotionalCurrency" -> Optional.of(notionalCurrency);
            case "MiFidClearingFlag" -> Optional.of(miFidClearingFlag);
            case "MmtMarketMechanism" -> Optional.of(mmtMarketMechanism);
            case "MmtTradingMode" -> Optional.of(mmtTradingMode);
            case "MmtTransactionCategory" -> Optional.of(mmtTransactionCategory);
            case "MmtNegotiationIndicator" -> Optional.of(mmtNegotiationIndicator);
            case "MmtAgencyCrossTradeIndicator" -> Optional.of(mmtAgencyCrossTradeIndicator);
            case "MmtModificationIndicator" -> Optional.of(mmtModificationIndicator);
            case "MmtBenchmarkIndicator" -> Optional.of(mmtBenchmarkIndicator);
            case "MmtSpecialDividendIndicator" -> Optional.of(mmtSpecialDividendIndicator);
            case "MmtOffBookAutomatedIndicator" -> Optional.of(mmtOffBookAutomatedIndicator);
            case "MmtContributiontoPrice" -> Optional.of(mmtContributiontoPrice);
            case "MmtAlgorithmicIndicator" -> Optional.of(mmtAlgorithmicIndicator);
            case "MmtPublicationMode" -> Optional.of(mmtPublicationMode);
            case "MmtPostTradeDeferral" -> Optional.of(mmtPostTradeDeferral);
            case "MmtDuplicativeIndicator" -> Optional.of(mmtDuplicativeIndicator);
            case "TradeQualifier" -> Optional.of(tradeQualifier);
            case "TransactionType" -> Optional.of(transactionType);
            case "EffectiveDateIndicator" -> Optional.of(effectiveDateIndicator);
            case "BlockTradeCode" -> Optional.of(blockTradeCode);
            case "TradeReference" -> Optional.of(tradeReference);
            case "OriginalReportTimestamp" -> Optional.of(originalReportTimestamp);
            case "TransparencyIndicator" -> Optional.of(transparencyIndicator);
            case "CurrencyCoefficient" -> Optional.of(currencyCoefficient);
            case "PriceMultiplier" -> Optional.of(priceMultiplier);
            case "PriceMultiplierDecimals" -> Optional.of(priceMultiplierDecimals);
            case "Venue" -> Optional.of(venue);
            case "StartTimeVwap" -> Optional.of(startTimeVwap);
            case "EndTimeVwap" -> Optional.of(endTimeVwap);
            case "MiFidEmissionAllowanceType" -> Optional.of(miFidEmissionAllowanceType);
            case "MarketOfReferenceMic" -> Optional.of(marketOfReferenceMic);
            case "EvaluatedPrice" -> Optional.of(evaluatedPrice);
            case "MessagePriceNotation" -> Optional.of(messagePriceNotation);
            case "SettlementDate" -> Optional.of(settlementDate);
            case "RepoSettlementDate" -> Optional.of(repoSettlementDate);
            case "TradeUniqueIdentifier" -> Optional.of(tradeUniqueIdentifier);
            case "MissingPrice" -> Optional.of(missingPrice);
            case "MmtPreTradeTransparencyWaiverRelatedtoSizeandScale" -> Optional.of(mmtPreTradeTransparencyWaiverRelatedtoSizeandScale);
            case "MmtPortfolioTransactionIndicator" -> Optional.of(mmtPortfolioTransactionIndicator);
            case "MmtContingentTransactionIndicator" -> Optional.of(mmtContingentTransactionIndicator);
            case "MmtPublicationModeIlliquid" -> Optional.of(mmtPublicationModeIlliquid);
            case "MmtPublicationModeSizeSpecific" -> Optional.of(mmtPublicationModeSizeSpecific);
            case "VenueofPublication" -> Optional.of(venueofPublication);
            case "PostTradeDeferralFlags" -> Optional.of(postTradeDeferralFlags);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FullTradeInformationMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(fullTradeInformationMessageCommercialFullTradeInfoGroups.diffFields(message.fullTradeInformationMessageCommercialFullTradeInfoGroups));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            fullTradeInformationMessageCommercialFullTradeInfoGroups.toFormattedString(builder, options);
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
        fullTradeInformationMessageCommercialFullTradeInfoGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof FullTradeInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && fullTradeInformationMessageCommercialFullTradeInfoGroups.equals(message.fullTradeInformationMessageCommercialFullTradeInfoGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, fullTradeInformationMessageCommercialFullTradeInfoGroups);
    }
}
