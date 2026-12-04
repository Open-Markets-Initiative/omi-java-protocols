package omi.euronext.optiq.marketdatagateway.sbe.v6_64.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.AmountDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.CfiField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.CountryOfExchangeOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.CurrencyCoefficientField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.DarkEligibilityField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.DarkLisThresholdField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.DarkMinQuantityField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.DateOfLastTradeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.DepositaryListField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.FirstSettlementDateField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.FullInstrumentNameField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.GuaranteeIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.IcbCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.IcbField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.InstUnitExpField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.InstrumentEventDateField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.InstrumentGroupCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.InstrumentNameField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.InstrumentTradingCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.IsinCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.IssuePriceDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.IssuePriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.IssuingCountryField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.LastAdjustedClosingPriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.LiquidInstrumentIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.LongMnemonicField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.LotSizeOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MainDepositaryField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MarketOfReferenceMicField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MaturityDateOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MaxOrderAmountCallField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MaxOrderAmountContinuousField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MaxOrderQuantityCallField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MaxOrderQuantityContinuousField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MaximumDecimalsInQuantityField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MdSeqNumField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MicField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MicListField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MnemonicField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.NominalCurrencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.NumberInstrumentCirculatingField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.OptiqSegmentField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.ParValueField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.PartitionIdField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.PoolFactorField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.PriceDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.QuantityDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.QuantityNotationField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.RatioDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.RepoIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.SettlementDelayField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.StrikeCurrencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.StrikeCurrencyIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.StrikePriceDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.StrikePriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.SymbolIndexField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.TaxCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.ThresholdLisPostTrade120MnField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.ThresholdLisPostTrade60MnField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.ThresholdLisPostTradeEodField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.TradingCurrencyIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.TradingCurrencyOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.TypeOfCorporateEventField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.TypeOfMarketAdmissionField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.UnderlyingIsinCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.UnderlyingMicField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.structs.EmmPatternRepGroups;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.types.Message;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.types.PrintOptions;

/**
 * Represents the StandingDataMessage message from the MarketDataGateway protocol.
 *
 * <p>StandingDataMessage</p>
 */
public final class StandingDataMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 453;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Standing Data Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumField mdSeqNum = new MdSeqNumField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * optiqSegment
     */
    private final OptiqSegmentField optiqSegment = new OptiqSegmentField();

    /**
     * partitionID
     */
    private final PartitionIdField partitionId = new PartitionIdField();

    /**
     * fullInstrumentName
     */
    private final FullInstrumentNameField fullInstrumentName = new FullInstrumentNameField();

    /**
     * instrumentName
     */
    private final InstrumentNameField instrumentName = new InstrumentNameField();

    /**
     * instrumentTradingCode
     */
    private final InstrumentTradingCodeField instrumentTradingCode = new InstrumentTradingCodeField();

    /**
     * instrumentGroupCode
     */
    private final InstrumentGroupCodeField instrumentGroupCode = new InstrumentGroupCodeField();

    /**
     * iSINCode
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * priceDecimals
     */
    private final PriceDecimalsField priceDecimals = new PriceDecimalsField();

    /**
     * quantityDecimals
     */
    private final QuantityDecimalsField quantityDecimals = new QuantityDecimalsField();

    /**
     * amountDecimals
     */
    private final AmountDecimalsField amountDecimals = new AmountDecimalsField();

    /**
     * ratioDecimals
     */
    private final RatioDecimalsField ratioDecimals = new RatioDecimalsField();

    /**
     * cFI
     */
    private final CfiField cfi = new CfiField();

    /**
     * instrumentEventDate
     */
    private final InstrumentEventDateField instrumentEventDate = new InstrumentEventDateField();

    /**
     * strikePrice
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * darkEligibility
     */
    private final DarkEligibilityField darkEligibility = new DarkEligibilityField();

    /**
     * darkLISThreshold
     */
    private final DarkLisThresholdField darkLisThreshold = new DarkLisThresholdField();

    /**
     * darkMinQuantity
     */
    private final DarkMinQuantityField darkMinQuantity = new DarkMinQuantityField();

    /**
     * dateOfLastTrade
     */
    private final DateOfLastTradeField dateOfLastTrade = new DateOfLastTradeField();

    /**
     * depositaryList
     */
    private final DepositaryListField depositaryList = new DepositaryListField();

    /**
     * mainDepositary
     */
    private final MainDepositaryField mainDepositary = new MainDepositaryField();

    /**
     * firstSettlementDate
     */
    private final FirstSettlementDateField firstSettlementDate = new FirstSettlementDateField();

    /**
     * guaranteeIndicator
     */
    private final GuaranteeIndicatorField guaranteeIndicator = new GuaranteeIndicatorField();

    /**
     * iCB
     */
    private final IcbField icb = new IcbField();

    /**
     * issuingCountry
     */
    private final IssuingCountryField issuingCountry = new IssuingCountryField();

    /**
     * lastAdjustedClosingPrice
     */
    private final LastAdjustedClosingPriceField lastAdjustedClosingPrice = new LastAdjustedClosingPriceField();

    /**
     * lotSize
     */
    private final LotSizeOptionalField lotSizeOptional = new LotSizeOptionalField();

    /**
     * maturityDate
     */
    private final MaturityDateOptionalField maturityDateOptional = new MaturityDateOptionalField();

    /**
     * maximumDecimalsInQuantity
     */
    private final MaximumDecimalsInQuantityField maximumDecimalsInQuantity = new MaximumDecimalsInQuantityField();

    /**
     * mIC
     */
    private final MicField mic = new MicField();

    /**
     * mICList
     */
    private final MicListField micList = new MicListField();

    /**
     * countryOfExchange
     */
    private final CountryOfExchangeOptionalField countryOfExchangeOptional = new CountryOfExchangeOptionalField();

    /**
     * mnemonic
     */
    private final MnemonicField mnemonic = new MnemonicField();

    /**
     * underlyingMIC
     */
    private final UnderlyingMicField underlyingMic = new UnderlyingMicField();

    /**
     * underlyingISINCode
     */
    private final UnderlyingIsinCodeField underlyingIsinCode = new UnderlyingIsinCodeField();

    /**
     * tradingCurrency
     */
    private final TradingCurrencyOptionalField tradingCurrencyOptional = new TradingCurrencyOptionalField();

    /**
     * currencyCoefficient
     */
    private final CurrencyCoefficientField currencyCoefficient = new CurrencyCoefficientField();

    /**
     * tradingCurrencyIndicator
     */
    private final TradingCurrencyIndicatorField tradingCurrencyIndicator = new TradingCurrencyIndicatorField();

    /**
     * strikeCurrencyIndicator
     */
    private final StrikeCurrencyIndicatorField strikeCurrencyIndicator = new StrikeCurrencyIndicatorField();

    /**
     * numberInstrumentCirculating
     */
    private final NumberInstrumentCirculatingField numberInstrumentCirculating = new NumberInstrumentCirculatingField();

    /**
     * parValue
     */
    private final ParValueField parValue = new ParValueField();

    /**
     * quantityNotation
     */
    private final QuantityNotationField quantityNotation = new QuantityNotationField();

    /**
     * instUnitExp
     */
    private final InstUnitExpField instUnitExp = new InstUnitExpField();

    /**
     * settlementDelay
     */
    private final SettlementDelayField settlementDelay = new SettlementDelayField();

    /**
     * strikeCurrency
     */
    private final StrikeCurrencyField strikeCurrency = new StrikeCurrencyField();

    /**
     * taxCode
     */
    private final TaxCodeField taxCode = new TaxCodeField();

    /**
     * typeOfCorporateEvent
     */
    private final TypeOfCorporateEventField typeOfCorporateEvent = new TypeOfCorporateEventField();

    /**
     * typeOfMarketAdmission
     */
    private final TypeOfMarketAdmissionField typeOfMarketAdmission = new TypeOfMarketAdmissionField();

    /**
     * repoIndicator
     */
    private final RepoIndicatorField repoIndicator = new RepoIndicatorField();

    /**
     * issuePrice
     */
    private final IssuePriceField issuePrice = new IssuePriceField();

    /**
     * nominalCurrency
     */
    private final NominalCurrencyField nominalCurrency = new NominalCurrencyField();

    /**
     * issuePriceDecimals
     */
    private final IssuePriceDecimalsField issuePriceDecimals = new IssuePriceDecimalsField();

    /**
     * strikePriceDecimals
     */
    private final StrikePriceDecimalsField strikePriceDecimals = new StrikePriceDecimalsField();

    /**
     * liquidInstrumentIndicator
     */
    private final LiquidInstrumentIndicatorField liquidInstrumentIndicator = new LiquidInstrumentIndicatorField();

    /**
     * marketOfReferenceMIC
     */
    private final MarketOfReferenceMicField marketOfReferenceMic = new MarketOfReferenceMicField();

    /**
     * iCBCode
     */
    private final IcbCodeField icbCode = new IcbCodeField();

    /**
     * thresholdLISPostTrade60mn
     */
    private final ThresholdLisPostTrade60MnField thresholdLisPostTrade60Mn = new ThresholdLisPostTrade60MnField();

    /**
     * thresholdLISPostTrade120mn
     */
    private final ThresholdLisPostTrade120MnField thresholdLisPostTrade120Mn = new ThresholdLisPostTrade120MnField();

    /**
     * thresholdLISPostTradeEOD
     */
    private final ThresholdLisPostTradeEodField thresholdLisPostTradeEod = new ThresholdLisPostTradeEodField();

    /**
     * longMnemonic
     */
    private final LongMnemonicField longMnemonic = new LongMnemonicField();

    /**
     * maxOrderAmountCall
     */
    private final MaxOrderAmountCallField maxOrderAmountCall = new MaxOrderAmountCallField();

    /**
     * maxOrderAmountContinuous
     */
    private final MaxOrderAmountContinuousField maxOrderAmountContinuous = new MaxOrderAmountContinuousField();

    /**
     * maxOrderQuantityCall
     */
    private final MaxOrderQuantityCallField maxOrderQuantityCall = new MaxOrderQuantityCallField();

    /**
     * maxOrderQuantityContinuous
     */
    private final MaxOrderQuantityContinuousField maxOrderQuantityContinuous = new MaxOrderQuantityContinuousField();

    /**
     * poolFactor
     */
    private final PoolFactorField poolFactor = new PoolFactorField();

    /**
     * EMMPatternRep Block
     */
    private final EmmPatternRepGroups emmPatternRepGroups = new EmmPatternRepGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNum, rebroadcastIndicator, symbolIndex, optiqSegment, partitionId, fullInstrumentName, instrumentName, instrumentTradingCode, instrumentGroupCode, isinCode, priceDecimals, quantityDecimals, amountDecimals, ratioDecimals, cfi, instrumentEventDate, strikePrice, darkEligibility, darkLisThreshold, darkMinQuantity, dateOfLastTrade, depositaryList, mainDepositary, firstSettlementDate, guaranteeIndicator, icb, issuingCountry, lastAdjustedClosingPrice, lotSizeOptional, maturityDateOptional, maximumDecimalsInQuantity, mic, micList, countryOfExchangeOptional, mnemonic, underlyingMic, underlyingIsinCode, tradingCurrencyOptional, currencyCoefficient, tradingCurrencyIndicator, strikeCurrencyIndicator, numberInstrumentCirculating, parValue, quantityNotation, instUnitExp, settlementDelay, strikeCurrency, taxCode, typeOfCorporateEvent, typeOfMarketAdmission, repoIndicator, issuePrice, nominalCurrency, issuePriceDecimals, strikePriceDecimals, liquidInstrumentIndicator, marketOfReferenceMic, icbCode, thresholdLisPostTrade60Mn, thresholdLisPostTrade120Mn, thresholdLisPostTradeEod, longMnemonic, maxOrderAmountCall, maxOrderAmountContinuous, maxOrderQuantityCall, maxOrderQuantityContinuous, poolFactor);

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
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * optiqSegment
     *
     * @return the OptiqSegment field
     */
    public OptiqSegmentField optiqSegment() {
        return optiqSegment;
    }

    /**
     * partitionID
     *
     * @return the PartitionId field
     */
    public PartitionIdField partitionId() {
        return partitionId;
    }

    /**
     * fullInstrumentName
     *
     * @return the FullInstrumentName field
     */
    public FullInstrumentNameField fullInstrumentName() {
        return fullInstrumentName;
    }

    /**
     * instrumentName
     *
     * @return the InstrumentName field
     */
    public InstrumentNameField instrumentName() {
        return instrumentName;
    }

    /**
     * instrumentTradingCode
     *
     * @return the InstrumentTradingCode field
     */
    public InstrumentTradingCodeField instrumentTradingCode() {
        return instrumentTradingCode;
    }

    /**
     * instrumentGroupCode
     *
     * @return the InstrumentGroupCode field
     */
    public InstrumentGroupCodeField instrumentGroupCode() {
        return instrumentGroupCode;
    }

    /**
     * iSINCode
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * priceDecimals
     *
     * @return the PriceDecimals field
     */
    public PriceDecimalsField priceDecimals() {
        return priceDecimals;
    }

    /**
     * quantityDecimals
     *
     * @return the QuantityDecimals field
     */
    public QuantityDecimalsField quantityDecimals() {
        return quantityDecimals;
    }

    /**
     * amountDecimals
     *
     * @return the AmountDecimals field
     */
    public AmountDecimalsField amountDecimals() {
        return amountDecimals;
    }

    /**
     * ratioDecimals
     *
     * @return the RatioDecimals field
     */
    public RatioDecimalsField ratioDecimals() {
        return ratioDecimals;
    }

    /**
     * cFI
     *
     * @return the Cfi field
     */
    public CfiField cfi() {
        return cfi;
    }

    /**
     * instrumentEventDate
     *
     * @return the InstrumentEventDate field
     */
    public InstrumentEventDateField instrumentEventDate() {
        return instrumentEventDate;
    }

    /**
     * strikePrice
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * darkEligibility
     *
     * @return the DarkEligibility field
     */
    public DarkEligibilityField darkEligibility() {
        return darkEligibility;
    }

    /**
     * darkLISThreshold
     *
     * @return the DarkLisThreshold field
     */
    public DarkLisThresholdField darkLisThreshold() {
        return darkLisThreshold;
    }

    /**
     * darkMinQuantity
     *
     * @return the DarkMinQuantity field
     */
    public DarkMinQuantityField darkMinQuantity() {
        return darkMinQuantity;
    }

    /**
     * dateOfLastTrade
     *
     * @return the DateOfLastTrade field
     */
    public DateOfLastTradeField dateOfLastTrade() {
        return dateOfLastTrade;
    }

    /**
     * depositaryList
     *
     * @return the DepositaryList field
     */
    public DepositaryListField depositaryList() {
        return depositaryList;
    }

    /**
     * mainDepositary
     *
     * @return the MainDepositary field
     */
    public MainDepositaryField mainDepositary() {
        return mainDepositary;
    }

    /**
     * firstSettlementDate
     *
     * @return the FirstSettlementDate field
     */
    public FirstSettlementDateField firstSettlementDate() {
        return firstSettlementDate;
    }

    /**
     * guaranteeIndicator
     *
     * @return the GuaranteeIndicator field
     */
    public GuaranteeIndicatorField guaranteeIndicator() {
        return guaranteeIndicator;
    }

    /**
     * iCB
     *
     * @return the Icb field
     */
    public IcbField icb() {
        return icb;
    }

    /**
     * issuingCountry
     *
     * @return the IssuingCountry field
     */
    public IssuingCountryField issuingCountry() {
        return issuingCountry;
    }

    /**
     * lastAdjustedClosingPrice
     *
     * @return the LastAdjustedClosingPrice field
     */
    public LastAdjustedClosingPriceField lastAdjustedClosingPrice() {
        return lastAdjustedClosingPrice;
    }

    /**
     * lotSize
     *
     * @return the LotSizeOptional field
     */
    public LotSizeOptionalField lotSizeOptional() {
        return lotSizeOptional;
    }

    /**
     * maturityDate
     *
     * @return the MaturityDateOptional field
     */
    public MaturityDateOptionalField maturityDateOptional() {
        return maturityDateOptional;
    }

    /**
     * maximumDecimalsInQuantity
     *
     * @return the MaximumDecimalsInQuantity field
     */
    public MaximumDecimalsInQuantityField maximumDecimalsInQuantity() {
        return maximumDecimalsInQuantity;
    }

    /**
     * mIC
     *
     * @return the Mic field
     */
    public MicField mic() {
        return mic;
    }

    /**
     * mICList
     *
     * @return the MicList field
     */
    public MicListField micList() {
        return micList;
    }

    /**
     * countryOfExchange
     *
     * @return the CountryOfExchangeOptional field
     */
    public CountryOfExchangeOptionalField countryOfExchangeOptional() {
        return countryOfExchangeOptional;
    }

    /**
     * mnemonic
     *
     * @return the Mnemonic field
     */
    public MnemonicField mnemonic() {
        return mnemonic;
    }

    /**
     * underlyingMIC
     *
     * @return the UnderlyingMic field
     */
    public UnderlyingMicField underlyingMic() {
        return underlyingMic;
    }

    /**
     * underlyingISINCode
     *
     * @return the UnderlyingIsinCode field
     */
    public UnderlyingIsinCodeField underlyingIsinCode() {
        return underlyingIsinCode;
    }

    /**
     * tradingCurrency
     *
     * @return the TradingCurrencyOptional field
     */
    public TradingCurrencyOptionalField tradingCurrencyOptional() {
        return tradingCurrencyOptional;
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
     * tradingCurrencyIndicator
     *
     * @return the TradingCurrencyIndicator field
     */
    public TradingCurrencyIndicatorField tradingCurrencyIndicator() {
        return tradingCurrencyIndicator;
    }

    /**
     * strikeCurrencyIndicator
     *
     * @return the StrikeCurrencyIndicator field
     */
    public StrikeCurrencyIndicatorField strikeCurrencyIndicator() {
        return strikeCurrencyIndicator;
    }

    /**
     * numberInstrumentCirculating
     *
     * @return the NumberInstrumentCirculating field
     */
    public NumberInstrumentCirculatingField numberInstrumentCirculating() {
        return numberInstrumentCirculating;
    }

    /**
     * parValue
     *
     * @return the ParValue field
     */
    public ParValueField parValue() {
        return parValue;
    }

    /**
     * quantityNotation
     *
     * @return the QuantityNotation field
     */
    public QuantityNotationField quantityNotation() {
        return quantityNotation;
    }

    /**
     * instUnitExp
     *
     * @return the InstUnitExp field
     */
    public InstUnitExpField instUnitExp() {
        return instUnitExp;
    }

    /**
     * settlementDelay
     *
     * @return the SettlementDelay field
     */
    public SettlementDelayField settlementDelay() {
        return settlementDelay;
    }

    /**
     * strikeCurrency
     *
     * @return the StrikeCurrency field
     */
    public StrikeCurrencyField strikeCurrency() {
        return strikeCurrency;
    }

    /**
     * taxCode
     *
     * @return the TaxCode field
     */
    public TaxCodeField taxCode() {
        return taxCode;
    }

    /**
     * typeOfCorporateEvent
     *
     * @return the TypeOfCorporateEvent field
     */
    public TypeOfCorporateEventField typeOfCorporateEvent() {
        return typeOfCorporateEvent;
    }

    /**
     * typeOfMarketAdmission
     *
     * @return the TypeOfMarketAdmission field
     */
    public TypeOfMarketAdmissionField typeOfMarketAdmission() {
        return typeOfMarketAdmission;
    }

    /**
     * repoIndicator
     *
     * @return the RepoIndicator field
     */
    public RepoIndicatorField repoIndicator() {
        return repoIndicator;
    }

    /**
     * issuePrice
     *
     * @return the IssuePrice field
     */
    public IssuePriceField issuePrice() {
        return issuePrice;
    }

    /**
     * nominalCurrency
     *
     * @return the NominalCurrency field
     */
    public NominalCurrencyField nominalCurrency() {
        return nominalCurrency;
    }

    /**
     * issuePriceDecimals
     *
     * @return the IssuePriceDecimals field
     */
    public IssuePriceDecimalsField issuePriceDecimals() {
        return issuePriceDecimals;
    }

    /**
     * strikePriceDecimals
     *
     * @return the StrikePriceDecimals field
     */
    public StrikePriceDecimalsField strikePriceDecimals() {
        return strikePriceDecimals;
    }

    /**
     * liquidInstrumentIndicator
     *
     * @return the LiquidInstrumentIndicator field
     */
    public LiquidInstrumentIndicatorField liquidInstrumentIndicator() {
        return liquidInstrumentIndicator;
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
     * iCBCode
     *
     * @return the IcbCode field
     */
    public IcbCodeField icbCode() {
        return icbCode;
    }

    /**
     * thresholdLISPostTrade60mn
     *
     * @return the ThresholdLisPostTrade60Mn field
     */
    public ThresholdLisPostTrade60MnField thresholdLisPostTrade60Mn() {
        return thresholdLisPostTrade60Mn;
    }

    /**
     * thresholdLISPostTrade120mn
     *
     * @return the ThresholdLisPostTrade120Mn field
     */
    public ThresholdLisPostTrade120MnField thresholdLisPostTrade120Mn() {
        return thresholdLisPostTrade120Mn;
    }

    /**
     * thresholdLISPostTradeEOD
     *
     * @return the ThresholdLisPostTradeEod field
     */
    public ThresholdLisPostTradeEodField thresholdLisPostTradeEod() {
        return thresholdLisPostTradeEod;
    }

    /**
     * longMnemonic
     *
     * @return the LongMnemonic field
     */
    public LongMnemonicField longMnemonic() {
        return longMnemonic;
    }

    /**
     * maxOrderAmountCall
     *
     * @return the MaxOrderAmountCall field
     */
    public MaxOrderAmountCallField maxOrderAmountCall() {
        return maxOrderAmountCall;
    }

    /**
     * maxOrderAmountContinuous
     *
     * @return the MaxOrderAmountContinuous field
     */
    public MaxOrderAmountContinuousField maxOrderAmountContinuous() {
        return maxOrderAmountContinuous;
    }

    /**
     * maxOrderQuantityCall
     *
     * @return the MaxOrderQuantityCall field
     */
    public MaxOrderQuantityCallField maxOrderQuantityCall() {
        return maxOrderQuantityCall;
    }

    /**
     * maxOrderQuantityContinuous
     *
     * @return the MaxOrderQuantityContinuous field
     */
    public MaxOrderQuantityContinuousField maxOrderQuantityContinuous() {
        return maxOrderQuantityContinuous;
    }

    /**
     * poolFactor
     *
     * @return the PoolFactor field
     */
    public PoolFactorField poolFactor() {
        return poolFactor;
    }

    /**
     * EMMPatternRep Block
     *
     * @return the EmmPatternRepGroups record
     */
    public EmmPatternRepGroups emmPatternRepGroups() {
        return emmPatternRepGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + emmPatternRepGroups.byteLength() - EmmPatternRepGroups.MINIMUM_BYTE_LENGTH;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!optiqSegment.parse(data, cursor)) {
            return false;
        }
        cursor += OptiqSegmentField.BYTE_LENGTH;
        if (!partitionId.parse(data, cursor)) {
            return false;
        }
        cursor += PartitionIdField.BYTE_LENGTH;
        if (!fullInstrumentName.parse(data, cursor)) {
            return false;
        }
        cursor += FullInstrumentNameField.BYTE_LENGTH;
        if (!instrumentName.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNameField.BYTE_LENGTH;
        if (!instrumentTradingCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTradingCodeField.BYTE_LENGTH;
        if (!instrumentGroupCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupCodeField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!priceDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += PriceDecimalsField.BYTE_LENGTH;
        if (!quantityDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityDecimalsField.BYTE_LENGTH;
        if (!amountDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += AmountDecimalsField.BYTE_LENGTH;
        if (!ratioDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += RatioDecimalsField.BYTE_LENGTH;
        if (!cfi.parse(data, cursor)) {
            return false;
        }
        cursor += CfiField.BYTE_LENGTH;
        if (!instrumentEventDate.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentEventDateField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!darkEligibility.parse(data, cursor)) {
            return false;
        }
        cursor += DarkEligibilityField.BYTE_LENGTH;
        if (!darkLisThreshold.parse(data, cursor)) {
            return false;
        }
        cursor += DarkLisThresholdField.BYTE_LENGTH;
        if (!darkMinQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DarkMinQuantityField.BYTE_LENGTH;
        if (!dateOfLastTrade.parse(data, cursor)) {
            return false;
        }
        cursor += DateOfLastTradeField.BYTE_LENGTH;
        if (!depositaryList.parse(data, cursor)) {
            return false;
        }
        cursor += DepositaryListField.BYTE_LENGTH;
        if (!mainDepositary.parse(data, cursor)) {
            return false;
        }
        cursor += MainDepositaryField.BYTE_LENGTH;
        if (!firstSettlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += FirstSettlementDateField.BYTE_LENGTH;
        if (!guaranteeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += GuaranteeIndicatorField.BYTE_LENGTH;
        if (!icb.parse(data, cursor)) {
            return false;
        }
        cursor += IcbField.BYTE_LENGTH;
        if (!issuingCountry.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingCountryField.BYTE_LENGTH;
        if (!lastAdjustedClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastAdjustedClosingPriceField.BYTE_LENGTH;
        if (!lotSizeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizeOptionalField.BYTE_LENGTH;
        if (!maturityDateOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateOptionalField.BYTE_LENGTH;
        if (!maximumDecimalsInQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumDecimalsInQuantityField.BYTE_LENGTH;
        if (!mic.parse(data, cursor)) {
            return false;
        }
        cursor += MicField.BYTE_LENGTH;
        if (!micList.parse(data, cursor)) {
            return false;
        }
        cursor += MicListField.BYTE_LENGTH;
        if (!countryOfExchangeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CountryOfExchangeOptionalField.BYTE_LENGTH;
        if (!mnemonic.parse(data, cursor)) {
            return false;
        }
        cursor += MnemonicField.BYTE_LENGTH;
        if (!underlyingMic.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingMicField.BYTE_LENGTH;
        if (!underlyingIsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIsinCodeField.BYTE_LENGTH;
        if (!tradingCurrencyOptional.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCurrencyOptionalField.BYTE_LENGTH;
        if (!currencyCoefficient.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyCoefficientField.BYTE_LENGTH;
        if (!tradingCurrencyIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCurrencyIndicatorField.BYTE_LENGTH;
        if (!strikeCurrencyIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += StrikeCurrencyIndicatorField.BYTE_LENGTH;
        if (!numberInstrumentCirculating.parse(data, cursor)) {
            return false;
        }
        cursor += NumberInstrumentCirculatingField.BYTE_LENGTH;
        if (!parValue.parse(data, cursor)) {
            return false;
        }
        cursor += ParValueField.BYTE_LENGTH;
        if (!quantityNotation.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityNotationField.BYTE_LENGTH;
        if (!instUnitExp.parse(data, cursor)) {
            return false;
        }
        cursor += InstUnitExpField.BYTE_LENGTH;
        if (!settlementDelay.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDelayField.BYTE_LENGTH;
        if (!strikeCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += StrikeCurrencyField.BYTE_LENGTH;
        if (!taxCode.parse(data, cursor)) {
            return false;
        }
        cursor += TaxCodeField.BYTE_LENGTH;
        if (!typeOfCorporateEvent.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfCorporateEventField.BYTE_LENGTH;
        if (!typeOfMarketAdmission.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfMarketAdmissionField.BYTE_LENGTH;
        if (!repoIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RepoIndicatorField.BYTE_LENGTH;
        if (!issuePrice.parse(data, cursor)) {
            return false;
        }
        cursor += IssuePriceField.BYTE_LENGTH;
        if (!nominalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NominalCurrencyField.BYTE_LENGTH;
        if (!issuePriceDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += IssuePriceDecimalsField.BYTE_LENGTH;
        if (!strikePriceDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceDecimalsField.BYTE_LENGTH;
        if (!liquidInstrumentIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidInstrumentIndicatorField.BYTE_LENGTH;
        if (!marketOfReferenceMic.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOfReferenceMicField.BYTE_LENGTH;
        if (!icbCode.parse(data, cursor)) {
            return false;
        }
        cursor += IcbCodeField.BYTE_LENGTH;
        if (!thresholdLisPostTrade60Mn.parse(data, cursor)) {
            return false;
        }
        cursor += ThresholdLisPostTrade60MnField.BYTE_LENGTH;
        if (!thresholdLisPostTrade120Mn.parse(data, cursor)) {
            return false;
        }
        cursor += ThresholdLisPostTrade120MnField.BYTE_LENGTH;
        if (!thresholdLisPostTradeEod.parse(data, cursor)) {
            return false;
        }
        cursor += ThresholdLisPostTradeEodField.BYTE_LENGTH;
        if (!longMnemonic.parse(data, cursor)) {
            return false;
        }
        cursor += LongMnemonicField.BYTE_LENGTH;
        if (!maxOrderAmountCall.parse(data, cursor)) {
            return false;
        }
        cursor += MaxOrderAmountCallField.BYTE_LENGTH;
        if (!maxOrderAmountContinuous.parse(data, cursor)) {
            return false;
        }
        cursor += MaxOrderAmountContinuousField.BYTE_LENGTH;
        if (!maxOrderQuantityCall.parse(data, cursor)) {
            return false;
        }
        cursor += MaxOrderQuantityCallField.BYTE_LENGTH;
        if (!maxOrderQuantityContinuous.parse(data, cursor)) {
            return false;
        }
        cursor += MaxOrderQuantityContinuousField.BYTE_LENGTH;
        if (!poolFactor.parse(data, cursor)) {
            return false;
        }
        cursor += PoolFactorField.BYTE_LENGTH;
        if (!emmPatternRepGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += emmPatternRepGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = mdSeqNum.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = optiqSegment.encode(data, cursor);
        cursor = partitionId.encode(data, cursor);
        cursor = fullInstrumentName.encode(data, cursor);
        cursor = instrumentName.encode(data, cursor);
        cursor = instrumentTradingCode.encode(data, cursor);
        cursor = instrumentGroupCode.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = priceDecimals.encode(data, cursor);
        cursor = quantityDecimals.encode(data, cursor);
        cursor = amountDecimals.encode(data, cursor);
        cursor = ratioDecimals.encode(data, cursor);
        cursor = cfi.encode(data, cursor);
        cursor = instrumentEventDate.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = darkEligibility.encode(data, cursor);
        cursor = darkLisThreshold.encode(data, cursor);
        cursor = darkMinQuantity.encode(data, cursor);
        cursor = dateOfLastTrade.encode(data, cursor);
        cursor = depositaryList.encode(data, cursor);
        cursor = mainDepositary.encode(data, cursor);
        cursor = firstSettlementDate.encode(data, cursor);
        cursor = guaranteeIndicator.encode(data, cursor);
        cursor = icb.encode(data, cursor);
        cursor = issuingCountry.encode(data, cursor);
        cursor = lastAdjustedClosingPrice.encode(data, cursor);
        cursor = lotSizeOptional.encode(data, cursor);
        cursor = maturityDateOptional.encode(data, cursor);
        cursor = maximumDecimalsInQuantity.encode(data, cursor);
        cursor = mic.encode(data, cursor);
        cursor = micList.encode(data, cursor);
        cursor = countryOfExchangeOptional.encode(data, cursor);
        cursor = mnemonic.encode(data, cursor);
        cursor = underlyingMic.encode(data, cursor);
        cursor = underlyingIsinCode.encode(data, cursor);
        cursor = tradingCurrencyOptional.encode(data, cursor);
        cursor = currencyCoefficient.encode(data, cursor);
        cursor = tradingCurrencyIndicator.encode(data, cursor);
        cursor = strikeCurrencyIndicator.encode(data, cursor);
        cursor = numberInstrumentCirculating.encode(data, cursor);
        cursor = parValue.encode(data, cursor);
        cursor = quantityNotation.encode(data, cursor);
        cursor = instUnitExp.encode(data, cursor);
        cursor = settlementDelay.encode(data, cursor);
        cursor = strikeCurrency.encode(data, cursor);
        cursor = taxCode.encode(data, cursor);
        cursor = typeOfCorporateEvent.encode(data, cursor);
        cursor = typeOfMarketAdmission.encode(data, cursor);
        cursor = repoIndicator.encode(data, cursor);
        cursor = issuePrice.encode(data, cursor);
        cursor = nominalCurrency.encode(data, cursor);
        cursor = issuePriceDecimals.encode(data, cursor);
        cursor = strikePriceDecimals.encode(data, cursor);
        cursor = liquidInstrumentIndicator.encode(data, cursor);
        cursor = marketOfReferenceMic.encode(data, cursor);
        cursor = icbCode.encode(data, cursor);
        cursor = thresholdLisPostTrade60Mn.encode(data, cursor);
        cursor = thresholdLisPostTrade120Mn.encode(data, cursor);
        cursor = thresholdLisPostTradeEod.encode(data, cursor);
        cursor = longMnemonic.encode(data, cursor);
        cursor = maxOrderAmountCall.encode(data, cursor);
        cursor = maxOrderAmountContinuous.encode(data, cursor);
        cursor = maxOrderQuantityCall.encode(data, cursor);
        cursor = maxOrderQuantityContinuous.encode(data, cursor);
        cursor = poolFactor.encode(data, cursor);
        cursor = emmPatternRepGroups.encode(data, cursor);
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
        emmPatternRepGroups.clear();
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
        return emmPatternRepGroups.isRecognized();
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
        if (!emmPatternRepGroups.isValid()) {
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
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!optiqSegment.isDecoded()) {
            return Optional.of(optiqSegment);
        }
        if (!partitionId.isDecoded()) {
            return Optional.of(partitionId);
        }
        if (!fullInstrumentName.isDecoded()) {
            return Optional.of(fullInstrumentName);
        }
        if (!instrumentName.isDecoded()) {
            return Optional.of(instrumentName);
        }
        if (!instrumentTradingCode.isDecoded()) {
            return Optional.of(instrumentTradingCode);
        }
        if (!instrumentGroupCode.isDecoded()) {
            return Optional.of(instrumentGroupCode);
        }
        if (!isinCode.isDecoded()) {
            return Optional.of(isinCode);
        }
        if (!priceDecimals.isDecoded()) {
            return Optional.of(priceDecimals);
        }
        if (!quantityDecimals.isDecoded()) {
            return Optional.of(quantityDecimals);
        }
        if (!amountDecimals.isDecoded()) {
            return Optional.of(amountDecimals);
        }
        if (!ratioDecimals.isDecoded()) {
            return Optional.of(ratioDecimals);
        }
        if (!cfi.isDecoded()) {
            return Optional.of(cfi);
        }
        if (!instrumentEventDate.isDecoded()) {
            return Optional.of(instrumentEventDate);
        }
        if (!strikePrice.isDecoded()) {
            return Optional.of(strikePrice);
        }
        if (!darkEligibility.isDecoded()) {
            return Optional.of(darkEligibility);
        }
        if (!darkLisThreshold.isDecoded()) {
            return Optional.of(darkLisThreshold);
        }
        if (!darkMinQuantity.isDecoded()) {
            return Optional.of(darkMinQuantity);
        }
        if (!dateOfLastTrade.isDecoded()) {
            return Optional.of(dateOfLastTrade);
        }
        if (!depositaryList.isDecoded()) {
            return Optional.of(depositaryList);
        }
        if (!mainDepositary.isDecoded()) {
            return Optional.of(mainDepositary);
        }
        if (!firstSettlementDate.isDecoded()) {
            return Optional.of(firstSettlementDate);
        }
        if (!guaranteeIndicator.isDecoded()) {
            return Optional.of(guaranteeIndicator);
        }
        if (!icb.isDecoded()) {
            return Optional.of(icb);
        }
        if (!issuingCountry.isDecoded()) {
            return Optional.of(issuingCountry);
        }
        if (!lastAdjustedClosingPrice.isDecoded()) {
            return Optional.of(lastAdjustedClosingPrice);
        }
        if (!lotSizeOptional.isDecoded()) {
            return Optional.of(lotSizeOptional);
        }
        if (!maturityDateOptional.isDecoded()) {
            return Optional.of(maturityDateOptional);
        }
        if (!maximumDecimalsInQuantity.isDecoded()) {
            return Optional.of(maximumDecimalsInQuantity);
        }
        if (!mic.isDecoded()) {
            return Optional.of(mic);
        }
        if (!micList.isDecoded()) {
            return Optional.of(micList);
        }
        if (!countryOfExchangeOptional.isDecoded()) {
            return Optional.of(countryOfExchangeOptional);
        }
        if (!mnemonic.isDecoded()) {
            return Optional.of(mnemonic);
        }
        if (!underlyingMic.isDecoded()) {
            return Optional.of(underlyingMic);
        }
        if (!underlyingIsinCode.isDecoded()) {
            return Optional.of(underlyingIsinCode);
        }
        if (!tradingCurrencyOptional.isDecoded()) {
            return Optional.of(tradingCurrencyOptional);
        }
        if (!currencyCoefficient.isDecoded()) {
            return Optional.of(currencyCoefficient);
        }
        if (!tradingCurrencyIndicator.isDecoded()) {
            return Optional.of(tradingCurrencyIndicator);
        }
        if (!strikeCurrencyIndicator.isDecoded()) {
            return Optional.of(strikeCurrencyIndicator);
        }
        if (!numberInstrumentCirculating.isDecoded()) {
            return Optional.of(numberInstrumentCirculating);
        }
        if (!parValue.isDecoded()) {
            return Optional.of(parValue);
        }
        if (!quantityNotation.isDecoded()) {
            return Optional.of(quantityNotation);
        }
        if (!instUnitExp.isDecoded()) {
            return Optional.of(instUnitExp);
        }
        if (!settlementDelay.isDecoded()) {
            return Optional.of(settlementDelay);
        }
        if (!strikeCurrency.isDecoded()) {
            return Optional.of(strikeCurrency);
        }
        if (!taxCode.isDecoded()) {
            return Optional.of(taxCode);
        }
        if (!typeOfCorporateEvent.isDecoded()) {
            return Optional.of(typeOfCorporateEvent);
        }
        if (!typeOfMarketAdmission.isDecoded()) {
            return Optional.of(typeOfMarketAdmission);
        }
        if (!repoIndicator.isDecoded()) {
            return Optional.of(repoIndicator);
        }
        if (!issuePrice.isDecoded()) {
            return Optional.of(issuePrice);
        }
        if (!nominalCurrency.isDecoded()) {
            return Optional.of(nominalCurrency);
        }
        if (!issuePriceDecimals.isDecoded()) {
            return Optional.of(issuePriceDecimals);
        }
        if (!strikePriceDecimals.isDecoded()) {
            return Optional.of(strikePriceDecimals);
        }
        if (!liquidInstrumentIndicator.isDecoded()) {
            return Optional.of(liquidInstrumentIndicator);
        }
        if (!marketOfReferenceMic.isDecoded()) {
            return Optional.of(marketOfReferenceMic);
        }
        if (!icbCode.isDecoded()) {
            return Optional.of(icbCode);
        }
        if (!thresholdLisPostTrade60Mn.isDecoded()) {
            return Optional.of(thresholdLisPostTrade60Mn);
        }
        if (!thresholdLisPostTrade120Mn.isDecoded()) {
            return Optional.of(thresholdLisPostTrade120Mn);
        }
        if (!thresholdLisPostTradeEod.isDecoded()) {
            return Optional.of(thresholdLisPostTradeEod);
        }
        if (!longMnemonic.isDecoded()) {
            return Optional.of(longMnemonic);
        }
        if (!maxOrderAmountCall.isDecoded()) {
            return Optional.of(maxOrderAmountCall);
        }
        if (!maxOrderAmountContinuous.isDecoded()) {
            return Optional.of(maxOrderAmountContinuous);
        }
        if (!maxOrderQuantityCall.isDecoded()) {
            return Optional.of(maxOrderQuantityCall);
        }
        if (!maxOrderQuantityContinuous.isDecoded()) {
            return Optional.of(maxOrderQuantityContinuous);
        }
        if (!poolFactor.isDecoded()) {
            return Optional.of(poolFactor);
        }
        if (!emmPatternRepGroups.isDecoded()) {
            return emmPatternRepGroups.failedAt();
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "OptiqSegment" -> Optional.of(optiqSegment);
            case "PartitionId" -> Optional.of(partitionId);
            case "FullInstrumentName" -> Optional.of(fullInstrumentName);
            case "InstrumentName" -> Optional.of(instrumentName);
            case "InstrumentTradingCode" -> Optional.of(instrumentTradingCode);
            case "InstrumentGroupCode" -> Optional.of(instrumentGroupCode);
            case "IsinCode" -> Optional.of(isinCode);
            case "PriceDecimals" -> Optional.of(priceDecimals);
            case "QuantityDecimals" -> Optional.of(quantityDecimals);
            case "AmountDecimals" -> Optional.of(amountDecimals);
            case "RatioDecimals" -> Optional.of(ratioDecimals);
            case "Cfi" -> Optional.of(cfi);
            case "InstrumentEventDate" -> Optional.of(instrumentEventDate);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "DarkEligibility" -> Optional.of(darkEligibility);
            case "DarkLisThreshold" -> Optional.of(darkLisThreshold);
            case "DarkMinQuantity" -> Optional.of(darkMinQuantity);
            case "DateOfLastTrade" -> Optional.of(dateOfLastTrade);
            case "DepositaryList" -> Optional.of(depositaryList);
            case "MainDepositary" -> Optional.of(mainDepositary);
            case "FirstSettlementDate" -> Optional.of(firstSettlementDate);
            case "GuaranteeIndicator" -> Optional.of(guaranteeIndicator);
            case "Icb" -> Optional.of(icb);
            case "IssuingCountry" -> Optional.of(issuingCountry);
            case "LastAdjustedClosingPrice" -> Optional.of(lastAdjustedClosingPrice);
            case "LotSizeOptional" -> Optional.of(lotSizeOptional);
            case "MaturityDateOptional" -> Optional.of(maturityDateOptional);
            case "MaximumDecimalsInQuantity" -> Optional.of(maximumDecimalsInQuantity);
            case "Mic" -> Optional.of(mic);
            case "MicList" -> Optional.of(micList);
            case "CountryOfExchangeOptional" -> Optional.of(countryOfExchangeOptional);
            case "Mnemonic" -> Optional.of(mnemonic);
            case "UnderlyingMic" -> Optional.of(underlyingMic);
            case "UnderlyingIsinCode" -> Optional.of(underlyingIsinCode);
            case "TradingCurrencyOptional" -> Optional.of(tradingCurrencyOptional);
            case "CurrencyCoefficient" -> Optional.of(currencyCoefficient);
            case "TradingCurrencyIndicator" -> Optional.of(tradingCurrencyIndicator);
            case "StrikeCurrencyIndicator" -> Optional.of(strikeCurrencyIndicator);
            case "NumberInstrumentCirculating" -> Optional.of(numberInstrumentCirculating);
            case "ParValue" -> Optional.of(parValue);
            case "QuantityNotation" -> Optional.of(quantityNotation);
            case "InstUnitExp" -> Optional.of(instUnitExp);
            case "SettlementDelay" -> Optional.of(settlementDelay);
            case "StrikeCurrency" -> Optional.of(strikeCurrency);
            case "TaxCode" -> Optional.of(taxCode);
            case "TypeOfCorporateEvent" -> Optional.of(typeOfCorporateEvent);
            case "TypeOfMarketAdmission" -> Optional.of(typeOfMarketAdmission);
            case "RepoIndicator" -> Optional.of(repoIndicator);
            case "IssuePrice" -> Optional.of(issuePrice);
            case "NominalCurrency" -> Optional.of(nominalCurrency);
            case "IssuePriceDecimals" -> Optional.of(issuePriceDecimals);
            case "StrikePriceDecimals" -> Optional.of(strikePriceDecimals);
            case "LiquidInstrumentIndicator" -> Optional.of(liquidInstrumentIndicator);
            case "MarketOfReferenceMic" -> Optional.of(marketOfReferenceMic);
            case "IcbCode" -> Optional.of(icbCode);
            case "ThresholdLisPostTrade60Mn" -> Optional.of(thresholdLisPostTrade60Mn);
            case "ThresholdLisPostTrade120Mn" -> Optional.of(thresholdLisPostTrade120Mn);
            case "ThresholdLisPostTradeEod" -> Optional.of(thresholdLisPostTradeEod);
            case "LongMnemonic" -> Optional.of(longMnemonic);
            case "MaxOrderAmountCall" -> Optional.of(maxOrderAmountCall);
            case "MaxOrderAmountContinuous" -> Optional.of(maxOrderAmountContinuous);
            case "MaxOrderQuantityCall" -> Optional.of(maxOrderQuantityCall);
            case "MaxOrderQuantityContinuous" -> Optional.of(maxOrderQuantityContinuous);
            case "PoolFactor" -> Optional.of(poolFactor);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof StandingDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(emmPatternRepGroups.diffFields(message.emmPatternRepGroups));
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
            emmPatternRepGroups.toFormattedString(builder, options);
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
        emmPatternRepGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof StandingDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && emmPatternRepGroups.equals(message.emmPatternRepGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, emmPatternRepGroups);
    }
}
