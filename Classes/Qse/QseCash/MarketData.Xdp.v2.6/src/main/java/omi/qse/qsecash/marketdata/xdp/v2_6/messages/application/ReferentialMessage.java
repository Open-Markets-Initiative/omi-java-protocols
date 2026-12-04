package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.AlgoField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.AuthSharesField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.BicDepositaryField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.CfiField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.CurrencyCoefField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.CurrencyCoefScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.DateOfLastTradeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.DepositaryListField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.EventDateField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.FinancialMarketCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.FirstSettlementDateField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.FixPriceTickField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.FixPriceTickScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.HeadingNumberField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.IcbField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.IndexSetOfVarPriceTickField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.IndustryCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.IndustryTextField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentCategoryField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentGroupCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentNameField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.IssuingCountryCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LastAdjPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LastAdjPriceScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LocalNameField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LotSizeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LotSizeScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.MainDepositaryField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.MarketFeedCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.MarketIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.MarketSegmentField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.MicField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.MicListField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.MnemoField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.NomMkdtPriceScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.NomMktPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.NumberInstrumentCircField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PeriodIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PrevDayCapitalTradedField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PrevDayCapitalTradedScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PrevVolumeTradedField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.QuantityNotationField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.RepoExpiryDateField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.RepoIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SectionNumberField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SharesOutField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SmallTradeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceSeqNumField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.StockExchangeCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.StrikeCurrencyField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.StrikeCurrencyIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.StrikePriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.StrikeScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SymbolIndexField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TaxCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimeLagEuronextUtcField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TimeLagMiFidRegUtcField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TradingCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TradingCurrencyField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TradingCurrencyIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfCorporateEventField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfDerivativesField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfInstrumentField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfMarketAdmissionField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfUnitExpField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.UnderlyingRepoIsinCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.UnderlyingWisinCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.UsIndicatorsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the ReferentialMessage message from the MarketData protocol.
 *
 * <p>A Referential message carries the characteristics of an instrument, including its standard identifiers, trading parameters and reference prices.</p>
 */
public final class ReferentialMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 492;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Referential Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 346, 2, 425, 3, 480, 12 };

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
     * Number of shares traded on this security during trading day identified by 'DateOfLastTrade'
     */
    private final PrevVolumeTradedField prevVolumeTraded = new PrevVolumeTradedField();

    /**
     * Indicates the amount of the fixed tick size, if it has been defined at the instrument level
     */
    private final FixPriceTickField fixPriceTick = new FixPriceTickField();

    /**
     * Number of micro seconds to be combined with SourceTime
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
     * Date of the last modification of the characteristics of the instrument except the following ones (which are modified every day): - Previous day’s adjusted closing price (LastAdjPrice) - Previous day capital traded (PrevDayCapitalTraded) - Number of shares for this security traded on previous day (PrevVolumeTraded) - Date when the security last traded (DateOfLastTrade)
     */
    private final EventDateField eventDate = new EventDateField();

    /**
     * Instrument Name
     */
    private final InstrumentNameField instrumentName = new InstrumentNameField();

    /**
     * Indicates for which day the characteristics of the instrument will be effective
     */
    private final PeriodIndicatorField periodIndicator = new PeriodIndicatorField();

    /**
     * Indicates the type of market to which a security has been listed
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
     * Instrument Group / Class Identification
     */
    private final InstrumentGroupCodeField instrumentGroupCode = new InstrumentGroupCodeField();

    /**
     * Indicates to which category, the security belongs
     */
    private final InstrumentCategoryField instrumentCategory = new InstrumentCategoryField();

    /**
     * Isin Code, International Securities Identification Number, according to the ISO-6166
     */
    private final InstrumentCodeField instrumentCode = new InstrumentCodeField();

    /**
     * Date of the last trading day during which a trade was executed for the instrument
     */
    private final DateOfLastTradeField dateOfLastTrade = new DateOfLastTradeField();

    /**
     * Underlying security (security used in the loan quotation system) for loan contracts at given value on centralized lending market
     */
    private final UnderlyingRepoIsinCodeField underlyingRepoIsinCode = new UnderlyingRepoIsinCodeField();

    /**
     * Represents the inclusive date until which a lending/borrowing contract can be traded
     */
    private final RepoExpiryDateField repoExpiryDate = new RepoExpiryDateField();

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
     * Identifies the market to which an instrument y belongs by its MIC (Market Identification code), according to ISO 10383
     */
    private final MicField mic = new MicField();

    /**
     * Gives the trading code of the underlying listed security of a warrant
     */
    private final UnderlyingWisinCodeField underlyingWisinCode = new UnderlyingWisinCodeField();

    /**
     * Identifies the possible main depository organizations (max 5) for the shares or bonds for an instrument
     */
    private final DepositaryListField depositaryList = new DepositaryListField();

    /**
     * Identifies the default (or main) depository organisation of the instrument (for Euronext, between the possible 5 depositaries registered for Euronext markets) used by priority for the settlement (e.g.: multi-listed instruments which have several depositories)
     */
    private final MainDepositaryField mainDepositary = new MainDepositaryField();

    /**
     * Indicates the last type of corporate event that has occurred on an instrument, such as detachment of rights, or of coupons
     */
    private final TypeOfCorporateEventField typeOfCorporateEvent = new TypeOfCorporateEventField();

    /**
     * Used for Euronext/MiFID: Effective difference time between CET (Euronext time) and UTC
     */
    private final TimeLagEuronextUtcField timeLagEuronextUtc = new TimeLagEuronextUtcField();

    /**
     * Used for Euronext/MiFID: Effective time difference between MiFID regulators and UTC
     */
    private final TimeLagMiFidRegUtcField timeLagMiFidRegUtc = new TimeLagMiFidRegUtcField();

    /**
     * Classification code of a financial instrument defined by the ISO-10962 standard
     */
    private final CfiField cfi = new CfiField();

    /**
     * Specifies the nature of the amount expression used for negotiating the instrument on the market
     */
    private final QuantityNotationField quantityNotation = new QuantityNotationField();

    /**
     * When the instrument's tick is defined via a Variable Tick Table: The key for the variable price tick table consists of two data items [the index for a set of variable price ticks, the lowest value in a range of prices]
     */
    private final IndexSetOfVarPriceTickField indexSetOfVarPriceTick = new IndexSetOfVarPriceTickField();

    /**
     * "Market data flow" to which the instrument belongs
     */
    private final MarketFeedCodeField marketFeedCode = new MarketFeedCodeField();

    /**
     * Identifies the markets on which a security is listed by its MIC (Market Identification Code)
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
     * Refer to appendix B
     */
    private final FinancialMarketCodeField financialMarketCode = new FinancialMarketCodeField();

    /**
     * Not used
     */
    private final UsIndicatorsField usIndicators = new UsIndicatorsField();

    /**
     * Cumulative capital traded for all previous day trades on a security (To be calculated with the PrevDayCapitalTradedScaleCode)
     */
    private final PrevDayCapitalTradedField prevDayCapitalTraded = new PrevDayCapitalTradedField();

    /**
     * Amount of the nominal value of the security (To be calculated with the NomMktPriceScaleCode)
     */
    private final NomMktPriceField nomMktPrice = new NomMktPriceField();

    /**
     * Expressed in number of shares or in an amount or a volume of the capital, of the lot size
     */
    private final LotSizeField lotSize = new LotSizeField();

    /**
     * Number of shares issued/bonds outstanding after payments
     */
    private final NumberInstrumentCircField numberInstrumentCirc = new NumberInstrumentCircField();

    /**
     * Not used
     */
    private final SharesOutField sharesOut = new SharesOutField();

    /**
     * Not used OfficialQuotationList 416 Gives the section, heading and sub-headings in which the security is in HeadingNumber 2 Binary Int
     */
    private final AuthSharesField authShares = new AuthSharesField();

    /**
     * Gives the heading in which the security is in the Bulletin de la Cote Officielle. Used in Euronext only
     */
    private final HeadingNumberField headingNumber = new HeadingNumberField();

    /**
     * Gives the section in which the security is in the Bulletin de la Cote Officielle. Used in Euronext only
     */
    private final SectionNumberField sectionNumber = new SectionNumberField();

    /**
     * Indicates whether the security listed underlies any loan contracts, meaning it has been admitted to the Deferred Settlement system and/or to the lending market
     */
    private final RepoIndicatorField repoIndicator = new RepoIndicatorField();

    /**
     * To be combined with LastAdjPrice
     */
    private final LastAdjPriceScaleCodeField lastAdjPriceScaleCode = new LastAdjPriceScaleCodeField();

    /**
     * Unit in which the security is quoted
     */
    private final TypeOfUnitExpField typeOfUnitExp = new TypeOfUnitExpField();

    /**
     * Indicates the market regulations governing the market on which the security is traded
     */
    private final MarketIndicatorField marketIndicator = new MarketIndicatorField();

    /**
     * To be combined with PrevDayCapitalTraded
     */
    private final PrevDayCapitalTradedScaleCodeField prevDayCapitalTradedScaleCode = new PrevDayCapitalTradedScaleCodeField();

    /**
     * Tax deduction code to which the security belongs
     */
    private final TaxCodeField taxCode = new TaxCodeField();

    /**
     * To be combined with NomMkdtPrice
     */
    private final NomMkdtPriceScaleCodeField nomMkdtPriceScaleCode = new NomMkdtPriceScaleCodeField();

    /**
     * To be combined with LotSize
     */
    private final LotSizeScaleCodeField lotSizeScaleCode = new LotSizeScaleCodeField();

    /**
     * To be combined with FixPriceTick
     */
    private final FixPriceTickScaleCodeField fixPriceTickScaleCode = new FixPriceTickScaleCodeField();

    /**
     * Mnemonic code of the instrument
     */
    private final MnemoField mnemo = new MnemoField();

    /**
     * Trading code of the instrument
     */
    private final TradingCodeField tradingCode = new TradingCodeField();

    /**
     * The specified price of an option contract at which the contract may be exercised, whereby a call option buyer can buy the underlying or a put option buyer can sell the underlying
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Code for the currency of the strike price applied for an instrument whose maturity is reached (ISO 4217-3A)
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
     * To be combined with CurrencyCoef
     */
    private final CurrencyCoefScaleCodeField currencyCoefScaleCode = new CurrencyCoefScaleCodeField();

    /**
     * Change rate indicator for currency of Instrument Traded Price: Indicates if the change rate will be applied to the currency defined for traded prices of the instrument
     */
    private final TradingCurrencyIndicatorField tradingCurrencyIndicator = new TradingCurrencyIndicatorField();

    /**
     * Change rate indicator for currency of the strike price Indicates if the change rate will be applied to the currency defined for strike prices of the instrument
     */
    private final StrikeCurrencyIndicatorField strikeCurrencyIndicator = new StrikeCurrencyIndicatorField();

    /**
     * Qatar Exchange only: Market segment
     */
    private final MarketSegmentField marketSegment = new MarketSegmentField();

    /**
     * Qatar Exchange only: Indicates which trading algorithm is used
     */
    private final AlgoField algo = new AlgoField();

    /**
     * Qatar Exchange only: Instrument name in local language (Arabic character set ISO-8859-6 for QE)
     */
    private final LocalNameField localName = new LocalNameField();

    /**
     * Qatar Exchange only: Instrument trade amount under which a trade is considered as small
     */
    private final SmallTradeField smallTrade = new SmallTradeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceSeqNum, sourceTime, lastAdjPrice, systemId, prevVolumeTraded, fixPriceTick, sourceTimeMicroSecs, stockExchangeCode, typeOfInstrument, eventDate, instrumentName, periodIndicator, typeOfMarketAdmission, issuingCountryCode, tradingCurrency, instrumentGroupCode, instrumentCategory, instrumentCode, dateOfLastTrade, underlyingRepoIsinCode, repoExpiryDate, firstSettlementDate, typeOfDerivatives, bicDepositary, icb, mic, underlyingWisinCode, depositaryList, mainDepositary, typeOfCorporateEvent, timeLagEuronextUtc, timeLagMiFidRegUtc, cfi, quantityNotation, indexSetOfVarPriceTick, marketFeedCode, micList, industryCode, industryText, financialMarketCode, usIndicators, prevDayCapitalTraded, nomMktPrice, lotSize, numberInstrumentCirc, sharesOut, authShares, headingNumber, sectionNumber, repoIndicator, lastAdjPriceScaleCode, typeOfUnitExp, marketIndicator, prevDayCapitalTradedScaleCode, taxCode, nomMkdtPriceScaleCode, lotSizeScaleCode, fixPriceTickScaleCode, mnemo, tradingCode, strikePrice, strikeCurrency, strikeScaleCode, currencyCoef, currencyCoefScaleCode, tradingCurrencyIndicator, strikeCurrencyIndicator, marketSegment, algo, localName, smallTrade);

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
     * Number of shares traded on this security during trading day identified by 'DateOfLastTrade'
     *
     * @return the PrevVolumeTraded field
     */
    public PrevVolumeTradedField prevVolumeTraded() {
        return prevVolumeTraded;
    }

    /**
     * Indicates the amount of the fixed tick size, if it has been defined at the instrument level
     *
     * @return the FixPriceTick field
     */
    public FixPriceTickField fixPriceTick() {
        return fixPriceTick;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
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
     * Date of the last modification of the characteristics of the instrument except the following ones (which are modified every day): - Previous day’s adjusted closing price (LastAdjPrice) - Previous day capital traded (PrevDayCapitalTraded) - Number of shares for this security traded on previous day (PrevVolumeTraded) - Date when the security last traded (DateOfLastTrade)
     *
     * @return the EventDate field
     */
    public EventDateField eventDate() {
        return eventDate;
    }

    /**
     * Instrument Name
     *
     * @return the InstrumentName field
     */
    public InstrumentNameField instrumentName() {
        return instrumentName;
    }

    /**
     * Indicates for which day the characteristics of the instrument will be effective
     *
     * @return the PeriodIndicator field
     */
    public PeriodIndicatorField periodIndicator() {
        return periodIndicator;
    }

    /**
     * Indicates the type of market to which a security has been listed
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
     * Instrument Group / Class Identification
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
     * Isin Code, International Securities Identification Number, according to the ISO-6166
     *
     * @return the InstrumentCode field
     */
    public InstrumentCodeField instrumentCode() {
        return instrumentCode;
    }

    /**
     * Date of the last trading day during which a trade was executed for the instrument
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
     * Represents the inclusive date until which a lending/borrowing contract can be traded
     *
     * @return the RepoExpiryDate field
     */
    public RepoExpiryDateField repoExpiryDate() {
        return repoExpiryDate;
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
     * Identifies the market to which an instrument y belongs by its MIC (Market Identification code), according to ISO 10383
     *
     * @return the Mic field
     */
    public MicField mic() {
        return mic;
    }

    /**
     * Gives the trading code of the underlying listed security of a warrant
     *
     * @return the UnderlyingWisinCode field
     */
    public UnderlyingWisinCodeField underlyingWisinCode() {
        return underlyingWisinCode;
    }

    /**
     * Identifies the possible main depository organizations (max 5) for the shares or bonds for an instrument
     *
     * @return the DepositaryList field
     */
    public DepositaryListField depositaryList() {
        return depositaryList;
    }

    /**
     * Identifies the default (or main) depository organisation of the instrument (for Euronext, between the possible 5 depositaries registered for Euronext markets) used by priority for the settlement (e.g.: multi-listed instruments which have several depositories)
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
     * Used for Euronext/MiFID: Effective difference time between CET (Euronext time) and UTC
     *
     * @return the TimeLagEuronextUtc field
     */
    public TimeLagEuronextUtcField timeLagEuronextUtc() {
        return timeLagEuronextUtc;
    }

    /**
     * Used for Euronext/MiFID: Effective time difference between MiFID regulators and UTC
     *
     * @return the TimeLagMiFidRegUtc field
     */
    public TimeLagMiFidRegUtcField timeLagMiFidRegUtc() {
        return timeLagMiFidRegUtc;
    }

    /**
     * Classification code of a financial instrument defined by the ISO-10962 standard
     *
     * @return the Cfi field
     */
    public CfiField cfi() {
        return cfi;
    }

    /**
     * Specifies the nature of the amount expression used for negotiating the instrument on the market
     *
     * @return the QuantityNotation field
     */
    public QuantityNotationField quantityNotation() {
        return quantityNotation;
    }

    /**
     * When the instrument's tick is defined via a Variable Tick Table: The key for the variable price tick table consists of two data items [the index for a set of variable price ticks, the lowest value in a range of prices]
     *
     * @return the IndexSetOfVarPriceTick field
     */
    public IndexSetOfVarPriceTickField indexSetOfVarPriceTick() {
        return indexSetOfVarPriceTick;
    }

    /**
     * "Market data flow" to which the instrument belongs
     *
     * @return the MarketFeedCode field
     */
    public MarketFeedCodeField marketFeedCode() {
        return marketFeedCode;
    }

    /**
     * Identifies the markets on which a security is listed by its MIC (Market Identification Code)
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
     * Refer to appendix B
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
     * Cumulative capital traded for all previous day trades on a security (To be calculated with the PrevDayCapitalTradedScaleCode)
     *
     * @return the PrevDayCapitalTraded field
     */
    public PrevDayCapitalTradedField prevDayCapitalTraded() {
        return prevDayCapitalTraded;
    }

    /**
     * Amount of the nominal value of the security (To be calculated with the NomMktPriceScaleCode)
     *
     * @return the NomMktPrice field
     */
    public NomMktPriceField nomMktPrice() {
        return nomMktPrice;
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
     * Not used
     *
     * @return the SharesOut field
     */
    public SharesOutField sharesOut() {
        return sharesOut;
    }

    /**
     * Not used OfficialQuotationList 416 Gives the section, heading and sub-headings in which the security is in HeadingNumber 2 Binary Int
     *
     * @return the AuthShares field
     */
    public AuthSharesField authShares() {
        return authShares;
    }

    /**
     * Gives the heading in which the security is in the Bulletin de la Cote Officielle. Used in Euronext only
     *
     * @return the HeadingNumber field
     */
    public HeadingNumberField headingNumber() {
        return headingNumber;
    }

    /**
     * Gives the section in which the security is in the Bulletin de la Cote Officielle. Used in Euronext only
     *
     * @return the SectionNumber field
     */
    public SectionNumberField sectionNumber() {
        return sectionNumber;
    }

    /**
     * Indicates whether the security listed underlies any loan contracts, meaning it has been admitted to the Deferred Settlement system and/or to the lending market
     *
     * @return the RepoIndicator field
     */
    public RepoIndicatorField repoIndicator() {
        return repoIndicator;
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
     * Unit in which the security is quoted
     *
     * @return the TypeOfUnitExp field
     */
    public TypeOfUnitExpField typeOfUnitExp() {
        return typeOfUnitExp;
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
     * To be combined with PrevDayCapitalTraded
     *
     * @return the PrevDayCapitalTradedScaleCode field
     */
    public PrevDayCapitalTradedScaleCodeField prevDayCapitalTradedScaleCode() {
        return prevDayCapitalTradedScaleCode;
    }

    /**
     * Tax deduction code to which the security belongs
     *
     * @return the TaxCode field
     */
    public TaxCodeField taxCode() {
        return taxCode;
    }

    /**
     * To be combined with NomMkdtPrice
     *
     * @return the NomMkdtPriceScaleCode field
     */
    public NomMkdtPriceScaleCodeField nomMkdtPriceScaleCode() {
        return nomMkdtPriceScaleCode;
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
     * To be combined with FixPriceTick
     *
     * @return the FixPriceTickScaleCode field
     */
    public FixPriceTickScaleCodeField fixPriceTickScaleCode() {
        return fixPriceTickScaleCode;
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
     * Trading code of the instrument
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
     * Code for the currency of the strike price applied for an instrument whose maturity is reached (ISO 4217-3A)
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
     * To be combined with CurrencyCoef
     *
     * @return the CurrencyCoefScaleCode field
     */
    public CurrencyCoefScaleCodeField currencyCoefScaleCode() {
        return currencyCoefScaleCode;
    }

    /**
     * Change rate indicator for currency of Instrument Traded Price: Indicates if the change rate will be applied to the currency defined for traded prices of the instrument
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
     * Qatar Exchange only: Market segment
     *
     * @return the MarketSegment field
     */
    public MarketSegmentField marketSegment() {
        return marketSegment;
    }

    /**
     * Qatar Exchange only: Indicates which trading algorithm is used
     *
     * @return the Algo field
     */
    public AlgoField algo() {
        return algo;
    }

    /**
     * Qatar Exchange only: Instrument name in local language (Arabic character set ISO-8859-6 for QE)
     *
     * @return the LocalName field
     */
    public LocalNameField localName() {
        return localName;
    }

    /**
     * Qatar Exchange only: Instrument trade amount under which a trade is considered as small
     *
     * @return the SmallTrade field
     */
    public SmallTradeField smallTrade() {
        return smallTrade;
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
        if (!fixPriceTick.parse(data, cursor)) {
            return false;
        }
        cursor += FixPriceTickField.BYTE_LENGTH;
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
        if (!repoExpiryDate.parse(data, cursor)) {
            return false;
        }
        cursor += RepoExpiryDateField.BYTE_LENGTH;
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
        if (!underlyingWisinCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingWisinCodeField.BYTE_LENGTH;
        if (!depositaryList.parse(data, cursor)) {
            return false;
        }
        cursor += DepositaryListField.BYTE_LENGTH;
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
        if (!quantityNotation.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityNotationField.BYTE_LENGTH;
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
        if (!nomMktPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NomMktPriceField.BYTE_LENGTH;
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
        if (!headingNumber.parse(data, cursor)) {
            return false;
        }
        cursor += HeadingNumberField.BYTE_LENGTH;
        if (!sectionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SectionNumberField.BYTE_LENGTH;
        if (!repoIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RepoIndicatorField.BYTE_LENGTH;
        if (!lastAdjPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LastAdjPriceScaleCodeField.BYTE_LENGTH;
        if (!typeOfUnitExp.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfUnitExpField.BYTE_LENGTH;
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
        if (!nomMkdtPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += NomMkdtPriceScaleCodeField.BYTE_LENGTH;
        if (!lotSizeScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizeScaleCodeField.BYTE_LENGTH;
        if (!fixPriceTickScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += FixPriceTickScaleCodeField.BYTE_LENGTH;
        if (!mnemo.parse(data, cursor)) {
            return false;
        }
        cursor += MnemoField.BYTE_LENGTH;
        if (!tradingCode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCodeField.BYTE_LENGTH;
        cursor += 3; // padding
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
        if (!smallTrade.parse(data, cursor)) {
            return false;
        }
        cursor += SmallTradeField.BYTE_LENGTH;

        return true;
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
        cursor = fixPriceTick.encode(data, cursor);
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
        cursor = repoExpiryDate.encode(data, cursor);
        cursor = firstSettlementDate.encode(data, cursor);
        cursor = typeOfDerivatives.encode(data, cursor);
        cursor = bicDepositary.encode(data, cursor);
        cursor = icb.encode(data, cursor);
        cursor = mic.encode(data, cursor);
        cursor = underlyingWisinCode.encode(data, cursor);
        cursor = depositaryList.encode(data, cursor);
        cursor = mainDepositary.encode(data, cursor);
        cursor = typeOfCorporateEvent.encode(data, cursor);
        cursor = timeLagEuronextUtc.encode(data, cursor);
        cursor = timeLagMiFidRegUtc.encode(data, cursor);
        cursor = cfi.encode(data, cursor);
        cursor = quantityNotation.encode(data, cursor);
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
        cursor = nomMktPrice.encode(data, cursor);
        cursor = lotSize.encode(data, cursor);
        cursor = numberInstrumentCirc.encode(data, cursor);
        cursor = sharesOut.encode(data, cursor);
        cursor = authShares.encode(data, cursor);
        cursor = headingNumber.encode(data, cursor);
        cursor = sectionNumber.encode(data, cursor);
        cursor = repoIndicator.encode(data, cursor);
        cursor = lastAdjPriceScaleCode.encode(data, cursor);
        cursor = typeOfUnitExp.encode(data, cursor);
        cursor = marketIndicator.encode(data, cursor);
        cursor = prevDayCapitalTradedScaleCode.encode(data, cursor);
        cursor = taxCode.encode(data, cursor);
        cursor = nomMkdtPriceScaleCode.encode(data, cursor);
        cursor = lotSizeScaleCode.encode(data, cursor);
        cursor = fixPriceTickScaleCode.encode(data, cursor);
        cursor = mnemo.encode(data, cursor);
        cursor = tradingCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 428) {
            System.arraycopy(buffer, 425, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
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
        cursor = smallTrade.encode(data, cursor);
        if (buffer != null && buffer.length >= 492) {
            System.arraycopy(buffer, 480, data, cursor, 12); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 12, (byte) 0); // padding
        }
        cursor += 12;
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SourceTime" -> Optional.of(sourceTime);
            case "LastAdjPrice" -> Optional.of(lastAdjPrice);
            case "SystemId" -> Optional.of(systemId);
            case "PrevVolumeTraded" -> Optional.of(prevVolumeTraded);
            case "FixPriceTick" -> Optional.of(fixPriceTick);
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
            case "RepoExpiryDate" -> Optional.of(repoExpiryDate);
            case "FirstSettlementDate" -> Optional.of(firstSettlementDate);
            case "TypeOfDerivatives" -> Optional.of(typeOfDerivatives);
            case "BicDepositary" -> Optional.of(bicDepositary);
            case "Icb" -> Optional.of(icb);
            case "Mic" -> Optional.of(mic);
            case "UnderlyingWisinCode" -> Optional.of(underlyingWisinCode);
            case "DepositaryList" -> Optional.of(depositaryList);
            case "MainDepositary" -> Optional.of(mainDepositary);
            case "TypeOfCorporateEvent" -> Optional.of(typeOfCorporateEvent);
            case "TimeLagEuronextUtc" -> Optional.of(timeLagEuronextUtc);
            case "TimeLagMiFidRegUtc" -> Optional.of(timeLagMiFidRegUtc);
            case "Cfi" -> Optional.of(cfi);
            case "QuantityNotation" -> Optional.of(quantityNotation);
            case "IndexSetOfVarPriceTick" -> Optional.of(indexSetOfVarPriceTick);
            case "MarketFeedCode" -> Optional.of(marketFeedCode);
            case "MicList" -> Optional.of(micList);
            case "IndustryCode" -> Optional.of(industryCode);
            case "IndustryText" -> Optional.of(industryText);
            case "FinancialMarketCode" -> Optional.of(financialMarketCode);
            case "UsIndicators" -> Optional.of(usIndicators);
            case "PrevDayCapitalTraded" -> Optional.of(prevDayCapitalTraded);
            case "NomMktPrice" -> Optional.of(nomMktPrice);
            case "LotSize" -> Optional.of(lotSize);
            case "NumberInstrumentCirc" -> Optional.of(numberInstrumentCirc);
            case "SharesOut" -> Optional.of(sharesOut);
            case "AuthShares" -> Optional.of(authShares);
            case "HeadingNumber" -> Optional.of(headingNumber);
            case "SectionNumber" -> Optional.of(sectionNumber);
            case "RepoIndicator" -> Optional.of(repoIndicator);
            case "LastAdjPriceScaleCode" -> Optional.of(lastAdjPriceScaleCode);
            case "TypeOfUnitExp" -> Optional.of(typeOfUnitExp);
            case "MarketIndicator" -> Optional.of(marketIndicator);
            case "PrevDayCapitalTradedScaleCode" -> Optional.of(prevDayCapitalTradedScaleCode);
            case "TaxCode" -> Optional.of(taxCode);
            case "NomMkdtPriceScaleCode" -> Optional.of(nomMkdtPriceScaleCode);
            case "LotSizeScaleCode" -> Optional.of(lotSizeScaleCode);
            case "FixPriceTickScaleCode" -> Optional.of(fixPriceTickScaleCode);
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
            case "SmallTrade" -> Optional.of(smallTrade);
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
        if (!(other instanceof ReferentialMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
