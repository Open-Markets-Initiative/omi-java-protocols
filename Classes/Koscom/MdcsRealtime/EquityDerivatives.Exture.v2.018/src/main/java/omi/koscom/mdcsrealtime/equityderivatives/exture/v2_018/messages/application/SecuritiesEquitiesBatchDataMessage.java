package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AbbreviatedIssueCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AbbreviatedIssueNameField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AbbreviatedIssueNameInEnField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AbnormalRiseField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AfterMarketPossibilityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AnnouncementOfEstimatedTradingPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AppraisalRatioOfSubstitutePriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AppraisedPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BackDoorListingField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BasePriceChangeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BasePriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BasketTradingInThePreOpeningMarketField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BestFavorableOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BlockTradingInThePreOpeningMarketField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BusinessDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CalculationOfRedemptionPriceEndDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CalculationOfRedemptionPriceStartDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CapitalField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CapitalIncreaseTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ClosingPriceTradingInThePreOpeningMarketField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ClosingPriceTradingPossibilityInTheAfterHoursField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ConditionedOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CountryCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CreditOrderPossibillityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CurrencyIsoCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DelistingDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DiscreteTimeTradingField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DistributionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EtfReplicationMethodsTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EtfTrackingDifferenceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EtpProductTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ExercisePriceOfElwOrBwField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ExercisingPeriodField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ExpirationDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ExpirationDateForRightField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.FirstBestOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.GroupNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.HighestOrderPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndexAssetClassificationId1Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndexAssetClassificationId2Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndexCalculationInstitutionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndexMarketClassificationIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndexSequenceNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndustryIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.InvestmentCautionIssueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.InvestmentInstitutionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.InvestmentPrecautionIssueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IpoUnderwriterMemberNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IssueForAdministrationField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IssuingPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.KoreaCorporateGovernanceStockPriceIndexKogiField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LimitOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LiquidationTradeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ListingDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LotSizeAfterHoursTradingField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LowLiquidityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LowerLimitPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LowestOrderPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LpOrderField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MarketAlertField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MarketAlertTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MarketMakingPossibilityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MarketOperationProductIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MarketPriceOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MaturityDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MidPriceOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.NationalStockField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.NumberOfListedSharesField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.OtherStockTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ParValueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ParValueTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.PreMarketPossibilityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.PreferredStocksWithLesserSharesField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RandomEndTriggerCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ReevaluationReasonCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ReferenceIndexLeverageInverseTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RegsField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ReiTsTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RightsTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SectionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SecurityGroupIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SegmentTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ShortSellingField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ShortTermOverheatIssueTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SmallMediumSizedBusinessField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SpacField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SpacMergerField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.StopLimitPriceOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SubstitutePriceOfSecuritiesField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TargetStockIsinCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TaxTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TheEstablishmentDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TotalNumberOfInstrumentsOfTheContractField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TrackingIndexLeverageInverseTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TradingHaltField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.UnfaithfulDisclosureField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.UnitOfVolumeInMainBoardField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.UpperLimitPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.UpperLimitQuantityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.YesterdaysAccumulatedTradingAmountField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.YesterdaysAccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.YesterdaysClosingPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.YesterdaysClosingPriceTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the SecuritiesEquitiesBatchDataMessage message from the EquityDerivatives protocol.
 *
 * <p>Equities Batch Data. Comprehensive per-issue reference data dumped at start-of-day for KOSPI/KOSDAQ/KONEX equities.</p>
 */
public final class SecuritiesEquitiesBatchDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 627;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Equities Batch Data Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * - Total number of instruments per each Information Category.
     */
    private final TotalNumberOfInstrumentsOfTheContractField totalNumberOfInstrumentsOfTheContract = new TotalNumberOfInstrumentsOfTheContractField();

    /**
     * Business Date.
     */
    private final BusinessDateField businessDate = new BusinessDateField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Abbreviated Issue Code.
     */
    private final AbbreviatedIssueCodeField abbreviatedIssueCode = new AbbreviatedIssueCodeField();

    /**
     * Abbreviated issue Name.
     */
    private final AbbreviatedIssueNameField abbreviatedIssueName = new AbbreviatedIssueNameField();

    /**
     * Abbreviated issue Name in EN.
     */
    private final AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn = new AbbreviatedIssueNameInEnField();

    /**
     * Group Number.
     */
    private final GroupNumberField groupNumber = new GroupNumberField();

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     */
    private final MarketOperationProductIdField marketOperationProductId = new MarketOperationProductIdField();

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     */
    private final SecurityGroupIdField securityGroupId = new SecurityGroupIdField();

    /**
     * Y/N to discrete-time trading. (Eligibility for periodic discrete-time trading execution).
     */
    private final DiscreteTimeTradingField discreteTimeTrading = new DiscreteTimeTradingField();

    /**
     * Rights Type Code (spot) is the same as adjustment code (derivatives) 00: N/A 01: Ex-rights 02: Ex-dividends 03: Ex-distribution 04: Ex-rights and Ex-dividends 05: Interim(quarterly) ex-dividend 06: In.
     */
    private final RightsTypeCodeField rightsTypeCode = new RightsTypeCodeField();

    /**
     * 00: N/A 01: Split at par value 02: Consolidation at par value 03: Stock split 04: Reverse stock split 99: Others.
     */
    private final ParValueTypeCodeField parValueTypeCode = new ParValueTypeCodeField();

    /**
     * Y/N to an Issue of which base price is settled with a today's single price.
     */
    private final AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice = new AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField();

    /**
     * Re-evaluation Reason Code 00: N/A 01: Split-off 02: Reduction of capital 03: Long term-Business stop 04: Excessive dividends 05: Large-scale dividends 06: Split-merger 07: Consolidation or Split-up of.
     */
    private final ReevaluationReasonCodeField reevaluationReasonCode = new ReevaluationReasonCodeField();

    /**
     * Y/N to change of base price due to par-value change or increase of capital.
     */
    private final BasePriceChangeField basePriceChange = new BasePriceChangeField();

    /**
     * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
     */
    private final RandomEndTriggerCodeField randomEndTriggerCode = new RandomEndTriggerCodeField();

    /**
     * Market Alert.
     */
    private final MarketAlertField marketAlert = new MarketAlertField();

    /**
     * Market Alert_Type Code 00: N/A (None of items chosen for those may notified market warning) 01: Investment Warning 02: Investment Alert 03: Investment Danger.
     */
    private final MarketAlertTypeCodeField marketAlertTypeCode = new MarketAlertTypeCodeField();

    /**
     * Y/N to whether an issuer has a good governance (only for KOSDAQ).
     */
    private final KoreaCorporateGovernanceStockPriceIndexKogiField koreaCorporateGovernanceStockPriceIndexKogi = new KoreaCorporateGovernanceStockPriceIndexKogiField();

    /**
     * Issue for Administration.
     */
    private final IssueForAdministrationField issueForAdministration = new IssueForAdministrationField();

    /**
     * Y/N to Unfaithful Disclosure.
     */
    private final UnfaithfulDisclosureField unfaithfulDisclosure = new UnfaithfulDisclosureField();

    /**
     * Y/N to Back-door Listing.
     */
    private final BackDoorListingField backDoorListing = new BackDoorListingField();

    /**
     * Y/N to Trading Halt.
     */
    private final TradingHaltField tradingHalt = new TradingHaltField();

    /**
     * Industry ID.
     */
    private final IndustryIdField industryId = new IndustryIdField();

    /**
     * Small &amp; Medium Sized Business (only for KOSDAQ).
     */
    private final SmallMediumSizedBusinessField smallMediumSizedBusiness = new SmallMediumSizedBusinessField();

    /**
     * 1: KOSDAQ Prime 2: KOSDAQ Venture 3: KOSDAQ Standard 4: KOSDAQ Growth A: Foreign Company(No Section Type) B: Investment Company(No Section Type) C: SPAC(No Section Type) D: ETF(No Section Type) E: Adm.
     */
    private final SectionTypeCodeField sectionTypeCode = new SectionTypeCodeField();

    /**
     * "0":N/A, "1": stock overhead investment org. "2": derivative overhead investment org. "3": real-estate overhead investment org. "4": spot goods overhead investment org. "5": short-term financial overh.
     */
    private final InvestmentInstitutionTypeCodeField investmentInstitutionTypeCode = new InvestmentInstitutionTypeCodeField();

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     */
    private final BasePriceField basePrice = new BasePriceField();

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     */
    private final YesterdaysClosingPriceTypeCodeField yesterdaysClosingPriceTypeCode = new YesterdaysClosingPriceTypeCodeField();

    /**
     * Yesterday's Closing Price.
     */
    private final YesterdaysClosingPriceField yesterdaysClosingPrice = new YesterdaysClosingPriceField();

    /**
     * Yesterday's Accumulated Trading Amount.
     */
    private final YesterdaysAccumulatedTradingAmountField yesterdaysAccumulatedTradingAmount = new YesterdaysAccumulatedTradingAmountField();

    /**
     * Yesterday's Accumulated Trading Value.
     */
    private final YesterdaysAccumulatedTradingValueField yesterdaysAccumulatedTradingValue = new YesterdaysAccumulatedTradingValueField();

    /**
     * A price adding up the price limit to the base price.
     */
    private final UpperLimitPriceField upperLimitPrice = new UpperLimitPriceField();

    /**
     * A price subtracting the price limit from the base price.
     */
    private final LowerLimitPriceField lowerLimitPrice = new LowerLimitPriceField();

    /**
     * Substitute price of securities as a consignment guarantee money.
     */
    private final SubstitutePriceOfSecuritiesField substitutePriceOfSecurities = new SubstitutePriceOfSecuritiesField();

    /**
     * Par Value.
     */
    private final ParValueField parValue = new ParValueField();

    /**
     * Issuing price.
     */
    private final IssuingPriceField issuingPrice = new IssuingPriceField();

    /**
     * Listing Date of derivatives(CLASS) or issues.
     */
    private final ListingDateField listingDate = new ListingDateField();

    /**
     * Number of listed shares.
     */
    private final NumberOfListedSharesField numberOfListedShares = new NumberOfListedSharesField();

    /**
     * Liquidation Trade.
     */
    private final LiquidationTradeField liquidationTrade = new LiquidationTradeField();

    /**
     * The establishment date of an investment company, REITs, the ship investment corporation.
     */
    private final TheEstablishmentDateField theEstablishmentDate = new TheEstablishmentDateField();

    /**
     * Maturity date of Mutual Fund, REITs, Shipbuilding Company.
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * Exercising Period.
     */
    private final ExercisingPeriodField exercisingPeriod = new ExercisingPeriodField();

    /**
     * Expiration Date for Right.
     */
    private final ExpirationDateForRightField expirationDateForRight = new ExpirationDateForRightField();

    /**
     * Exercise Price of ELW or BW.
     */
    private final ExercisePriceOfElwOrBwField exercisePriceOfElwOrBw = new ExercisePriceOfElwOrBwField();

    /**
     * Capital.
     */
    private final CapitalField capital = new CapitalField();

    /**
     * Y/N to Credit Order Possibillity.
     */
    private final CreditOrderPossibillityField creditOrderPossibillity = new CreditOrderPossibillityField();

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     */
    private final LimitOrderPermissionTypeCodeField limitOrderPermissionTypeCode = new LimitOrderPermissionTypeCodeField();

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     */
    private final MarketPriceOrderPermissionTypeCodeField marketPriceOrderPermissionTypeCode = new MarketPriceOrderPermissionTypeCodeField();

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     */
    private final ConditionedOrderPermissionTypeCodeField conditionedOrderPermissionTypeCode = new ConditionedOrderPermissionTypeCodeField();

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     */
    private final BestFavorableOrderPermissionTypeCodeField bestFavorableOrderPermissionTypeCode = new BestFavorableOrderPermissionTypeCodeField();

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     */
    private final FirstBestOrderPermissionTypeCodeField firstBestOrderPermissionTypeCode = new FirstBestOrderPermissionTypeCodeField();

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     */
    private final MidPriceOrderPermissionTypeCodeField midPriceOrderPermissionTypeCode = new MidPriceOrderPermissionTypeCodeField();

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     */
    private final StopLimitPriceOrderPermissionTypeCodeField stopLimitPriceOrderPermissionTypeCode = new StopLimitPriceOrderPermissionTypeCodeField();

    /**
     * 00:N/A 01: Paid In Capital Increase 02: Free Capital Increase 03: Paid In Capital &amp; Free Capital Increase 99: Others.
     */
    private final CapitalIncreaseTypeCodeField capitalIncreaseTypeCode = new CapitalIncreaseTypeCodeField();

    /**
     * 0: N/A(Common Stock) 1: Old Preferred Stock 2: New Preferred Stock 9: Other types of Stocks.
     */
    private final OtherStockTypeCodeField otherStockTypeCode = new OtherStockTypeCodeField();

    /**
     * National Stock (only for KOSPI).
     */
    private final NationalStockField nationalStock = new NationalStockField();

    /**
     * An appraised price is a base price of an Issue of which base price is settled with today's single price, and it determines an upper/lower limit price for its opening price.
     */
    private final AppraisedPriceField appraisedPrice = new AppraisedPriceField();

    /**
     * An lower limit price of an issue of which base price is settled with today's single price.
     */
    private final LowestOrderPriceField lowestOrderPrice = new LowestOrderPriceField();

    /**
     * An upper limit price of an issue of which base price is settled with today's single price.
     */
    private final HighestOrderPriceField highestOrderPrice = new HighestOrderPriceField();

    /**
     * Unit of Volume in Main Board.
     */
    private final UnitOfVolumeInMainBoardField unitOfVolumeInMainBoard = new UnitOfVolumeInMainBoardField();

    /**
     * Lot Size(After-hours Trading).
     */
    private final LotSizeAfterHoursTradingField lotSizeAfterHoursTrading = new LotSizeAfterHoursTradingField();

    /**
     * 1: General REITs 2: CRV REITs.
     */
    private final ReiTsTypeCodeField reiTsTypeCode = new ReiTsTypeCodeField();

    /**
     * Target Stock_ISIN Code.
     */
    private final TargetStockIsinCodeField targetStockIsinCode = new TargetStockIsinCodeField();

    /**
     * Currency Codes (ISO 4217) AUD: Austrailian Dollar EUR: Euro GBP: Pound Sterling HKD: Hong Kong Dollar JPY: Japanese Yen KRW: Korean Won SGD: Singapore Dollar USD: US Dollar CHF: Swiss Franc CAD: Canad.
     */
    private final CurrencyIsoCodeField currencyIsoCode = new CurrencyIsoCodeField();

    /**
     * Country Code.
     */
    private final CountryCodeField countryCode = new CountryCodeField();

    /**
     * Market Making Possibility.
     */
    private final MarketMakingPossibilityField marketMakingPossibility = new MarketMakingPossibilityField();

    /**
     * Closing PriceTrading Possibility in the After Hours.
     */
    private final ClosingPriceTradingPossibilityInTheAfterHoursField closingPriceTradingPossibilityInTheAfterHours = new ClosingPriceTradingPossibilityInTheAfterHoursField();

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     */
    private final ClosingPriceTradingInThePreOpeningMarketField closingPriceTradingInThePreOpeningMarket = new ClosingPriceTradingInThePreOpeningMarketField();

    /**
     * Block Trading in the Pre-opening Market.
     */
    private final BlockTradingInThePreOpeningMarketField blockTradingInThePreOpeningMarket = new BlockTradingInThePreOpeningMarketField();

    /**
     * Basket Trading in the Pre-opening Market.
     */
    private final BasketTradingInThePreOpeningMarketField basketTradingInThePreOpeningMarket = new BasketTradingInThePreOpeningMarketField();

    /**
     * Announcement of Estimated Trading Price.
     */
    private final AnnouncementOfEstimatedTradingPriceField announcementOfEstimatedTradingPrice = new AnnouncementOfEstimatedTradingPriceField();

    /**
     * Y/N to Short Selling.
     */
    private final ShortSellingField shortSelling = new ShortSellingField();

    /**
     * ETF Tracking Difference.
     */
    private final EtfTrackingDifferenceField etfTrackingDifference = new EtfTrackingDifferenceField();

    /**
     * Y/N to REGS.
     */
    private final RegsField regs = new RegsField();

    /**
     * Y/N to SPAC (Special Purpose Acquisition Company).
     */
    private final SpacField spac = new SpacField();

    /**
     * Dividend Income Tax, Securities Transaction Tax, etc.
     */
    private final TaxTypeCodeField taxTypeCode = new TaxTypeCodeField();

    /**
     * Appraisal ratio of substitute price.
     */
    private final AppraisalRatioOfSubstitutePriceField appraisalRatioOfSubstitutePrice = new AppraisalRatioOfSubstitutePriceField();

    /**
     * Y/N to whether an issue to be an administrative issue or delisted (only for KOSDAQ).
     */
    private final InvestmentCautionIssueField investmentCautionIssue = new InvestmentCautionIssueField();

    /**
     * Delisting date for Issues (Spot: the next of a last trading date, Derv: the last payment date).
     */
    private final DelistingDateField delistingDate = new DelistingDateField();

    /**
     * 0: N/A 1: Designation Alert 2: Designation 3: Extension of Designation(Delay in lifting).
     */
    private final ShortTermOverheatIssueTypeCodeField shortTermOverheatIssueTypeCode = new ShortTermOverheatIssueTypeCodeField();

    /**
     * ETF's underlying assets replication methods type code.
     */
    private final EtfReplicationMethodsTypeCodeField etfReplicationMethodsTypeCode = new EtfReplicationMethodsTypeCodeField();

    /**
     * Expiration Date.
     */
    private final ExpirationDateField expirationDate = new ExpirationDateField();

    /**
     * Distribution Type Code 01: Unpaid 02: Paid(indicative value is applied ) 03: Paid(indicative value is not applied) 04: Paid(reinvestment) 05: Paid(others).
     */
    private final DistributionTypeCodeField distributionTypeCode = new DistributionTypeCodeField();

    /**
     * Calculation of Redemption Price_Start Date.
     */
    private final CalculationOfRedemptionPriceStartDateField calculationOfRedemptionPriceStartDate = new CalculationOfRedemptionPriceStartDateField();

    /**
     * Calculation of Redemption Price_End Date.
     */
    private final CalculationOfRedemptionPriceEndDateField calculationOfRedemptionPriceEndDate = new CalculationOfRedemptionPriceEndDateField();

    /**
     * ETP Product Type Code.
     */
    private final EtpProductTypeCodeField etpProductTypeCode = new EtpProductTypeCodeField();

    /**
     * Index Calculation Institution_Type Code.
     */
    private final IndexCalculationInstitutionTypeCodeField indexCalculationInstitutionTypeCode = new IndexCalculationInstitutionTypeCodeField();

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     */
    private final IndexMarketClassificationIdField indexMarketClassificationId = new IndexMarketClassificationIdField();

    /**
     * Index Sequence Number.
     */
    private final IndexSequenceNumberField indexSequenceNumber = new IndexSequenceNumberField();

    /**
     * Tracking Index Leverage/Inverse Type Code.
     */
    private final TrackingIndexLeverageInverseTypeCodeField trackingIndexLeverageInverseTypeCode = new TrackingIndexLeverageInverseTypeCodeField();

    /**
     * Reference Index Leverage/Inverse Type Code.
     */
    private final ReferenceIndexLeverageInverseTypeCodeField referenceIndexLeverageInverseTypeCode = new ReferenceIndexLeverageInverseTypeCodeField();

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     */
    private final IndexAssetClassificationId1Field indexAssetClassificationId1 = new IndexAssetClassificationId1Field();

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     */
    private final IndexAssetClassificationId2Field indexAssetClassificationId2 = new IndexAssetClassificationId2Field();

    /**
     * IPO Underwriter_Member Number.
     */
    private final IpoUnderwriterMemberNumberField ipoUnderwriterMemberNumber = new IpoUnderwriterMemberNumberField();

    /**
     * Y/N to LP Order.
     */
    private final LpOrderField lpOrder = new LpOrderField();

    /**
     * Low Liquidity.
     */
    private final LowLiquidityField lowLiquidity = new LowLiquidityField();

    /**
     * Abnormal Rise.
     */
    private final AbnormalRiseField abnormalRise = new AbnormalRiseField();

    /**
     * Upper Limit Quantity.
     */
    private final UpperLimitQuantityField upperLimitQuantity = new UpperLimitQuantityField();

    /**
     * Investment Precaution Issue.
     */
    private final InvestmentPrecautionIssueField investmentPrecautionIssue = new InvestmentPrecautionIssueField();

    /**
     * Y/N to possibility of lack of listed shares on a certain time compared to the standard.
     */
    private final PreferredStocksWithLesserSharesField preferredStocksWithLesserShares = new PreferredStocksWithLesserSharesField();

    /**
     * Y/N.
     */
    private final SpacMergerField spacMerger = new SpacMergerField();

    /**
     * KOSDAQ Market Segment type code.
     */
    private final SegmentTypeCodeField segmentTypeCode = new SegmentTypeCodeField();

    /**
     * Y/N to after-market possibility.
     */
    private final AfterMarketPossibilityField afterMarketPossibility = new AfterMarketPossibilityField();

    /**
     * Y/N to pre-market possibility.
     */
    private final PreMarketPossibilityField preMarketPossibility = new PreMarketPossibilityField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, totalNumberOfInstrumentsOfTheContract, businessDate, isinCode, aDesignatedNumberForAnIssue, abbreviatedIssueCode, abbreviatedIssueName, abbreviatedIssueNameInEn, groupNumber, marketOperationProductId, securityGroupId, discreteTimeTrading, rightsTypeCode, parValueTypeCode, anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice, reevaluationReasonCode, basePriceChange, randomEndTriggerCode, marketAlert, marketAlertTypeCode, koreaCorporateGovernanceStockPriceIndexKogi, issueForAdministration, unfaithfulDisclosure, backDoorListing, tradingHalt, industryId, smallMediumSizedBusiness, sectionTypeCode, investmentInstitutionTypeCode, basePrice, yesterdaysClosingPriceTypeCode, yesterdaysClosingPrice, yesterdaysAccumulatedTradingAmount, yesterdaysAccumulatedTradingValue, upperLimitPrice, lowerLimitPrice, substitutePriceOfSecurities, parValue, issuingPrice, listingDate, numberOfListedShares, liquidationTrade, theEstablishmentDate, maturityDate, exercisingPeriod, expirationDateForRight, exercisePriceOfElwOrBw, capital, creditOrderPossibillity, limitOrderPermissionTypeCode, marketPriceOrderPermissionTypeCode, conditionedOrderPermissionTypeCode, bestFavorableOrderPermissionTypeCode, firstBestOrderPermissionTypeCode, midPriceOrderPermissionTypeCode, stopLimitPriceOrderPermissionTypeCode, capitalIncreaseTypeCode, otherStockTypeCode, nationalStock, appraisedPrice, lowestOrderPrice, highestOrderPrice, unitOfVolumeInMainBoard, lotSizeAfterHoursTrading, reiTsTypeCode, targetStockIsinCode, currencyIsoCode, countryCode, marketMakingPossibility, closingPriceTradingPossibilityInTheAfterHours, closingPriceTradingInThePreOpeningMarket, blockTradingInThePreOpeningMarket, basketTradingInThePreOpeningMarket, announcementOfEstimatedTradingPrice, shortSelling, etfTrackingDifference, regs, spac, taxTypeCode, appraisalRatioOfSubstitutePrice, investmentCautionIssue, delistingDate, shortTermOverheatIssueTypeCode, etfReplicationMethodsTypeCode, expirationDate, distributionTypeCode, calculationOfRedemptionPriceStartDate, calculationOfRedemptionPriceEndDate, etpProductTypeCode, indexCalculationInstitutionTypeCode, indexMarketClassificationId, indexSequenceNumber, trackingIndexLeverageInverseTypeCode, referenceIndexLeverageInverseTypeCode, indexAssetClassificationId1, indexAssetClassificationId2, ipoUnderwriterMemberNumber, lpOrder, lowLiquidity, abnormalRise, upperLimitQuantity, investmentPrecautionIssue, preferredStocksWithLesserShares, spacMerger, segmentTypeCode, afterMarketPossibility, preMarketPossibility, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * - Total number of instruments per each Information Category.
     *
     * @return the TotalNumberOfInstrumentsOfTheContract field
     */
    public TotalNumberOfInstrumentsOfTheContractField totalNumberOfInstrumentsOfTheContract() {
        return totalNumberOfInstrumentsOfTheContract;
    }

    /**
     * Business Date.
     *
     * @return the BusinessDate field
     */
    public BusinessDateField businessDate() {
        return businessDate;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * Abbreviated Issue Code.
     *
     * @return the AbbreviatedIssueCode field
     */
    public AbbreviatedIssueCodeField abbreviatedIssueCode() {
        return abbreviatedIssueCode;
    }

    /**
     * Abbreviated issue Name.
     *
     * @return the AbbreviatedIssueName field
     */
    public AbbreviatedIssueNameField abbreviatedIssueName() {
        return abbreviatedIssueName;
    }

    /**
     * Abbreviated issue Name in EN.
     *
     * @return the AbbreviatedIssueNameInEn field
     */
    public AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn() {
        return abbreviatedIssueNameInEn;
    }

    /**
     * Group Number.
     *
     * @return the GroupNumber field
     */
    public GroupNumberField groupNumber() {
        return groupNumber;
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * @return the MarketOperationProductId field
     */
    public MarketOperationProductIdField marketOperationProductId() {
        return marketOperationProductId;
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * @return the SecurityGroupId field
     */
    public SecurityGroupIdField securityGroupId() {
        return securityGroupId;
    }

    /**
     * Y/N to discrete-time trading. (Eligibility for periodic discrete-time trading execution).
     *
     * @return the DiscreteTimeTrading field
     */
    public DiscreteTimeTradingField discreteTimeTrading() {
        return discreteTimeTrading;
    }

    /**
     * Rights Type Code (spot) is the same as adjustment code (derivatives) 00: N/A 01: Ex-rights 02: Ex-dividends 03: Ex-distribution 04: Ex-rights and Ex-dividends 05: Interim(quarterly) ex-dividend 06: In.
     *
     * @return the RightsTypeCode field
     */
    public RightsTypeCodeField rightsTypeCode() {
        return rightsTypeCode;
    }

    /**
     * 00: N/A 01: Split at par value 02: Consolidation at par value 03: Stock split 04: Reverse stock split 99: Others.
     *
     * @return the ParValueTypeCode field
     */
    public ParValueTypeCodeField parValueTypeCode() {
        return parValueTypeCode;
    }

    /**
     * Y/N to an Issue of which base price is settled with a today's single price.
     *
     * @return the AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice field
     */
    public AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice() {
        return anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice;
    }

    /**
     * Re-evaluation Reason Code 00: N/A 01: Split-off 02: Reduction of capital 03: Long term-Business stop 04: Excessive dividends 05: Large-scale dividends 06: Split-merger 07: Consolidation or Split-up of.
     *
     * @return the ReevaluationReasonCode field
     */
    public ReevaluationReasonCodeField reevaluationReasonCode() {
        return reevaluationReasonCode;
    }

    /**
     * Y/N to change of base price due to par-value change or increase of capital.
     *
     * @return the BasePriceChange field
     */
    public BasePriceChangeField basePriceChange() {
        return basePriceChange;
    }

    /**
     * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
     *
     * @return the RandomEndTriggerCode field
     */
    public RandomEndTriggerCodeField randomEndTriggerCode() {
        return randomEndTriggerCode;
    }

    /**
     * Market Alert.
     *
     * @return the MarketAlert field
     */
    public MarketAlertField marketAlert() {
        return marketAlert;
    }

    /**
     * Market Alert_Type Code 00: N/A (None of items chosen for those may notified market warning) 01: Investment Warning 02: Investment Alert 03: Investment Danger.
     *
     * @return the MarketAlertTypeCode field
     */
    public MarketAlertTypeCodeField marketAlertTypeCode() {
        return marketAlertTypeCode;
    }

    /**
     * Y/N to whether an issuer has a good governance (only for KOSDAQ).
     *
     * @return the KoreaCorporateGovernanceStockPriceIndexKogi field
     */
    public KoreaCorporateGovernanceStockPriceIndexKogiField koreaCorporateGovernanceStockPriceIndexKogi() {
        return koreaCorporateGovernanceStockPriceIndexKogi;
    }

    /**
     * Issue for Administration.
     *
     * @return the IssueForAdministration field
     */
    public IssueForAdministrationField issueForAdministration() {
        return issueForAdministration;
    }

    /**
     * Y/N to Unfaithful Disclosure.
     *
     * @return the UnfaithfulDisclosure field
     */
    public UnfaithfulDisclosureField unfaithfulDisclosure() {
        return unfaithfulDisclosure;
    }

    /**
     * Y/N to Back-door Listing.
     *
     * @return the BackDoorListing field
     */
    public BackDoorListingField backDoorListing() {
        return backDoorListing;
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the TradingHalt field
     */
    public TradingHaltField tradingHalt() {
        return tradingHalt;
    }

    /**
     * Industry ID.
     *
     * @return the IndustryId field
     */
    public IndustryIdField industryId() {
        return industryId;
    }

    /**
     * Small &amp; Medium Sized Business (only for KOSDAQ).
     *
     * @return the SmallMediumSizedBusiness field
     */
    public SmallMediumSizedBusinessField smallMediumSizedBusiness() {
        return smallMediumSizedBusiness;
    }

    /**
     * 1: KOSDAQ Prime 2: KOSDAQ Venture 3: KOSDAQ Standard 4: KOSDAQ Growth A: Foreign Company(No Section Type) B: Investment Company(No Section Type) C: SPAC(No Section Type) D: ETF(No Section Type) E: Adm.
     *
     * @return the SectionTypeCode field
     */
    public SectionTypeCodeField sectionTypeCode() {
        return sectionTypeCode;
    }

    /**
     * "0":N/A, "1": stock overhead investment org. "2": derivative overhead investment org. "3": real-estate overhead investment org. "4": spot goods overhead investment org. "5": short-term financial overh.
     *
     * @return the InvestmentInstitutionTypeCode field
     */
    public InvestmentInstitutionTypeCodeField investmentInstitutionTypeCode() {
        return investmentInstitutionTypeCode;
    }

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     *
     * @return the BasePrice field
     */
    public BasePriceField basePrice() {
        return basePrice;
    }

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the YesterdaysClosingPriceTypeCode field
     */
    public YesterdaysClosingPriceTypeCodeField yesterdaysClosingPriceTypeCode() {
        return yesterdaysClosingPriceTypeCode;
    }

    /**
     * Yesterday's Closing Price.
     *
     * @return the YesterdaysClosingPrice field
     */
    public YesterdaysClosingPriceField yesterdaysClosingPrice() {
        return yesterdaysClosingPrice;
    }

    /**
     * Yesterday's Accumulated Trading Amount.
     *
     * @return the YesterdaysAccumulatedTradingAmount field
     */
    public YesterdaysAccumulatedTradingAmountField yesterdaysAccumulatedTradingAmount() {
        return yesterdaysAccumulatedTradingAmount;
    }

    /**
     * Yesterday's Accumulated Trading Value.
     *
     * @return the YesterdaysAccumulatedTradingValue field
     */
    public YesterdaysAccumulatedTradingValueField yesterdaysAccumulatedTradingValue() {
        return yesterdaysAccumulatedTradingValue;
    }

    /**
     * A price adding up the price limit to the base price.
     *
     * @return the UpperLimitPrice field
     */
    public UpperLimitPriceField upperLimitPrice() {
        return upperLimitPrice;
    }

    /**
     * A price subtracting the price limit from the base price.
     *
     * @return the LowerLimitPrice field
     */
    public LowerLimitPriceField lowerLimitPrice() {
        return lowerLimitPrice;
    }

    /**
     * Substitute price of securities as a consignment guarantee money.
     *
     * @return the SubstitutePriceOfSecurities field
     */
    public SubstitutePriceOfSecuritiesField substitutePriceOfSecurities() {
        return substitutePriceOfSecurities;
    }

    /**
     * Par Value.
     *
     * @return the ParValue field
     */
    public ParValueField parValue() {
        return parValue;
    }

    /**
     * Issuing price.
     *
     * @return the IssuingPrice field
     */
    public IssuingPriceField issuingPrice() {
        return issuingPrice;
    }

    /**
     * Listing Date of derivatives(CLASS) or issues.
     *
     * @return the ListingDate field
     */
    public ListingDateField listingDate() {
        return listingDate;
    }

    /**
     * Number of listed shares.
     *
     * @return the NumberOfListedShares field
     */
    public NumberOfListedSharesField numberOfListedShares() {
        return numberOfListedShares;
    }

    /**
     * Liquidation Trade.
     *
     * @return the LiquidationTrade field
     */
    public LiquidationTradeField liquidationTrade() {
        return liquidationTrade;
    }

    /**
     * The establishment date of an investment company, REITs, the ship investment corporation.
     *
     * @return the TheEstablishmentDate field
     */
    public TheEstablishmentDateField theEstablishmentDate() {
        return theEstablishmentDate;
    }

    /**
     * Maturity date of Mutual Fund, REITs, Shipbuilding Company.
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * Exercising Period.
     *
     * @return the ExercisingPeriod field
     */
    public ExercisingPeriodField exercisingPeriod() {
        return exercisingPeriod;
    }

    /**
     * Expiration Date for Right.
     *
     * @return the ExpirationDateForRight field
     */
    public ExpirationDateForRightField expirationDateForRight() {
        return expirationDateForRight;
    }

    /**
     * Exercise Price of ELW or BW.
     *
     * @return the ExercisePriceOfElwOrBw field
     */
    public ExercisePriceOfElwOrBwField exercisePriceOfElwOrBw() {
        return exercisePriceOfElwOrBw;
    }

    /**
     * Capital.
     *
     * @return the Capital field
     */
    public CapitalField capital() {
        return capital;
    }

    /**
     * Y/N to Credit Order Possibillity.
     *
     * @return the CreditOrderPossibillity field
     */
    public CreditOrderPossibillityField creditOrderPossibillity() {
        return creditOrderPossibillity;
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the LimitOrderPermissionTypeCode field
     */
    public LimitOrderPermissionTypeCodeField limitOrderPermissionTypeCode() {
        return limitOrderPermissionTypeCode;
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the MarketPriceOrderPermissionTypeCode field
     */
    public MarketPriceOrderPermissionTypeCodeField marketPriceOrderPermissionTypeCode() {
        return marketPriceOrderPermissionTypeCode;
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the ConditionedOrderPermissionTypeCode field
     */
    public ConditionedOrderPermissionTypeCodeField conditionedOrderPermissionTypeCode() {
        return conditionedOrderPermissionTypeCode;
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the BestFavorableOrderPermissionTypeCode field
     */
    public BestFavorableOrderPermissionTypeCodeField bestFavorableOrderPermissionTypeCode() {
        return bestFavorableOrderPermissionTypeCode;
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the FirstBestOrderPermissionTypeCode field
     */
    public FirstBestOrderPermissionTypeCodeField firstBestOrderPermissionTypeCode() {
        return firstBestOrderPermissionTypeCode;
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the MidPriceOrderPermissionTypeCode field
     */
    public MidPriceOrderPermissionTypeCodeField midPriceOrderPermissionTypeCode() {
        return midPriceOrderPermissionTypeCode;
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the StopLimitPriceOrderPermissionTypeCode field
     */
    public StopLimitPriceOrderPermissionTypeCodeField stopLimitPriceOrderPermissionTypeCode() {
        return stopLimitPriceOrderPermissionTypeCode;
    }

    /**
     * 00:N/A 01: Paid In Capital Increase 02: Free Capital Increase 03: Paid In Capital &amp; Free Capital Increase 99: Others.
     *
     * @return the CapitalIncreaseTypeCode field
     */
    public CapitalIncreaseTypeCodeField capitalIncreaseTypeCode() {
        return capitalIncreaseTypeCode;
    }

    /**
     * 0: N/A(Common Stock) 1: Old Preferred Stock 2: New Preferred Stock 9: Other types of Stocks.
     *
     * @return the OtherStockTypeCode field
     */
    public OtherStockTypeCodeField otherStockTypeCode() {
        return otherStockTypeCode;
    }

    /**
     * National Stock (only for KOSPI).
     *
     * @return the NationalStock field
     */
    public NationalStockField nationalStock() {
        return nationalStock;
    }

    /**
     * An appraised price is a base price of an Issue of which base price is settled with today's single price, and it determines an upper/lower limit price for its opening price.
     *
     * @return the AppraisedPrice field
     */
    public AppraisedPriceField appraisedPrice() {
        return appraisedPrice;
    }

    /**
     * An lower limit price of an issue of which base price is settled with today's single price.
     *
     * @return the LowestOrderPrice field
     */
    public LowestOrderPriceField lowestOrderPrice() {
        return lowestOrderPrice;
    }

    /**
     * An upper limit price of an issue of which base price is settled with today's single price.
     *
     * @return the HighestOrderPrice field
     */
    public HighestOrderPriceField highestOrderPrice() {
        return highestOrderPrice;
    }

    /**
     * Unit of Volume in Main Board.
     *
     * @return the UnitOfVolumeInMainBoard field
     */
    public UnitOfVolumeInMainBoardField unitOfVolumeInMainBoard() {
        return unitOfVolumeInMainBoard;
    }

    /**
     * Lot Size(After-hours Trading).
     *
     * @return the LotSizeAfterHoursTrading field
     */
    public LotSizeAfterHoursTradingField lotSizeAfterHoursTrading() {
        return lotSizeAfterHoursTrading;
    }

    /**
     * 1: General REITs 2: CRV REITs.
     *
     * @return the ReiTsTypeCode field
     */
    public ReiTsTypeCodeField reiTsTypeCode() {
        return reiTsTypeCode;
    }

    /**
     * Target Stock_ISIN Code.
     *
     * @return the TargetStockIsinCode field
     */
    public TargetStockIsinCodeField targetStockIsinCode() {
        return targetStockIsinCode;
    }

    /**
     * Currency Codes (ISO 4217) AUD: Austrailian Dollar EUR: Euro GBP: Pound Sterling HKD: Hong Kong Dollar JPY: Japanese Yen KRW: Korean Won SGD: Singapore Dollar USD: US Dollar CHF: Swiss Franc CAD: Canad.
     *
     * @return the CurrencyIsoCode field
     */
    public CurrencyIsoCodeField currencyIsoCode() {
        return currencyIsoCode;
    }

    /**
     * Country Code.
     *
     * @return the CountryCode field
     */
    public CountryCodeField countryCode() {
        return countryCode;
    }

    /**
     * Market Making Possibility.
     *
     * @return the MarketMakingPossibility field
     */
    public MarketMakingPossibilityField marketMakingPossibility() {
        return marketMakingPossibility;
    }

    /**
     * Closing PriceTrading Possibility in the After Hours.
     *
     * @return the ClosingPriceTradingPossibilityInTheAfterHours field
     */
    public ClosingPriceTradingPossibilityInTheAfterHoursField closingPriceTradingPossibilityInTheAfterHours() {
        return closingPriceTradingPossibilityInTheAfterHours;
    }

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     *
     * @return the ClosingPriceTradingInThePreOpeningMarket field
     */
    public ClosingPriceTradingInThePreOpeningMarketField closingPriceTradingInThePreOpeningMarket() {
        return closingPriceTradingInThePreOpeningMarket;
    }

    /**
     * Block Trading in the Pre-opening Market.
     *
     * @return the BlockTradingInThePreOpeningMarket field
     */
    public BlockTradingInThePreOpeningMarketField blockTradingInThePreOpeningMarket() {
        return blockTradingInThePreOpeningMarket;
    }

    /**
     * Basket Trading in the Pre-opening Market.
     *
     * @return the BasketTradingInThePreOpeningMarket field
     */
    public BasketTradingInThePreOpeningMarketField basketTradingInThePreOpeningMarket() {
        return basketTradingInThePreOpeningMarket;
    }

    /**
     * Announcement of Estimated Trading Price.
     *
     * @return the AnnouncementOfEstimatedTradingPrice field
     */
    public AnnouncementOfEstimatedTradingPriceField announcementOfEstimatedTradingPrice() {
        return announcementOfEstimatedTradingPrice;
    }

    /**
     * Y/N to Short Selling.
     *
     * @return the ShortSelling field
     */
    public ShortSellingField shortSelling() {
        return shortSelling;
    }

    /**
     * ETF Tracking Difference.
     *
     * @return the EtfTrackingDifference field
     */
    public EtfTrackingDifferenceField etfTrackingDifference() {
        return etfTrackingDifference;
    }

    /**
     * Y/N to REGS.
     *
     * @return the Regs field
     */
    public RegsField regs() {
        return regs;
    }

    /**
     * Y/N to SPAC (Special Purpose Acquisition Company).
     *
     * @return the Spac field
     */
    public SpacField spac() {
        return spac;
    }

    /**
     * Dividend Income Tax, Securities Transaction Tax, etc.
     *
     * @return the TaxTypeCode field
     */
    public TaxTypeCodeField taxTypeCode() {
        return taxTypeCode;
    }

    /**
     * Appraisal ratio of substitute price.
     *
     * @return the AppraisalRatioOfSubstitutePrice field
     */
    public AppraisalRatioOfSubstitutePriceField appraisalRatioOfSubstitutePrice() {
        return appraisalRatioOfSubstitutePrice;
    }

    /**
     * Y/N to whether an issue to be an administrative issue or delisted (only for KOSDAQ).
     *
     * @return the InvestmentCautionIssue field
     */
    public InvestmentCautionIssueField investmentCautionIssue() {
        return investmentCautionIssue;
    }

    /**
     * Delisting date for Issues (Spot: the next of a last trading date, Derv: the last payment date).
     *
     * @return the DelistingDate field
     */
    public DelistingDateField delistingDate() {
        return delistingDate;
    }

    /**
     * 0: N/A 1: Designation Alert 2: Designation 3: Extension of Designation(Delay in lifting).
     *
     * @return the ShortTermOverheatIssueTypeCode field
     */
    public ShortTermOverheatIssueTypeCodeField shortTermOverheatIssueTypeCode() {
        return shortTermOverheatIssueTypeCode;
    }

    /**
     * ETF's underlying assets replication methods type code.
     *
     * @return the EtfReplicationMethodsTypeCode field
     */
    public EtfReplicationMethodsTypeCodeField etfReplicationMethodsTypeCode() {
        return etfReplicationMethodsTypeCode;
    }

    /**
     * Expiration Date.
     *
     * @return the ExpirationDate field
     */
    public ExpirationDateField expirationDate() {
        return expirationDate;
    }

    /**
     * Distribution Type Code 01: Unpaid 02: Paid(indicative value is applied ) 03: Paid(indicative value is not applied) 04: Paid(reinvestment) 05: Paid(others).
     *
     * @return the DistributionTypeCode field
     */
    public DistributionTypeCodeField distributionTypeCode() {
        return distributionTypeCode;
    }

    /**
     * Calculation of Redemption Price_Start Date.
     *
     * @return the CalculationOfRedemptionPriceStartDate field
     */
    public CalculationOfRedemptionPriceStartDateField calculationOfRedemptionPriceStartDate() {
        return calculationOfRedemptionPriceStartDate;
    }

    /**
     * Calculation of Redemption Price_End Date.
     *
     * @return the CalculationOfRedemptionPriceEndDate field
     */
    public CalculationOfRedemptionPriceEndDateField calculationOfRedemptionPriceEndDate() {
        return calculationOfRedemptionPriceEndDate;
    }

    /**
     * ETP Product Type Code.
     *
     * @return the EtpProductTypeCode field
     */
    public EtpProductTypeCodeField etpProductTypeCode() {
        return etpProductTypeCode;
    }

    /**
     * Index Calculation Institution_Type Code.
     *
     * @return the IndexCalculationInstitutionTypeCode field
     */
    public IndexCalculationInstitutionTypeCodeField indexCalculationInstitutionTypeCode() {
        return indexCalculationInstitutionTypeCode;
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * @return the IndexMarketClassificationId field
     */
    public IndexMarketClassificationIdField indexMarketClassificationId() {
        return indexMarketClassificationId;
    }

    /**
     * Index Sequence Number.
     *
     * @return the IndexSequenceNumber field
     */
    public IndexSequenceNumberField indexSequenceNumber() {
        return indexSequenceNumber;
    }

    /**
     * Tracking Index Leverage/Inverse Type Code.
     *
     * @return the TrackingIndexLeverageInverseTypeCode field
     */
    public TrackingIndexLeverageInverseTypeCodeField trackingIndexLeverageInverseTypeCode() {
        return trackingIndexLeverageInverseTypeCode;
    }

    /**
     * Reference Index Leverage/Inverse Type Code.
     *
     * @return the ReferenceIndexLeverageInverseTypeCode field
     */
    public ReferenceIndexLeverageInverseTypeCodeField referenceIndexLeverageInverseTypeCode() {
        return referenceIndexLeverageInverseTypeCode;
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * @return the IndexAssetClassificationId1 field
     */
    public IndexAssetClassificationId1Field indexAssetClassificationId1() {
        return indexAssetClassificationId1;
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * @return the IndexAssetClassificationId2 field
     */
    public IndexAssetClassificationId2Field indexAssetClassificationId2() {
        return indexAssetClassificationId2;
    }

    /**
     * IPO Underwriter_Member Number.
     *
     * @return the IpoUnderwriterMemberNumber field
     */
    public IpoUnderwriterMemberNumberField ipoUnderwriterMemberNumber() {
        return ipoUnderwriterMemberNumber;
    }

    /**
     * Y/N to LP Order.
     *
     * @return the LpOrder field
     */
    public LpOrderField lpOrder() {
        return lpOrder;
    }

    /**
     * Low Liquidity.
     *
     * @return the LowLiquidity field
     */
    public LowLiquidityField lowLiquidity() {
        return lowLiquidity;
    }

    /**
     * Abnormal Rise.
     *
     * @return the AbnormalRise field
     */
    public AbnormalRiseField abnormalRise() {
        return abnormalRise;
    }

    /**
     * Upper Limit Quantity.
     *
     * @return the UpperLimitQuantity field
     */
    public UpperLimitQuantityField upperLimitQuantity() {
        return upperLimitQuantity;
    }

    /**
     * Investment Precaution Issue.
     *
     * @return the InvestmentPrecautionIssue field
     */
    public InvestmentPrecautionIssueField investmentPrecautionIssue() {
        return investmentPrecautionIssue;
    }

    /**
     * Y/N to possibility of lack of listed shares on a certain time compared to the standard.
     *
     * @return the PreferredStocksWithLesserShares field
     */
    public PreferredStocksWithLesserSharesField preferredStocksWithLesserShares() {
        return preferredStocksWithLesserShares;
    }

    /**
     * Y/N.
     *
     * @return the SpacMerger field
     */
    public SpacMergerField spacMerger() {
        return spacMerger;
    }

    /**
     * KOSDAQ Market Segment type code.
     *
     * @return the SegmentTypeCode field
     */
    public SegmentTypeCodeField segmentTypeCode() {
        return segmentTypeCode;
    }

    /**
     * Y/N to after-market possibility.
     *
     * @return the AfterMarketPossibility field
     */
    public AfterMarketPossibilityField afterMarketPossibility() {
        return afterMarketPossibility;
    }

    /**
     * Y/N to pre-market possibility.
     *
     * @return the PreMarketPossibility field
     */
    public PreMarketPossibilityField preMarketPossibility() {
        return preMarketPossibility;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!totalNumberOfInstrumentsOfTheContract.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfInstrumentsOfTheContractField.BYTE_LENGTH;
        if (!businessDate.parse(data, cursor)) {
            return false;
        }
        cursor += BusinessDateField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!abbreviatedIssueCode.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueCodeField.BYTE_LENGTH;
        if (!abbreviatedIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameField.BYTE_LENGTH;
        if (!abbreviatedIssueNameInEn.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameInEnField.BYTE_LENGTH;
        if (!groupNumber.parse(data, cursor)) {
            return false;
        }
        cursor += GroupNumberField.BYTE_LENGTH;
        if (!marketOperationProductId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOperationProductIdField.BYTE_LENGTH;
        if (!securityGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityGroupIdField.BYTE_LENGTH;
        if (!discreteTimeTrading.parse(data, cursor)) {
            return false;
        }
        cursor += DiscreteTimeTradingField.BYTE_LENGTH;
        if (!rightsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += RightsTypeCodeField.BYTE_LENGTH;
        if (!parValueTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ParValueTypeCodeField.BYTE_LENGTH;
        if (!anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.parse(data, cursor)) {
            return false;
        }
        cursor += AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField.BYTE_LENGTH;
        if (!reevaluationReasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReevaluationReasonCodeField.BYTE_LENGTH;
        if (!basePriceChange.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceChangeField.BYTE_LENGTH;
        if (!randomEndTriggerCode.parse(data, cursor)) {
            return false;
        }
        cursor += RandomEndTriggerCodeField.BYTE_LENGTH;
        if (!marketAlert.parse(data, cursor)) {
            return false;
        }
        cursor += MarketAlertField.BYTE_LENGTH;
        if (!marketAlertTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += MarketAlertTypeCodeField.BYTE_LENGTH;
        if (!koreaCorporateGovernanceStockPriceIndexKogi.parse(data, cursor)) {
            return false;
        }
        cursor += KoreaCorporateGovernanceStockPriceIndexKogiField.BYTE_LENGTH;
        if (!issueForAdministration.parse(data, cursor)) {
            return false;
        }
        cursor += IssueForAdministrationField.BYTE_LENGTH;
        if (!unfaithfulDisclosure.parse(data, cursor)) {
            return false;
        }
        cursor += UnfaithfulDisclosureField.BYTE_LENGTH;
        if (!backDoorListing.parse(data, cursor)) {
            return false;
        }
        cursor += BackDoorListingField.BYTE_LENGTH;
        if (!tradingHalt.parse(data, cursor)) {
            return false;
        }
        cursor += TradingHaltField.BYTE_LENGTH;
        if (!industryId.parse(data, cursor)) {
            return false;
        }
        cursor += IndustryIdField.BYTE_LENGTH;
        if (!smallMediumSizedBusiness.parse(data, cursor)) {
            return false;
        }
        cursor += SmallMediumSizedBusinessField.BYTE_LENGTH;
        if (!sectionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += SectionTypeCodeField.BYTE_LENGTH;
        if (!investmentInstitutionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += InvestmentInstitutionTypeCodeField.BYTE_LENGTH;
        if (!basePrice.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceField.BYTE_LENGTH;
        if (!yesterdaysClosingPriceTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysClosingPriceTypeCodeField.BYTE_LENGTH;
        if (!yesterdaysClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysClosingPriceField.BYTE_LENGTH;
        if (!yesterdaysAccumulatedTradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysAccumulatedTradingAmountField.BYTE_LENGTH;
        if (!yesterdaysAccumulatedTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysAccumulatedTradingValueField.BYTE_LENGTH;
        if (!upperLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitPriceField.BYTE_LENGTH;
        if (!lowerLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLimitPriceField.BYTE_LENGTH;
        if (!substitutePriceOfSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += SubstitutePriceOfSecuritiesField.BYTE_LENGTH;
        if (!parValue.parse(data, cursor)) {
            return false;
        }
        cursor += ParValueField.BYTE_LENGTH;
        if (!issuingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingPriceField.BYTE_LENGTH;
        if (!listingDate.parse(data, cursor)) {
            return false;
        }
        cursor += ListingDateField.BYTE_LENGTH;
        if (!numberOfListedShares.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfListedSharesField.BYTE_LENGTH;
        if (!liquidationTrade.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidationTradeField.BYTE_LENGTH;
        if (!theEstablishmentDate.parse(data, cursor)) {
            return false;
        }
        cursor += TheEstablishmentDateField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!exercisingPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += ExercisingPeriodField.BYTE_LENGTH;
        if (!expirationDateForRight.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDateForRightField.BYTE_LENGTH;
        if (!exercisePriceOfElwOrBw.parse(data, cursor)) {
            return false;
        }
        cursor += ExercisePriceOfElwOrBwField.BYTE_LENGTH;
        if (!capital.parse(data, cursor)) {
            return false;
        }
        cursor += CapitalField.BYTE_LENGTH;
        if (!creditOrderPossibillity.parse(data, cursor)) {
            return false;
        }
        cursor += CreditOrderPossibillityField.BYTE_LENGTH;
        if (!limitOrderPermissionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += LimitOrderPermissionTypeCodeField.BYTE_LENGTH;
        if (!marketPriceOrderPermissionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += MarketPriceOrderPermissionTypeCodeField.BYTE_LENGTH;
        if (!conditionedOrderPermissionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ConditionedOrderPermissionTypeCodeField.BYTE_LENGTH;
        if (!bestFavorableOrderPermissionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BestFavorableOrderPermissionTypeCodeField.BYTE_LENGTH;
        if (!firstBestOrderPermissionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += FirstBestOrderPermissionTypeCodeField.BYTE_LENGTH;
        if (!midPriceOrderPermissionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += MidPriceOrderPermissionTypeCodeField.BYTE_LENGTH;
        if (!stopLimitPriceOrderPermissionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += StopLimitPriceOrderPermissionTypeCodeField.BYTE_LENGTH;
        if (!capitalIncreaseTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CapitalIncreaseTypeCodeField.BYTE_LENGTH;
        if (!otherStockTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += OtherStockTypeCodeField.BYTE_LENGTH;
        if (!nationalStock.parse(data, cursor)) {
            return false;
        }
        cursor += NationalStockField.BYTE_LENGTH;
        if (!appraisedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AppraisedPriceField.BYTE_LENGTH;
        if (!lowestOrderPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowestOrderPriceField.BYTE_LENGTH;
        if (!highestOrderPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighestOrderPriceField.BYTE_LENGTH;
        if (!unitOfVolumeInMainBoard.parse(data, cursor)) {
            return false;
        }
        cursor += UnitOfVolumeInMainBoardField.BYTE_LENGTH;
        if (!lotSizeAfterHoursTrading.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizeAfterHoursTradingField.BYTE_LENGTH;
        if (!reiTsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReiTsTypeCodeField.BYTE_LENGTH;
        if (!targetStockIsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += TargetStockIsinCodeField.BYTE_LENGTH;
        if (!currencyIsoCode.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyIsoCodeField.BYTE_LENGTH;
        if (!countryCode.parse(data, cursor)) {
            return false;
        }
        cursor += CountryCodeField.BYTE_LENGTH;
        if (!marketMakingPossibility.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakingPossibilityField.BYTE_LENGTH;
        if (!closingPriceTradingPossibilityInTheAfterHours.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceTradingPossibilityInTheAfterHoursField.BYTE_LENGTH;
        if (!closingPriceTradingInThePreOpeningMarket.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceTradingInThePreOpeningMarketField.BYTE_LENGTH;
        if (!blockTradingInThePreOpeningMarket.parse(data, cursor)) {
            return false;
        }
        cursor += BlockTradingInThePreOpeningMarketField.BYTE_LENGTH;
        if (!basketTradingInThePreOpeningMarket.parse(data, cursor)) {
            return false;
        }
        cursor += BasketTradingInThePreOpeningMarketField.BYTE_LENGTH;
        if (!announcementOfEstimatedTradingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AnnouncementOfEstimatedTradingPriceField.BYTE_LENGTH;
        if (!shortSelling.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSellingField.BYTE_LENGTH;
        if (!etfTrackingDifference.parse(data, cursor)) {
            return false;
        }
        cursor += EtfTrackingDifferenceField.BYTE_LENGTH;
        if (!regs.parse(data, cursor)) {
            return false;
        }
        cursor += RegsField.BYTE_LENGTH;
        if (!spac.parse(data, cursor)) {
            return false;
        }
        cursor += SpacField.BYTE_LENGTH;
        if (!taxTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += TaxTypeCodeField.BYTE_LENGTH;
        if (!appraisalRatioOfSubstitutePrice.parse(data, cursor)) {
            return false;
        }
        cursor += AppraisalRatioOfSubstitutePriceField.BYTE_LENGTH;
        if (!investmentCautionIssue.parse(data, cursor)) {
            return false;
        }
        cursor += InvestmentCautionIssueField.BYTE_LENGTH;
        if (!delistingDate.parse(data, cursor)) {
            return false;
        }
        cursor += DelistingDateField.BYTE_LENGTH;
        if (!shortTermOverheatIssueTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ShortTermOverheatIssueTypeCodeField.BYTE_LENGTH;
        if (!etfReplicationMethodsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += EtfReplicationMethodsTypeCodeField.BYTE_LENGTH;
        if (!expirationDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDateField.BYTE_LENGTH;
        if (!distributionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += DistributionTypeCodeField.BYTE_LENGTH;
        if (!calculationOfRedemptionPriceStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationOfRedemptionPriceStartDateField.BYTE_LENGTH;
        if (!calculationOfRedemptionPriceEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationOfRedemptionPriceEndDateField.BYTE_LENGTH;
        if (!etpProductTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += EtpProductTypeCodeField.BYTE_LENGTH;
        if (!indexCalculationInstitutionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndexCalculationInstitutionTypeCodeField.BYTE_LENGTH;
        if (!indexMarketClassificationId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexMarketClassificationIdField.BYTE_LENGTH;
        if (!indexSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += IndexSequenceNumberField.BYTE_LENGTH;
        if (!trackingIndexLeverageInverseTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += TrackingIndexLeverageInverseTypeCodeField.BYTE_LENGTH;
        if (!referenceIndexLeverageInverseTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceIndexLeverageInverseTypeCodeField.BYTE_LENGTH;
        if (!indexAssetClassificationId1.parse(data, cursor)) {
            return false;
        }
        cursor += IndexAssetClassificationId1Field.BYTE_LENGTH;
        if (!indexAssetClassificationId2.parse(data, cursor)) {
            return false;
        }
        cursor += IndexAssetClassificationId2Field.BYTE_LENGTH;
        if (!ipoUnderwriterMemberNumber.parse(data, cursor)) {
            return false;
        }
        cursor += IpoUnderwriterMemberNumberField.BYTE_LENGTH;
        if (!lpOrder.parse(data, cursor)) {
            return false;
        }
        cursor += LpOrderField.BYTE_LENGTH;
        if (!lowLiquidity.parse(data, cursor)) {
            return false;
        }
        cursor += LowLiquidityField.BYTE_LENGTH;
        if (!abnormalRise.parse(data, cursor)) {
            return false;
        }
        cursor += AbnormalRiseField.BYTE_LENGTH;
        if (!upperLimitQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitQuantityField.BYTE_LENGTH;
        if (!investmentPrecautionIssue.parse(data, cursor)) {
            return false;
        }
        cursor += InvestmentPrecautionIssueField.BYTE_LENGTH;
        if (!preferredStocksWithLesserShares.parse(data, cursor)) {
            return false;
        }
        cursor += PreferredStocksWithLesserSharesField.BYTE_LENGTH;
        if (!spacMerger.parse(data, cursor)) {
            return false;
        }
        cursor += SpacMergerField.BYTE_LENGTH;
        if (!segmentTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += SegmentTypeCodeField.BYTE_LENGTH;
        if (!afterMarketPossibility.parse(data, cursor)) {
            return false;
        }
        cursor += AfterMarketPossibilityField.BYTE_LENGTH;
        if (!preMarketPossibility.parse(data, cursor)) {
            return false;
        }
        cursor += PreMarketPossibilityField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = totalNumberOfInstrumentsOfTheContract.encode(data, cursor);
        cursor = businessDate.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = abbreviatedIssueCode.encode(data, cursor);
        cursor = abbreviatedIssueName.encode(data, cursor);
        cursor = abbreviatedIssueNameInEn.encode(data, cursor);
        cursor = groupNumber.encode(data, cursor);
        cursor = marketOperationProductId.encode(data, cursor);
        cursor = securityGroupId.encode(data, cursor);
        cursor = discreteTimeTrading.encode(data, cursor);
        cursor = rightsTypeCode.encode(data, cursor);
        cursor = parValueTypeCode.encode(data, cursor);
        cursor = anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.encode(data, cursor);
        cursor = reevaluationReasonCode.encode(data, cursor);
        cursor = basePriceChange.encode(data, cursor);
        cursor = randomEndTriggerCode.encode(data, cursor);
        cursor = marketAlert.encode(data, cursor);
        cursor = marketAlertTypeCode.encode(data, cursor);
        cursor = koreaCorporateGovernanceStockPriceIndexKogi.encode(data, cursor);
        cursor = issueForAdministration.encode(data, cursor);
        cursor = unfaithfulDisclosure.encode(data, cursor);
        cursor = backDoorListing.encode(data, cursor);
        cursor = tradingHalt.encode(data, cursor);
        cursor = industryId.encode(data, cursor);
        cursor = smallMediumSizedBusiness.encode(data, cursor);
        cursor = sectionTypeCode.encode(data, cursor);
        cursor = investmentInstitutionTypeCode.encode(data, cursor);
        cursor = basePrice.encode(data, cursor);
        cursor = yesterdaysClosingPriceTypeCode.encode(data, cursor);
        cursor = yesterdaysClosingPrice.encode(data, cursor);
        cursor = yesterdaysAccumulatedTradingAmount.encode(data, cursor);
        cursor = yesterdaysAccumulatedTradingValue.encode(data, cursor);
        cursor = upperLimitPrice.encode(data, cursor);
        cursor = lowerLimitPrice.encode(data, cursor);
        cursor = substitutePriceOfSecurities.encode(data, cursor);
        cursor = parValue.encode(data, cursor);
        cursor = issuingPrice.encode(data, cursor);
        cursor = listingDate.encode(data, cursor);
        cursor = numberOfListedShares.encode(data, cursor);
        cursor = liquidationTrade.encode(data, cursor);
        cursor = theEstablishmentDate.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = exercisingPeriod.encode(data, cursor);
        cursor = expirationDateForRight.encode(data, cursor);
        cursor = exercisePriceOfElwOrBw.encode(data, cursor);
        cursor = capital.encode(data, cursor);
        cursor = creditOrderPossibillity.encode(data, cursor);
        cursor = limitOrderPermissionTypeCode.encode(data, cursor);
        cursor = marketPriceOrderPermissionTypeCode.encode(data, cursor);
        cursor = conditionedOrderPermissionTypeCode.encode(data, cursor);
        cursor = bestFavorableOrderPermissionTypeCode.encode(data, cursor);
        cursor = firstBestOrderPermissionTypeCode.encode(data, cursor);
        cursor = midPriceOrderPermissionTypeCode.encode(data, cursor);
        cursor = stopLimitPriceOrderPermissionTypeCode.encode(data, cursor);
        cursor = capitalIncreaseTypeCode.encode(data, cursor);
        cursor = otherStockTypeCode.encode(data, cursor);
        cursor = nationalStock.encode(data, cursor);
        cursor = appraisedPrice.encode(data, cursor);
        cursor = lowestOrderPrice.encode(data, cursor);
        cursor = highestOrderPrice.encode(data, cursor);
        cursor = unitOfVolumeInMainBoard.encode(data, cursor);
        cursor = lotSizeAfterHoursTrading.encode(data, cursor);
        cursor = reiTsTypeCode.encode(data, cursor);
        cursor = targetStockIsinCode.encode(data, cursor);
        cursor = currencyIsoCode.encode(data, cursor);
        cursor = countryCode.encode(data, cursor);
        cursor = marketMakingPossibility.encode(data, cursor);
        cursor = closingPriceTradingPossibilityInTheAfterHours.encode(data, cursor);
        cursor = closingPriceTradingInThePreOpeningMarket.encode(data, cursor);
        cursor = blockTradingInThePreOpeningMarket.encode(data, cursor);
        cursor = basketTradingInThePreOpeningMarket.encode(data, cursor);
        cursor = announcementOfEstimatedTradingPrice.encode(data, cursor);
        cursor = shortSelling.encode(data, cursor);
        cursor = etfTrackingDifference.encode(data, cursor);
        cursor = regs.encode(data, cursor);
        cursor = spac.encode(data, cursor);
        cursor = taxTypeCode.encode(data, cursor);
        cursor = appraisalRatioOfSubstitutePrice.encode(data, cursor);
        cursor = investmentCautionIssue.encode(data, cursor);
        cursor = delistingDate.encode(data, cursor);
        cursor = shortTermOverheatIssueTypeCode.encode(data, cursor);
        cursor = etfReplicationMethodsTypeCode.encode(data, cursor);
        cursor = expirationDate.encode(data, cursor);
        cursor = distributionTypeCode.encode(data, cursor);
        cursor = calculationOfRedemptionPriceStartDate.encode(data, cursor);
        cursor = calculationOfRedemptionPriceEndDate.encode(data, cursor);
        cursor = etpProductTypeCode.encode(data, cursor);
        cursor = indexCalculationInstitutionTypeCode.encode(data, cursor);
        cursor = indexMarketClassificationId.encode(data, cursor);
        cursor = indexSequenceNumber.encode(data, cursor);
        cursor = trackingIndexLeverageInverseTypeCode.encode(data, cursor);
        cursor = referenceIndexLeverageInverseTypeCode.encode(data, cursor);
        cursor = indexAssetClassificationId1.encode(data, cursor);
        cursor = indexAssetClassificationId2.encode(data, cursor);
        cursor = ipoUnderwriterMemberNumber.encode(data, cursor);
        cursor = lpOrder.encode(data, cursor);
        cursor = lowLiquidity.encode(data, cursor);
        cursor = abnormalRise.encode(data, cursor);
        cursor = upperLimitQuantity.encode(data, cursor);
        cursor = investmentPrecautionIssue.encode(data, cursor);
        cursor = preferredStocksWithLesserShares.encode(data, cursor);
        cursor = spacMerger.encode(data, cursor);
        cursor = segmentTypeCode.encode(data, cursor);
        cursor = afterMarketPossibility.encode(data, cursor);
        cursor = preMarketPossibility.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "TotalNumberOfInstrumentsOfTheContract" -> Optional.of(totalNumberOfInstrumentsOfTheContract);
            case "BusinessDate" -> Optional.of(businessDate);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "AbbreviatedIssueCode" -> Optional.of(abbreviatedIssueCode);
            case "AbbreviatedIssueName" -> Optional.of(abbreviatedIssueName);
            case "AbbreviatedIssueNameInEn" -> Optional.of(abbreviatedIssueNameInEn);
            case "GroupNumber" -> Optional.of(groupNumber);
            case "MarketOperationProductId" -> Optional.of(marketOperationProductId);
            case "SecurityGroupId" -> Optional.of(securityGroupId);
            case "DiscreteTimeTrading" -> Optional.of(discreteTimeTrading);
            case "RightsTypeCode" -> Optional.of(rightsTypeCode);
            case "ParValueTypeCode" -> Optional.of(parValueTypeCode);
            case "AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice" -> Optional.of(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice);
            case "ReevaluationReasonCode" -> Optional.of(reevaluationReasonCode);
            case "BasePriceChange" -> Optional.of(basePriceChange);
            case "RandomEndTriggerCode" -> Optional.of(randomEndTriggerCode);
            case "MarketAlert" -> Optional.of(marketAlert);
            case "MarketAlertTypeCode" -> Optional.of(marketAlertTypeCode);
            case "KoreaCorporateGovernanceStockPriceIndexKogi" -> Optional.of(koreaCorporateGovernanceStockPriceIndexKogi);
            case "IssueForAdministration" -> Optional.of(issueForAdministration);
            case "UnfaithfulDisclosure" -> Optional.of(unfaithfulDisclosure);
            case "BackDoorListing" -> Optional.of(backDoorListing);
            case "TradingHalt" -> Optional.of(tradingHalt);
            case "IndustryId" -> Optional.of(industryId);
            case "SmallMediumSizedBusiness" -> Optional.of(smallMediumSizedBusiness);
            case "SectionTypeCode" -> Optional.of(sectionTypeCode);
            case "InvestmentInstitutionTypeCode" -> Optional.of(investmentInstitutionTypeCode);
            case "BasePrice" -> Optional.of(basePrice);
            case "YesterdaysClosingPriceTypeCode" -> Optional.of(yesterdaysClosingPriceTypeCode);
            case "YesterdaysClosingPrice" -> Optional.of(yesterdaysClosingPrice);
            case "YesterdaysAccumulatedTradingAmount" -> Optional.of(yesterdaysAccumulatedTradingAmount);
            case "YesterdaysAccumulatedTradingValue" -> Optional.of(yesterdaysAccumulatedTradingValue);
            case "UpperLimitPrice" -> Optional.of(upperLimitPrice);
            case "LowerLimitPrice" -> Optional.of(lowerLimitPrice);
            case "SubstitutePriceOfSecurities" -> Optional.of(substitutePriceOfSecurities);
            case "ParValue" -> Optional.of(parValue);
            case "IssuingPrice" -> Optional.of(issuingPrice);
            case "ListingDate" -> Optional.of(listingDate);
            case "NumberOfListedShares" -> Optional.of(numberOfListedShares);
            case "LiquidationTrade" -> Optional.of(liquidationTrade);
            case "TheEstablishmentDate" -> Optional.of(theEstablishmentDate);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "ExercisingPeriod" -> Optional.of(exercisingPeriod);
            case "ExpirationDateForRight" -> Optional.of(expirationDateForRight);
            case "ExercisePriceOfElwOrBw" -> Optional.of(exercisePriceOfElwOrBw);
            case "Capital" -> Optional.of(capital);
            case "CreditOrderPossibillity" -> Optional.of(creditOrderPossibillity);
            case "LimitOrderPermissionTypeCode" -> Optional.of(limitOrderPermissionTypeCode);
            case "MarketPriceOrderPermissionTypeCode" -> Optional.of(marketPriceOrderPermissionTypeCode);
            case "ConditionedOrderPermissionTypeCode" -> Optional.of(conditionedOrderPermissionTypeCode);
            case "BestFavorableOrderPermissionTypeCode" -> Optional.of(bestFavorableOrderPermissionTypeCode);
            case "FirstBestOrderPermissionTypeCode" -> Optional.of(firstBestOrderPermissionTypeCode);
            case "MidPriceOrderPermissionTypeCode" -> Optional.of(midPriceOrderPermissionTypeCode);
            case "StopLimitPriceOrderPermissionTypeCode" -> Optional.of(stopLimitPriceOrderPermissionTypeCode);
            case "CapitalIncreaseTypeCode" -> Optional.of(capitalIncreaseTypeCode);
            case "OtherStockTypeCode" -> Optional.of(otherStockTypeCode);
            case "NationalStock" -> Optional.of(nationalStock);
            case "AppraisedPrice" -> Optional.of(appraisedPrice);
            case "LowestOrderPrice" -> Optional.of(lowestOrderPrice);
            case "HighestOrderPrice" -> Optional.of(highestOrderPrice);
            case "UnitOfVolumeInMainBoard" -> Optional.of(unitOfVolumeInMainBoard);
            case "LotSizeAfterHoursTrading" -> Optional.of(lotSizeAfterHoursTrading);
            case "ReiTsTypeCode" -> Optional.of(reiTsTypeCode);
            case "TargetStockIsinCode" -> Optional.of(targetStockIsinCode);
            case "CurrencyIsoCode" -> Optional.of(currencyIsoCode);
            case "CountryCode" -> Optional.of(countryCode);
            case "MarketMakingPossibility" -> Optional.of(marketMakingPossibility);
            case "ClosingPriceTradingPossibilityInTheAfterHours" -> Optional.of(closingPriceTradingPossibilityInTheAfterHours);
            case "ClosingPriceTradingInThePreOpeningMarket" -> Optional.of(closingPriceTradingInThePreOpeningMarket);
            case "BlockTradingInThePreOpeningMarket" -> Optional.of(blockTradingInThePreOpeningMarket);
            case "BasketTradingInThePreOpeningMarket" -> Optional.of(basketTradingInThePreOpeningMarket);
            case "AnnouncementOfEstimatedTradingPrice" -> Optional.of(announcementOfEstimatedTradingPrice);
            case "ShortSelling" -> Optional.of(shortSelling);
            case "EtfTrackingDifference" -> Optional.of(etfTrackingDifference);
            case "Regs" -> Optional.of(regs);
            case "Spac" -> Optional.of(spac);
            case "TaxTypeCode" -> Optional.of(taxTypeCode);
            case "AppraisalRatioOfSubstitutePrice" -> Optional.of(appraisalRatioOfSubstitutePrice);
            case "InvestmentCautionIssue" -> Optional.of(investmentCautionIssue);
            case "DelistingDate" -> Optional.of(delistingDate);
            case "ShortTermOverheatIssueTypeCode" -> Optional.of(shortTermOverheatIssueTypeCode);
            case "EtfReplicationMethodsTypeCode" -> Optional.of(etfReplicationMethodsTypeCode);
            case "ExpirationDate" -> Optional.of(expirationDate);
            case "DistributionTypeCode" -> Optional.of(distributionTypeCode);
            case "CalculationOfRedemptionPriceStartDate" -> Optional.of(calculationOfRedemptionPriceStartDate);
            case "CalculationOfRedemptionPriceEndDate" -> Optional.of(calculationOfRedemptionPriceEndDate);
            case "EtpProductTypeCode" -> Optional.of(etpProductTypeCode);
            case "IndexCalculationInstitutionTypeCode" -> Optional.of(indexCalculationInstitutionTypeCode);
            case "IndexMarketClassificationId" -> Optional.of(indexMarketClassificationId);
            case "IndexSequenceNumber" -> Optional.of(indexSequenceNumber);
            case "TrackingIndexLeverageInverseTypeCode" -> Optional.of(trackingIndexLeverageInverseTypeCode);
            case "ReferenceIndexLeverageInverseTypeCode" -> Optional.of(referenceIndexLeverageInverseTypeCode);
            case "IndexAssetClassificationId1" -> Optional.of(indexAssetClassificationId1);
            case "IndexAssetClassificationId2" -> Optional.of(indexAssetClassificationId2);
            case "IpoUnderwriterMemberNumber" -> Optional.of(ipoUnderwriterMemberNumber);
            case "LpOrder" -> Optional.of(lpOrder);
            case "LowLiquidity" -> Optional.of(lowLiquidity);
            case "AbnormalRise" -> Optional.of(abnormalRise);
            case "UpperLimitQuantity" -> Optional.of(upperLimitQuantity);
            case "InvestmentPrecautionIssue" -> Optional.of(investmentPrecautionIssue);
            case "PreferredStocksWithLesserShares" -> Optional.of(preferredStocksWithLesserShares);
            case "SpacMerger" -> Optional.of(spacMerger);
            case "SegmentTypeCode" -> Optional.of(segmentTypeCode);
            case "AfterMarketPossibility" -> Optional.of(afterMarketPossibility);
            case "PreMarketPossibility" -> Optional.of(preMarketPossibility);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesEquitiesBatchDataMessage message)) {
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
        if (!(other instanceof SecuritiesEquitiesBatchDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
