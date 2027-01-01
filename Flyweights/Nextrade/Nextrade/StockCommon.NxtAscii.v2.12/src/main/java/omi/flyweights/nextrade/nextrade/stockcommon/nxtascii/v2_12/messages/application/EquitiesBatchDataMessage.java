package omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.TextView;

/**
 * Represents the EquitiesBatchDataMessage message from the StockCommon protocol.
 *
 * <p>
 * Details.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquitiesBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equities Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 649;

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
     * Where {@link #aDesignatedNumberForAnIssueFromKrx()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET = 34;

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
     * Where {@link #unitTrading()} starts, from the message's start.
     */
    public static final int UNIT_TRADING_OFFSET = 139;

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
     * Where {@link #yesterdaysClosingPriceTypeCodeKrx()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_TYPE_CODE_KRX_OFFSET = 181;

    /**
     * Where {@link #yesterdaysClosingPriceKrx()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_KRX_OFFSET = 182;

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
     * Where {@link #creditOrderPossibility()} starts, from the message's start.
     */
    public static final int CREDIT_ORDER_POSSIBILITY_OFFSET = 374;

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
     * Where {@link #firstBestOrderPermissionType()} starts, from the message's start.
     */
    public static final int FIRST_BEST_ORDER_PERMISSION_TYPE_OFFSET = 395;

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
     * Where {@link #choiceOnCompetitiveTrading()} starts, from the message's start.
     */
    public static final int CHOICE_ON_COMPETITIVE_TRADING_OFFSET = 625;

    /**
     * Where {@link #limitOnCompetitiveTradingVolume()} starts, from the message's start.
     */
    public static final int LIMIT_ON_COMPETITIVE_TRADING_VOLUME_OFFSET = 626;

    /**
     * Where {@link #occurrenceOfReasonsProhibitingCompetitiveTrading()} starts, from the message's start.
     */
    public static final int OCCURRENCE_OF_REASONS_PROHIBITING_COMPETITIVE_TRADING_OFFSET = 627;

    /**
     * Where {@link #approvalOnCompetitiveTrading()} starts, from the message's start.
     */
    public static final int APPROVAL_ON_COMPETITIVE_TRADING_OFFSET = 628;

    /**
     * Where {@link #approvalOnNegotiationTrading()} starts, from the message's start.
     */
    public static final int APPROVAL_ON_NEGOTIATION_TRADING_OFFSET = 629;

    /**
     * Where {@link #yesterdaysClosingPriceTypeCodeNxt()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_TYPE_CODE_NXT_OFFSET = 630;

    /**
     * Where {@link #yesterdaysClosingPriceNxt()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_NXT_OFFSET = 631;

    /**
     * Where {@link #competitionBoardTradePermissionCode()} starts, from the message's start.
     */
    public static final int COMPETITION_BOARD_TRADE_PERMISSION_CODE_OFFSET = 642;

    /**
     * Where {@link #negotiationPossibleOrNotBeforeMainMarket()} starts, from the message's start.
     */
    public static final int NEGOTIATION_POSSIBLE_OR_NOT_BEFORE_MAIN_MARKET_OFFSET = 647;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 648;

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

    private final TextView exercisingPeriodView = new TextView(8, (byte) ' ', false, true);

    private final TextView expirationDateForRightView = new TextView(8, (byte) ' ', false, true);

    private final TextView capitalIncreaseTypeCodeView = new TextView(2, (byte) ' ', false, true);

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
    public EquitiesBatchDataMessage() {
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
     * Total number of instruments per each Information Category.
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
     * A designated number for each issue on a daily basis from KRX.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssueFromKrx() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET, 6);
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
     * Y/N to Unit Trading. (Possibility of Unit trading during the regular session in order).
     *
     * @return the character
     */
    public char unitTrading() {
        return (char) (buffer.getByte(offset + UNIT_TRADING_OFFSET) & 0xFF);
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
     * @return the character
     */
    public char anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice() {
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
     * @return the character
     */
    public char basePriceChange() {
        return (char) (buffer.getByte(offset + BASE_PRICE_CHANGE_OFFSET) & 0xFF);
    }

    /**
     * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
     *
     * @return the character
     */
    public char randomEndTriggerCode() {
        return (char) (buffer.getByte(offset + RANDOM_END_TRIGGER_CODE_OFFSET) & 0xFF);
    }

    /**
     * Market Alert.
     *
     * @return the character
     */
    public char marketAlert() {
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
     * @return the character
     */
    public char koreaCorporateGovernanceStockPriceIndexKogi() {
        return (char) (buffer.getByte(offset + KOREA_CORPORATE_GOVERNANCE_STOCK_PRICE_INDEX_KOGI_OFFSET) & 0xFF);
    }

    /**
     * Issue for Administration.
     *
     * @return the character
     */
    public char issueForAdministration() {
        return (char) (buffer.getByte(offset + ISSUE_FOR_ADMINISTRATION_OFFSET) & 0xFF);
    }

    /**
     * Y/N to Unfaithful Disclosure.
     *
     * @return the character
     */
    public char unfaithfulDisclosure() {
        return (char) (buffer.getByte(offset + UNFAITHFUL_DISCLOSURE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to Back-door Listing.
     *
     * @return the character
     */
    public char backDoorListing() {
        return (char) (buffer.getByte(offset + BACK_DOOR_LISTING_OFFSET) & 0xFF);
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the character
     */
    public char tradingHalt() {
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
     * @return the character
     */
    public char smallMediumSizedBusiness() {
        return (char) (buffer.getByte(offset + SMALL_MEDIUM_SIZED_BUSINESS_OFFSET) & 0xFF);
    }

    /**
     * 1: KOSDAQ Prime 2: KOSDAQ Venture 3: KOSDAQ Standard 4: KOSDAQ Growth A: Foreign Company(No Section Type) B: Investment Company(No Section Type) C: SPAC(No Section Type) D: ETF(No Section Type) E: Adm.
     *
     * @return the character
     */
    public char sectionTypeCode() {
        return (char) (buffer.getByte(offset + SECTION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * "0":N/A, "1": stock overhead investment org. "2": derivative overhead investment org. "3": real-estate overhead investment org. "4": spot goods overhead investment org. "5": short-term financial overh.
     *
     * @return the character
     */
    public char investmentInstitutionTypeCode() {
        return (char) (buffer.getByte(offset + INVESTMENT_INSTITUTION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long basePrice() {
        return Codec.getDigits(buffer, offset + BASE_PRICE_OFFSET, 11);
    }

    /**
     * Yesterday's Closing Price_Type Code (KRX) 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the character
     */
    public char yesterdaysClosingPriceTypeCodeKrx() {
        return (char) (buffer.getByte(offset + YESTERDAYS_CLOSING_PRICE_TYPE_CODE_KRX_OFFSET) & 0xFF);
    }

    /**
     * Yesterday's Closing Price (KRX).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long yesterdaysClosingPriceKrx() {
        return Codec.getDigits(buffer, offset + YESTERDAYS_CLOSING_PRICE_KRX_OFFSET, 11);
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
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long upperLimitPrice() {
        return Codec.getDigits(buffer, offset + UPPER_LIMIT_PRICE_OFFSET, 11);
    }

    /**
     * A price subtracting the price limit from the base price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lowerLimitPrice() {
        return Codec.getDigits(buffer, offset + LOWER_LIMIT_PRICE_OFFSET, 11);
    }

    /**
     * Substitute price of securities as a consignment gurantee money.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long substitutePriceOfSecurities() {
        return Codec.getDigits(buffer, offset + SUBSTITUTE_PRICE_OF_SECURITIES_OFFSET, 11);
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
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long issuingPrice() {
        return Codec.getDigits(buffer, offset + ISSUING_PRICE_OFFSET, 11);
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
     * @return the character
     */
    public char liquidationTrade() {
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
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exercisingPeriod() {
        return exercisingPeriodView.wrap(buffer, offset + EXERCISING_PERIOD_OFFSET);
    }

    /**
     * Exercising Period.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exercisingPeriodRaw() {
        return Codec.getLongBE(buffer, offset + EXERCISING_PERIOD_OFFSET);
    }

    /**
     * Expiration Date for Right.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView expirationDateForRight() {
        return expirationDateForRightView.wrap(buffer, offset + EXPIRATION_DATE_FOR_RIGHT_OFFSET);
    }

    /**
     * Expiration Date for Right.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long expirationDateForRightRaw() {
        return Codec.getLongBE(buffer, offset + EXPIRATION_DATE_FOR_RIGHT_OFFSET);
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
     * Y/N to Credit Order Possibility.
     *
     * @return the character
     */
    public char creditOrderPossibility() {
        return (char) (buffer.getByte(offset + CREDIT_ORDER_POSSIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long limitOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + LIMIT_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long marketPriceOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + MARKET_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long conditionedOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + CONDITIONED_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bestFavorableOrderPermissionTypeCode() {
        return Codec.getDigits(buffer, offset + BEST_FAVORABLE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
    }

    /**
     * Bitwise opration 1: FAS (Fill And Stay) 2: FOK (Fill Or Kill) 4: FAK (Fill And Kill).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long firstBestOrderPermissionType() {
        return Codec.getDigits(buffer, offset + FIRST_BEST_ORDER_PERMISSION_TYPE_OFFSET, 5);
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
     * @return the character
     */
    public char otherStockTypeCode() {
        return (char) (buffer.getByte(offset + OTHER_STOCK_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * National Stock (only for KOSPI).
     *
     * @return the character
     */
    public char nationalStock() {
        return (char) (buffer.getByte(offset + NATIONAL_STOCK_OFFSET) & 0xFF);
    }

    /**
     * An appraised price is a base price of an Issue of which base price is settled with today's single price, and it determines an upper/lower limit price for its opening price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long appraisedPrice() {
        return Codec.getDigits(buffer, offset + APPRAISED_PRICE_OFFSET, 11);
    }

    /**
     * An lower limit price of an issue of which base price is settled with today's single price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lowestOrderPrice() {
        return Codec.getDigits(buffer, offset + LOWEST_ORDER_PRICE_OFFSET, 11);
    }

    /**
     * An upper limit price of an issue of which base price is settled with today's single price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long highestOrderPrice() {
        return Codec.getDigits(buffer, offset + HIGHEST_ORDER_PRICE_OFFSET, 11);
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
     * @return the character
     */
    public char reiTsTypeCode() {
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
     * @return the character
     */
    public char marketMakingPossibility() {
        return (char) (buffer.getByte(offset + MARKET_MAKING_POSSIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Closing Price Trading Possibility in the After Hours.
     *
     * @return the character
     */
    public char closingPriceTradingPossibilityInTheAfterHours() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_TRADING_POSSIBILITY_IN_THE_AFTER_HOURS_OFFSET) & 0xFF);
    }

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     *
     * @return the character
     */
    public char closingPriceTradingInThePreOpeningMarket() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Block Trading in the Pre-opening Market.
     *
     * @return the character
     */
    public char blockTradingInThePreOpeningMarket() {
        return (char) (buffer.getByte(offset + BLOCK_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Basket Trading in the Pre-opening Market.
     *
     * @return the character
     */
    public char basketTradingInThePreOpeningMarket() {
        return (char) (buffer.getByte(offset + BASKET_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Announcement of Estimated Trading Price.
     *
     * @return the character
     */
    public char announcementOfEstimatedTradingPrice() {
        return (char) (buffer.getByte(offset + ANNOUNCEMENT_OF_ESTIMATED_TRADING_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to Short Selling.
     *
     * @return the character
     */
    public char shortSelling() {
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
     * @return the character
     */
    public char regs() {
        return (char) (buffer.getByte(offset + REGS_OFFSET) & 0xFF);
    }

    /**
     * Y/N to SPAC (Special Purpose Acquisition Company).
     *
     * @return the character
     */
    public char spac() {
        return (char) (buffer.getByte(offset + SPAC_OFFSET) & 0xFF);
    }

    /**
     * 0: N/A 1: Non-taxation changed 2: Dividend Income Tax(Holding Period Tax) 3: Securities transaction tax(Corporate Type ETF) 4: Dividend Income Tax(Foreign Stock Investment ETF) 5: Dividend Income Tax(.
     *
     * @return the character
     */
    public char taxTypeCode() {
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
     * @return the character
     */
    public char investmentCautionIssue() {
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
     * @return the character
     */
    public char shortTermOverheatIssueTypeCode() {
        return (char) (buffer.getByte(offset + SHORT_TERM_OVERHEAT_ISSUE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * ETF's underlying assets replication methods type code P:Physical Replication S:Synthetic Replication A:Active.
     *
     * @return the character
     */
    public char etfReplicationMethodsTypeCode() {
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
     * Distribution Type Code 01: Unpaid 02: Paid(indicative value is applied) 03: Paid(indicative value is not applied) 04: Paid(reinvestment) 05: Paid(others).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView distributionTypeCode() {
        return distributionTypeCodeView.wrap(buffer, offset + DISTRIBUTION_TYPE_CODE_OFFSET);
    }

    /**
     * Distribution Type Code 01: Unpaid 02: Paid(indicative value is applied) 03: Paid(indicative value is not applied) 04: Paid(reinvestment) 05: Paid(others).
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
     * ETP Product Type Code 1. ETF(Investment Company type) 2. ETF(Beneficiary Fund type) 3. ETN 4. Stop-Loss ETN.
     *
     * @return the character
     */
    public char etpProductTypeCode() {
        return (char) (buffer.getByte(offset + ETP_PRODUCT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Index Calculation Institution_Type Code 01: KRX 02: FnGuide 03: SP 04: KIS Pricing 05: MSCI 06: CSI 07: Korean Asset Pricing(KAP) 08: WiseFn 09: HangSeng 10: TSE(Tokyo Stock Exchange) 11: Markit 12: S.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexCalculationInstitutionTypeCode() {
        return indexCalculationInstitutionTypeCodeView.wrap(buffer, offset + INDEX_CALCULATION_INSTITUTION_TYPE_CODE_OFFSET);
    }

    /**
     * Index Calculation Institution_Type Code 01: KRX 02: FnGuide 03: SP 04: KIS Pricing 05: MSCI 06: CSI 07: Korean Asset Pricing(KAP) 08: WiseFn 09: HangSeng 10: TSE(Tokyo Stock Exchange) 11: Markit 12: S.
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
     * ## Code Value ## P1: General (1) P2: 2X Leverage (2) P3: 3X Leverage (3) PA: 0.5X Leverage (0.5) PB: 1.5X Leverage (1.5) PC: 2.5X Leverage (2.5) N1: 1X Inverse (-1) N2: 2X Inverse (-2) N3: 2X Inverse.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trackingIndexLeverageInverseTypeCode() {
        return trackingIndexLeverageInverseTypeCodeView.wrap(buffer, offset + TRACKING_INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET);
    }

    /**
     * ## Code Value ## P1: General (1) P2: 2X Leverage (2) P3: 3X Leverage (3) PA: 0.5X Leverage (0.5) PB: 1.5X Leverage (1.5) PC: 2.5X Leverage (2.5) N1: 1X Inverse (-1) N2: 2X Inverse (-2) N3: 2X Inverse.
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
     * ## Code Value ## P1: General (1) P2: 2X Leverage (2) P3: 3X Leverage (3) PA: 0.5X Leverage (0.5) PB: 1.5X Leverage (1.5) PC: 2.5X Leverage (2.5) N1: 1X Inverse (-1) N2: 2X Inverse (-2) N3: 2X Inverse.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceIndexLeverageInverseTypeCode() {
        return referenceIndexLeverageInverseTypeCodeView.wrap(buffer, offset + REFERENCE_INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET);
    }

    /**
     * ## Code Value ## P1: General (1) P2: 2X Leverage (2) P3: 3X Leverage (3) PA: 0.5X Leverage (0.5) PB: 1.5X Leverage (1.5) PC: 2.5X Leverage (2.5) N1: 1X Inverse (-1) N2: 2X Inverse (-2) N3: 2X Inverse.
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
     * LP Order.
     *
     * @return the character
     */
    public char lpOrder() {
        return (char) (buffer.getByte(offset + LP_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Low Liquidity.
     *
     * @return the character
     */
    public char lowLiquidity() {
        return (char) (buffer.getByte(offset + LOW_LIQUIDITY_OFFSET) & 0xFF);
    }

    /**
     * Abnormal Rise.
     *
     * @return the character
     */
    public char abnormalRise() {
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
     * @return the character
     */
    public char investmentPrecautionIssue() {
        return (char) (buffer.getByte(offset + INVESTMENT_PRECAUTION_ISSUE_OFFSET) & 0xFF);
    }

    /**
     * Preferred Stocks with lesser shares.
     *
     * @return the character
     */
    public char preferredStocksWithLesserShares() {
        return (char) (buffer.getByte(offset + PREFERRED_STOCKS_WITH_LESSER_SHARES_OFFSET) & 0xFF);
    }

    /**
     * SPAC Merger.
     *
     * @return the character
     */
    public char spacMerger() {
        return (char) (buffer.getByte(offset + SPAC_MERGER_OFFSET) & 0xFF);
    }

    /**
     * Segment type code.
     *
     * @return the character
     */
    public char segmentTypeCode() {
        return (char) (buffer.getByte(offset + SEGMENT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to after-market possibility.
     *
     * @return the character
     */
    public char afterMarketPossibility() {
        return (char) (buffer.getByte(offset + AFTER_MARKET_POSSIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Information whether it is selected issue for trading on competitive trading.
     *
     * @return the character
     */
    public char choiceOnCompetitiveTrading() {
        return (char) (buffer.getByte(offset + CHOICE_ON_COMPETITIVE_TRADING_OFFSET) & 0xFF);
    }

    /**
     * Information whether the trading limit for the issue on competitive trading has been reached, resulting in trading restriction.
     *
     * @return the character
     */
    public char limitOnCompetitiveTradingVolume() {
        return (char) (buffer.getByte(offset + LIMIT_ON_COMPETITIVE_TRADING_VOLUME_OFFSET) & 0xFF);
    }

    /**
     * Information whether events prohibiting trading on the competitive trading board have occurred.
     *
     * @return the character
     */
    public char occurrenceOfReasonsProhibitingCompetitiveTrading() {
        return (char) (buffer.getByte(offset + OCCURRENCE_OF_REASONS_PROHIBITING_COMPETITIVE_TRADING_OFFSET) & 0xFF);
    }

    /**
     * Final approval for trading on the competitive trading board.
     *
     * @return the character
     */
    public char approvalOnCompetitiveTrading() {
        return (char) (buffer.getByte(offset + APPROVAL_ON_COMPETITIVE_TRADING_OFFSET) & 0xFF);
    }

    /**
     * Final approval for trading on the negotiation trading board.
     *
     * @return the character
     */
    public char approvalOnNegotiationTrading() {
        return (char) (buffer.getByte(offset + APPROVAL_ON_NEGOTIATION_TRADING_OFFSET) & 0xFF);
    }

    /**
     * Yesterday's Closing Price_Type Code (NXT) 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the character
     */
    public char yesterdaysClosingPriceTypeCodeNxt() {
        return (char) (buffer.getByte(offset + YESTERDAYS_CLOSING_PRICE_TYPE_CODE_NXT_OFFSET) & 0xFF);
    }

    /**
     * Yesterday's Closing Price (NXT).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long yesterdaysClosingPriceNxt() {
        return Codec.getDigits(buffer, offset + YESTERDAYS_CLOSING_PRICE_NXT_OFFSET, 11);
    }

    /**
     * Definition of tradable sessions on the competitive trading boards.(Bitwise operation) 1: Pre Market 2: Main Market 4: After Market 8: Closing Price Board.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long competitionBoardTradePermissionCode() {
        return Codec.getDigits(buffer, offset + COMPETITION_BOARD_TRADE_PERMISSION_CODE_OFFSET, 5);
    }

    /**
     * Y/N on whether Negotiation Trading is allowed before the main-market opens.
     *
     * @return the character
     */
    public char negotiationPossibleOrNotBeforeMainMarket() {
        return (char) (buffer.getByte(offset + NEGOTIATION_POSSIBLE_OR_NOT_BEFORE_MAIN_MARKET_OFFSET) & 0xFF);
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the character
     */
    public char endKeyword() {
        return (char) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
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
        builder.append(", aDesignatedNumberForAnIssueFromKrx=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET, 6);
        builder.append(", abbreviatedIssueCode=").append(abbreviatedIssueCode());
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        builder.append(", abbreviatedIssueNameInEn=").append(abbreviatedIssueNameInEn());
        builder.append(", groupNumber=").append(groupNumber());
        builder.append(", marketOperationProductId=").append(marketOperationProductId());
        builder.append(", securityGroupId=").append(securityGroupId());
        builder.append(", unitTrading=").append(unitTrading());
        builder.append(", rightsTypeCode=").append(rightsTypeCode());
        builder.append(", parValueTypeCode=").append(parValueTypeCode());
        builder.append(", anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice=").append(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice());
        builder.append(", reevaluationReasonCode=").append(reevaluationReasonCode());
        builder.append(", basePriceChange=").append(basePriceChange());
        builder.append(", randomEndTriggerCode=").append(randomEndTriggerCode());
        builder.append(", marketAlert=").append(marketAlert());
        builder.append(", marketAlertTypeCode=").append(marketAlertTypeCode());
        builder.append(", koreaCorporateGovernanceStockPriceIndexKogi=").append(koreaCorporateGovernanceStockPriceIndexKogi());
        builder.append(", issueForAdministration=").append(issueForAdministration());
        builder.append(", unfaithfulDisclosure=").append(unfaithfulDisclosure());
        builder.append(", backDoorListing=").append(backDoorListing());
        builder.append(", tradingHalt=").append(tradingHalt());
        builder.append(", industryId=").append(industryId());
        builder.append(", smallMediumSizedBusiness=").append(smallMediumSizedBusiness());
        builder.append(", sectionTypeCode=").append(sectionTypeCode());
        builder.append(", investmentInstitutionTypeCode=").append(investmentInstitutionTypeCode());
        builder.append(", basePrice=");
        Codec.appendText(builder, buffer, offset + BASE_PRICE_OFFSET, 11);
        builder.append(", yesterdaysClosingPriceTypeCodeKrx=").append(yesterdaysClosingPriceTypeCodeKrx());
        builder.append(", yesterdaysClosingPriceKrx=");
        Codec.appendText(builder, buffer, offset + YESTERDAYS_CLOSING_PRICE_KRX_OFFSET, 11);
        builder.append(", yesterdaysAccumulatedTradingAmount=");
        Codec.appendText(builder, buffer, offset + YESTERDAYS_ACCUMULATED_TRADING_AMOUNT_OFFSET, 12);
        builder.append(", yesterdaysAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + YESTERDAYS_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", upperLimitPrice=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_PRICE_OFFSET, 11);
        builder.append(", lowerLimitPrice=");
        Codec.appendText(builder, buffer, offset + LOWER_LIMIT_PRICE_OFFSET, 11);
        builder.append(", substitutePriceOfSecurities=");
        Codec.appendText(builder, buffer, offset + SUBSTITUTE_PRICE_OF_SECURITIES_OFFSET, 11);
        builder.append(", parValue=");
        Codec.appendText(builder, buffer, offset + PAR_VALUE_OFFSET, 11);
        builder.append(", issuingPrice=");
        Codec.appendText(builder, buffer, offset + ISSUING_PRICE_OFFSET, 11);
        builder.append(", listingDate=");
        Codec.appendText(builder, buffer, offset + LISTING_DATE_OFFSET, 8);
        builder.append(", numberOfListedShares=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LISTED_SHARES_OFFSET, 16);
        builder.append(", liquidationTrade=").append(liquidationTrade());
        builder.append(", theEstablishmentDate=");
        Codec.appendText(builder, buffer, offset + THE_ESTABLISHMENT_DATE_OFFSET, 8);
        builder.append(", maturityDate=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OFFSET, 8);
        builder.append(", exercisingPeriod=").append(exercisingPeriod());
        builder.append(", expirationDateForRight=").append(expirationDateForRight());
        builder.append(", exercisePriceOfElwOrBw=");
        Codec.appendText(builder, buffer, offset + EXERCISE_PRICE_OF_ELW_OR_BW_OFFSET, 13);
        builder.append(", capital=");
        Codec.appendText(builder, buffer, offset + CAPITAL_OFFSET, 22);
        builder.append(", creditOrderPossibility=").append(creditOrderPossibility());
        builder.append(", limitOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + LIMIT_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", marketPriceOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + MARKET_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", conditionedOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + CONDITIONED_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", bestFavorableOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + BEST_FAVORABLE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", firstBestOrderPermissionType=");
        Codec.appendText(builder, buffer, offset + FIRST_BEST_ORDER_PERMISSION_TYPE_OFFSET, 5);
        builder.append(", midPriceOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + MID_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", stopLimitPriceOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + STOP_LIMIT_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", capitalIncreaseTypeCode=").append(capitalIncreaseTypeCode());
        builder.append(", otherStockTypeCode=").append(otherStockTypeCode());
        builder.append(", nationalStock=").append(nationalStock());
        builder.append(", appraisedPrice=");
        Codec.appendText(builder, buffer, offset + APPRAISED_PRICE_OFFSET, 11);
        builder.append(", lowestOrderPrice=");
        Codec.appendText(builder, buffer, offset + LOWEST_ORDER_PRICE_OFFSET, 11);
        builder.append(", highestOrderPrice=");
        Codec.appendText(builder, buffer, offset + HIGHEST_ORDER_PRICE_OFFSET, 11);
        builder.append(", unitOfVolumeInMainBoard=");
        Codec.appendText(builder, buffer, offset + UNIT_OF_VOLUME_IN_MAIN_BOARD_OFFSET, 11);
        builder.append(", lotSizeAfterHoursTrading=");
        Codec.appendText(builder, buffer, offset + LOT_SIZE_AFTER_HOURS_TRADING_OFFSET, 11);
        builder.append(", reiTsTypeCode=").append(reiTsTypeCode());
        builder.append(", targetStockIsinCode=").append(targetStockIsinCode());
        builder.append(", currencyIsoCode=").append(currencyIsoCode());
        builder.append(", countryCode=").append(countryCode());
        builder.append(", marketMakingPossibility=").append(marketMakingPossibility());
        builder.append(", closingPriceTradingPossibilityInTheAfterHours=").append(closingPriceTradingPossibilityInTheAfterHours());
        builder.append(", closingPriceTradingInThePreOpeningMarket=").append(closingPriceTradingInThePreOpeningMarket());
        builder.append(", blockTradingInThePreOpeningMarket=").append(blockTradingInThePreOpeningMarket());
        builder.append(", basketTradingInThePreOpeningMarket=").append(basketTradingInThePreOpeningMarket());
        builder.append(", announcementOfEstimatedTradingPrice=").append(announcementOfEstimatedTradingPrice());
        builder.append(", shortSelling=").append(shortSelling());
        builder.append(", etfTrackingDifference=");
        Codec.appendText(builder, buffer, offset + ETF_TRACKING_DIFFERENCE_OFFSET, 13);
        builder.append(", regs=").append(regs());
        builder.append(", spac=").append(spac());
        builder.append(", taxTypeCode=").append(taxTypeCode());
        builder.append(", appraisalRatioOfSubstitutePrice=");
        Codec.appendText(builder, buffer, offset + APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_OFFSET, 13);
        builder.append(", investmentCautionIssue=").append(investmentCautionIssue());
        builder.append(", delistingDate=");
        Codec.appendText(builder, buffer, offset + DELISTING_DATE_OFFSET, 8);
        builder.append(", shortTermOverheatIssueTypeCode=").append(shortTermOverheatIssueTypeCode());
        builder.append(", etfReplicationMethodsTypeCode=").append(etfReplicationMethodsTypeCode());
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 8);
        builder.append(", distributionTypeCode=").append(distributionTypeCode());
        builder.append(", calculationOfRedemptionPriceStartDate=");
        Codec.appendText(builder, buffer, offset + CALCULATION_OF_REDEMPTION_PRICE_START_DATE_OFFSET, 8);
        builder.append(", calculationOfRedemptionPriceEndDate=");
        Codec.appendText(builder, buffer, offset + CALCULATION_OF_REDEMPTION_PRICE_END_DATE_OFFSET, 8);
        builder.append(", etpProductTypeCode=").append(etpProductTypeCode());
        builder.append(", indexCalculationInstitutionTypeCode=").append(indexCalculationInstitutionTypeCode());
        builder.append(", indexMarketClassificationId=").append(indexMarketClassificationId());
        builder.append(", indexSequenceNumber=").append(indexSequenceNumber());
        builder.append(", trackingIndexLeverageInverseTypeCode=").append(trackingIndexLeverageInverseTypeCode());
        builder.append(", referenceIndexLeverageInverseTypeCode=").append(referenceIndexLeverageInverseTypeCode());
        builder.append(", indexAssetClassificationId1=").append(indexAssetClassificationId1());
        builder.append(", indexAssetClassificationId2=").append(indexAssetClassificationId2());
        builder.append(", ipoUnderwriterMemberNumber=").append(ipoUnderwriterMemberNumber());
        builder.append(", lpOrder=").append(lpOrder());
        builder.append(", lowLiquidity=").append(lowLiquidity());
        builder.append(", abnormalRise=").append(abnormalRise());
        builder.append(", upperLimitQuantity=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_QUANTITY_OFFSET, 23);
        builder.append(", investmentPrecautionIssue=").append(investmentPrecautionIssue());
        builder.append(", preferredStocksWithLesserShares=").append(preferredStocksWithLesserShares());
        builder.append(", spacMerger=").append(spacMerger());
        builder.append(", segmentTypeCode=").append(segmentTypeCode());
        builder.append(", afterMarketPossibility=").append(afterMarketPossibility());
        builder.append(", choiceOnCompetitiveTrading=").append(choiceOnCompetitiveTrading());
        builder.append(", limitOnCompetitiveTradingVolume=").append(limitOnCompetitiveTradingVolume());
        builder.append(", occurrenceOfReasonsProhibitingCompetitiveTrading=").append(occurrenceOfReasonsProhibitingCompetitiveTrading());
        builder.append(", approvalOnCompetitiveTrading=").append(approvalOnCompetitiveTrading());
        builder.append(", approvalOnNegotiationTrading=").append(approvalOnNegotiationTrading());
        builder.append(", yesterdaysClosingPriceTypeCodeNxt=").append(yesterdaysClosingPriceTypeCodeNxt());
        builder.append(", yesterdaysClosingPriceNxt=");
        Codec.appendText(builder, buffer, offset + YESTERDAYS_CLOSING_PRICE_NXT_OFFSET, 11);
        builder.append(", competitionBoardTradePermissionCode=");
        Codec.appendText(builder, buffer, offset + COMPETITION_BOARD_TRADE_PERMISSION_CODE_OFFSET, 5);
        builder.append(", negotiationPossibleOrNotBeforeMainMarket=").append(negotiationPossibleOrNotBeforeMainMarket());
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
