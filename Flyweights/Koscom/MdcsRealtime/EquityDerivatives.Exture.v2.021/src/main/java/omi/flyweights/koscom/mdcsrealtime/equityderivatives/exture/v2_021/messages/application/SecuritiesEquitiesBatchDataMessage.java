package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.AbnormalRise;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.AfterMarketPossibility;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.AnnouncementOfEstimatedTradingPrice;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.BackDoorListing;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.BasePriceChange;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.BasketTradingInThePreOpeningMarket;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.BlockTradingInThePreOpeningMarket;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.ClosingPriceTradingInThePreOpeningMarket;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.ClosingPriceTradingPossibilityInTheAfterHours;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.CreditOrderPossibillity;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.DiscreteTimeTrading;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EtfReplicationMethodsTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EtpProductTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.InvestmentCautionIssue;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.InvestmentInstitutionTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.InvestmentPrecautionIssue;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.IssueForAdministration;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.KoreaCorporateGovernanceStockPriceIndexKogi;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.LiquidationTrade;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.LowLiquidity;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.LpOrder;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.MarketAlert;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.MarketMakingPossibility;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.NationalStock;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.OtherStockTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.PreMarketPossibility;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.PreferredStocksWithLesserShares;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.RandomEndTriggerCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Regs;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.ReiTsTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.SectionTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.SegmentTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.ShortSelling;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.ShortTermOverheatIssueTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.SmallMediumSizedBusiness;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Spac;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.SpacMerger;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.TaxTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.TradingHalt;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.UnfaithfulDisclosure;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.YesterdaysClosingPriceTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesEquitiesBatchDataMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Equities Batch Data. Comprehensive per-issue reference data dumped at start-of-day for KOSPI/KOSDAQ/KONEX equities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesEquitiesBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Equities Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 627;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #totalNumberOfInstrumentsOfTheContract()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET = 8;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 14;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 22;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 34;

    /**
     * Where {@link #abbreviatedIssueCode()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_CODE_OFFSET = 40;

    /**
     * Where {@link #abbreviatedIssueName()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_OFFSET = 49;

    /**
     * Where {@link #abbreviatedIssueNameInEn()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_IN_EN_OFFSET = 89;

    /**
     * Where {@link #groupNumber()} starts, from the message's start.
     */
    public static final int GROUP_NUMBER_OFFSET = 129;

    /**
     * Where {@link #marketOperationProductId()} starts, from the message's start.
     */
    public static final int MARKET_OPERATION_PRODUCT_ID_OFFSET = 134;

    /**
     * Where {@link #securityGroupId()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_ID_OFFSET = 137;

    /**
     * Where {@link #discreteTimeTrading()} starts, from the message's start.
     */
    public static final int DISCRETE_TIME_TRADING_OFFSET = 139;

    /**
     * Where {@link #rightsTypeCode()} starts, from the message's start.
     */
    public static final int RIGHTS_TYPE_CODE_OFFSET = 140;

    /**
     * Where {@link #parValueTypeCode()} starts, from the message's start.
     */
    public static final int PAR_VALUE_TYPE_CODE_OFFSET = 142;

    /**
     * Where {@link #anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice()} starts, from the message's start.
     */
    public static final int AN_ISSUE_OF_WHICH_BASE_PRICE_IS_SETTLED_WITH_A_TODAYS_SINGLE_PRICE_OFFSET = 144;

    /**
     * Where {@link #reevaluationReasonCode()} starts, from the message's start.
     */
    public static final int REEVALUATION_REASON_CODE_OFFSET = 145;

    /**
     * Where {@link #basePriceChange()} starts, from the message's start.
     */
    public static final int BASE_PRICE_CHANGE_OFFSET = 147;

    /**
     * Where {@link #randomEndTriggerCode()} starts, from the message's start.
     */
    public static final int RANDOM_END_TRIGGER_CODE_OFFSET = 148;

    /**
     * Where {@link #marketAlert()} starts, from the message's start.
     */
    public static final int MARKET_ALERT_OFFSET = 149;

    /**
     * Where {@link #marketAlertTypeCode()} starts, from the message's start.
     */
    public static final int MARKET_ALERT_TYPE_CODE_OFFSET = 150;

    /**
     * Where {@link #koreaCorporateGovernanceStockPriceIndexKogi()} starts, from the message's start.
     */
    public static final int KOREA_CORPORATE_GOVERNANCE_STOCK_PRICE_INDEX_KOGI_OFFSET = 152;

    /**
     * Where {@link #issueForAdministration()} starts, from the message's start.
     */
    public static final int ISSUE_FOR_ADMINISTRATION_OFFSET = 153;

    /**
     * Where {@link #unfaithfulDisclosure()} starts, from the message's start.
     */
    public static final int UNFAITHFUL_DISCLOSURE_OFFSET = 154;

    /**
     * Where {@link #backDoorListing()} starts, from the message's start.
     */
    public static final int BACK_DOOR_LISTING_OFFSET = 155;

    /**
     * Where {@link #tradingHalt()} starts, from the message's start.
     */
    public static final int TRADING_HALT_OFFSET = 156;

    /**
     * Where {@link #industryId()} starts, from the message's start.
     */
    public static final int INDUSTRY_ID_OFFSET = 157;

    /**
     * Where {@link #smallMediumSizedBusiness()} starts, from the message's start.
     */
    public static final int SMALL_MEDIUM_SIZED_BUSINESS_OFFSET = 167;

    /**
     * Where {@link #sectionTypeCode()} starts, from the message's start.
     */
    public static final int SECTION_TYPE_CODE_OFFSET = 168;

    /**
     * Where {@link #investmentInstitutionTypeCode()} starts, from the message's start.
     */
    public static final int INVESTMENT_INSTITUTION_TYPE_CODE_OFFSET = 169;

    /**
     * Where {@link #basePrice()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OFFSET = 170;

    /**
     * Where {@link #yesterdaysClosingPriceTypeCode()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_TYPE_CODE_OFFSET = 181;

    /**
     * Where {@link #yesterdaysClosingPrice()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_OFFSET = 182;

    /**
     * Where {@link #yesterdaysAccumulatedTradingAmount()} starts, from the message's start.
     */
    public static final int YESTERDAYS_ACCUMULATED_TRADING_AMOUNT_OFFSET = 193;

    /**
     * Where {@link #yesterdaysAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int YESTERDAYS_ACCUMULATED_TRADING_VALUE_OFFSET = 205;

    /**
     * The decimal places of {@link #yesterdaysAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int YESTERDAYS_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #upperLimitPrice()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_PRICE_OFFSET = 227;

    /**
     * Where {@link #lowerLimitPrice()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_PRICE_OFFSET = 238;

    /**
     * Where {@link #substitutePriceOfSecurities()} starts, from the message's start.
     */
    public static final int SUBSTITUTE_PRICE_OF_SECURITIES_OFFSET = 249;

    /**
     * Where {@link #parValue()} starts, from the message's start.
     */
    public static final int PAR_VALUE_OFFSET = 260;

    /**
     * The decimal places of {@link #parValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PAR_VALUE_DECIMALS = 3;

    /**
     * Where {@link #issuingPrice()} starts, from the message's start.
     */
    public static final int ISSUING_PRICE_OFFSET = 271;

    /**
     * Where {@link #listingDate()} starts, from the message's start.
     */
    public static final int LISTING_DATE_OFFSET = 282;

    /**
     * Where {@link #numberOfListedShares()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LISTED_SHARES_OFFSET = 290;

    /**
     * Where {@link #liquidationTrade()} starts, from the message's start.
     */
    public static final int LIQUIDATION_TRADE_OFFSET = 306;

    /**
     * Where {@link #theEstablishmentDate()} starts, from the message's start.
     */
    public static final int THE_ESTABLISHMENT_DATE_OFFSET = 307;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 315;

    /**
     * Where {@link #exercisingPeriod()} starts, from the message's start.
     */
    public static final int EXERCISING_PERIOD_OFFSET = 323;

    /**
     * Where {@link #expirationDateForRight()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_FOR_RIGHT_OFFSET = 331;

    /**
     * Where {@link #exercisePriceOfElwOrBw()} starts, from the message's start.
     */
    public static final int EXERCISE_PRICE_OF_ELW_OR_BW_OFFSET = 339;

    /**
     * The decimal places of {@link #exercisePriceOfElwOrBw()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_PRICE_OF_ELW_OR_BW_DECIMALS = 3;

    /**
     * Where {@link #capital()} starts, from the message's start.
     */
    public static final int CAPITAL_OFFSET = 352;

    /**
     * The decimal places of {@link #capital()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CAPITAL_DECIMALS = 3;

    /**
     * Where {@link #creditOrderPossibillity()} starts, from the message's start.
     */
    public static final int CREDIT_ORDER_POSSIBILLITY_OFFSET = 374;

    /**
     * Where {@link #limitOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_PERMISSION_TYPE_CODE_OFFSET = 375;

    /**
     * Where {@link #marketPriceOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int MARKET_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET = 380;

    /**
     * Where {@link #conditionedOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int CONDITIONED_ORDER_PERMISSION_TYPE_CODE_OFFSET = 385;

    /**
     * Where {@link #bestFavorableOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int BEST_FAVORABLE_ORDER_PERMISSION_TYPE_CODE_OFFSET = 390;

    /**
     * Where {@link #firstBestOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int FIRST_BEST_ORDER_PERMISSION_TYPE_CODE_OFFSET = 395;

    /**
     * Where {@link #midPriceOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int MID_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET = 400;

    /**
     * Where {@link #stopLimitPriceOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int STOP_LIMIT_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET = 405;

    /**
     * Where {@link #capitalIncreaseTypeCode()} starts, from the message's start.
     */
    public static final int CAPITAL_INCREASE_TYPE_CODE_OFFSET = 410;

    /**
     * Where {@link #otherStockTypeCode()} starts, from the message's start.
     */
    public static final int OTHER_STOCK_TYPE_CODE_OFFSET = 412;

    /**
     * Where {@link #nationalStock()} starts, from the message's start.
     */
    public static final int NATIONAL_STOCK_OFFSET = 413;

    /**
     * Where {@link #appraisedPrice()} starts, from the message's start.
     */
    public static final int APPRAISED_PRICE_OFFSET = 414;

    /**
     * Where {@link #lowestOrderPrice()} starts, from the message's start.
     */
    public static final int LOWEST_ORDER_PRICE_OFFSET = 425;

    /**
     * Where {@link #highestOrderPrice()} starts, from the message's start.
     */
    public static final int HIGHEST_ORDER_PRICE_OFFSET = 436;

    /**
     * Where {@link #unitOfVolumeInMainBoard()} starts, from the message's start.
     */
    public static final int UNIT_OF_VOLUME_IN_MAIN_BOARD_OFFSET = 447;

    /**
     * Where {@link #lotSizeAfterHoursTrading()} starts, from the message's start.
     */
    public static final int LOT_SIZE_AFTER_HOURS_TRADING_OFFSET = 458;

    /**
     * Where {@link #reiTsTypeCode()} starts, from the message's start.
     */
    public static final int REI_TS_TYPE_CODE_OFFSET = 469;

    /**
     * Where {@link #targetStockIsinCode()} starts, from the message's start.
     */
    public static final int TARGET_STOCK_ISIN_CODE_OFFSET = 470;

    /**
     * Where {@link #currencyIsoCode()} starts, from the message's start.
     */
    public static final int CURRENCY_ISO_CODE_OFFSET = 482;

    /**
     * Where {@link #countryCode()} starts, from the message's start.
     */
    public static final int COUNTRY_CODE_OFFSET = 485;

    /**
     * Where {@link #marketMakingPossibility()} starts, from the message's start.
     */
    public static final int MARKET_MAKING_POSSIBILITY_OFFSET = 488;

    /**
     * Where {@link #closingPriceTradingPossibilityInTheAfterHours()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_TRADING_POSSIBILITY_IN_THE_AFTER_HOURS_OFFSET = 489;

    /**
     * Where {@link #closingPriceTradingInThePreOpeningMarket()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET = 490;

    /**
     * Where {@link #blockTradingInThePreOpeningMarket()} starts, from the message's start.
     */
    public static final int BLOCK_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET = 491;

    /**
     * Where {@link #basketTradingInThePreOpeningMarket()} starts, from the message's start.
     */
    public static final int BASKET_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET = 492;

    /**
     * Where {@link #announcementOfEstimatedTradingPrice()} starts, from the message's start.
     */
    public static final int ANNOUNCEMENT_OF_ESTIMATED_TRADING_PRICE_OFFSET = 493;

    /**
     * Where {@link #shortSelling()} starts, from the message's start.
     */
    public static final int SHORT_SELLING_OFFSET = 494;

    /**
     * Where {@link #etfTrackingDifference()} starts, from the message's start.
     */
    public static final int ETF_TRACKING_DIFFERENCE_OFFSET = 495;

    /**
     * The decimal places of {@link #etfTrackingDifference()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ETF_TRACKING_DIFFERENCE_DECIMALS = 6;

    /**
     * Where {@link #regs()} starts, from the message's start.
     */
    public static final int REGS_OFFSET = 508;

    /**
     * Where {@link #spac()} starts, from the message's start.
     */
    public static final int SPAC_OFFSET = 509;

    /**
     * Where {@link #taxTypeCode()} starts, from the message's start.
     */
    public static final int TAX_TYPE_CODE_OFFSET = 510;

    /**
     * Where {@link #appraisalRatioOfSubstitutePrice()} starts, from the message's start.
     */
    public static final int APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_OFFSET = 511;

    /**
     * The decimal places of {@link #appraisalRatioOfSubstitutePrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #investmentCautionIssue()} starts, from the message's start.
     */
    public static final int INVESTMENT_CAUTION_ISSUE_OFFSET = 524;

    /**
     * Where {@link #delistingDate()} starts, from the message's start.
     */
    public static final int DELISTING_DATE_OFFSET = 525;

    /**
     * Where {@link #shortTermOverheatIssueTypeCode()} starts, from the message's start.
     */
    public static final int SHORT_TERM_OVERHEAT_ISSUE_TYPE_CODE_OFFSET = 533;

    /**
     * Where {@link #etfReplicationMethodsTypeCode()} starts, from the message's start.
     */
    public static final int ETF_REPLICATION_METHODS_TYPE_CODE_OFFSET = 534;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 535;

    /**
     * Where {@link #distributionTypeCode()} starts, from the message's start.
     */
    public static final int DISTRIBUTION_TYPE_CODE_OFFSET = 543;

    /**
     * Where {@link #calculationOfRedemptionPriceStartDate()} starts, from the message's start.
     */
    public static final int CALCULATION_OF_REDEMPTION_PRICE_START_DATE_OFFSET = 545;

    /**
     * Where {@link #calculationOfRedemptionPriceEndDate()} starts, from the message's start.
     */
    public static final int CALCULATION_OF_REDEMPTION_PRICE_END_DATE_OFFSET = 553;

    /**
     * Where {@link #etpProductTypeCode()} starts, from the message's start.
     */
    public static final int ETP_PRODUCT_TYPE_CODE_OFFSET = 561;

    /**
     * Where {@link #indexCalculationInstitutionTypeCode()} starts, from the message's start.
     */
    public static final int INDEX_CALCULATION_INSTITUTION_TYPE_CODE_OFFSET = 562;

    /**
     * Where {@link #indexMarketClassificationId()} starts, from the message's start.
     */
    public static final int INDEX_MARKET_CLASSIFICATION_ID_OFFSET = 564;

    /**
     * Where {@link #indexSequenceNumber()} starts, from the message's start.
     */
    public static final int INDEX_SEQUENCE_NUMBER_OFFSET = 570;

    /**
     * Where {@link #trackingIndexLeverageInverseTypeCode()} starts, from the message's start.
     */
    public static final int TRACKING_INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET = 573;

    /**
     * Where {@link #referenceIndexLeverageInverseTypeCode()} starts, from the message's start.
     */
    public static final int REFERENCE_INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET = 575;

    /**
     * Where {@link #indexAssetClassificationId1()} starts, from the message's start.
     */
    public static final int INDEX_ASSET_CLASSIFICATION_ID_1_OFFSET = 577;

    /**
     * Where {@link #indexAssetClassificationId2()} starts, from the message's start.
     */
    public static final int INDEX_ASSET_CLASSIFICATION_ID_2_OFFSET = 583;

    /**
     * Where {@link #ipoUnderwriterMemberNumber()} starts, from the message's start.
     */
    public static final int IPO_UNDERWRITER_MEMBER_NUMBER_OFFSET = 589;

    /**
     * Where {@link #lpOrder()} starts, from the message's start.
     */
    public static final int LP_ORDER_OFFSET = 594;

    /**
     * Where {@link #lowLiquidity()} starts, from the message's start.
     */
    public static final int LOW_LIQUIDITY_OFFSET = 595;

    /**
     * Where {@link #abnormalRise()} starts, from the message's start.
     */
    public static final int ABNORMAL_RISE_OFFSET = 596;

    /**
     * Where {@link #upperLimitQuantity()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_QUANTITY_OFFSET = 597;

    /**
     * The decimal places of {@link #upperLimitQuantity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UPPER_LIMIT_QUANTITY_DECIMALS = 3;

    /**
     * Where {@link #investmentPrecautionIssue()} starts, from the message's start.
     */
    public static final int INVESTMENT_PRECAUTION_ISSUE_OFFSET = 620;

    /**
     * Where {@link #preferredStocksWithLesserShares()} starts, from the message's start.
     */
    public static final int PREFERRED_STOCKS_WITH_LESSER_SHARES_OFFSET = 621;

    /**
     * Where {@link #spacMerger()} starts, from the message's start.
     */
    public static final int SPAC_MERGER_OFFSET = 622;

    /**
     * Where {@link #segmentTypeCode()} starts, from the message's start.
     */
    public static final int SEGMENT_TYPE_CODE_OFFSET = 623;

    /**
     * Where {@link #afterMarketPossibility()} starts, from the message's start.
     */
    public static final int AFTER_MARKET_POSSIBILITY_OFFSET = 624;

    /**
     * Where {@link #preMarketPossibility()} starts, from the message's start.
     */
    public static final int PRE_MARKET_POSSIBILITY_OFFSET = 625;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 626;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView abbreviatedIssueCodeView = new TextView(9, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameInEnView = new TextView(40, (byte) ' ', false, true);

    private final TextView groupNumberView = new TextView(5, (byte) ' ', false, true);

    private final TextView marketOperationProductIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView securityGroupIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView rightsTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView parValueTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView reevaluationReasonCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketAlertTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView industryIdView = new TextView(10, (byte) ' ', false, true);

    private final TextView basePriceView = new TextView(11, (byte) '0', true, false);

    private final TextView yesterdaysClosingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView upperLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView lowerLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView substitutePriceOfSecuritiesView = new TextView(11, (byte) '0', true, false);

    private final TextView issuingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView capitalIncreaseTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView appraisedPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView lowestOrderPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView highestOrderPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView targetStockIsinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView currencyIsoCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView countryCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView distributionTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView indexCalculationInstitutionTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView indexMarketClassificationIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView indexSequenceNumberView = new TextView(3, (byte) ' ', false, true);

    private final TextView trackingIndexLeverageInverseTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView referenceIndexLeverageInverseTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView indexAssetClassificationId1View = new TextView(6, (byte) ' ', false, true);

    private final TextView indexAssetClassificationId2View = new TextView(6, (byte) ' ', false, true);

    private final TextView ipoUnderwriterMemberNumberView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesEquitiesBatchDataMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * - Total number of instruments per each Information Category.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfInstrumentsOfTheContract() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET, 6);
    }

    /**
     * Business Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long businessDate() {
        return Codec.getClock(buffer, offset + BUSINESS_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * Abbreviated Issue Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueCode() {
        return abbreviatedIssueCodeView.wrap(buffer, offset + ABBREVIATED_ISSUE_CODE_OFFSET);
    }

    /**
     * Abbreviated issue Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueName() {
        return abbreviatedIssueNameView.wrap(buffer, offset + ABBREVIATED_ISSUE_NAME_OFFSET);
    }

    /**
     * Abbreviated issue Name in EN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueNameInEn() {
        return abbreviatedIssueNameInEnView.wrap(buffer, offset + ABBREVIATED_ISSUE_NAME_IN_EN_OFFSET);
    }

    /**
     * Group Number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView groupNumber() {
        return groupNumberView.wrap(buffer, offset + GROUP_NUMBER_OFFSET);
    }

    /**
     * Group Number.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + GROUP_NUMBER_OFFSET);
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketOperationProductId() {
        return marketOperationProductIdView.wrap(buffer, offset + MARKET_OPERATION_PRODUCT_ID_OFFSET);
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketOperationProductIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_OPERATION_PRODUCT_ID_OFFSET);
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroupId() {
        return securityGroupIdView.wrap(buffer, offset + SECURITY_GROUP_ID_OFFSET);
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupIdRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Y/N to discrete-time trading. (Eligibility for periodic discrete-time trading execution).
     *
     * @return the value, or null when the protocol declares none for {@link #discreteTimeTradingRaw()}
     */
    public DiscreteTimeTrading discreteTimeTrading() {
        return DiscreteTimeTrading.get(discreteTimeTradingRaw());
    }

    /**
     * Y/N to discrete-time trading. (Eligibility for periodic discrete-time trading execution).
     *
     * @return the value as it was sent
     */
    public char discreteTimeTradingRaw() {
        return (char) (buffer.getByte(offset + DISCRETE_TIME_TRADING_OFFSET) & 0xFF);
    }

    /**
     * Rights Type Code (spot) is the same as adjustment code (derivatives) 00: N/A 01: Ex-rights 02: Ex-dividends 03: Ex-distribution 04: Ex-rights and Ex-dividends 05: Interim(quarterly) ex-dividend 06: In.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rightsTypeCode() {
        return rightsTypeCodeView.wrap(buffer, offset + RIGHTS_TYPE_CODE_OFFSET);
    }

    /**
     * Rights Type Code (spot) is the same as adjustment code (derivatives) 00: N/A 01: Ex-rights 02: Ex-dividends 03: Ex-distribution 04: Ex-rights and Ex-dividends 05: Interim(quarterly) ex-dividend 06: In.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rightsTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + RIGHTS_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * 00: N/A 01: Split at par value 02: Consolidation at par value 03: Stock split 04: Reverse stock split 99: Others.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView parValueTypeCode() {
        return parValueTypeCodeView.wrap(buffer, offset + PAR_VALUE_TYPE_CODE_OFFSET);
    }

    /**
     * 00: N/A 01: Split at par value 02: Consolidation at par value 03: Stock split 04: Reverse stock split 99: Others.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long parValueTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PAR_VALUE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Y/N to an Issue of which base price is settled with a today's single price.
     *
     * @return the value, or null when the protocol declares none for {@link #anIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw()}
     */
    public AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice() {
        return AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.get(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw());
    }

    /**
     * Y/N to an Issue of which base price is settled with a today's single price.
     *
     * @return the value as it was sent
     */
    public char anIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw() {
        return (char) (buffer.getByte(offset + AN_ISSUE_OF_WHICH_BASE_PRICE_IS_SETTLED_WITH_A_TODAYS_SINGLE_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Re-evaluation Reason Code 00: N/A 01: Split-off 02: Reduction of capital 03: Long term-Business stop 04: Excessive dividends 05: Large-scale dividends 06: Split-merger 07: Consolidation or Split-up of.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reevaluationReasonCode() {
        return reevaluationReasonCodeView.wrap(buffer, offset + REEVALUATION_REASON_CODE_OFFSET);
    }

    /**
     * Re-evaluation Reason Code 00: N/A 01: Split-off 02: Reduction of capital 03: Long term-Business stop 04: Excessive dividends 05: Large-scale dividends 06: Split-merger 07: Consolidation or Split-up of.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reevaluationReasonCodeRaw() {
        return (Codec.getShortBE(buffer, offset + REEVALUATION_REASON_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Y/N to change of base price due to par-value change or increase of capital.
     *
     * @return the value, or null when the protocol declares none for {@link #basePriceChangeRaw()}
     */
    public BasePriceChange basePriceChange() {
        return BasePriceChange.get(basePriceChangeRaw());
    }

    /**
     * Y/N to change of base price due to par-value change or increase of capital.
     *
     * @return the value as it was sent
     */
    public char basePriceChangeRaw() {
        return (char) (buffer.getByte(offset + BASE_PRICE_CHANGE_OFFSET) & 0xFF);
    }

    /**
     * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
     *
     * @return the value, or null when the protocol declares none for {@link #randomEndTriggerCodeRaw()}
     */
    public RandomEndTriggerCode randomEndTriggerCode() {
        return RandomEndTriggerCode.get(randomEndTriggerCodeRaw());
    }

    /**
     * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
     *
     * @return the value as it was sent
     */
    public char randomEndTriggerCodeRaw() {
        return (char) (buffer.getByte(offset + RANDOM_END_TRIGGER_CODE_OFFSET) & 0xFF);
    }

    /**
     * Market Alert.
     *
     * @return the value, or null when the protocol declares none for {@link #marketAlertRaw()}
     */
    public MarketAlert marketAlert() {
        return MarketAlert.get(marketAlertRaw());
    }

    /**
     * Market Alert.
     *
     * @return the value as it was sent
     */
    public char marketAlertRaw() {
        return (char) (buffer.getByte(offset + MARKET_ALERT_OFFSET) & 0xFF);
    }

    /**
     * Market Alert_Type Code 00: N/A (None of items chosen for those may notified market warning) 01: Investment Warning 02: Investment Alert 03: Investment Danger.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketAlertTypeCode() {
        return marketAlertTypeCodeView.wrap(buffer, offset + MARKET_ALERT_TYPE_CODE_OFFSET);
    }

    /**
     * Market Alert_Type Code 00: N/A (None of items chosen for those may notified market warning) 01: Investment Warning 02: Investment Alert 03: Investment Danger.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketAlertTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + MARKET_ALERT_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Y/N to whether an issuer has a good governance (only for KOSDAQ).
     *
     * @return the value, or null when the protocol declares none for {@link #koreaCorporateGovernanceStockPriceIndexKogiRaw()}
     */
    public KoreaCorporateGovernanceStockPriceIndexKogi koreaCorporateGovernanceStockPriceIndexKogi() {
        return KoreaCorporateGovernanceStockPriceIndexKogi.get(koreaCorporateGovernanceStockPriceIndexKogiRaw());
    }

    /**
     * Y/N to whether an issuer has a good governance (only for KOSDAQ).
     *
     * @return the value as it was sent
     */
    public char koreaCorporateGovernanceStockPriceIndexKogiRaw() {
        return (char) (buffer.getByte(offset + KOREA_CORPORATE_GOVERNANCE_STOCK_PRICE_INDEX_KOGI_OFFSET) & 0xFF);
    }

    /**
     * Issue for Administration.
     *
     * @return the value, or null when the protocol declares none for {@link #issueForAdministrationRaw()}
     */
    public IssueForAdministration issueForAdministration() {
        return IssueForAdministration.get(issueForAdministrationRaw());
    }

    /**
     * Issue for Administration.
     *
     * @return the value as it was sent
     */
    public char issueForAdministrationRaw() {
        return (char) (buffer.getByte(offset + ISSUE_FOR_ADMINISTRATION_OFFSET) & 0xFF);
    }

    /**
     * Y/N to Unfaithful Disclosure.
     *
     * @return the value, or null when the protocol declares none for {@link #unfaithfulDisclosureRaw()}
     */
    public UnfaithfulDisclosure unfaithfulDisclosure() {
        return UnfaithfulDisclosure.get(unfaithfulDisclosureRaw());
    }

    /**
     * Y/N to Unfaithful Disclosure.
     *
     * @return the value as it was sent
     */
    public char unfaithfulDisclosureRaw() {
        return (char) (buffer.getByte(offset + UNFAITHFUL_DISCLOSURE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to Back-door Listing.
     *
     * @return the value, or null when the protocol declares none for {@link #backDoorListingRaw()}
     */
    public BackDoorListing backDoorListing() {
        return BackDoorListing.get(backDoorListingRaw());
    }

    /**
     * Y/N to Back-door Listing.
     *
     * @return the value as it was sent
     */
    public char backDoorListingRaw() {
        return (char) (buffer.getByte(offset + BACK_DOOR_LISTING_OFFSET) & 0xFF);
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingHaltRaw()}
     */
    public TradingHalt tradingHalt() {
        return TradingHalt.get(tradingHaltRaw());
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the value as it was sent
     */
    public char tradingHaltRaw() {
        return (char) (buffer.getByte(offset + TRADING_HALT_OFFSET) & 0xFF);
    }

    /**
     * Industry ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView industryId() {
        return industryIdView.wrap(buffer, offset + INDUSTRY_ID_OFFSET);
    }

    /**
     * Small &amp; Medium Sized Business (only for KOSDAQ).
     *
     * @return the value, or null when the protocol declares none for {@link #smallMediumSizedBusinessRaw()}
     */
    public SmallMediumSizedBusiness smallMediumSizedBusiness() {
        return SmallMediumSizedBusiness.get(smallMediumSizedBusinessRaw());
    }

    /**
     * Small &amp; Medium Sized Business (only for KOSDAQ).
     *
     * @return the value as it was sent
     */
    public char smallMediumSizedBusinessRaw() {
        return (char) (buffer.getByte(offset + SMALL_MEDIUM_SIZED_BUSINESS_OFFSET) & 0xFF);
    }

    /**
     * 1: KOSDAQ Prime 2: KOSDAQ Venture 3: KOSDAQ Standard 4: KOSDAQ Growth A: Foreign Company(No Section Type) B: Investment Company(No Section Type) C: SPAC(No Section Type) D: ETF(No Section Type) E: Adm.
     *
     * @return the value, or null when the protocol declares none for {@link #sectionTypeCodeRaw()}
     */
    public SectionTypeCode sectionTypeCode() {
        return SectionTypeCode.get(sectionTypeCodeRaw());
    }

    /**
     * 1: KOSDAQ Prime 2: KOSDAQ Venture 3: KOSDAQ Standard 4: KOSDAQ Growth A: Foreign Company(No Section Type) B: Investment Company(No Section Type) C: SPAC(No Section Type) D: ETF(No Section Type) E: Adm.
     *
     * @return the value as it was sent
     */
    public char sectionTypeCodeRaw() {
        return (char) (buffer.getByte(offset + SECTION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * "0":N/A, "1": stock overhead investment org. "2": derivative overhead investment org. "3": real-estate overhead investment org. "4": spot goods overhead investment org. "5": short-term financial overh.
     *
     * @return the value, or null when the protocol declares none for {@link #investmentInstitutionTypeCodeRaw()}
     */
    public InvestmentInstitutionTypeCode investmentInstitutionTypeCode() {
        return InvestmentInstitutionTypeCode.get(investmentInstitutionTypeCodeRaw());
    }

    /**
     * "0":N/A, "1": stock overhead investment org. "2": derivative overhead investment org. "3": real-estate overhead investment org. "4": spot goods overhead investment org. "5": short-term financial overh.
     *
     * @return the value as it was sent
     */
    public char investmentInstitutionTypeCodeRaw() {
        return (char) (buffer.getByte(offset + INVESTMENT_INSTITUTION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basePrice() {
        return basePriceView.wrap(buffer, offset + BASE_PRICE_OFFSET);
    }

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the value, or null when the protocol declares none for {@link #yesterdaysClosingPriceTypeCodeRaw()}
     */
    public YesterdaysClosingPriceTypeCode yesterdaysClosingPriceTypeCode() {
        return YesterdaysClosingPriceTypeCode.get(yesterdaysClosingPriceTypeCodeRaw());
    }

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the value as it was sent
     */
    public char yesterdaysClosingPriceTypeCodeRaw() {
        return (char) (buffer.getByte(offset + YESTERDAYS_CLOSING_PRICE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Yesterday's Closing Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView yesterdaysClosingPrice() {
        return yesterdaysClosingPriceView.wrap(buffer, offset + YESTERDAYS_CLOSING_PRICE_OFFSET);
    }

    /**
     * Yesterday's Accumulated Trading Amount.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long yesterdaysAccumulatedTradingAmount() {
        return Codec.getDigits(buffer, offset + YESTERDAYS_ACCUMULATED_TRADING_AMOUNT_OFFSET, 12);
    }

    /**
     * Yesterday's Accumulated Trading Value.
     *
     * @return the raw integer, the value times ten to the power of YESTERDAYS_ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long yesterdaysAccumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + YESTERDAYS_ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * A price adding up the price limit to the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperLimitPrice() {
        return upperLimitPriceView.wrap(buffer, offset + UPPER_LIMIT_PRICE_OFFSET);
    }

    /**
     * A price subtracting the price limit from the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerLimitPrice() {
        return lowerLimitPriceView.wrap(buffer, offset + LOWER_LIMIT_PRICE_OFFSET);
    }

    /**
     * Substitute price of securities as a consignment guarantee money.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView substitutePriceOfSecurities() {
        return substitutePriceOfSecuritiesView.wrap(buffer, offset + SUBSTITUTE_PRICE_OF_SECURITIES_OFFSET);
    }

    /**
     * Par Value.
     *
     * @return the raw integer, the value times ten to the power of PAR_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long parValue() {
        return Codec.getTextDecimal(buffer, offset + PAR_VALUE_OFFSET, 11, 3, true);
    }

    /**
     * Issuing price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuingPrice() {
        return issuingPriceView.wrap(buffer, offset + ISSUING_PRICE_OFFSET);
    }

    /**
     * Listing Date of derivatives(CLASS) or issues.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long listingDate() {
        return Codec.getClock(buffer, offset + LISTING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Number of listed shares.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfListedShares() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LISTED_SHARES_OFFSET, 16);
    }

    /**
     * Liquidation Trade.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidationTradeRaw()}
     */
    public LiquidationTrade liquidationTrade() {
        return LiquidationTrade.get(liquidationTradeRaw());
    }

    /**
     * Liquidation Trade.
     *
     * @return the value as it was sent
     */
    public char liquidationTradeRaw() {
        return (char) (buffer.getByte(offset + LIQUIDATION_TRADE_OFFSET) & 0xFF);
    }

    /**
     * The establishment date of an investment company, REITs, the ship investment corporation.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long theEstablishmentDate() {
        return Codec.getClock(buffer, offset + THE_ESTABLISHMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Maturity date of Mutual Fund, REITs, Shipbuilding Company.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDate() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Exercising Period.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long exercisingPeriod() {
        return Codec.getClock(buffer, offset + EXERCISING_PERIOD_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Expiration Date for Right.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expirationDateForRight() {
        return Codec.getClock(buffer, offset + EXPIRATION_DATE_FOR_RIGHT_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Exercise Price of ELW or BW.
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_PRICE_OF_ELW_OR_BW_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long exercisePriceOfElwOrBw() {
        return Codec.getTextDecimal(buffer, offset + EXERCISE_PRICE_OF_ELW_OR_BW_OFFSET, 13, 3, true);
    }

    /**
     * Capital.
     *
     * @return the raw integer, the value times ten to the power of CAPITAL_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long capital() {
        return Codec.getTextDecimal(buffer, offset + CAPITAL_OFFSET, 22, 3, true);
    }

    /**
     * Y/N to Credit Order Possibillity.
     *
     * @return the value, or null when the protocol declares none for {@link #creditOrderPossibillityRaw()}
     */
    public CreditOrderPossibillity creditOrderPossibillity() {
        return CreditOrderPossibillity.get(creditOrderPossibillityRaw());
    }

    /**
     * Y/N to Credit Order Possibillity.
     *
     * @return the value as it was sent
     */
    public char creditOrderPossibillityRaw() {
        return (char) (buffer.getByte(offset + CREDIT_ORDER_POSSIBILLITY_OFFSET) & 0xFF);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long limitOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + LIMIT_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long marketPriceOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + MARKET_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long conditionedOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + CONDITIONED_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bestFavorableOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + BEST_FAVORABLE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long firstBestOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + FIRST_BEST_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long midPriceOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + MID_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill) 8: GTS (Good for the Session) 16: GTC (Good Till Cancel) 32: GTD (Good Till Date).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long stopLimitPriceOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + STOP_LIMIT_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * 00:N/A 01: Paid In Capital Increase 02: Free Capital Increase 03: Paid In Capital &amp; Free Capital Increase 99: Others.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView capitalIncreaseTypeCode() {
        return capitalIncreaseTypeCodeView.wrap(buffer, offset + CAPITAL_INCREASE_TYPE_CODE_OFFSET);
    }

    /**
     * 00:N/A 01: Paid In Capital Increase 02: Free Capital Increase 03: Paid In Capital &amp; Free Capital Increase 99: Others.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long capitalIncreaseTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + CAPITAL_INCREASE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * 0: N/A(Common Stock) 1: Old Preferred Stock 2: New Preferred Stock 9: Other types of Stocks.
     *
     * @return the value, or null when the protocol declares none for {@link #otherStockTypeCodeRaw()}
     */
    public OtherStockTypeCode otherStockTypeCode() {
        return OtherStockTypeCode.get(otherStockTypeCodeRaw());
    }

    /**
     * 0: N/A(Common Stock) 1: Old Preferred Stock 2: New Preferred Stock 9: Other types of Stocks.
     *
     * @return the value as it was sent
     */
    public char otherStockTypeCodeRaw() {
        return (char) (buffer.getByte(offset + OTHER_STOCK_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * National Stock (only for KOSPI).
     *
     * @return the value, or null when the protocol declares none for {@link #nationalStockRaw()}
     */
    public NationalStock nationalStock() {
        return NationalStock.get(nationalStockRaw());
    }

    /**
     * National Stock (only for KOSPI).
     *
     * @return the value as it was sent
     */
    public char nationalStockRaw() {
        return (char) (buffer.getByte(offset + NATIONAL_STOCK_OFFSET) & 0xFF);
    }

    /**
     * An appraised price is a base price of an Issue of which base price is settled with today's single price, and it determines an upper/lower limit price for its opening price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView appraisedPrice() {
        return appraisedPriceView.wrap(buffer, offset + APPRAISED_PRICE_OFFSET);
    }

    /**
     * An lower limit price of an issue of which base price is settled with today's single price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowestOrderPrice() {
        return lowestOrderPriceView.wrap(buffer, offset + LOWEST_ORDER_PRICE_OFFSET);
    }

    /**
     * An upper limit price of an issue of which base price is settled with today's single price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView highestOrderPrice() {
        return highestOrderPriceView.wrap(buffer, offset + HIGHEST_ORDER_PRICE_OFFSET);
    }

    /**
     * Unit of Volume in Main Board.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long unitOfVolumeInMainBoard() {
        return Codec.getDigits(buffer, offset + UNIT_OF_VOLUME_IN_MAIN_BOARD_OFFSET, 11);
    }

    /**
     * Lot Size(After-hours Trading).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lotSizeAfterHoursTrading() {
        return Codec.getDigits(buffer, offset + LOT_SIZE_AFTER_HOURS_TRADING_OFFSET, 11);
    }

    /**
     * 1: General REITs 2: CRV REITs.
     *
     * @return the value, or null when the protocol declares none for {@link #reiTsTypeCodeRaw()}
     */
    public ReiTsTypeCode reiTsTypeCode() {
        return ReiTsTypeCode.get(reiTsTypeCodeRaw());
    }

    /**
     * 1: General REITs 2: CRV REITs.
     *
     * @return the value as it was sent
     */
    public char reiTsTypeCodeRaw() {
        return (char) (buffer.getByte(offset + REI_TS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Target Stock_ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetStockIsinCode() {
        return targetStockIsinCodeView.wrap(buffer, offset + TARGET_STOCK_ISIN_CODE_OFFSET);
    }

    /**
     * Currency Codes (ISO 4217) AUD: Austrailian Dollar EUR: Euro GBP: Pound Sterling HKD: Hong Kong Dollar JPY: Japanese Yen KRW: Korean Won SGD: Singapore Dollar USD: US Dollar CHF: Swiss Franc CAD: Canad.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyIsoCode() {
        return currencyIsoCodeView.wrap(buffer, offset + CURRENCY_ISO_CODE_OFFSET);
    }

    /**
     * Currency Codes (ISO 4217) AUD: Austrailian Dollar EUR: Euro GBP: Pound Sterling HKD: Hong Kong Dollar JPY: Japanese Yen KRW: Korean Won SGD: Singapore Dollar USD: US Dollar CHF: Swiss Franc CAD: Canad.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyIsoCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_ISO_CODE_OFFSET);
    }

    /**
     * Country Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView countryCode() {
        return countryCodeView.wrap(buffer, offset + COUNTRY_CODE_OFFSET);
    }

    /**
     * Country Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long countryCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + COUNTRY_CODE_OFFSET);
    }

    /**
     * Market Making Possibility.
     *
     * @return the value, or null when the protocol declares none for {@link #marketMakingPossibilityRaw()}
     */
    public MarketMakingPossibility marketMakingPossibility() {
        return MarketMakingPossibility.get(marketMakingPossibilityRaw());
    }

    /**
     * Market Making Possibility.
     *
     * @return the value as it was sent
     */
    public char marketMakingPossibilityRaw() {
        return (char) (buffer.getByte(offset + MARKET_MAKING_POSSIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Closing PriceTrading Possibility in the After Hours.
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceTradingPossibilityInTheAfterHoursRaw()}
     */
    public ClosingPriceTradingPossibilityInTheAfterHours closingPriceTradingPossibilityInTheAfterHours() {
        return ClosingPriceTradingPossibilityInTheAfterHours.get(closingPriceTradingPossibilityInTheAfterHoursRaw());
    }

    /**
     * Closing PriceTrading Possibility in the After Hours.
     *
     * @return the value as it was sent
     */
    public char closingPriceTradingPossibilityInTheAfterHoursRaw() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_TRADING_POSSIBILITY_IN_THE_AFTER_HOURS_OFFSET) & 0xFF);
    }

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceTradingInThePreOpeningMarketRaw()}
     */
    public ClosingPriceTradingInThePreOpeningMarket closingPriceTradingInThePreOpeningMarket() {
        return ClosingPriceTradingInThePreOpeningMarket.get(closingPriceTradingInThePreOpeningMarketRaw());
    }

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     *
     * @return the value as it was sent
     */
    public char closingPriceTradingInThePreOpeningMarketRaw() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Block Trading in the Pre-opening Market.
     *
     * @return the value, or null when the protocol declares none for {@link #blockTradingInThePreOpeningMarketRaw()}
     */
    public BlockTradingInThePreOpeningMarket blockTradingInThePreOpeningMarket() {
        return BlockTradingInThePreOpeningMarket.get(blockTradingInThePreOpeningMarketRaw());
    }

    /**
     * Block Trading in the Pre-opening Market.
     *
     * @return the value as it was sent
     */
    public char blockTradingInThePreOpeningMarketRaw() {
        return (char) (buffer.getByte(offset + BLOCK_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Basket Trading in the Pre-opening Market.
     *
     * @return the value, or null when the protocol declares none for {@link #basketTradingInThePreOpeningMarketRaw()}
     */
    public BasketTradingInThePreOpeningMarket basketTradingInThePreOpeningMarket() {
        return BasketTradingInThePreOpeningMarket.get(basketTradingInThePreOpeningMarketRaw());
    }

    /**
     * Basket Trading in the Pre-opening Market.
     *
     * @return the value as it was sent
     */
    public char basketTradingInThePreOpeningMarketRaw() {
        return (char) (buffer.getByte(offset + BASKET_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Announcement of Estimated Trading Price.
     *
     * @return the value, or null when the protocol declares none for {@link #announcementOfEstimatedTradingPriceRaw()}
     */
    public AnnouncementOfEstimatedTradingPrice announcementOfEstimatedTradingPrice() {
        return AnnouncementOfEstimatedTradingPrice.get(announcementOfEstimatedTradingPriceRaw());
    }

    /**
     * Announcement of Estimated Trading Price.
     *
     * @return the value as it was sent
     */
    public char announcementOfEstimatedTradingPriceRaw() {
        return (char) (buffer.getByte(offset + ANNOUNCEMENT_OF_ESTIMATED_TRADING_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to Short Selling.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellingRaw()}
     */
    public ShortSelling shortSelling() {
        return ShortSelling.get(shortSellingRaw());
    }

    /**
     * Y/N to Short Selling.
     *
     * @return the value as it was sent
     */
    public char shortSellingRaw() {
        return (char) (buffer.getByte(offset + SHORT_SELLING_OFFSET) & 0xFF);
    }

    /**
     * ETF Tracking Difference.
     *
     * @return the raw integer, the value times ten to the power of ETF_TRACKING_DIFFERENCE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long etfTrackingDifference() {
        return Codec.getTextDecimal(buffer, offset + ETF_TRACKING_DIFFERENCE_OFFSET, 13, 6, true);
    }

    /**
     * Y/N to REGS.
     *
     * @return the value, or null when the protocol declares none for {@link #regsRaw()}
     */
    public Regs regs() {
        return Regs.get(regsRaw());
    }

    /**
     * Y/N to REGS.
     *
     * @return the value as it was sent
     */
    public char regsRaw() {
        return (char) (buffer.getByte(offset + REGS_OFFSET) & 0xFF);
    }

    /**
     * Y/N to SPAC (Special Purpose Acquisition Company).
     *
     * @return the value, or null when the protocol declares none for {@link #spacRaw()}
     */
    public Spac spac() {
        return Spac.get(spacRaw());
    }

    /**
     * Y/N to SPAC (Special Purpose Acquisition Company).
     *
     * @return the value as it was sent
     */
    public char spacRaw() {
        return (char) (buffer.getByte(offset + SPAC_OFFSET) & 0xFF);
    }

    /**
     * Dividend Income Tax, Securities Transaction Tax, etc.
     *
     * @return the value, or null when the protocol declares none for {@link #taxTypeCodeRaw()}
     */
    public TaxTypeCode taxTypeCode() {
        return TaxTypeCode.get(taxTypeCodeRaw());
    }

    /**
     * Dividend Income Tax, Securities Transaction Tax, etc.
     *
     * @return the value as it was sent
     */
    public char taxTypeCodeRaw() {
        return (char) (buffer.getByte(offset + TAX_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Appraisal ratio of substitute price.
     *
     * @return the raw integer, the value times ten to the power of APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long appraisalRatioOfSubstitutePrice() {
        return Codec.getTextDecimal(buffer, offset + APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_OFFSET, 13, 6, true);
    }

    /**
     * Y/N to whether an issue to be an administrative issue or delisted (only for KOSDAQ).
     *
     * @return the value, or null when the protocol declares none for {@link #investmentCautionIssueRaw()}
     */
    public InvestmentCautionIssue investmentCautionIssue() {
        return InvestmentCautionIssue.get(investmentCautionIssueRaw());
    }

    /**
     * Y/N to whether an issue to be an administrative issue or delisted (only for KOSDAQ).
     *
     * @return the value as it was sent
     */
    public char investmentCautionIssueRaw() {
        return (char) (buffer.getByte(offset + INVESTMENT_CAUTION_ISSUE_OFFSET) & 0xFF);
    }

    /**
     * Delisting date for Issues (Spot: the next of a last trading date, Derv: the last payment date).
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long delistingDate() {
        return Codec.getClock(buffer, offset + DELISTING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 0: N/A 1: Designation Alert 2: Designation 3: Extension of Designation(Delay in lifting).
     *
     * @return the value, or null when the protocol declares none for {@link #shortTermOverheatIssueTypeCodeRaw()}
     */
    public ShortTermOverheatIssueTypeCode shortTermOverheatIssueTypeCode() {
        return ShortTermOverheatIssueTypeCode.get(shortTermOverheatIssueTypeCodeRaw());
    }

    /**
     * 0: N/A 1: Designation Alert 2: Designation 3: Extension of Designation(Delay in lifting).
     *
     * @return the value as it was sent
     */
    public char shortTermOverheatIssueTypeCodeRaw() {
        return (char) (buffer.getByte(offset + SHORT_TERM_OVERHEAT_ISSUE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * ETF's underlying assets replication methods type code.
     *
     * @return the value, or null when the protocol declares none for {@link #etfReplicationMethodsTypeCodeRaw()}
     */
    public EtfReplicationMethodsTypeCode etfReplicationMethodsTypeCode() {
        return EtfReplicationMethodsTypeCode.get(etfReplicationMethodsTypeCodeRaw());
    }

    /**
     * ETF's underlying assets replication methods type code.
     *
     * @return the value as it was sent
     */
    public char etfReplicationMethodsTypeCodeRaw() {
        return (char) (buffer.getByte(offset + ETF_REPLICATION_METHODS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Expiration Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expirationDate() {
        return Codec.getClock(buffer, offset + EXPIRATION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Distribution Type Code 01: Unpaid 02: Paid(indicative value is applied ) 03: Paid(indicative value is not applied) 04: Paid(reinvestment) 05: Paid(others).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView distributionTypeCode() {
        return distributionTypeCodeView.wrap(buffer, offset + DISTRIBUTION_TYPE_CODE_OFFSET);
    }

    /**
     * Distribution Type Code 01: Unpaid 02: Paid(indicative value is applied ) 03: Paid(indicative value is not applied) 04: Paid(reinvestment) 05: Paid(others).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long distributionTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + DISTRIBUTION_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Calculation of Redemption Price_Start Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long calculationOfRedemptionPriceStartDate() {
        return Codec.getClock(buffer, offset + CALCULATION_OF_REDEMPTION_PRICE_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Calculation of Redemption Price_End Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long calculationOfRedemptionPriceEndDate() {
        return Codec.getClock(buffer, offset + CALCULATION_OF_REDEMPTION_PRICE_END_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * ETP Product Type Code.
     *
     * @return the value, or null when the protocol declares none for {@link #etpProductTypeCodeRaw()}
     */
    public EtpProductTypeCode etpProductTypeCode() {
        return EtpProductTypeCode.get(etpProductTypeCodeRaw());
    }

    /**
     * ETP Product Type Code.
     *
     * @return the value as it was sent
     */
    public char etpProductTypeCodeRaw() {
        return (char) (buffer.getByte(offset + ETP_PRODUCT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Index Calculation Institution_Type Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexCalculationInstitutionTypeCode() {
        return indexCalculationInstitutionTypeCodeView.wrap(buffer, offset + INDEX_CALCULATION_INSTITUTION_TYPE_CODE_OFFSET);
    }

    /**
     * Index Calculation Institution_Type Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexCalculationInstitutionTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + INDEX_CALCULATION_INSTITUTION_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexMarketClassificationId() {
        return indexMarketClassificationIdView.wrap(buffer, offset + INDEX_MARKET_CLASSIFICATION_ID_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexMarketClassificationIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_MARKET_CLASSIFICATION_ID_OFFSET);
    }

    /**
     * Index Sequence Number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexSequenceNumber() {
        return indexSequenceNumberView.wrap(buffer, offset + INDEX_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Index Sequence Number.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexSequenceNumberRaw() {
        return Codec.getUnsigned3BE(buffer, offset + INDEX_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Tracking Index Leverage/Inverse Type Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trackingIndexLeverageInverseTypeCode() {
        return trackingIndexLeverageInverseTypeCodeView.wrap(buffer, offset + TRACKING_INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET);
    }

    /**
     * Tracking Index Leverage/Inverse Type Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long trackingIndexLeverageInverseTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + TRACKING_INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Reference Index Leverage/Inverse Type Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceIndexLeverageInverseTypeCode() {
        return referenceIndexLeverageInverseTypeCodeView.wrap(buffer, offset + REFERENCE_INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET);
    }

    /**
     * Reference Index Leverage/Inverse Type Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referenceIndexLeverageInverseTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + REFERENCE_INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexAssetClassificationId1() {
        return indexAssetClassificationId1View.wrap(buffer, offset + INDEX_ASSET_CLASSIFICATION_ID_1_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexAssetClassificationId1Raw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ASSET_CLASSIFICATION_ID_1_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexAssetClassificationId2() {
        return indexAssetClassificationId2View.wrap(buffer, offset + INDEX_ASSET_CLASSIFICATION_ID_2_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexAssetClassificationId2Raw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ASSET_CLASSIFICATION_ID_2_OFFSET);
    }

    /**
     * IPO Underwriter_Member Number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ipoUnderwriterMemberNumber() {
        return ipoUnderwriterMemberNumberView.wrap(buffer, offset + IPO_UNDERWRITER_MEMBER_NUMBER_OFFSET);
    }

    /**
     * IPO Underwriter_Member Number.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ipoUnderwriterMemberNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + IPO_UNDERWRITER_MEMBER_NUMBER_OFFSET);
    }

    /**
     * Y/N to LP Order.
     *
     * @return the value, or null when the protocol declares none for {@link #lpOrderRaw()}
     */
    public LpOrder lpOrder() {
        return LpOrder.get(lpOrderRaw());
    }

    /**
     * Y/N to LP Order.
     *
     * @return the value as it was sent
     */
    public char lpOrderRaw() {
        return (char) (buffer.getByte(offset + LP_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Low Liquidity.
     *
     * @return the value, or null when the protocol declares none for {@link #lowLiquidityRaw()}
     */
    public LowLiquidity lowLiquidity() {
        return LowLiquidity.get(lowLiquidityRaw());
    }

    /**
     * Low Liquidity.
     *
     * @return the value as it was sent
     */
    public char lowLiquidityRaw() {
        return (char) (buffer.getByte(offset + LOW_LIQUIDITY_OFFSET) & 0xFF);
    }

    /**
     * Abnormal Rise.
     *
     * @return the value, or null when the protocol declares none for {@link #abnormalRiseRaw()}
     */
    public AbnormalRise abnormalRise() {
        return AbnormalRise.get(abnormalRiseRaw());
    }

    /**
     * Abnormal Rise.
     *
     * @return the value as it was sent
     */
    public char abnormalRiseRaw() {
        return (char) (buffer.getByte(offset + ABNORMAL_RISE_OFFSET) & 0xFF);
    }

    /**
     * Upper Limit Quantity.
     *
     * @return the raw integer, the value times ten to the power of UPPER_LIMIT_QUANTITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long upperLimitQuantity() {
        return Codec.getTextDecimal(buffer, offset + UPPER_LIMIT_QUANTITY_OFFSET, 23, 3, true);
    }

    /**
     * Investment Precaution Issue.
     *
     * @return the value, or null when the protocol declares none for {@link #investmentPrecautionIssueRaw()}
     */
    public InvestmentPrecautionIssue investmentPrecautionIssue() {
        return InvestmentPrecautionIssue.get(investmentPrecautionIssueRaw());
    }

    /**
     * Investment Precaution Issue.
     *
     * @return the value as it was sent
     */
    public char investmentPrecautionIssueRaw() {
        return (char) (buffer.getByte(offset + INVESTMENT_PRECAUTION_ISSUE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to possibility of lack of listed shares on a certain time compared to the standard.
     *
     * @return the value, or null when the protocol declares none for {@link #preferredStocksWithLesserSharesRaw()}
     */
    public PreferredStocksWithLesserShares preferredStocksWithLesserShares() {
        return PreferredStocksWithLesserShares.get(preferredStocksWithLesserSharesRaw());
    }

    /**
     * Y/N to possibility of lack of listed shares on a certain time compared to the standard.
     *
     * @return the value as it was sent
     */
    public char preferredStocksWithLesserSharesRaw() {
        return (char) (buffer.getByte(offset + PREFERRED_STOCKS_WITH_LESSER_SHARES_OFFSET) & 0xFF);
    }

    /**
     * Y/N.
     *
     * @return the value, or null when the protocol declares none for {@link #spacMergerRaw()}
     */
    public SpacMerger spacMerger() {
        return SpacMerger.get(spacMergerRaw());
    }

    /**
     * Y/N.
     *
     * @return the value as it was sent
     */
    public char spacMergerRaw() {
        return (char) (buffer.getByte(offset + SPAC_MERGER_OFFSET) & 0xFF);
    }

    /**
     * KOSDAQ Market Segment type code.
     *
     * @return the value, or null when the protocol declares none for {@link #segmentTypeCodeRaw()}
     */
    public SegmentTypeCode segmentTypeCode() {
        return SegmentTypeCode.get(segmentTypeCodeRaw());
    }

    /**
     * KOSDAQ Market Segment type code.
     *
     * @return the value as it was sent
     */
    public char segmentTypeCodeRaw() {
        return (char) (buffer.getByte(offset + SEGMENT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to after-market possibility.
     *
     * @return the value, or null when the protocol declares none for {@link #afterMarketPossibilityRaw()}
     */
    public AfterMarketPossibility afterMarketPossibility() {
        return AfterMarketPossibility.get(afterMarketPossibilityRaw());
    }

    /**
     * Y/N to after-market possibility.
     *
     * @return the value as it was sent
     */
    public char afterMarketPossibilityRaw() {
        return (char) (buffer.getByte(offset + AFTER_MARKET_POSSIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Y/N to pre-market possibility.
     *
     * @return the value, or null when the protocol declares none for {@link #preMarketPossibilityRaw()}
     */
    public PreMarketPossibility preMarketPossibility() {
        return PreMarketPossibility.get(preMarketPossibilityRaw());
    }

    /**
     * Y/N to pre-market possibility.
     *
     * @return the value as it was sent
     */
    public char preMarketPossibilityRaw() {
        return (char) (buffer.getByte(offset + PRE_MARKET_POSSIBILITY_OFFSET) & 0xFF);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", totalNumberOfInstrumentsOfTheContract=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET, 6);
        builder.append(", businessDate=");
        Codec.appendText(builder, buffer, offset + BUSINESS_DATE_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", abbreviatedIssueCode=").append(abbreviatedIssueCode());
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        builder.append(", abbreviatedIssueNameInEn=").append(abbreviatedIssueNameInEn());
        builder.append(", groupNumber=").append(groupNumber());
        builder.append(", marketOperationProductId=").append(marketOperationProductId());
        builder.append(", securityGroupId=").append(securityGroupId());
        DiscreteTimeTrading discreteTimeTrading = discreteTimeTrading();
        if (discreteTimeTrading == null) {
            builder.append(", discreteTimeTrading=").append(discreteTimeTradingRaw());
        }
        else {
            builder.append(", discreteTimeTrading=").append(discreteTimeTrading.name());
        }
        builder.append(", rightsTypeCode=").append(rightsTypeCode());
        builder.append(", parValueTypeCode=").append(parValueTypeCode());
        AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice = anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice();
        if (anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice == null) {
            builder.append(", anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice=").append(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw());
        }
        else {
            builder.append(", anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice=").append(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.name());
        }
        builder.append(", reevaluationReasonCode=").append(reevaluationReasonCode());
        BasePriceChange basePriceChange = basePriceChange();
        if (basePriceChange == null) {
            builder.append(", basePriceChange=").append(basePriceChangeRaw());
        }
        else {
            builder.append(", basePriceChange=").append(basePriceChange.name());
        }
        RandomEndTriggerCode randomEndTriggerCode = randomEndTriggerCode();
        if (randomEndTriggerCode == null) {
            builder.append(", randomEndTriggerCode=").append(randomEndTriggerCodeRaw());
        }
        else {
            builder.append(", randomEndTriggerCode=").append(randomEndTriggerCode.name());
        }
        MarketAlert marketAlert = marketAlert();
        if (marketAlert == null) {
            builder.append(", marketAlert=").append(marketAlertRaw());
        }
        else {
            builder.append(", marketAlert=").append(marketAlert.name());
        }
        builder.append(", marketAlertTypeCode=").append(marketAlertTypeCode());
        KoreaCorporateGovernanceStockPriceIndexKogi koreaCorporateGovernanceStockPriceIndexKogi = koreaCorporateGovernanceStockPriceIndexKogi();
        if (koreaCorporateGovernanceStockPriceIndexKogi == null) {
            builder.append(", koreaCorporateGovernanceStockPriceIndexKogi=").append(koreaCorporateGovernanceStockPriceIndexKogiRaw());
        }
        else {
            builder.append(", koreaCorporateGovernanceStockPriceIndexKogi=").append(koreaCorporateGovernanceStockPriceIndexKogi.name());
        }
        IssueForAdministration issueForAdministration = issueForAdministration();
        if (issueForAdministration == null) {
            builder.append(", issueForAdministration=").append(issueForAdministrationRaw());
        }
        else {
            builder.append(", issueForAdministration=").append(issueForAdministration.name());
        }
        UnfaithfulDisclosure unfaithfulDisclosure = unfaithfulDisclosure();
        if (unfaithfulDisclosure == null) {
            builder.append(", unfaithfulDisclosure=").append(unfaithfulDisclosureRaw());
        }
        else {
            builder.append(", unfaithfulDisclosure=").append(unfaithfulDisclosure.name());
        }
        BackDoorListing backDoorListing = backDoorListing();
        if (backDoorListing == null) {
            builder.append(", backDoorListing=").append(backDoorListingRaw());
        }
        else {
            builder.append(", backDoorListing=").append(backDoorListing.name());
        }
        TradingHalt tradingHalt = tradingHalt();
        if (tradingHalt == null) {
            builder.append(", tradingHalt=").append(tradingHaltRaw());
        }
        else {
            builder.append(", tradingHalt=").append(tradingHalt.name());
        }
        builder.append(", industryId=").append(industryId());
        SmallMediumSizedBusiness smallMediumSizedBusiness = smallMediumSizedBusiness();
        if (smallMediumSizedBusiness == null) {
            builder.append(", smallMediumSizedBusiness=").append(smallMediumSizedBusinessRaw());
        }
        else {
            builder.append(", smallMediumSizedBusiness=").append(smallMediumSizedBusiness.name());
        }
        SectionTypeCode sectionTypeCode = sectionTypeCode();
        if (sectionTypeCode == null) {
            builder.append(", sectionTypeCode=").append(sectionTypeCodeRaw());
        }
        else {
            builder.append(", sectionTypeCode=").append(sectionTypeCode.name());
        }
        InvestmentInstitutionTypeCode investmentInstitutionTypeCode = investmentInstitutionTypeCode();
        if (investmentInstitutionTypeCode == null) {
            builder.append(", investmentInstitutionTypeCode=").append(investmentInstitutionTypeCodeRaw());
        }
        else {
            builder.append(", investmentInstitutionTypeCode=").append(investmentInstitutionTypeCode.name());
        }
        builder.append(", basePrice=").append(basePrice());
        YesterdaysClosingPriceTypeCode yesterdaysClosingPriceTypeCode = yesterdaysClosingPriceTypeCode();
        if (yesterdaysClosingPriceTypeCode == null) {
            builder.append(", yesterdaysClosingPriceTypeCode=").append(yesterdaysClosingPriceTypeCodeRaw());
        }
        else {
            builder.append(", yesterdaysClosingPriceTypeCode=").append(yesterdaysClosingPriceTypeCode.name());
        }
        builder.append(", yesterdaysClosingPrice=").append(yesterdaysClosingPrice());
        builder.append(", yesterdaysAccumulatedTradingAmount=");
        Codec.appendText(builder, buffer, offset + YESTERDAYS_ACCUMULATED_TRADING_AMOUNT_OFFSET, 12);
        builder.append(", yesterdaysAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + YESTERDAYS_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", upperLimitPrice=").append(upperLimitPrice());
        builder.append(", lowerLimitPrice=").append(lowerLimitPrice());
        builder.append(", substitutePriceOfSecurities=").append(substitutePriceOfSecurities());
        builder.append(", parValue=");
        Codec.appendText(builder, buffer, offset + PAR_VALUE_OFFSET, 11);
        builder.append(", issuingPrice=").append(issuingPrice());
        builder.append(", listingDate=");
        Codec.appendText(builder, buffer, offset + LISTING_DATE_OFFSET, 8);
        builder.append(", numberOfListedShares=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LISTED_SHARES_OFFSET, 16);
        LiquidationTrade liquidationTrade = liquidationTrade();
        if (liquidationTrade == null) {
            builder.append(", liquidationTrade=").append(liquidationTradeRaw());
        }
        else {
            builder.append(", liquidationTrade=").append(liquidationTrade.name());
        }
        builder.append(", theEstablishmentDate=");
        Codec.appendText(builder, buffer, offset + THE_ESTABLISHMENT_DATE_OFFSET, 8);
        builder.append(", maturityDate=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OFFSET, 8);
        builder.append(", exercisingPeriod=");
        Codec.appendText(builder, buffer, offset + EXERCISING_PERIOD_OFFSET, 8);
        builder.append(", expirationDateForRight=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_FOR_RIGHT_OFFSET, 8);
        builder.append(", exercisePriceOfElwOrBw=");
        Codec.appendText(builder, buffer, offset + EXERCISE_PRICE_OF_ELW_OR_BW_OFFSET, 13);
        builder.append(", capital=");
        Codec.appendText(builder, buffer, offset + CAPITAL_OFFSET, 22);
        CreditOrderPossibillity creditOrderPossibillity = creditOrderPossibillity();
        if (creditOrderPossibillity == null) {
            builder.append(", creditOrderPossibillity=").append(creditOrderPossibillityRaw());
        }
        else {
            builder.append(", creditOrderPossibillity=").append(creditOrderPossibillity.name());
        }
        builder.append(", limitOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + LIMIT_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", marketPriceOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + MARKET_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", conditionedOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + CONDITIONED_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", bestFavorableOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + BEST_FAVORABLE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", firstBestOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + FIRST_BEST_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", midPriceOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + MID_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", stopLimitPriceOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + STOP_LIMIT_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", capitalIncreaseTypeCode=").append(capitalIncreaseTypeCode());
        OtherStockTypeCode otherStockTypeCode = otherStockTypeCode();
        if (otherStockTypeCode == null) {
            builder.append(", otherStockTypeCode=").append(otherStockTypeCodeRaw());
        }
        else {
            builder.append(", otherStockTypeCode=").append(otherStockTypeCode.name());
        }
        NationalStock nationalStock = nationalStock();
        if (nationalStock == null) {
            builder.append(", nationalStock=").append(nationalStockRaw());
        }
        else {
            builder.append(", nationalStock=").append(nationalStock.name());
        }
        builder.append(", appraisedPrice=").append(appraisedPrice());
        builder.append(", lowestOrderPrice=").append(lowestOrderPrice());
        builder.append(", highestOrderPrice=").append(highestOrderPrice());
        builder.append(", unitOfVolumeInMainBoard=");
        Codec.appendText(builder, buffer, offset + UNIT_OF_VOLUME_IN_MAIN_BOARD_OFFSET, 11);
        builder.append(", lotSizeAfterHoursTrading=");
        Codec.appendText(builder, buffer, offset + LOT_SIZE_AFTER_HOURS_TRADING_OFFSET, 11);
        ReiTsTypeCode reiTsTypeCode = reiTsTypeCode();
        if (reiTsTypeCode == null) {
            builder.append(", reiTsTypeCode=").append(reiTsTypeCodeRaw());
        }
        else {
            builder.append(", reiTsTypeCode=").append(reiTsTypeCode.name());
        }
        builder.append(", targetStockIsinCode=").append(targetStockIsinCode());
        builder.append(", currencyIsoCode=").append(currencyIsoCode());
        builder.append(", countryCode=").append(countryCode());
        MarketMakingPossibility marketMakingPossibility = marketMakingPossibility();
        if (marketMakingPossibility == null) {
            builder.append(", marketMakingPossibility=").append(marketMakingPossibilityRaw());
        }
        else {
            builder.append(", marketMakingPossibility=").append(marketMakingPossibility.name());
        }
        ClosingPriceTradingPossibilityInTheAfterHours closingPriceTradingPossibilityInTheAfterHours = closingPriceTradingPossibilityInTheAfterHours();
        if (closingPriceTradingPossibilityInTheAfterHours == null) {
            builder.append(", closingPriceTradingPossibilityInTheAfterHours=").append(closingPriceTradingPossibilityInTheAfterHoursRaw());
        }
        else {
            builder.append(", closingPriceTradingPossibilityInTheAfterHours=").append(closingPriceTradingPossibilityInTheAfterHours.name());
        }
        ClosingPriceTradingInThePreOpeningMarket closingPriceTradingInThePreOpeningMarket = closingPriceTradingInThePreOpeningMarket();
        if (closingPriceTradingInThePreOpeningMarket == null) {
            builder.append(", closingPriceTradingInThePreOpeningMarket=").append(closingPriceTradingInThePreOpeningMarketRaw());
        }
        else {
            builder.append(", closingPriceTradingInThePreOpeningMarket=").append(closingPriceTradingInThePreOpeningMarket.name());
        }
        BlockTradingInThePreOpeningMarket blockTradingInThePreOpeningMarket = blockTradingInThePreOpeningMarket();
        if (blockTradingInThePreOpeningMarket == null) {
            builder.append(", blockTradingInThePreOpeningMarket=").append(blockTradingInThePreOpeningMarketRaw());
        }
        else {
            builder.append(", blockTradingInThePreOpeningMarket=").append(blockTradingInThePreOpeningMarket.name());
        }
        BasketTradingInThePreOpeningMarket basketTradingInThePreOpeningMarket = basketTradingInThePreOpeningMarket();
        if (basketTradingInThePreOpeningMarket == null) {
            builder.append(", basketTradingInThePreOpeningMarket=").append(basketTradingInThePreOpeningMarketRaw());
        }
        else {
            builder.append(", basketTradingInThePreOpeningMarket=").append(basketTradingInThePreOpeningMarket.name());
        }
        AnnouncementOfEstimatedTradingPrice announcementOfEstimatedTradingPrice = announcementOfEstimatedTradingPrice();
        if (announcementOfEstimatedTradingPrice == null) {
            builder.append(", announcementOfEstimatedTradingPrice=").append(announcementOfEstimatedTradingPriceRaw());
        }
        else {
            builder.append(", announcementOfEstimatedTradingPrice=").append(announcementOfEstimatedTradingPrice.name());
        }
        ShortSelling shortSelling = shortSelling();
        if (shortSelling == null) {
            builder.append(", shortSelling=").append(shortSellingRaw());
        }
        else {
            builder.append(", shortSelling=").append(shortSelling.name());
        }
        builder.append(", etfTrackingDifference=");
        Codec.appendText(builder, buffer, offset + ETF_TRACKING_DIFFERENCE_OFFSET, 13);
        Regs regs = regs();
        if (regs == null) {
            builder.append(", regs=").append(regsRaw());
        }
        else {
            builder.append(", regs=").append(regs.name());
        }
        Spac spac = spac();
        if (spac == null) {
            builder.append(", spac=").append(spacRaw());
        }
        else {
            builder.append(", spac=").append(spac.name());
        }
        TaxTypeCode taxTypeCode = taxTypeCode();
        if (taxTypeCode == null) {
            builder.append(", taxTypeCode=").append(taxTypeCodeRaw());
        }
        else {
            builder.append(", taxTypeCode=").append(taxTypeCode.name());
        }
        builder.append(", appraisalRatioOfSubstitutePrice=");
        Codec.appendText(builder, buffer, offset + APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_OFFSET, 13);
        InvestmentCautionIssue investmentCautionIssue = investmentCautionIssue();
        if (investmentCautionIssue == null) {
            builder.append(", investmentCautionIssue=").append(investmentCautionIssueRaw());
        }
        else {
            builder.append(", investmentCautionIssue=").append(investmentCautionIssue.name());
        }
        builder.append(", delistingDate=");
        Codec.appendText(builder, buffer, offset + DELISTING_DATE_OFFSET, 8);
        ShortTermOverheatIssueTypeCode shortTermOverheatIssueTypeCode = shortTermOverheatIssueTypeCode();
        if (shortTermOverheatIssueTypeCode == null) {
            builder.append(", shortTermOverheatIssueTypeCode=").append(shortTermOverheatIssueTypeCodeRaw());
        }
        else {
            builder.append(", shortTermOverheatIssueTypeCode=").append(shortTermOverheatIssueTypeCode.name());
        }
        EtfReplicationMethodsTypeCode etfReplicationMethodsTypeCode = etfReplicationMethodsTypeCode();
        if (etfReplicationMethodsTypeCode == null) {
            builder.append(", etfReplicationMethodsTypeCode=").append(etfReplicationMethodsTypeCodeRaw());
        }
        else {
            builder.append(", etfReplicationMethodsTypeCode=").append(etfReplicationMethodsTypeCode.name());
        }
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 8);
        builder.append(", distributionTypeCode=").append(distributionTypeCode());
        builder.append(", calculationOfRedemptionPriceStartDate=");
        Codec.appendText(builder, buffer, offset + CALCULATION_OF_REDEMPTION_PRICE_START_DATE_OFFSET, 8);
        builder.append(", calculationOfRedemptionPriceEndDate=");
        Codec.appendText(builder, buffer, offset + CALCULATION_OF_REDEMPTION_PRICE_END_DATE_OFFSET, 8);
        EtpProductTypeCode etpProductTypeCode = etpProductTypeCode();
        if (etpProductTypeCode == null) {
            builder.append(", etpProductTypeCode=").append(etpProductTypeCodeRaw());
        }
        else {
            builder.append(", etpProductTypeCode=").append(etpProductTypeCode.name());
        }
        builder.append(", indexCalculationInstitutionTypeCode=").append(indexCalculationInstitutionTypeCode());
        builder.append(", indexMarketClassificationId=").append(indexMarketClassificationId());
        builder.append(", indexSequenceNumber=").append(indexSequenceNumber());
        builder.append(", trackingIndexLeverageInverseTypeCode=").append(trackingIndexLeverageInverseTypeCode());
        builder.append(", referenceIndexLeverageInverseTypeCode=").append(referenceIndexLeverageInverseTypeCode());
        builder.append(", indexAssetClassificationId1=").append(indexAssetClassificationId1());
        builder.append(", indexAssetClassificationId2=").append(indexAssetClassificationId2());
        builder.append(", ipoUnderwriterMemberNumber=").append(ipoUnderwriterMemberNumber());
        LpOrder lpOrder = lpOrder();
        if (lpOrder == null) {
            builder.append(", lpOrder=").append(lpOrderRaw());
        }
        else {
            builder.append(", lpOrder=").append(lpOrder.name());
        }
        LowLiquidity lowLiquidity = lowLiquidity();
        if (lowLiquidity == null) {
            builder.append(", lowLiquidity=").append(lowLiquidityRaw());
        }
        else {
            builder.append(", lowLiquidity=").append(lowLiquidity.name());
        }
        AbnormalRise abnormalRise = abnormalRise();
        if (abnormalRise == null) {
            builder.append(", abnormalRise=").append(abnormalRiseRaw());
        }
        else {
            builder.append(", abnormalRise=").append(abnormalRise.name());
        }
        builder.append(", upperLimitQuantity=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_QUANTITY_OFFSET, 23);
        InvestmentPrecautionIssue investmentPrecautionIssue = investmentPrecautionIssue();
        if (investmentPrecautionIssue == null) {
            builder.append(", investmentPrecautionIssue=").append(investmentPrecautionIssueRaw());
        }
        else {
            builder.append(", investmentPrecautionIssue=").append(investmentPrecautionIssue.name());
        }
        PreferredStocksWithLesserShares preferredStocksWithLesserShares = preferredStocksWithLesserShares();
        if (preferredStocksWithLesserShares == null) {
            builder.append(", preferredStocksWithLesserShares=").append(preferredStocksWithLesserSharesRaw());
        }
        else {
            builder.append(", preferredStocksWithLesserShares=").append(preferredStocksWithLesserShares.name());
        }
        SpacMerger spacMerger = spacMerger();
        if (spacMerger == null) {
            builder.append(", spacMerger=").append(spacMergerRaw());
        }
        else {
            builder.append(", spacMerger=").append(spacMerger.name());
        }
        SegmentTypeCode segmentTypeCode = segmentTypeCode();
        if (segmentTypeCode == null) {
            builder.append(", segmentTypeCode=").append(segmentTypeCodeRaw());
        }
        else {
            builder.append(", segmentTypeCode=").append(segmentTypeCode.name());
        }
        AfterMarketPossibility afterMarketPossibility = afterMarketPossibility();
        if (afterMarketPossibility == null) {
            builder.append(", afterMarketPossibility=").append(afterMarketPossibilityRaw());
        }
        else {
            builder.append(", afterMarketPossibility=").append(afterMarketPossibility.name());
        }
        PreMarketPossibility preMarketPossibility = preMarketPossibility();
        if (preMarketPossibility == null) {
            builder.append(", preMarketPossibility=").append(preMarketPossibilityRaw());
        }
        else {
            builder.append(", preMarketPossibility=").append(preMarketPossibility.name());
        }
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
