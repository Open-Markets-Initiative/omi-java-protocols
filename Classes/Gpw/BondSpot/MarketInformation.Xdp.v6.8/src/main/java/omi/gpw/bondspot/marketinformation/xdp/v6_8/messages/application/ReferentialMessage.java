package omi.gpw.bondspot.marketinformation.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.AlgoField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.AuthSharesField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.BicDepositaryField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.BlockSizeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.CfiField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.CurrencyCoefField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.CurrencyCoefScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.DateOfLastTradeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.DeliveryTypeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.EventDateField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ExerciseTypeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ExpiryDateField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.FinancialMarketCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.FirstSettlementDateField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.IcbField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.IndexSetOfVarPriceTickField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.IndustryCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.IndustryTextField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.InstrumentCategoryField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.InstrumentCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.InstrumentGroupCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.InstrumentNameField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.IssuingCountryCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LastAdjPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LastAdjPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LocalNameField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LotSizeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LotSizeScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MainDepositaryField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MarketFeedCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MarketIndicatorField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MarketSegmentField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MaxQuantityField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MaxValueField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MicField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MicListField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MinQuantityField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MnemoField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MultiplierField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MultiplierScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.NotionalAmountField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.NotionalCurrencyField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.NumberInstrumentCircField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.OptionTypeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.PeriodIndicatorField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.PrevDayCapitalTradedField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.PrevDayCapitalTradedScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.PrevVolumeTradedField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.PriceNotationField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.RepoIndicatorField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SettlementDelayField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SharesOutField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SsMarketMakerField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SsNonMarketMakerField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.StockExchangeCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.StrikeCurrencyField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.StrikeCurrencyIndicatorField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.StrikePriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.StrikeScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TaxCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TimeLagEuronextUtcField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TimeLagMiFidRegUtcField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TradingCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TradingCurrencyField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TradingCurrencyIndicatorField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TypeOfCorporateEventField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TypeOfDerivativesField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TypeOfInstrumentField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TypeOfMarketAdmissionField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.UnderlyingIsinCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.UnderlyingRepoIsinCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.UsIndicatorsField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.WarrantThresholdMaxField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.WarrantThresholdMaxScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.WarrantThresholdMinField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.WarrantThresholdMinScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.groups.DepositaryListEntry;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.groups.DepositaryListList;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.Field;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.Message;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.PrintOptions;

/**
 * Represents the ReferentialMessage message from the MarketInformation protocol.
 *
 * <p>The referential message indicates the main characteristics of a listed instrument:  Characteristics of the instrument itself  Trading characteristics of the instrument  Previous trading day price</p>
 */
public final class ReferentialMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 540;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Referential Message";

    /**
     * The number of entries that DepositaryList carries on the wire.
     */
    public static final int DEPOSITARY_LIST_COUNT = 5;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 24, 4, 200, 4, 346, 2, 420, 1, 422, 1, 440, 4, 506, 2, 528, 4 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * Last traded price of the previous trading day after application of the adjustment coefficient (To be calculated with the LastAdjPriceScaleCode)
     */
    private final LastAdjPriceField lastAdjPrice = new LastAdjPriceField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Not used
     */
    private final PrevVolumeTradedField prevVolumeTraded = new PrevVolumeTradedField();

    /**
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Indicates the Market Place
     */
    private final StockExchangeCodeField stockExchangeCode = new StockExchangeCodeField();

    /**
     * Type of instrument
     */
    private final TypeOfInstrumentField typeOfInstrument = new TypeOfInstrumentField();

    /**
     * Date of the last modification of the characteristics of the instrument except the following ones (which are modified every day)
     */
    private final EventDateField eventDate = new EventDateField();

    /**
     * Instrument Name For instrument others than SHARES: Contains a short instrument name (Formally known as mnemonic)
     */
    private final InstrumentNameField instrumentName = new InstrumentNameField();

    /**
     * Not used
     */
    private final PeriodIndicatorField periodIndicator = new PeriodIndicatorField();

    /**
     * Not used
     */
    private final TypeOfMarketAdmissionField typeOfMarketAdmission = new TypeOfMarketAdmissionField();

    /**
     * Country code of location for the corporate headquarters of the company that issued the instrument
     */
    private final IssuingCountryCodeField issuingCountryCode = new IssuingCountryCodeField();

    /**
     * Code of the currency in which the instrument is traded
     */
    private final TradingCurrencyField tradingCurrency = new TradingCurrencyField();

    /**
     * Class Identification
     */
    private final InstrumentGroupCodeField instrumentGroupCode = new InstrumentGroupCodeField();

    /**
     * Indicates to which category, the security belongs
     */
    private final InstrumentCategoryField instrumentCategory = new InstrumentCategoryField();

    /**
     * ISIN Code, International Securities Identification Number, according to the ISO-6166
     */
    private final InstrumentCodeField instrumentCode = new InstrumentCodeField();

    /**
     * Not Available
     */
    private final DateOfLastTradeField dateOfLastTrade = new DateOfLastTradeField();

    /**
     * Underlying security (security used in the loan quotation system) for loan contracts at given value on centralized lending market
     */
    private final UnderlyingRepoIsinCodeField underlyingRepoIsinCode = new UnderlyingRepoIsinCodeField();

    /**
     * Instrument expiry date
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * Represents the first possible settlement date for a given instrument with the instrument's depository
     */
    private final FirstSettlementDateField firstSettlementDate = new FirstSettlementDateField();

    /**
     * Type of derivative instrument associated to the security
     */
    private final TypeOfDerivativesField typeOfDerivatives = new TypeOfDerivativesField();

    /**
     * Identifies the depository organization for the shares of an instrument, or when the same organization manages several systems, this item identifies the relevant settlement system for settling trades on a given listed security
     */
    private final BicDepositaryField bicDepositary = new BicDepositaryField();

    /**
     * Identifies for a listed instrument, the economic subsector of the issuing company in the ICB (Industry Classification Benchmark) classification
     */
    private final IcbField icb = new IcbField();

    /**
     * Identifies the market to which an instrument belongs to by its MIC (Market Identification code), according to ISO 10383
     */
    private final MicField mic = new MicField();

    /**
     * Gives the ISIN Code of a warrant or a derivatives instrument
     */
    private final UnderlyingIsinCodeField underlyingIsinCode = new UnderlyingIsinCodeField();

    /**
     * Identifies the default (or main) depository organisation of the instrument used by priority for the settlement (e.g.: multi-listed instruments which have several depositories)
     */
    private final MainDepositaryField mainDepositary = new MainDepositaryField();

    /**
     * Indicates the last type of corporate event that has occurred on an instrument, such as detachment of rights, or of coupons
     */
    private final TypeOfCorporateEventField typeOfCorporateEvent = new TypeOfCorporateEventField();

    /**
     * Not used
     */
    private final TimeLagEuronextUtcField timeLagEuronextUtc = new TimeLagEuronextUtcField();

    /**
     * Not used
     */
    private final TimeLagMiFidRegUtcField timeLagMiFidRegUtc = new TimeLagMiFidRegUtcField();

    /**
     * Classification code of a financial instrument defined by the ISO- 10962 standard
     */
    private final CfiField cfi = new CfiField();

    /**
     * When the instrument's tick is defined via a Variable Tick Table: The key for the variable price tick table consists of two data items [the index for a set of variable price ticks, the lowest value in a range of prices]. The index data item refers to a set of lines in that table which make it possible to determine the price tick for an instrument, based on the price range in which a given price for the instrument falls (i.e
     */
    private final IndexSetOfVarPriceTickField indexSetOfVarPriceTick = new IndexSetOfVarPriceTickField();

    /**
     * Not Available
     */
    private final MarketFeedCodeField marketFeedCode = new MarketFeedCodeField();

    /**
     * Not used
     */
    private final MicListField micList = new MicListField();

    /**
     * Not used
     */
    private final IndustryCodeField industryCode = new IndustryCodeField();

    /**
     * Not used
     */
    private final IndustryTextField industryText = new IndustryTextField();

    /**
     * Not Used
     */
    private final FinancialMarketCodeField financialMarketCode = new FinancialMarketCodeField();

    /**
     * Not used
     */
    private final UsIndicatorsField usIndicators = new UsIndicatorsField();

    /**
     * Not used
     */
    private final PrevDayCapitalTradedField prevDayCapitalTraded = new PrevDayCapitalTradedField();

    /**
     * Expressed in number of shares or in an amount or a volume of the capital, of the lot size
     */
    private final LotSizeField lotSize = new LotSizeField();

    /**
     * Number of shares issued/bonds outstanding after payments
     */
    private final NumberInstrumentCircField numberInstrumentCirc = new NumberInstrumentCircField();

    /**
     * For BondSpot ONLY: Number of quoted instrument For WSE: filled with zero
     */
    private final SharesOutField sharesOut = new SharesOutField();

    /**
     * Not used
     */
    private final AuthSharesField authShares = new AuthSharesField();

    /**
     * Indication as to whether the price and the strike price is expressed in monetary value, in percentage or in yield Possible values: - MONE: monetary value
     */
    private final PriceNotationField priceNotation = new PriceNotationField();

    /**
     * Not used
     */
    private final RepoIndicatorField repoIndicator = new RepoIndicatorField();

    /**
     * Nominal amount or notional amount
     */
    private final NotionalAmountField notionalAmount = new NotionalAmountField();

    /**
     * Currency in which the notional is denominated as defined by ISO 4217
     */
    private final NotionalCurrencyField notionalCurrency = new NotionalCurrencyField();

    /**
     * To be combined with LastAdjPrice
     */
    private final LastAdjPriceScaleCodeField lastAdjPriceScaleCode = new LastAdjPriceScaleCodeField();

    /**
     * Indicates the market regulations governing the market on which the security is traded
     */
    private final MarketIndicatorField marketIndicator = new MarketIndicatorField();

    /**
     * Not used
     */
    private final PrevDayCapitalTradedScaleCodeField prevDayCapitalTradedScaleCode = new PrevDayCapitalTradedScaleCodeField();

    /**
     * Not used
     */
    private final TaxCodeField taxCode = new TaxCodeField();

    /**
     * To be combined with LotSize
     */
    private final LotSizeScaleCodeField lotSizeScaleCode = new LotSizeScaleCodeField();

    /**
     * Mnemonic code of the instrument
     */
    private final MnemoField mnemo = new MnemoField();

    /**
     * For WSE: Trading code of the instrument
     */
    private final TradingCodeField tradingCode = new TradingCodeField();

    /**
     * The specified price of an option contract at which the contract may be exercised, whereby a call option buyer can buy the underlying or a put option buyer can sell the underlying
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * This field contains the currency in which the Warrant Strike Price is expressed
     */
    private final StrikeCurrencyField strikeCurrency = new StrikeCurrencyField();

    /**
     * To be combined with StrikePrice
     */
    private final StrikeScaleCodeField strikeScaleCode = new StrikeScaleCodeField();

    /**
     * Change ratio coefficient of currency applied to instrument: Used in conjunction with one of the change rate indicators in order to apply this coefficient to a currency among two available currencies defined for the instrument: - Trading currency - Currency code of strike price for Derivative Instrument The currency to which this coefficient will be applied depends on just one of the two values set to the related indicators (defined below in the integrity constraints)
     */
    private final CurrencyCoefField currencyCoef = new CurrencyCoefField();

    /**
     * To be combined with CurrencyCoef Not used
     */
    private final CurrencyCoefScaleCodeField currencyCoefScaleCode = new CurrencyCoefScaleCodeField();

    /**
     * Change rate indicator for currency of Instrument Traded Price
     */
    private final TradingCurrencyIndicatorField tradingCurrencyIndicator = new TradingCurrencyIndicatorField();

    /**
     * Change rate indicator for currency of the strike price Indicates if the change rate will be applied to the currency defined for strike prices of the instrument
     */
    private final StrikeCurrencyIndicatorField strikeCurrencyIndicator = new StrikeCurrencyIndicatorField();

    /**
     * Market Segment
     */
    private final MarketSegmentField marketSegment = new MarketSegmentField();

    /**
     * Indicates which algorithm is used
     */
    private final AlgoField algo = new AlgoField();

    /**
     * Issuing company short name
     */
    private final LocalNameField localName = new LocalNameField();

    /**
     * Size of a normal block
     */
    private final BlockSizeField blockSize = new BlockSizeField();

    /**
     * Field should be ignored Short sale eligibility for a capacity of a market maker
     */
    private final SsMarketMakerField ssMarketMaker = new SsMarketMakerField();

    /**
     * Field should be ignored Short sale eligibility for a capacity different from market maker
     */
    private final SsNonMarketMakerField ssNonMarketMaker = new SsNonMarketMakerField();

    /**
     * Settlement delay for the trades
     */
    private final SettlementDelayField settlementDelay = new SettlementDelayField();

    /**
     * Indicates the type of an option only (otherwise left blank i.e
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Indicates the type of delivery for a derivatives instrument only (otherwise left blank i.e
     */
    private final DeliveryTypeField deliveryType = new DeliveryTypeField();

    /**
     * Indicates the type of exercise for an option only (otherwise left blank i.e
     */
    private final ExerciseTypeField exerciseType = new ExerciseTypeField();

    /**
     * To be combined with Multiplier
     */
    private final MultiplierScaleCodeField multiplierScaleCode = new MultiplierScaleCodeField();

    /**
     * To be combined with WarrantThresholdMin
     */
    private final WarrantThresholdMinScaleCodeField warrantThresholdMinScaleCode = new WarrantThresholdMinScaleCodeField();

    /**
     * To be combined with WarrantThresholdMax
     */
    private final WarrantThresholdMaxScaleCodeField warrantThresholdMaxScaleCode = new WarrantThresholdMaxScaleCodeField();

    /**
     * Minimum threshold for the warrant underlying
     */
    private final WarrantThresholdMinField warrantThresholdMin = new WarrantThresholdMinField();

    /**
     * Maximum threshold for the warrant underlying
     */
    private final WarrantThresholdMaxField warrantThresholdMax = new WarrantThresholdMaxField();

    /**
     * Minimum quantity allowed for orders on that instrument
     */
    private final MinQuantityField minQuantity = new MinQuantityField();

    /**
     * Maximum quantity allowed for orders on that instrument
     */
    private final MaxQuantityField maxQuantity = new MaxQuantityField();

    /**
     * Multiplier
     */
    private final MultiplierField multiplier = new MultiplierField();

    /**
     * Maximum order value allowed for orders on that instrument
     */
    private final MaxValueField maxValue = new MaxValueField();

    /**
     * The possible main depository organizations of an instrument. Section 1.2.10.3 gives the entry width, max 5 characters padded with zeros, and the field width, 25 bytes, so the run is five entries; the document does not state the count in words. Used by the clearing house to determine the relevant system for settling trades
     */
    private final DepositaryListList depositaryList = new DepositaryListList(DEPOSITARY_LIST_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceSeqNum, sourceTime, lastAdjPrice, systemId, prevVolumeTraded, sourceTimeMicroSecs, stockExchangeCode, typeOfInstrument, eventDate, instrumentName, periodIndicator, typeOfMarketAdmission, issuingCountryCode, tradingCurrency, instrumentGroupCode, instrumentCategory, instrumentCode, dateOfLastTrade, underlyingRepoIsinCode, expiryDate, firstSettlementDate, typeOfDerivatives, bicDepositary, icb, mic, underlyingIsinCode, mainDepositary, typeOfCorporateEvent, timeLagEuronextUtc, timeLagMiFidRegUtc, cfi, indexSetOfVarPriceTick, marketFeedCode, micList, industryCode, industryText, financialMarketCode, usIndicators, prevDayCapitalTraded, lotSize, numberInstrumentCirc, sharesOut, authShares, priceNotation, repoIndicator, notionalAmount, notionalCurrency, lastAdjPriceScaleCode, marketIndicator, prevDayCapitalTradedScaleCode, taxCode, lotSizeScaleCode, mnemo, tradingCode, strikePrice, strikeCurrency, strikeScaleCode, currencyCoef, currencyCoefScaleCode, tradingCurrencyIndicator, strikeCurrencyIndicator, marketSegment, algo, localName, blockSize, ssMarketMaker, ssNonMarketMaker, settlementDelay, optionType, deliveryType, exerciseType, multiplierScaleCode, warrantThresholdMinScaleCode, warrantThresholdMaxScaleCode, warrantThresholdMin, warrantThresholdMax, minQuantity, maxQuantity, multiplier, maxValue);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * Last traded price of the previous trading day after application of the adjustment coefficient (To be calculated with the LastAdjPriceScaleCode)
     *
     * @return the LastAdjPrice field
     */
    public LastAdjPriceField lastAdjPrice() {
        return lastAdjPrice;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Not used
     *
     * @return the PrevVolumeTraded field
     */
    public PrevVolumeTradedField prevVolumeTraded() {
        return prevVolumeTraded;
    }

    /**
     * Number of micro seconds
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Indicates the Market Place
     *
     * @return the StockExchangeCode field
     */
    public StockExchangeCodeField stockExchangeCode() {
        return stockExchangeCode;
    }

    /**
     * Type of instrument
     *
     * @return the TypeOfInstrument field
     */
    public TypeOfInstrumentField typeOfInstrument() {
        return typeOfInstrument;
    }

    /**
     * Date of the last modification of the characteristics of the instrument except the following ones (which are modified every day)
     *
     * @return the EventDate field
     */
    public EventDateField eventDate() {
        return eventDate;
    }

    /**
     * Instrument Name For instrument others than SHARES: Contains a short instrument name (Formally known as mnemonic)
     *
     * @return the InstrumentName field
     */
    public InstrumentNameField instrumentName() {
        return instrumentName;
    }

    /**
     * Not used
     *
     * @return the PeriodIndicator field
     */
    public PeriodIndicatorField periodIndicator() {
        return periodIndicator;
    }

    /**
     * Not used
     *
     * @return the TypeOfMarketAdmission field
     */
    public TypeOfMarketAdmissionField typeOfMarketAdmission() {
        return typeOfMarketAdmission;
    }

    /**
     * Country code of location for the corporate headquarters of the company that issued the instrument
     *
     * @return the IssuingCountryCode field
     */
    public IssuingCountryCodeField issuingCountryCode() {
        return issuingCountryCode;
    }

    /**
     * Code of the currency in which the instrument is traded
     *
     * @return the TradingCurrency field
     */
    public TradingCurrencyField tradingCurrency() {
        return tradingCurrency;
    }

    /**
     * Class Identification
     *
     * @return the InstrumentGroupCode field
     */
    public InstrumentGroupCodeField instrumentGroupCode() {
        return instrumentGroupCode;
    }

    /**
     * Indicates to which category, the security belongs
     *
     * @return the InstrumentCategory field
     */
    public InstrumentCategoryField instrumentCategory() {
        return instrumentCategory;
    }

    /**
     * ISIN Code, International Securities Identification Number, according to the ISO-6166
     *
     * @return the InstrumentCode field
     */
    public InstrumentCodeField instrumentCode() {
        return instrumentCode;
    }

    /**
     * Not Available
     *
     * @return the DateOfLastTrade field
     */
    public DateOfLastTradeField dateOfLastTrade() {
        return dateOfLastTrade;
    }

    /**
     * Underlying security (security used in the loan quotation system) for loan contracts at given value on centralized lending market
     *
     * @return the UnderlyingRepoIsinCode field
     */
    public UnderlyingRepoIsinCodeField underlyingRepoIsinCode() {
        return underlyingRepoIsinCode;
    }

    /**
     * Instrument expiry date
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * Represents the first possible settlement date for a given instrument with the instrument's depository
     *
     * @return the FirstSettlementDate field
     */
    public FirstSettlementDateField firstSettlementDate() {
        return firstSettlementDate;
    }

    /**
     * Type of derivative instrument associated to the security
     *
     * @return the TypeOfDerivatives field
     */
    public TypeOfDerivativesField typeOfDerivatives() {
        return typeOfDerivatives;
    }

    /**
     * Identifies the depository organization for the shares of an instrument, or when the same organization manages several systems, this item identifies the relevant settlement system for settling trades on a given listed security
     *
     * @return the BicDepositary field
     */
    public BicDepositaryField bicDepositary() {
        return bicDepositary;
    }

    /**
     * Identifies for a listed instrument, the economic subsector of the issuing company in the ICB (Industry Classification Benchmark) classification
     *
     * @return the Icb field
     */
    public IcbField icb() {
        return icb;
    }

    /**
     * Identifies the market to which an instrument belongs to by its MIC (Market Identification code), according to ISO 10383
     *
     * @return the Mic field
     */
    public MicField mic() {
        return mic;
    }

    /**
     * Gives the ISIN Code of a warrant or a derivatives instrument
     *
     * @return the UnderlyingIsinCode field
     */
    public UnderlyingIsinCodeField underlyingIsinCode() {
        return underlyingIsinCode;
    }

    /**
     * Identifies the default (or main) depository organisation of the instrument used by priority for the settlement (e.g.: multi-listed instruments which have several depositories)
     *
     * @return the MainDepositary field
     */
    public MainDepositaryField mainDepositary() {
        return mainDepositary;
    }

    /**
     * Indicates the last type of corporate event that has occurred on an instrument, such as detachment of rights, or of coupons
     *
     * @return the TypeOfCorporateEvent field
     */
    public TypeOfCorporateEventField typeOfCorporateEvent() {
        return typeOfCorporateEvent;
    }

    /**
     * Not used
     *
     * @return the TimeLagEuronextUtc field
     */
    public TimeLagEuronextUtcField timeLagEuronextUtc() {
        return timeLagEuronextUtc;
    }

    /**
     * Not used
     *
     * @return the TimeLagMiFidRegUtc field
     */
    public TimeLagMiFidRegUtcField timeLagMiFidRegUtc() {
        return timeLagMiFidRegUtc;
    }

    /**
     * Classification code of a financial instrument defined by the ISO- 10962 standard
     *
     * @return the Cfi field
     */
    public CfiField cfi() {
        return cfi;
    }

    /**
     * When the instrument's tick is defined via a Variable Tick Table: The key for the variable price tick table consists of two data items [the index for a set of variable price ticks, the lowest value in a range of prices]. The index data item refers to a set of lines in that table which make it possible to determine the price tick for an instrument, based on the price range in which a given price for the instrument falls (i.e
     *
     * @return the IndexSetOfVarPriceTick field
     */
    public IndexSetOfVarPriceTickField indexSetOfVarPriceTick() {
        return indexSetOfVarPriceTick;
    }

    /**
     * Not Available
     *
     * @return the MarketFeedCode field
     */
    public MarketFeedCodeField marketFeedCode() {
        return marketFeedCode;
    }

    /**
     * Not used
     *
     * @return the MicList field
     */
    public MicListField micList() {
        return micList;
    }

    /**
     * Not used
     *
     * @return the IndustryCode field
     */
    public IndustryCodeField industryCode() {
        return industryCode;
    }

    /**
     * Not used
     *
     * @return the IndustryText field
     */
    public IndustryTextField industryText() {
        return industryText;
    }

    /**
     * Not Used
     *
     * @return the FinancialMarketCode field
     */
    public FinancialMarketCodeField financialMarketCode() {
        return financialMarketCode;
    }

    /**
     * Not used
     *
     * @return the UsIndicators field
     */
    public UsIndicatorsField usIndicators() {
        return usIndicators;
    }

    /**
     * Not used
     *
     * @return the PrevDayCapitalTraded field
     */
    public PrevDayCapitalTradedField prevDayCapitalTraded() {
        return prevDayCapitalTraded;
    }

    /**
     * Expressed in number of shares or in an amount or a volume of the capital, of the lot size
     *
     * @return the LotSize field
     */
    public LotSizeField lotSize() {
        return lotSize;
    }

    /**
     * Number of shares issued/bonds outstanding after payments
     *
     * @return the NumberInstrumentCirc field
     */
    public NumberInstrumentCircField numberInstrumentCirc() {
        return numberInstrumentCirc;
    }

    /**
     * For BondSpot ONLY: Number of quoted instrument For WSE: filled with zero
     *
     * @return the SharesOut field
     */
    public SharesOutField sharesOut() {
        return sharesOut;
    }

    /**
     * Not used
     *
     * @return the AuthShares field
     */
    public AuthSharesField authShares() {
        return authShares;
    }

    /**
     * Indication as to whether the price and the strike price is expressed in monetary value, in percentage or in yield Possible values: - MONE: monetary value
     *
     * @return the PriceNotation field
     */
    public PriceNotationField priceNotation() {
        return priceNotation;
    }

    /**
     * Not used
     *
     * @return the RepoIndicator field
     */
    public RepoIndicatorField repoIndicator() {
        return repoIndicator;
    }

    /**
     * Nominal amount or notional amount
     *
     * @return the NotionalAmount field
     */
    public NotionalAmountField notionalAmount() {
        return notionalAmount;
    }

    /**
     * Currency in which the notional is denominated as defined by ISO 4217
     *
     * @return the NotionalCurrency field
     */
    public NotionalCurrencyField notionalCurrency() {
        return notionalCurrency;
    }

    /**
     * To be combined with LastAdjPrice
     *
     * @return the LastAdjPriceScaleCode field
     */
    public LastAdjPriceScaleCodeField lastAdjPriceScaleCode() {
        return lastAdjPriceScaleCode;
    }

    /**
     * Indicates the market regulations governing the market on which the security is traded
     *
     * @return the MarketIndicator field
     */
    public MarketIndicatorField marketIndicator() {
        return marketIndicator;
    }

    /**
     * Not used
     *
     * @return the PrevDayCapitalTradedScaleCode field
     */
    public PrevDayCapitalTradedScaleCodeField prevDayCapitalTradedScaleCode() {
        return prevDayCapitalTradedScaleCode;
    }

    /**
     * Not used
     *
     * @return the TaxCode field
     */
    public TaxCodeField taxCode() {
        return taxCode;
    }

    /**
     * To be combined with LotSize
     *
     * @return the LotSizeScaleCode field
     */
    public LotSizeScaleCodeField lotSizeScaleCode() {
        return lotSizeScaleCode;
    }

    /**
     * Mnemonic code of the instrument
     *
     * @return the Mnemo field
     */
    public MnemoField mnemo() {
        return mnemo;
    }

    /**
     * For WSE: Trading code of the instrument
     *
     * @return the TradingCode field
     */
    public TradingCodeField tradingCode() {
        return tradingCode;
    }

    /**
     * The specified price of an option contract at which the contract may be exercised, whereby a call option buyer can buy the underlying or a put option buyer can sell the underlying
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * This field contains the currency in which the Warrant Strike Price is expressed
     *
     * @return the StrikeCurrency field
     */
    public StrikeCurrencyField strikeCurrency() {
        return strikeCurrency;
    }

    /**
     * To be combined with StrikePrice
     *
     * @return the StrikeScaleCode field
     */
    public StrikeScaleCodeField strikeScaleCode() {
        return strikeScaleCode;
    }

    /**
     * Change ratio coefficient of currency applied to instrument: Used in conjunction with one of the change rate indicators in order to apply this coefficient to a currency among two available currencies defined for the instrument: - Trading currency - Currency code of strike price for Derivative Instrument The currency to which this coefficient will be applied depends on just one of the two values set to the related indicators (defined below in the integrity constraints)
     *
     * @return the CurrencyCoef field
     */
    public CurrencyCoefField currencyCoef() {
        return currencyCoef;
    }

    /**
     * To be combined with CurrencyCoef Not used
     *
     * @return the CurrencyCoefScaleCode field
     */
    public CurrencyCoefScaleCodeField currencyCoefScaleCode() {
        return currencyCoefScaleCode;
    }

    /**
     * Change rate indicator for currency of Instrument Traded Price
     *
     * @return the TradingCurrencyIndicator field
     */
    public TradingCurrencyIndicatorField tradingCurrencyIndicator() {
        return tradingCurrencyIndicator;
    }

    /**
     * Change rate indicator for currency of the strike price Indicates if the change rate will be applied to the currency defined for strike prices of the instrument
     *
     * @return the StrikeCurrencyIndicator field
     */
    public StrikeCurrencyIndicatorField strikeCurrencyIndicator() {
        return strikeCurrencyIndicator;
    }

    /**
     * Market Segment
     *
     * @return the MarketSegment field
     */
    public MarketSegmentField marketSegment() {
        return marketSegment;
    }

    /**
     * Indicates which algorithm is used
     *
     * @return the Algo field
     */
    public AlgoField algo() {
        return algo;
    }

    /**
     * Issuing company short name
     *
     * @return the LocalName field
     */
    public LocalNameField localName() {
        return localName;
    }

    /**
     * Size of a normal block
     *
     * @return the BlockSize field
     */
    public BlockSizeField blockSize() {
        return blockSize;
    }

    /**
     * Field should be ignored Short sale eligibility for a capacity of a market maker
     *
     * @return the SsMarketMaker field
     */
    public SsMarketMakerField ssMarketMaker() {
        return ssMarketMaker;
    }

    /**
     * Field should be ignored Short sale eligibility for a capacity different from market maker
     *
     * @return the SsNonMarketMaker field
     */
    public SsNonMarketMakerField ssNonMarketMaker() {
        return ssNonMarketMaker;
    }

    /**
     * Settlement delay for the trades
     *
     * @return the SettlementDelay field
     */
    public SettlementDelayField settlementDelay() {
        return settlementDelay;
    }

    /**
     * Indicates the type of an option only (otherwise left blank i.e
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * Indicates the type of delivery for a derivatives instrument only (otherwise left blank i.e
     *
     * @return the DeliveryType field
     */
    public DeliveryTypeField deliveryType() {
        return deliveryType;
    }

    /**
     * Indicates the type of exercise for an option only (otherwise left blank i.e
     *
     * @return the ExerciseType field
     */
    public ExerciseTypeField exerciseType() {
        return exerciseType;
    }

    /**
     * To be combined with Multiplier
     *
     * @return the MultiplierScaleCode field
     */
    public MultiplierScaleCodeField multiplierScaleCode() {
        return multiplierScaleCode;
    }

    /**
     * To be combined with WarrantThresholdMin
     *
     * @return the WarrantThresholdMinScaleCode field
     */
    public WarrantThresholdMinScaleCodeField warrantThresholdMinScaleCode() {
        return warrantThresholdMinScaleCode;
    }

    /**
     * To be combined with WarrantThresholdMax
     *
     * @return the WarrantThresholdMaxScaleCode field
     */
    public WarrantThresholdMaxScaleCodeField warrantThresholdMaxScaleCode() {
        return warrantThresholdMaxScaleCode;
    }

    /**
     * Minimum threshold for the warrant underlying
     *
     * @return the WarrantThresholdMin field
     */
    public WarrantThresholdMinField warrantThresholdMin() {
        return warrantThresholdMin;
    }

    /**
     * Maximum threshold for the warrant underlying
     *
     * @return the WarrantThresholdMax field
     */
    public WarrantThresholdMaxField warrantThresholdMax() {
        return warrantThresholdMax;
    }

    /**
     * Minimum quantity allowed for orders on that instrument
     *
     * @return the MinQuantity field
     */
    public MinQuantityField minQuantity() {
        return minQuantity;
    }

    /**
     * Maximum quantity allowed for orders on that instrument
     *
     * @return the MaxQuantity field
     */
    public MaxQuantityField maxQuantity() {
        return maxQuantity;
    }

    /**
     * Multiplier
     *
     * @return the Multiplier field
     */
    public MultiplierField multiplier() {
        return multiplier;
    }

    /**
     * Maximum order value allowed for orders on that instrument
     *
     * @return the MaxValue field
     */
    public MaxValueField maxValue() {
        return maxValue;
    }

    /**
     * The possible main depository organizations of an instrument. Section 1.2.10.3 gives the entry width, max 5 characters padded with zeros, and the field width, 25 bytes, so the run is five entries; the document does not state the count in words. Used by the clearing house to determine the relevant system for settling trades
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the DepositaryList entries
     */
    public DepositaryListList depositaryList() {
        return depositaryList;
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
        return PADDING.clone();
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!lastAdjPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastAdjPriceField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!prevVolumeTraded.parse(data, cursor)) {
            return false;
        }
        cursor += PrevVolumeTradedField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!stockExchangeCode.parse(data, cursor)) {
            return false;
        }
        cursor += StockExchangeCodeField.BYTE_LENGTH;
        if (!typeOfInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfInstrumentField.BYTE_LENGTH;
        if (!eventDate.parse(data, cursor)) {
            return false;
        }
        cursor += EventDateField.BYTE_LENGTH;
        if (!instrumentName.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNameField.BYTE_LENGTH;
        if (!periodIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += PeriodIndicatorField.BYTE_LENGTH;
        if (!typeOfMarketAdmission.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfMarketAdmissionField.BYTE_LENGTH;
        if (!issuingCountryCode.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingCountryCodeField.BYTE_LENGTH;
        if (!tradingCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCurrencyField.BYTE_LENGTH;
        if (!instrumentGroupCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupCodeField.BYTE_LENGTH;
        if (!instrumentCategory.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentCategoryField.BYTE_LENGTH;
        if (!instrumentCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentCodeField.BYTE_LENGTH;
        if (!dateOfLastTrade.parse(data, cursor)) {
            return false;
        }
        cursor += DateOfLastTradeField.BYTE_LENGTH;
        if (!underlyingRepoIsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingRepoIsinCodeField.BYTE_LENGTH;
        if (!expiryDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryDateField.BYTE_LENGTH;
        if (!firstSettlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += FirstSettlementDateField.BYTE_LENGTH;
        if (!typeOfDerivatives.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfDerivativesField.BYTE_LENGTH;
        if (!bicDepositary.parse(data, cursor)) {
            return false;
        }
        cursor += BicDepositaryField.BYTE_LENGTH;
        if (!icb.parse(data, cursor)) {
            return false;
        }
        cursor += IcbField.BYTE_LENGTH;
        if (!mic.parse(data, cursor)) {
            return false;
        }
        cursor += MicField.BYTE_LENGTH;
        if (!underlyingIsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIsinCodeField.BYTE_LENGTH;
        if (!depositaryList.parse(data, cursor, end - 363, DEPOSITARY_LIST_COUNT)) {
            return false;
        }
        cursor += depositaryList.byteLength();
        if (!mainDepositary.parse(data, cursor)) {
            return false;
        }
        cursor += MainDepositaryField.BYTE_LENGTH;
        if (!typeOfCorporateEvent.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfCorporateEventField.BYTE_LENGTH;
        if (!timeLagEuronextUtc.parse(data, cursor)) {
            return false;
        }
        cursor += TimeLagEuronextUtcField.BYTE_LENGTH;
        if (!timeLagMiFidRegUtc.parse(data, cursor)) {
            return false;
        }
        cursor += TimeLagMiFidRegUtcField.BYTE_LENGTH;
        if (!cfi.parse(data, cursor)) {
            return false;
        }
        cursor += CfiField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!indexSetOfVarPriceTick.parse(data, cursor)) {
            return false;
        }
        cursor += IndexSetOfVarPriceTickField.BYTE_LENGTH;
        if (!marketFeedCode.parse(data, cursor)) {
            return false;
        }
        cursor += MarketFeedCodeField.BYTE_LENGTH;
        if (!micList.parse(data, cursor)) {
            return false;
        }
        cursor += MicListField.BYTE_LENGTH;
        if (!industryCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndustryCodeField.BYTE_LENGTH;
        if (!industryText.parse(data, cursor)) {
            return false;
        }
        cursor += IndustryTextField.BYTE_LENGTH;
        if (!financialMarketCode.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialMarketCodeField.BYTE_LENGTH;
        if (!usIndicators.parse(data, cursor)) {
            return false;
        }
        cursor += UsIndicatorsField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!prevDayCapitalTraded.parse(data, cursor)) {
            return false;
        }
        cursor += PrevDayCapitalTradedField.BYTE_LENGTH;
        if (!lotSize.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizeField.BYTE_LENGTH;
        if (!numberInstrumentCirc.parse(data, cursor)) {
            return false;
        }
        cursor += NumberInstrumentCircField.BYTE_LENGTH;
        if (!sharesOut.parse(data, cursor)) {
            return false;
        }
        cursor += SharesOutField.BYTE_LENGTH;
        if (!authShares.parse(data, cursor)) {
            return false;
        }
        cursor += AuthSharesField.BYTE_LENGTH;
        if (!priceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += PriceNotationField.BYTE_LENGTH;
        if (!repoIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RepoIndicatorField.BYTE_LENGTH;
        if (!notionalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalAmountField.BYTE_LENGTH;
        if (!notionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalCurrencyField.BYTE_LENGTH;
        if (!lastAdjPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LastAdjPriceScaleCodeField.BYTE_LENGTH;
        if (!marketIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MarketIndicatorField.BYTE_LENGTH;
        if (!prevDayCapitalTradedScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PrevDayCapitalTradedScaleCodeField.BYTE_LENGTH;
        if (!taxCode.parse(data, cursor)) {
            return false;
        }
        cursor += TaxCodeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!lotSizeScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizeScaleCodeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!mnemo.parse(data, cursor)) {
            return false;
        }
        cursor += MnemoField.BYTE_LENGTH;
        if (!tradingCode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCodeField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!strikeCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += StrikeCurrencyField.BYTE_LENGTH;
        if (!strikeScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += StrikeScaleCodeField.BYTE_LENGTH;
        if (!currencyCoef.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyCoefField.BYTE_LENGTH;
        if (!currencyCoefScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyCoefScaleCodeField.BYTE_LENGTH;
        if (!tradingCurrencyIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCurrencyIndicatorField.BYTE_LENGTH;
        if (!strikeCurrencyIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += StrikeCurrencyIndicatorField.BYTE_LENGTH;
        if (!marketSegment.parse(data, cursor)) {
            return false;
        }
        cursor += MarketSegmentField.BYTE_LENGTH;
        if (!algo.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoField.BYTE_LENGTH;
        if (!localName.parse(data, cursor)) {
            return false;
        }
        cursor += LocalNameField.BYTE_LENGTH;
        if (!blockSize.parse(data, cursor)) {
            return false;
        }
        cursor += BlockSizeField.BYTE_LENGTH;
        if (!ssMarketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += SsMarketMakerField.BYTE_LENGTH;
        if (!ssNonMarketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += SsNonMarketMakerField.BYTE_LENGTH;
        if (!settlementDelay.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDelayField.BYTE_LENGTH;
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!deliveryType.parse(data, cursor)) {
            return false;
        }
        cursor += DeliveryTypeField.BYTE_LENGTH;
        if (!exerciseType.parse(data, cursor)) {
            return false;
        }
        cursor += ExerciseTypeField.BYTE_LENGTH;
        if (!multiplierScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += MultiplierScaleCodeField.BYTE_LENGTH;
        if (!warrantThresholdMinScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += WarrantThresholdMinScaleCodeField.BYTE_LENGTH;
        if (!warrantThresholdMaxScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += WarrantThresholdMaxScaleCodeField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!warrantThresholdMin.parse(data, cursor)) {
            return false;
        }
        cursor += WarrantThresholdMinField.BYTE_LENGTH;
        if (!warrantThresholdMax.parse(data, cursor)) {
            return false;
        }
        cursor += WarrantThresholdMaxField.BYTE_LENGTH;
        if (!minQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MinQuantityField.BYTE_LENGTH;
        if (!maxQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MaxQuantityField.BYTE_LENGTH;
        if (!multiplier.parse(data, cursor)) {
            return false;
        }
        cursor += MultiplierField.BYTE_LENGTH;
        cursor += 4; // padding
        return maxValue.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = lastAdjPrice.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = prevVolumeTraded.encode(data, cursor);
        if (buffer != null && buffer.length >= 28) {
            System.arraycopy(buffer, 24, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = stockExchangeCode.encode(data, cursor);
        cursor = typeOfInstrument.encode(data, cursor);
        cursor = eventDate.encode(data, cursor);
        cursor = instrumentName.encode(data, cursor);
        cursor = periodIndicator.encode(data, cursor);
        cursor = typeOfMarketAdmission.encode(data, cursor);
        cursor = issuingCountryCode.encode(data, cursor);
        cursor = tradingCurrency.encode(data, cursor);
        cursor = instrumentGroupCode.encode(data, cursor);
        cursor = instrumentCategory.encode(data, cursor);
        cursor = instrumentCode.encode(data, cursor);
        cursor = dateOfLastTrade.encode(data, cursor);
        cursor = underlyingRepoIsinCode.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = firstSettlementDate.encode(data, cursor);
        cursor = typeOfDerivatives.encode(data, cursor);
        cursor = bicDepositary.encode(data, cursor);
        cursor = icb.encode(data, cursor);
        cursor = mic.encode(data, cursor);
        cursor = underlyingIsinCode.encode(data, cursor);
        cursor = depositaryList.encode(data, cursor);
        cursor = mainDepositary.encode(data, cursor);
        cursor = typeOfCorporateEvent.encode(data, cursor);
        cursor = timeLagEuronextUtc.encode(data, cursor);
        cursor = timeLagMiFidRegUtc.encode(data, cursor);
        cursor = cfi.encode(data, cursor);
        if (buffer != null && buffer.length >= 204) {
            System.arraycopy(buffer, 200, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = indexSetOfVarPriceTick.encode(data, cursor);
        cursor = marketFeedCode.encode(data, cursor);
        cursor = micList.encode(data, cursor);
        cursor = industryCode.encode(data, cursor);
        cursor = industryText.encode(data, cursor);
        cursor = financialMarketCode.encode(data, cursor);
        cursor = usIndicators.encode(data, cursor);
        if (buffer != null && buffer.length >= 348) {
            System.arraycopy(buffer, 346, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = prevDayCapitalTraded.encode(data, cursor);
        cursor = lotSize.encode(data, cursor);
        cursor = numberInstrumentCirc.encode(data, cursor);
        cursor = sharesOut.encode(data, cursor);
        cursor = authShares.encode(data, cursor);
        cursor = priceNotation.encode(data, cursor);
        cursor = repoIndicator.encode(data, cursor);
        cursor = notionalAmount.encode(data, cursor);
        cursor = notionalCurrency.encode(data, cursor);
        cursor = lastAdjPriceScaleCode.encode(data, cursor);
        cursor = marketIndicator.encode(data, cursor);
        cursor = prevDayCapitalTradedScaleCode.encode(data, cursor);
        cursor = taxCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 421) {
            System.arraycopy(buffer, 420, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = lotSizeScaleCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 423) {
            System.arraycopy(buffer, 422, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = mnemo.encode(data, cursor);
        cursor = tradingCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 444) {
            System.arraycopy(buffer, 440, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = strikePrice.encode(data, cursor);
        cursor = strikeCurrency.encode(data, cursor);
        cursor = strikeScaleCode.encode(data, cursor);
        cursor = currencyCoef.encode(data, cursor);
        cursor = currencyCoefScaleCode.encode(data, cursor);
        cursor = tradingCurrencyIndicator.encode(data, cursor);
        cursor = strikeCurrencyIndicator.encode(data, cursor);
        cursor = marketSegment.encode(data, cursor);
        cursor = algo.encode(data, cursor);
        cursor = localName.encode(data, cursor);
        cursor = blockSize.encode(data, cursor);
        cursor = ssMarketMaker.encode(data, cursor);
        cursor = ssNonMarketMaker.encode(data, cursor);
        cursor = settlementDelay.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = deliveryType.encode(data, cursor);
        cursor = exerciseType.encode(data, cursor);
        cursor = multiplierScaleCode.encode(data, cursor);
        cursor = warrantThresholdMinScaleCode.encode(data, cursor);
        cursor = warrantThresholdMaxScaleCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 508) {
            System.arraycopy(buffer, 506, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = warrantThresholdMin.encode(data, cursor);
        cursor = warrantThresholdMax.encode(data, cursor);
        cursor = minQuantity.encode(data, cursor);
        cursor = maxQuantity.encode(data, cursor);
        cursor = multiplier.encode(data, cursor);
        if (buffer != null && buffer.length >= 532) {
            System.arraycopy(buffer, 528, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = maxValue.encode(data, cursor);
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
        depositaryList.clear();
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
        return depositaryList.isRecognized();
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
        if (!depositaryList.isValid()) {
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
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!sourceSeqNum.isDecoded()) {
            return Optional.of(sourceSeqNum);
        }
        if (!sourceTime.isDecoded()) {
            return Optional.of(sourceTime);
        }
        if (!lastAdjPrice.isDecoded()) {
            return Optional.of(lastAdjPrice);
        }
        if (!systemId.isDecoded()) {
            return Optional.of(systemId);
        }
        if (!prevVolumeTraded.isDecoded()) {
            return Optional.of(prevVolumeTraded);
        }
        if (!sourceTimeMicroSecs.isDecoded()) {
            return Optional.of(sourceTimeMicroSecs);
        }
        if (!stockExchangeCode.isDecoded()) {
            return Optional.of(stockExchangeCode);
        }
        if (!typeOfInstrument.isDecoded()) {
            return Optional.of(typeOfInstrument);
        }
        if (!eventDate.isDecoded()) {
            return Optional.of(eventDate);
        }
        if (!instrumentName.isDecoded()) {
            return Optional.of(instrumentName);
        }
        if (!periodIndicator.isDecoded()) {
            return Optional.of(periodIndicator);
        }
        if (!typeOfMarketAdmission.isDecoded()) {
            return Optional.of(typeOfMarketAdmission);
        }
        if (!issuingCountryCode.isDecoded()) {
            return Optional.of(issuingCountryCode);
        }
        if (!tradingCurrency.isDecoded()) {
            return Optional.of(tradingCurrency);
        }
        if (!instrumentGroupCode.isDecoded()) {
            return Optional.of(instrumentGroupCode);
        }
        if (!instrumentCategory.isDecoded()) {
            return Optional.of(instrumentCategory);
        }
        if (!instrumentCode.isDecoded()) {
            return Optional.of(instrumentCode);
        }
        if (!dateOfLastTrade.isDecoded()) {
            return Optional.of(dateOfLastTrade);
        }
        if (!underlyingRepoIsinCode.isDecoded()) {
            return Optional.of(underlyingRepoIsinCode);
        }
        if (!expiryDate.isDecoded()) {
            return Optional.of(expiryDate);
        }
        if (!firstSettlementDate.isDecoded()) {
            return Optional.of(firstSettlementDate);
        }
        if (!typeOfDerivatives.isDecoded()) {
            return Optional.of(typeOfDerivatives);
        }
        if (!bicDepositary.isDecoded()) {
            return Optional.of(bicDepositary);
        }
        if (!icb.isDecoded()) {
            return Optional.of(icb);
        }
        if (!mic.isDecoded()) {
            return Optional.of(mic);
        }
        if (!underlyingIsinCode.isDecoded()) {
            return Optional.of(underlyingIsinCode);
        }
        if (!depositaryList.isDecoded()) {
            return depositaryList.failedEntry().flatMap(DepositaryListEntry::failedAt);
        }
        if (!mainDepositary.isDecoded()) {
            return Optional.of(mainDepositary);
        }
        if (!typeOfCorporateEvent.isDecoded()) {
            return Optional.of(typeOfCorporateEvent);
        }
        if (!timeLagEuronextUtc.isDecoded()) {
            return Optional.of(timeLagEuronextUtc);
        }
        if (!timeLagMiFidRegUtc.isDecoded()) {
            return Optional.of(timeLagMiFidRegUtc);
        }
        if (!cfi.isDecoded()) {
            return Optional.of(cfi);
        }
        if (!indexSetOfVarPriceTick.isDecoded()) {
            return Optional.of(indexSetOfVarPriceTick);
        }
        if (!marketFeedCode.isDecoded()) {
            return Optional.of(marketFeedCode);
        }
        if (!micList.isDecoded()) {
            return Optional.of(micList);
        }
        if (!industryCode.isDecoded()) {
            return Optional.of(industryCode);
        }
        if (!industryText.isDecoded()) {
            return Optional.of(industryText);
        }
        if (!financialMarketCode.isDecoded()) {
            return Optional.of(financialMarketCode);
        }
        if (!usIndicators.isDecoded()) {
            return Optional.of(usIndicators);
        }
        if (!prevDayCapitalTraded.isDecoded()) {
            return Optional.of(prevDayCapitalTraded);
        }
        if (!lotSize.isDecoded()) {
            return Optional.of(lotSize);
        }
        if (!numberInstrumentCirc.isDecoded()) {
            return Optional.of(numberInstrumentCirc);
        }
        if (!sharesOut.isDecoded()) {
            return Optional.of(sharesOut);
        }
        if (!authShares.isDecoded()) {
            return Optional.of(authShares);
        }
        if (!priceNotation.isDecoded()) {
            return Optional.of(priceNotation);
        }
        if (!repoIndicator.isDecoded()) {
            return Optional.of(repoIndicator);
        }
        if (!notionalAmount.isDecoded()) {
            return Optional.of(notionalAmount);
        }
        if (!notionalCurrency.isDecoded()) {
            return Optional.of(notionalCurrency);
        }
        if (!lastAdjPriceScaleCode.isDecoded()) {
            return Optional.of(lastAdjPriceScaleCode);
        }
        if (!marketIndicator.isDecoded()) {
            return Optional.of(marketIndicator);
        }
        if (!prevDayCapitalTradedScaleCode.isDecoded()) {
            return Optional.of(prevDayCapitalTradedScaleCode);
        }
        if (!taxCode.isDecoded()) {
            return Optional.of(taxCode);
        }
        if (!lotSizeScaleCode.isDecoded()) {
            return Optional.of(lotSizeScaleCode);
        }
        if (!mnemo.isDecoded()) {
            return Optional.of(mnemo);
        }
        if (!tradingCode.isDecoded()) {
            return Optional.of(tradingCode);
        }
        if (!strikePrice.isDecoded()) {
            return Optional.of(strikePrice);
        }
        if (!strikeCurrency.isDecoded()) {
            return Optional.of(strikeCurrency);
        }
        if (!strikeScaleCode.isDecoded()) {
            return Optional.of(strikeScaleCode);
        }
        if (!currencyCoef.isDecoded()) {
            return Optional.of(currencyCoef);
        }
        if (!currencyCoefScaleCode.isDecoded()) {
            return Optional.of(currencyCoefScaleCode);
        }
        if (!tradingCurrencyIndicator.isDecoded()) {
            return Optional.of(tradingCurrencyIndicator);
        }
        if (!strikeCurrencyIndicator.isDecoded()) {
            return Optional.of(strikeCurrencyIndicator);
        }
        if (!marketSegment.isDecoded()) {
            return Optional.of(marketSegment);
        }
        if (!algo.isDecoded()) {
            return Optional.of(algo);
        }
        if (!localName.isDecoded()) {
            return Optional.of(localName);
        }
        if (!blockSize.isDecoded()) {
            return Optional.of(blockSize);
        }
        if (!ssMarketMaker.isDecoded()) {
            return Optional.of(ssMarketMaker);
        }
        if (!ssNonMarketMaker.isDecoded()) {
            return Optional.of(ssNonMarketMaker);
        }
        if (!settlementDelay.isDecoded()) {
            return Optional.of(settlementDelay);
        }
        if (!optionType.isDecoded()) {
            return Optional.of(optionType);
        }
        if (!deliveryType.isDecoded()) {
            return Optional.of(deliveryType);
        }
        if (!exerciseType.isDecoded()) {
            return Optional.of(exerciseType);
        }
        if (!multiplierScaleCode.isDecoded()) {
            return Optional.of(multiplierScaleCode);
        }
        if (!warrantThresholdMinScaleCode.isDecoded()) {
            return Optional.of(warrantThresholdMinScaleCode);
        }
        if (!warrantThresholdMaxScaleCode.isDecoded()) {
            return Optional.of(warrantThresholdMaxScaleCode);
        }
        if (!warrantThresholdMin.isDecoded()) {
            return Optional.of(warrantThresholdMin);
        }
        if (!warrantThresholdMax.isDecoded()) {
            return Optional.of(warrantThresholdMax);
        }
        if (!minQuantity.isDecoded()) {
            return Optional.of(minQuantity);
        }
        if (!maxQuantity.isDecoded()) {
            return Optional.of(maxQuantity);
        }
        if (!multiplier.isDecoded()) {
            return Optional.of(multiplier);
        }
        if (!maxValue.isDecoded()) {
            return Optional.of(maxValue);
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SourceTime" -> Optional.of(sourceTime);
            case "LastAdjPrice" -> Optional.of(lastAdjPrice);
            case "SystemId" -> Optional.of(systemId);
            case "PrevVolumeTraded" -> Optional.of(prevVolumeTraded);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "StockExchangeCode" -> Optional.of(stockExchangeCode);
            case "TypeOfInstrument" -> Optional.of(typeOfInstrument);
            case "EventDate" -> Optional.of(eventDate);
            case "InstrumentName" -> Optional.of(instrumentName);
            case "PeriodIndicator" -> Optional.of(periodIndicator);
            case "TypeOfMarketAdmission" -> Optional.of(typeOfMarketAdmission);
            case "IssuingCountryCode" -> Optional.of(issuingCountryCode);
            case "TradingCurrency" -> Optional.of(tradingCurrency);
            case "InstrumentGroupCode" -> Optional.of(instrumentGroupCode);
            case "InstrumentCategory" -> Optional.of(instrumentCategory);
            case "InstrumentCode" -> Optional.of(instrumentCode);
            case "DateOfLastTrade" -> Optional.of(dateOfLastTrade);
            case "UnderlyingRepoIsinCode" -> Optional.of(underlyingRepoIsinCode);
            case "ExpiryDate" -> Optional.of(expiryDate);
            case "FirstSettlementDate" -> Optional.of(firstSettlementDate);
            case "TypeOfDerivatives" -> Optional.of(typeOfDerivatives);
            case "BicDepositary" -> Optional.of(bicDepositary);
            case "Icb" -> Optional.of(icb);
            case "Mic" -> Optional.of(mic);
            case "UnderlyingIsinCode" -> Optional.of(underlyingIsinCode);
            case "MainDepositary" -> Optional.of(mainDepositary);
            case "TypeOfCorporateEvent" -> Optional.of(typeOfCorporateEvent);
            case "TimeLagEuronextUtc" -> Optional.of(timeLagEuronextUtc);
            case "TimeLagMiFidRegUtc" -> Optional.of(timeLagMiFidRegUtc);
            case "Cfi" -> Optional.of(cfi);
            case "IndexSetOfVarPriceTick" -> Optional.of(indexSetOfVarPriceTick);
            case "MarketFeedCode" -> Optional.of(marketFeedCode);
            case "MicList" -> Optional.of(micList);
            case "IndustryCode" -> Optional.of(industryCode);
            case "IndustryText" -> Optional.of(industryText);
            case "FinancialMarketCode" -> Optional.of(financialMarketCode);
            case "UsIndicators" -> Optional.of(usIndicators);
            case "PrevDayCapitalTraded" -> Optional.of(prevDayCapitalTraded);
            case "LotSize" -> Optional.of(lotSize);
            case "NumberInstrumentCirc" -> Optional.of(numberInstrumentCirc);
            case "SharesOut" -> Optional.of(sharesOut);
            case "AuthShares" -> Optional.of(authShares);
            case "PriceNotation" -> Optional.of(priceNotation);
            case "RepoIndicator" -> Optional.of(repoIndicator);
            case "NotionalAmount" -> Optional.of(notionalAmount);
            case "NotionalCurrency" -> Optional.of(notionalCurrency);
            case "LastAdjPriceScaleCode" -> Optional.of(lastAdjPriceScaleCode);
            case "MarketIndicator" -> Optional.of(marketIndicator);
            case "PrevDayCapitalTradedScaleCode" -> Optional.of(prevDayCapitalTradedScaleCode);
            case "TaxCode" -> Optional.of(taxCode);
            case "LotSizeScaleCode" -> Optional.of(lotSizeScaleCode);
            case "Mnemo" -> Optional.of(mnemo);
            case "TradingCode" -> Optional.of(tradingCode);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "StrikeCurrency" -> Optional.of(strikeCurrency);
            case "StrikeScaleCode" -> Optional.of(strikeScaleCode);
            case "CurrencyCoef" -> Optional.of(currencyCoef);
            case "CurrencyCoefScaleCode" -> Optional.of(currencyCoefScaleCode);
            case "TradingCurrencyIndicator" -> Optional.of(tradingCurrencyIndicator);
            case "StrikeCurrencyIndicator" -> Optional.of(strikeCurrencyIndicator);
            case "MarketSegment" -> Optional.of(marketSegment);
            case "Algo" -> Optional.of(algo);
            case "LocalName" -> Optional.of(localName);
            case "BlockSize" -> Optional.of(blockSize);
            case "SsMarketMaker" -> Optional.of(ssMarketMaker);
            case "SsNonMarketMaker" -> Optional.of(ssNonMarketMaker);
            case "SettlementDelay" -> Optional.of(settlementDelay);
            case "OptionType" -> Optional.of(optionType);
            case "DeliveryType" -> Optional.of(deliveryType);
            case "ExerciseType" -> Optional.of(exerciseType);
            case "MultiplierScaleCode" -> Optional.of(multiplierScaleCode);
            case "WarrantThresholdMinScaleCode" -> Optional.of(warrantThresholdMinScaleCode);
            case "WarrantThresholdMaxScaleCode" -> Optional.of(warrantThresholdMaxScaleCode);
            case "WarrantThresholdMin" -> Optional.of(warrantThresholdMin);
            case "WarrantThresholdMax" -> Optional.of(warrantThresholdMax);
            case "MinQuantity" -> Optional.of(minQuantity);
            case "MaxQuantity" -> Optional.of(maxQuantity);
            case "Multiplier" -> Optional.of(multiplier);
            case "MaxValue" -> Optional.of(maxValue);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ReferentialMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(depositaryList.diffFields(message.depositaryList));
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
            depositaryList.toFormattedString(builder, options);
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
        depositaryList.toFormattedString(builder, nested);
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
        if (!(other instanceof ReferentialMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && depositaryList.equals(message.depositaryList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, depositaryList);
    }
}
