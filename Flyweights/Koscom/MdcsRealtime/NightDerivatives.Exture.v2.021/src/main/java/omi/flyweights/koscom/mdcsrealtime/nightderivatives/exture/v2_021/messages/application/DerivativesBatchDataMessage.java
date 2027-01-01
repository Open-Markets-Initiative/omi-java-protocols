package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.AtmTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.BasePriceAdjustmentTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.BasePriceForTradingTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.BlockTradingTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.DirectionOfPriceLimitExpansionTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EfpTradingItem;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.FlexTradingItem;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.FuturesOptionsTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.LastTradingDay;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.LimitationOfDynamicPrice;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.ListingTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.MarketHolidays;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.PaymentMethods;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.RightsExecutionTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.SpreadTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.SuspendedStocks;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.TradingHalt;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.TypeOfLiquidityProvidingLp;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.YesterdaysClosingPriceTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the DerivativesBatchDataMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Derivatives Batch Data. Comprehensive per-issue reference data dumped at start-of-day for futures, options, and other derivatives.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativesBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivatives Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1313;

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
     * Where {@link #futuresOptionsTypeCode()} starts, from the message's start.
     */
    public static final int FUTURES_OPTIONS_TYPE_CODE_OFFSET = 40;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 41;

    /**
     * Where {@link #abbreviatedIssueCode()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_CODE_OFFSET = 52;

    /**
     * Where {@link #issueName()} starts, from the message's start.
     */
    public static final int ISSUE_NAME_OFFSET = 61;

    /**
     * Where {@link #abbreviatedIssueName()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_OFFSET = 141;

    /**
     * Where {@link #englishIssueName()} starts, from the message's start.
     */
    public static final int ENGLISH_ISSUE_NAME_OFFSET = 181;

    /**
     * Where {@link #abbreviatedIssueNameInEn()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_IN_EN_OFFSET = 261;

    /**
     * Where {@link #marketOperationProductId()} starts, from the message's start.
     */
    public static final int MARKET_OPERATION_PRODUCT_ID_OFFSET = 301;

    /**
     * Where {@link #listingDate()} starts, from the message's start.
     */
    public static final int LISTING_DATE_OFFSET = 304;

    /**
     * Where {@link #delistingDate()} starts, from the message's start.
     */
    public static final int DELISTING_DATE_OFFSET = 312;

    /**
     * Where {@link #spreadTypeCode()} starts, from the message's start.
     */
    public static final int SPREAD_TYPE_CODE_OFFSET = 320;

    /**
     * Where {@link #paymentMethods()} starts, from the message's start.
     */
    public static final int PAYMENT_METHODS_OFFSET = 321;

    /**
     * Where {@link #directionOfPriceLimitExpansionTypeCode()} starts, from the message's start.
     */
    public static final int DIRECTION_OF_PRICE_LIMIT_EXPANSION_TYPE_CODE_OFFSET = 322;

    /**
     * Where {@link #finalStageOfPriceLimitExpansion()} starts, from the message's start.
     */
    public static final int FINAL_STAGE_OF_PRICE_LIMIT_EXPANSION_OFFSET = 323;

    /**
     * Where {@link #upperPriceLimit1StStage()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_LIMIT_1_ST_STAGE_OFFSET = 326;

    /**
     * Where {@link #upperPriceLimit2NdStage()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_LIMIT_2_ND_STAGE_OFFSET = 337;

    /**
     * Where {@link #upperPriceLimit3RdStage()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_LIMIT_3_RD_STAGE_OFFSET = 348;

    /**
     * Where {@link #lowerPriceLimit1StStage()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_LIMIT_1_ST_STAGE_OFFSET = 359;

    /**
     * Where {@link #lowerPriceLimit2NdStage()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_LIMIT_2_ND_STAGE_OFFSET = 370;

    /**
     * Where {@link #lowerPriceLimit3RdStage()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_LIMIT_3_RD_STAGE_OFFSET = 381;

    /**
     * Where {@link #basePrice()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OFFSET = 392;

    /**
     * Where {@link #underlyingAssetId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_ID_OFFSET = 403;

    /**
     * Where {@link #rightsExecutionTypeCode()} starts, from the message's start.
     */
    public static final int RIGHTS_EXECUTION_TYPE_CODE_OFFSET = 406;

    /**
     * Where {@link #spreadCompositionCode()} starts, from the message's start.
     */
    public static final int SPREAD_COMPOSITION_CODE_OFFSET = 407;

    /**
     * Where {@link #spreadIssueIsin1()} starts, from the message's start.
     */
    public static final int SPREAD_ISSUE_ISIN_1_OFFSET = 409;

    /**
     * Where {@link #spreadIssueIsin2()} starts, from the message's start.
     */
    public static final int SPREAD_ISSUE_ISIN_2_OFFSET = 421;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 433;

    /**
     * Where {@link #lastPaymentDate()} starts, from the message's start.
     */
    public static final int LAST_PAYMENT_DATE_OFFSET = 441;

    /**
     * Where {@link #sequenceNumberForDeliveryMonth()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_FOR_DELIVERY_MONTH_OFFSET = 449;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 452;

    /**
     * Where {@link #exercisePrice()} starts, from the message's start.
     */
    public static final int EXERCISE_PRICE_OFFSET = 460;

    /**
     * The decimal places of {@link #exercisePrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #basePriceAdjustmentTypeCode()} starts, from the message's start.
     */
    public static final int BASE_PRICE_ADJUSTMENT_TYPE_CODE_OFFSET = 478;

    /**
     * Where {@link #tradingUnit()} starts, from the message's start.
     */
    public static final int TRADING_UNIT_OFFSET = 479;

    /**
     * The decimal places of {@link #tradingUnit()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TRADING_UNIT_DECIMALS = 8;

    /**
     * Where {@link #tradingMultiplier()} starts, from the message's start.
     */
    public static final int TRADING_MULTIPLIER_OFFSET = 501;

    /**
     * The decimal places of {@link #tradingMultiplier()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TRADING_MULTIPLIER_DECIMALS = 8;

    /**
     * Where {@link #typeOfLiquidityProvidingLp()} starts, from the message's start.
     */
    public static final int TYPE_OF_LIQUIDITY_PROVIDING_LP_OFFSET = 523;

    /**
     * Where {@link #listingTypeCode()} starts, from the message's start.
     */
    public static final int LISTING_TYPE_CODE_OFFSET = 524;

    /**
     * Where {@link #atm()} starts, from the message's start.
     */
    public static final int ATM_OFFSET = 525;

    /**
     * Where {@link #adjustmentReasonCode()} starts, from the message's start.
     */
    public static final int ADJUSTMENT_REASON_CODE_OFFSET = 536;

    /**
     * Where {@link #isinOfUnderlyingAsset()} starts, from the message's start.
     */
    public static final int ISIN_OF_UNDERLYING_ASSET_OFFSET = 538;

    /**
     * Where {@link #closingPriceOfUnderlyingAsset()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OF_UNDERLYING_ASSET_OFFSET = 550;

    /**
     * Where {@link #remainingDays()} starts, from the message's start.
     */
    public static final int REMAINING_DAYS_OFFSET = 561;

    /**
     * Where {@link #adjustedBasePrice()} starts, from the message's start.
     */
    public static final int ADJUSTED_BASE_PRICE_OFFSET = 569;

    /**
     * The decimal places of {@link #adjustedBasePrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ADJUSTED_BASE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #basePriceTypeCode()} starts, from the message's start.
     */
    public static final int BASE_PRICE_TYPE_CODE_OFFSET = 587;

    /**
     * Where {@link #basePriceForTradingTypeCode()} starts, from the message's start.
     */
    public static final int BASE_PRICE_FOR_TRADING_TYPE_CODE_OFFSET = 589;

    /**
     * Where {@link #previousDaysAdjustedClosingPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_ADJUSTED_CLOSING_PRICE_OFFSET = 590;

    /**
     * The decimal places of {@link #previousDaysAdjustedClosingPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_ADJUSTED_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #blockTradingTypeCode()} starts, from the message's start.
     */
    public static final int BLOCK_TRADING_TYPE_CODE_OFFSET = 608;

    /**
     * Where {@link #previousDaysBpmm()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_BPMM_OFFSET = 609;

    /**
     * The decimal places of {@link #previousDaysBpmm()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_BPMM_DECIMALS = 3;

    /**
     * Where {@link #basePriceOfClearingMarginsTypeCode()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OF_CLEARING_MARGINS_TYPE_CODE_OFFSET = 632;

    /**
     * Where {@link #theoreticalSettlementPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_SETTLEMENT_PRICE_OFFSET = 634;

    /**
     * The decimal places of {@link #theoreticalSettlementPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_SETTLEMENT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #baseTheoreticalPrice()} starts, from the message's start.
     */
    public static final int BASE_THEORETICAL_PRICE_OFFSET = 650;

    /**
     * The decimal places of {@link #baseTheoreticalPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BASE_THEORETICAL_PRICE_DECIMALS = 6;

    /**
     * Where {@link #previousDaysSettlementPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_SETTLEMENT_PRICE_OFFSET = 666;

    /**
     * The decimal places of {@link #previousDaysSettlementPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #tradingHalt()} starts, from the message's start.
     */
    public static final int TRADING_HALT_OFFSET = 684;

    /**
     * Where {@link #futuresCircuitBreakersUpperLimitPrice()} starts, from the message's start.
     */
    public static final int FUTURES_CIRCUIT_BREAKERS_UPPER_LIMIT_PRICE_OFFSET = 685;

    /**
     * Where {@link #futuresCircuitBreakersLowerLimitPrice()} starts, from the message's start.
     */
    public static final int FUTURES_CIRCUIT_BREAKERS_LOWER_LIMIT_PRICE_OFFSET = 696;

    /**
     * Where {@link #exercisePriceForDisplayingNotForTrading()} starts, from the message's start.
     */
    public static final int EXERCISE_PRICE_FOR_DISPLAYING_NOT_FOR_TRADING_OFFSET = 707;

    /**
     * The decimal places of {@link #exercisePriceForDisplayingNotForTrading()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_PRICE_FOR_DISPLAYING_NOT_FOR_TRADING_DECIMALS = 8;

    /**
     * Where {@link #atmTypeCode()} starts, from the message's start.
     */
    public static final int ATM_TYPE_CODE_OFFSET = 725;

    /**
     * Where {@link #lastTradingDay()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DAY_OFFSET = 726;

    /**
     * Where {@link #dividendValueForSettlementPrice()} starts, from the message's start.
     */
    public static final int DIVIDEND_VALUE_FOR_SETTLEMENT_PRICE_OFFSET = 727;

    /**
     * The decimal places of {@link #dividendValueForSettlementPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DIVIDEND_VALUE_FOR_SETTLEMENT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #yesterdaysClosingPrice()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_OFFSET = 743;

    /**
     * Where {@link #yesterdaysClosingPriceTypeCode()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_TYPE_CODE_OFFSET = 754;

    /**
     * Where {@link #previousDaysOpeningPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_OPENING_PRICE_OFFSET = 755;

    /**
     * Where {@link #previousDaysHighPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_HIGH_PRICE_OFFSET = 766;

    /**
     * Where {@link #previousDaysLowPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_LOW_PRICE_OFFSET = 777;

    /**
     * Where {@link #theFirstTradingDate()} starts, from the message's start.
     */
    public static final int THE_FIRST_TRADING_DATE_OFFSET = 788;

    /**
     * Where {@link #theLastTradingTime()} starts, from the message's start.
     */
    public static final int THE_LAST_TRADING_TIME_OFFSET = 796;

    /**
     * Where {@link #settlementPriceTypeCode()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_TYPE_CODE_OFFSET = 805;

    /**
     * Where {@link #disparateRatio()} starts, from the message's start.
     */
    public static final int DISPARATE_RATIO_OFFSET = 807;

    /**
     * The decimal places of {@link #disparateRatio()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DISPARATE_RATIO_DECIMALS = 6;

    /**
     * Where {@link #previousDaysOpenInterest()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_OPEN_INTEREST_OFFSET = 820;

    /**
     * Where {@link #previousDaysBestAsk()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_BEST_ASK_OFFSET = 832;

    /**
     * Where {@link #previousDaysBestBid()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_BEST_BID_OFFSET = 843;

    /**
     * Where {@link #impliedVolatility()} starts, from the message's start.
     */
    public static final int IMPLIED_VOLATILITY_OFFSET = 854;

    /**
     * The decimal places of {@link #impliedVolatility()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int IMPLIED_VOLATILITY_DECIMALS = 4;

    /**
     * Where {@link #theHighestPremiumOfTheLifetime()} starts, from the message's start.
     */
    public static final int THE_HIGHEST_PREMIUM_OF_THE_LIFETIME_OFFSET = 865;

    /**
     * Where {@link #theLowestPremiumOfTheLifetime()} starts, from the message's start.
     */
    public static final int THE_LOWEST_PREMIUM_OF_THE_LIFETIME_OFFSET = 876;

    /**
     * Where {@link #theHighestPremiumInAYear()} starts, from the message's start.
     */
    public static final int THE_HIGHEST_PREMIUM_IN_A_YEAR_OFFSET = 887;

    /**
     * Where {@link #theLowestPremiumInAYear()} starts, from the message's start.
     */
    public static final int THE_LOWEST_PREMIUM_IN_A_YEAR_OFFSET = 898;

    /**
     * Where {@link #theDateOfTheHighestPremiumOfTheLifetime()} starts, from the message's start.
     */
    public static final int THE_DATE_OF_THE_HIGHEST_PREMIUM_OF_THE_LIFETIME_OFFSET = 909;

    /**
     * Where {@link #theDateOfTheLowestPremiumOfTheLifetime()} starts, from the message's start.
     */
    public static final int THE_DATE_OF_THE_LOWEST_PREMIUM_OF_THE_LIFETIME_OFFSET = 917;

    /**
     * Where {@link #theDateOfTheHighestPremiumInAYear()} starts, from the message's start.
     */
    public static final int THE_DATE_OF_THE_HIGHEST_PREMIUM_IN_A_YEAR_OFFSET = 925;

    /**
     * Where {@link #theDateOfTheLowestPremiumInAYear()} starts, from the message's start.
     */
    public static final int THE_DATE_OF_THE_LOWEST_PREMIUM_IN_A_YEAR_OFFSET = 933;

    /**
     * Where {@link #numberOfListingDaysPerYear()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LISTING_DAYS_PER_YEAR_OFFSET = 941;

    /**
     * Where {@link #numberOfTradingDaysPerMonth()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADING_DAYS_PER_MONTH_OFFSET = 949;

    /**
     * Where {@link #numberOfTradingDaysPerYear()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADING_DAYS_PER_YEAR_OFFSET = 957;

    /**
     * Where {@link #numberOfPreviousDaysTrading()} starts, from the message's start.
     */
    public static final int NUMBER_OF_PREVIOUS_DAYS_TRADING_OFFSET = 965;

    /**
     * Where {@link #yesterdaysAccumulatedTradingAmount()} starts, from the message's start.
     */
    public static final int YESTERDAYS_ACCUMULATED_TRADING_AMOUNT_OFFSET = 980;

    /**
     * Where {@link #yesterdaysAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int YESTERDAYS_ACCUMULATED_TRADING_VALUE_OFFSET = 992;

    /**
     * The decimal places of {@link #yesterdaysAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int YESTERDAYS_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #previousDaysTotalAccumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_TOTAL_ACCUMULATED_TRADING_VOLUME_OFFSET = 1014;

    /**
     * Where {@link #previousDaysTotalAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_TOTAL_ACCUMULATED_TRADING_VALUE_OFFSET = 1029;

    /**
     * The decimal places of {@link #previousDaysTotalAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_TOTAL_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #interestRate()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_OFFSET = 1051;

    /**
     * The decimal places of {@link #interestRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int INTEREST_RATE_DECIMALS = 6;

    /**
     * Where {@link #openInterestLimitQuantity()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_LIMIT_QUANTITY_OFFSET = 1062;

    /**
     * Where {@link #underlyingAssetProductId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_PRODUCT_ID_OFFSET = 1077;

    /**
     * Where {@link #offsetRateOfAssetGroup()} starts, from the message's start.
     */
    public static final int OFFSET_RATE_OF_ASSET_GROUP_OFFSET = 1081;

    /**
     * The decimal places of {@link #offsetRateOfAssetGroup()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int OFFSET_RATE_OF_ASSET_GROUP_DECIMALS = 2;

    /**
     * Where {@link #limitOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int LIMIT_ORDER_PERMISSION_TYPE_CODE_OFFSET = 1092;

    /**
     * Where {@link #marketPriceOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int MARKET_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET = 1097;

    /**
     * Where {@link #conditionedOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int CONDITIONED_ORDER_PERMISSION_TYPE_CODE_OFFSET = 1102;

    /**
     * Where {@link #bestFavorableOrderPermissionTypeCode()} starts, from the message's start.
     */
    public static final int BEST_FAVORABLE_ORDER_PERMISSION_TYPE_CODE_OFFSET = 1107;

    /**
     * Where {@link #efpTradingItem()} starts, from the message's start.
     */
    public static final int EFP_TRADING_ITEM_OFFSET = 1112;

    /**
     * Where {@link #flexTradingItem()} starts, from the message's start.
     */
    public static final int FLEX_TRADING_ITEM_OFFSET = 1113;

    /**
     * Where {@link #efpTradingVolume()} starts, from the message's start.
     */
    public static final int EFP_TRADING_VOLUME_OFFSET = 1114;

    /**
     * Where {@link #efpTradingValue()} starts, from the message's start.
     */
    public static final int EFP_TRADING_VALUE_OFFSET = 1126;

    /**
     * The decimal places of {@link #efpTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EFP_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #marketHolidays()} starts, from the message's start.
     */
    public static final int MARKET_HOLIDAYS_OFFSET = 1148;

    /**
     * Where {@link #limitationOfDynamicPrice()} starts, from the message's start.
     */
    public static final int LIMITATION_OF_DYNAMIC_PRICE_OFFSET = 1149;

    /**
     * Where {@link #gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue()} starts, from the message's start.
     */
    public static final int GAP_BETWEEN_UPPER_LIMIT_PRICE_OF_DYNAMIC_PRICE_AND_TRADING_VALUE_OFFSET = 1150;

    /**
     * Where {@link #gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue()} starts, from the message's start.
     */
    public static final int GAP_BETWEEN_LOWER_LIMIT_PRICE_OF_DYNAMIC_PRICE_AND_TRADING_VALUE_OFFSET = 1161;

    /**
     * Where {@link #underlyingAssetMarketId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_MARKET_ID_OFFSET = 1172;

    /**
     * Where {@link #upperLimitQuantity()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_QUANTITY_OFFSET = 1175;

    /**
     * The decimal places of {@link #upperLimitQuantity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UPPER_LIMIT_QUANTITY_DECIMALS = 3;

    /**
     * Where {@link #lowerLimitQuantity()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_QUANTITY_OFFSET = 1198;

    /**
     * The decimal places of {@link #lowerLimitQuantity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LOWER_LIMIT_QUANTITY_DECIMALS = 3;

    /**
     * Where {@link #upperLimitQuantityForBlockTrade()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_OFFSET = 1221;

    /**
     * The decimal places of {@link #upperLimitQuantityForBlockTrade()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UPPER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_DECIMALS = 3;

    /**
     * Where {@link #lowerLimitQuantityForBlockTrade()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_OFFSET = 1244;

    /**
     * The decimal places of {@link #lowerLimitQuantityForBlockTrade()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LOWER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_DECIMALS = 3;

    /**
     * Where {@link #baseProductId()} starts, from the message's start.
     */
    public static final int BASE_PRODUCT_ID_OFFSET = 1267;

    /**
     * Where {@link #subsidiaryProductId()} starts, from the message's start.
     */
    public static final int SUBSIDIARY_PRODUCT_ID_OFFSET = 1278;

    /**
     * Where {@link #numberOfIssuesForBaseProduct()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_FOR_BASE_PRODUCT_OFFSET = 1289;

    /**
     * Where {@link #numberOfIssuesForSubsidiaryProduct()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_FOR_SUBSIDIARY_PRODUCT_OFFSET = 1295;

    /**
     * Where {@link #settlementWeek()} starts, from the message's start.
     */
    public static final int SETTLEMENT_WEEK_OFFSET = 1301;

    /**
     * Where {@link #suspendedStocks()} starts, from the message's start.
     */
    public static final int SUSPENDED_STOCKS_OFFSET = 1303;

    /**
     * Where {@link #designationDateForSuspendedStocks()} starts, from the message's start.
     */
    public static final int DESIGNATION_DATE_FOR_SUSPENDED_STOCKS_OFFSET = 1304;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 1312;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView productIdView = new TextView(11, (byte) ' ', false, true);

    private final TextView abbreviatedIssueCodeView = new TextView(9, (byte) ' ', false, true);

    private final TextView issueNameView = new TextView(80, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView englishIssueNameView = new TextView(80, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameInEnView = new TextView(40, (byte) ' ', false, true);

    private final TextView marketOperationProductIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView upperPriceLimit1StStageView = new TextView(11, (byte) '0', true, false);

    private final TextView upperPriceLimit2NdStageView = new TextView(11, (byte) '0', true, false);

    private final TextView upperPriceLimit3RdStageView = new TextView(11, (byte) '0', true, false);

    private final TextView lowerPriceLimit1StStageView = new TextView(11, (byte) '0', true, false);

    private final TextView lowerPriceLimit2NdStageView = new TextView(11, (byte) '0', true, false);

    private final TextView lowerPriceLimit3RdStageView = new TextView(11, (byte) '0', true, false);

    private final TextView basePriceView = new TextView(11, (byte) '0', true, false);

    private final TextView underlyingAssetIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView spreadCompositionCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView spreadIssueIsin1View = new TextView(12, (byte) ' ', false, true);

    private final TextView spreadIssueIsin2View = new TextView(12, (byte) ' ', false, true);

    private final TextView atmView = new TextView(11, (byte) '0', true, false);

    private final TextView adjustmentReasonCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinOfUnderlyingAssetView = new TextView(12, (byte) ' ', false, true);

    private final TextView closingPriceOfUnderlyingAssetView = new TextView(11, (byte) '0', true, false);

    private final TextView basePriceTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView basePriceOfClearingMarginsTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView futuresCircuitBreakersUpperLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView futuresCircuitBreakersLowerLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView yesterdaysClosingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView previousDaysOpeningPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView previousDaysHighPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView previousDaysLowPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView settlementPriceTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView previousDaysBestAskView = new TextView(11, (byte) '0', true, false);

    private final TextView previousDaysBestBidView = new TextView(11, (byte) '0', true, false);

    private final TextView theHighestPremiumOfTheLifetimeView = new TextView(11, (byte) '0', true, false);

    private final TextView theLowestPremiumOfTheLifetimeView = new TextView(11, (byte) '0', true, false);

    private final TextView theHighestPremiumInAYearView = new TextView(11, (byte) '0', true, false);

    private final TextView theLowestPremiumInAYearView = new TextView(11, (byte) '0', true, false);

    private final TextView underlyingAssetProductIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValueView = new TextView(11, (byte) '0', true, false);

    private final TextView gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValueView = new TextView(11, (byte) '0', true, false);

    private final TextView underlyingAssetMarketIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView baseProductIdView = new TextView(11, (byte) ' ', false, true);

    private final TextView subsidiaryProductIdView = new TextView(11, (byte) ' ', false, true);

    private final TextView settlementWeekView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativesBatchDataMessage() {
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
     * 0: N/A C: Call Options F: Futures P: Put Options.
     *
     * @return the value, or null when the protocol declares none for {@link #futuresOptionsTypeCodeRaw()}
     */
    public FuturesOptionsTypeCode futuresOptionsTypeCode() {
        return FuturesOptionsTypeCode.get(futuresOptionsTypeCodeRaw());
    }

    /**
     * 0: N/A C: Call Options F: Futures P: Put Options.
     *
     * @return the value as it was sent
     */
    public char futuresOptionsTypeCodeRaw() {
        return (char) (buffer.getByte(offset + FUTURES_OPTIONS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Product ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productId() {
        return productIdView.wrap(buffer, offset + PRODUCT_ID_OFFSET);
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
     * Issue Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueName() {
        return issueNameView.wrap(buffer, offset + ISSUE_NAME_OFFSET);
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
     * English Issue Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView englishIssueName() {
        return englishIssueNameView.wrap(buffer, offset + ENGLISH_ISSUE_NAME_OFFSET);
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
     * Listing Date of derivatives(CLASS) or issues.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long listingDate() {
        return Codec.getClock(buffer, offset + LISTING_DATE_OFFSET, 8, "yyyyoodd");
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
     * F: Farther month contract(Time spread) N: Nearby month contract(Time spread H: High Price Contract (Money Spread) L: Low Price Contract (Money Spread) C: Short-term contract(Intercommodity spread).
     *
     * @return the value, or null when the protocol declares none for {@link #spreadTypeCodeRaw()}
     */
    public SpreadTypeCode spreadTypeCode() {
        return SpreadTypeCode.get(spreadTypeCodeRaw());
    }

    /**
     * F: Farther month contract(Time spread) N: Nearby month contract(Time spread H: High Price Contract (Money Spread) L: Low Price Contract (Money Spread) C: Short-term contract(Intercommodity spread).
     *
     * @return the value as it was sent
     */
    public char spreadTypeCodeRaw() {
        return (char) (buffer.getByte(offset + SPREAD_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the value, or null when the protocol declares none for {@link #paymentMethodsRaw()}
     */
    public PaymentMethods paymentMethods() {
        return PaymentMethods.get(paymentMethodsRaw());
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the value as it was sent
     */
    public char paymentMethodsRaw() {
        return (char) (buffer.getByte(offset + PAYMENT_METHODS_OFFSET) & 0xFF);
    }

    /**
     * A direction of a price limit to expand, if it expands by several stages. X: N/A F: Forward B: Backward T: Two-way.
     *
     * @return the value, or null when the protocol declares none for {@link #directionOfPriceLimitExpansionTypeCodeRaw()}
     */
    public DirectionOfPriceLimitExpansionTypeCode directionOfPriceLimitExpansionTypeCode() {
        return DirectionOfPriceLimitExpansionTypeCode.get(directionOfPriceLimitExpansionTypeCodeRaw());
    }

    /**
     * A direction of a price limit to expand, if it expands by several stages. X: N/A F: Forward B: Backward T: Two-way.
     *
     * @return the value as it was sent
     */
    public char directionOfPriceLimitExpansionTypeCodeRaw() {
        return (char) (buffer.getByte(offset + DIRECTION_OF_PRICE_LIMIT_EXPANSION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Final stage of price limit expansion when a limit expands by several stages.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long finalStageOfPriceLimitExpansion() {
        return Codec.getDigits(buffer, offset + FINAL_STAGE_OF_PRICE_LIMIT_EXPANSION_OFFSET, 3);
    }

    /**
     * A price adding the first stage of the price limit to the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperPriceLimit1StStage() {
        return upperPriceLimit1StStageView.wrap(buffer, offset + UPPER_PRICE_LIMIT_1_ST_STAGE_OFFSET);
    }

    /**
     * A price adding the second stage of the price limit to the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperPriceLimit2NdStage() {
        return upperPriceLimit2NdStageView.wrap(buffer, offset + UPPER_PRICE_LIMIT_2_ND_STAGE_OFFSET);
    }

    /**
     * A price adding the third stage of the price limit to the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperPriceLimit3RdStage() {
        return upperPriceLimit3RdStageView.wrap(buffer, offset + UPPER_PRICE_LIMIT_3_RD_STAGE_OFFSET);
    }

    /**
     * A price subtracting the first stage of the price limit from the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerPriceLimit1StStage() {
        return lowerPriceLimit1StStageView.wrap(buffer, offset + LOWER_PRICE_LIMIT_1_ST_STAGE_OFFSET);
    }

    /**
     * A price subtracting the second stage of the price limit from the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerPriceLimit2NdStage() {
        return lowerPriceLimit2NdStageView.wrap(buffer, offset + LOWER_PRICE_LIMIT_2_ND_STAGE_OFFSET);
    }

    /**
     * A price subtracting the third stage of the price limit from the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerPriceLimit3RdStage() {
        return lowerPriceLimit3RdStageView.wrap(buffer, offset + LOWER_PRICE_LIMIT_3_RD_STAGE_OFFSET);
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
     * Underlying Asset ID of Derivatives.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetId() {
        return underlyingAssetIdView.wrap(buffer, offset + UNDERLYING_ASSET_ID_OFFSET);
    }

    /**
     * Underlying Asset ID of Derivatives.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingAssetIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + UNDERLYING_ASSET_ID_OFFSET);
    }

    /**
     * Rights Execution_Type Code A: American E: European Z: Others.
     *
     * @return the value, or null when the protocol declares none for {@link #rightsExecutionTypeCodeRaw()}
     */
    public RightsExecutionTypeCode rightsExecutionTypeCode() {
        return RightsExecutionTypeCode.get(rightsExecutionTypeCodeRaw());
    }

    /**
     * Rights Execution_Type Code A: American E: European Z: Others.
     *
     * @return the value as it was sent
     */
    public char rightsExecutionTypeCodeRaw() {
        return (char) (buffer.getByte(offset + RIGHTS_EXECUTION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A composition of spread contract replaing combination quote. The composition method varies depends on the type of spread. ▦▦Code Value▦▦ 1. Time Spread - T1: The nearest month contract + the next-near.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView spreadCompositionCode() {
        return spreadCompositionCodeView.wrap(buffer, offset + SPREAD_COMPOSITION_CODE_OFFSET);
    }

    /**
     * A composition of spread contract replaing combination quote. The composition method varies depends on the type of spread. ▦▦Code Value▦▦ 1. Time Spread - T1: The nearest month contract + the next-near.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long spreadCompositionCodeRaw() {
        return (Codec.getShortBE(buffer, offset + SPREAD_COMPOSITION_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Nearby month contract in case of time spread ATM contract in case of money spread ISIN of base product contract in case of intercommodity spread.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView spreadIssueIsin1() {
        return spreadIssueIsin1View.wrap(buffer, offset + SPREAD_ISSUE_ISIN_1_OFFSET);
    }

    /**
     * Farther month contract in case of time spread Non-ATM contract in case of time spread ISIN of subsidiary product contract in case of intercommodity spread.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView spreadIssueIsin2() {
        return spreadIssueIsin2View.wrap(buffer, offset + SPREAD_ISSUE_ISIN_2_OFFSET);
    }

    /**
     * Last Trading Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lastTradingDate() {
        return Codec.getClock(buffer, offset + LAST_TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Last Payment Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lastPaymentDate() {
        return Codec.getClock(buffer, offset + LAST_PAYMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * e.g.) The nearest-month contract: 1 The next nearest-month contract: 2.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sequenceNumberForDeliveryMonth() {
        return Codec.getDigits(buffer, offset + SEQUENCE_NUMBER_FOR_DELIVERY_MONTH_OFFSET, 3);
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
     * Exercise Price.
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long exercisePrice() {
        return Codec.getTextDecimal(buffer, offset + EXERCISE_PRICE_OFFSET, 18, 8, true);
    }

    /**
     * To distinguish whether the base price of underlying asset is adjusted by integral multiple(open interest) or non-integral multiple(trading multipler) N: Normal O: Open interest C: Trading multiplier.
     *
     * @return the value, or null when the protocol declares none for {@link #basePriceAdjustmentTypeCodeRaw()}
     */
    public BasePriceAdjustmentTypeCode basePriceAdjustmentTypeCode() {
        return BasePriceAdjustmentTypeCode.get(basePriceAdjustmentTypeCodeRaw());
    }

    /**
     * To distinguish whether the base price of underlying asset is adjusted by integral multiple(open interest) or non-integral multiple(trading multipler) N: Normal O: Open interest C: Trading multiplier.
     *
     * @return the value as it was sent
     */
    public char basePriceAdjustmentTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BASE_PRICE_ADJUSTMENT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Trading Unit.
     *
     * @return the raw integer, the value times ten to the power of TRADING_UNIT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long tradingUnit() {
        return Codec.getTextDecimal(buffer, offset + TRADING_UNIT_OFFSET, 22, 8, true);
    }

    /**
     * A multiplier used for calculating trading value and settlement.
     *
     * @return the raw integer, the value times ten to the power of TRADING_MULTIPLIER_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long tradingMultiplier() {
        return Codec.getTextDecimal(buffer, offset + TRADING_MULTIPLIER_OFFSET, 22, 8, true);
    }

    /**
     * 0: An issue which is not designated as a subject to the LP until the effective date. 1: An issues which is designated as a subject to the LP on the effective date 2: An issues which had been designate.
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfLiquidityProvidingLpRaw()}
     */
    public TypeOfLiquidityProvidingLp typeOfLiquidityProvidingLp() {
        return TypeOfLiquidityProvidingLp.get(typeOfLiquidityProvidingLpRaw());
    }

    /**
     * 0: An issue which is not designated as a subject to the LP until the effective date. 1: An issues which is designated as a subject to the LP on the effective date 2: An issues which had been designate.
     *
     * @return the value as it was sent
     */
    public char typeOfLiquidityProvidingLpRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_LIQUIDITY_PROVIDING_LP_OFFSET) & 0xFF);
    }

    /**
     * 1: New listing 2: Additional Listing 3: Existing Issue 4: Initial Listing 5: Adjusted Issue 6: Special Case.
     *
     * @return the value, or null when the protocol declares none for {@link #listingTypeCodeRaw()}
     */
    public ListingTypeCode listingTypeCode() {
        return ListingTypeCode.get(listingTypeCodeRaw());
    }

    /**
     * 1: New listing 2: Additional Listing 3: Existing Issue 4: Initial Listing 5: Adjusted Issue 6: Special Case.
     *
     * @return the value as it was sent
     */
    public char listingTypeCodeRaw() {
        return (char) (buffer.getByte(offset + LISTING_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * An exercise price almost the same as base price of underlying asset.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView atm() {
        return atmView.wrap(buffer, offset + ATM_OFFSET);
    }

    /**
     * 10: Paid-in capital increase (given to the existing shareholders) 11: Paid-in capital increase (given to the third party) 12: Paid-in capital increase (by public offering) 13: Paid-in capital increase.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView adjustmentReasonCode() {
        return adjustmentReasonCodeView.wrap(buffer, offset + ADJUSTMENT_REASON_CODE_OFFSET);
    }

    /**
     * 10: Paid-in capital increase (given to the existing shareholders) 11: Paid-in capital increase (given to the third party) 12: Paid-in capital increase (by public offering) 13: Paid-in capital increase.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long adjustmentReasonCodeRaw() {
        return (Codec.getShortBE(buffer, offset + ADJUSTMENT_REASON_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN of Underlying Asset.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinOfUnderlyingAsset() {
        return isinOfUnderlyingAssetView.wrap(buffer, offset + ISIN_OF_UNDERLYING_ASSET_OFFSET);
    }

    /**
     * Closing Price of underlying Asset.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView closingPriceOfUnderlyingAsset() {
        return closingPriceOfUnderlyingAssetView.wrap(buffer, offset + CLOSING_PRICE_OF_UNDERLYING_ASSET_OFFSET);
    }

    /**
     * number of remaining days before the last trading day of derivatives.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long remainingDays() {
        return Codec.getDigits(buffer, offset + REMAINING_DAYS_OFFSET, 8);
    }

    /**
     * Adjusted Base Price.
     *
     * @return the raw integer, the value times ten to the power of ADJUSTED_BASE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long adjustedBasePrice() {
        return Codec.getTextDecimal(buffer, offset + ADJUSTED_BASE_PRICE_OFFSET, 18, 8, true);
    }

    /**
     * A code for a base price of derivatives products decided based on the condition of adjustment, transaction, theoretical value. * Futures 11: Previous day's settlement price 12: Previous day's base pric.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basePriceTypeCode() {
        return basePriceTypeCodeView.wrap(buffer, offset + BASE_PRICE_TYPE_CODE_OFFSET);
    }

    /**
     * A code for a base price of derivatives products decided based on the condition of adjustment, transaction, theoretical value. * Futures 11: Previous day's settlement price 12: Previous day's base pric.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long basePriceTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + BASE_PRICE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * 0: N/A 1: Regular Price 2: Price change with no trade 3: theoretical price 4: closing price of underlying asset.
     *
     * @return the value, or null when the protocol declares none for {@link #basePriceForTradingTypeCodeRaw()}
     */
    public BasePriceForTradingTypeCode basePriceForTradingTypeCode() {
        return BasePriceForTradingTypeCode.get(basePriceForTradingTypeCodeRaw());
    }

    /**
     * 0: N/A 1: Regular Price 2: Price change with no trade 3: theoretical price 4: closing price of underlying asset.
     *
     * @return the value as it was sent
     */
    public char basePriceForTradingTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BASE_PRICE_FOR_TRADING_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Previous Day's Adjusted Closing Price.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_ADJUSTED_CLOSING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDaysAdjustedClosingPrice() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_ADJUSTED_CLOSING_PRICE_OFFSET, 18, 8, true);
    }

    /**
     * Y: Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures) N: No relevant to block trading.
     *
     * @return the value, or null when the protocol declares none for {@link #blockTradingTypeCodeRaw()}
     */
    public BlockTradingTypeCode blockTradingTypeCode() {
        return BlockTradingTypeCode.get(blockTradingTypeCodeRaw());
    }

    /**
     * Y: Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures) N: No relevant to block trading.
     *
     * @return the value as it was sent
     */
    public char blockTradingTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BLOCK_TRADING_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Previous Day's BPMM.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_BPMM_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDaysBpmm() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_BPMM_OFFSET, 23, 3, true);
    }

    /**
     * 10: No BPMM 11: Today's Closing Price (regular price) 12: Today's quote with no trade (a quote with no trade made after trade) 13: Previous day’s BPMM (no closing price after trade) 14: Today’s theore.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basePriceOfClearingMarginsTypeCode() {
        return basePriceOfClearingMarginsTypeCodeView.wrap(buffer, offset + BASE_PRICE_OF_CLEARING_MARGINS_TYPE_CODE_OFFSET);
    }

    /**
     * 10: No BPMM 11: Today's Closing Price (regular price) 12: Today's quote with no trade (a quote with no trade made after trade) 13: Previous day’s BPMM (no closing price after trade) 14: Today’s theore.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long basePriceOfClearingMarginsTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + BASE_PRICE_OF_CLEARING_MARGINS_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Theoretical Settlement Price.
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_SETTLEMENT_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long theoreticalSettlementPrice() {
        return Codec.getTextDecimal(buffer, offset + THEORETICAL_SETTLEMENT_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Base Theoretical Price.
     *
     * @return the raw integer, the value times ten to the power of BASE_THEORETICAL_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long baseTheoreticalPrice() {
        return Codec.getTextDecimal(buffer, offset + BASE_THEORETICAL_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Previous Day’s Settlement Price.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_SETTLEMENT_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDaysSettlementPrice() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_SETTLEMENT_PRICE_OFFSET, 18, 8, true);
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
     * high limit pirce to exercise Futures CB (If the "base price +/-5%" is the condition to exercise CB, base price +5% is high limit price) ex) 9999999999.99.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futuresCircuitBreakersUpperLimitPrice() {
        return futuresCircuitBreakersUpperLimitPriceView.wrap(buffer, offset + FUTURES_CIRCUIT_BREAKERS_UPPER_LIMIT_PRICE_OFFSET);
    }

    /**
     * low limit pirce to exercise Futures CB (If the "base price +/-5%" is the condition to exercise CB, base price -5% is low limit price) ex) 9999999999.99.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futuresCircuitBreakersLowerLimitPrice() {
        return futuresCircuitBreakersLowerLimitPriceView.wrap(buffer, offset + FUTURES_CIRCUIT_BREAKERS_LOWER_LIMIT_PRICE_OFFSET);
    }

    /**
     * Exercise Price for Displaying (not for trading).
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_PRICE_FOR_DISPLAYING_NOT_FOR_TRADING_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long exercisePriceForDisplayingNotForTrading() {
        return Codec.getTextDecimal(buffer, offset + EXERCISE_PRICE_FOR_DISPLAYING_NOT_FOR_TRADING_OFFSET, 18, 8, true);
    }

    /**
     * 0: Futures 1: ATM 2: ITM 3: OTM.
     *
     * @return the value, or null when the protocol declares none for {@link #atmTypeCodeRaw()}
     */
    public AtmTypeCode atmTypeCode() {
        return AtmTypeCode.get(atmTypeCodeRaw());
    }

    /**
     * 0: Futures 1: ATM 2: ITM 3: OTM.
     *
     * @return the value as it was sent
     */
    public char atmTypeCodeRaw() {
        return (char) (buffer.getByte(offset + ATM_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to whether it is the last trading day.
     *
     * @return the value, or null when the protocol declares none for {@link #lastTradingDayRaw()}
     */
    public LastTradingDay lastTradingDay() {
        return LastTradingDay.get(lastTradingDayRaw());
    }

    /**
     * Y/N to whether it is the last trading day.
     *
     * @return the value as it was sent
     */
    public char lastTradingDayRaw() {
        return (char) (buffer.getByte(offset + LAST_TRADING_DAY_OFFSET) & 0xFF);
    }

    /**
     * - the Future value of a settlement price (Futures) - the present value of a settlement price (Options).
     *
     * @return the raw integer, the value times ten to the power of DIVIDEND_VALUE_FOR_SETTLEMENT_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long dividendValueForSettlementPrice() {
        return Codec.getTextDecimal(buffer, offset + DIVIDEND_VALUE_FOR_SETTLEMENT_PRICE_OFFSET, 16, 6, true);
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
     * Previous Day's Opening Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView previousDaysOpeningPrice() {
        return previousDaysOpeningPriceView.wrap(buffer, offset + PREVIOUS_DAYS_OPENING_PRICE_OFFSET);
    }

    /**
     * Previous Day's High Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView previousDaysHighPrice() {
        return previousDaysHighPriceView.wrap(buffer, offset + PREVIOUS_DAYS_HIGH_PRICE_OFFSET);
    }

    /**
     * Previous Day's Low price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView previousDaysLowPrice() {
        return previousDaysLowPriceView.wrap(buffer, offset + PREVIOUS_DAYS_LOW_PRICE_OFFSET);
    }

    /**
     * The First Trading Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long theFirstTradingDate() {
        return Codec.getClock(buffer, offset + THE_FIRST_TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The Last Trading Time.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long theLastTradingTime() {
        return Codec.getClock(buffer, offset + THE_LAST_TRADING_TIME_OFFSET, 9, "hhiissfff");
    }

    /**
     * 10: No settlement price 11: Today’s closing price(real trade) 12: today's quote with no trade 13: previous day's settled price 14: Today’s theoretical price(no closing price after traded) 15: Closing .
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementPriceTypeCode() {
        return settlementPriceTypeCodeView.wrap(buffer, offset + SETTLEMENT_PRICE_TYPE_CODE_OFFSET);
    }

    /**
     * 10: No settlement price 11: Today’s closing price(real trade) 12: today's quote with no trade 13: previous day's settled price 14: Today’s theoretical price(no closing price after traded) 15: Closing .
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementPriceTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + SETTLEMENT_PRICE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Disparate Ratio.
     *
     * @return the raw integer, the value times ten to the power of DISPARATE_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long disparateRatio() {
        return Codec.getTextDecimal(buffer, offset + DISPARATE_RATIO_OFFSET, 13, 6, true);
    }

    /**
     * Previous Day's Open Interest.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long previousDaysOpenInterest() {
        return Codec.getDigits(buffer, offset + PREVIOUS_DAYS_OPEN_INTEREST_OFFSET, 12);
    }

    /**
     * Previous Day’s Best Ask.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView previousDaysBestAsk() {
        return previousDaysBestAskView.wrap(buffer, offset + PREVIOUS_DAYS_BEST_ASK_OFFSET);
    }

    /**
     * Previous Day’s Best Bid.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView previousDaysBestBid() {
        return previousDaysBestBidView.wrap(buffer, offset + PREVIOUS_DAYS_BEST_BID_OFFSET);
    }

    /**
     * Implied Volatility.
     *
     * @return the raw integer, the value times ten to the power of IMPLIED_VOLATILITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long impliedVolatility() {
        return Codec.getTextDecimal(buffer, offset + IMPLIED_VOLATILITY_OFFSET, 11, 4, true);
    }

    /**
     * The Highest premium of the Life-time.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView theHighestPremiumOfTheLifetime() {
        return theHighestPremiumOfTheLifetimeView.wrap(buffer, offset + THE_HIGHEST_PREMIUM_OF_THE_LIFETIME_OFFSET);
    }

    /**
     * The Lowest premium of the Life-time.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView theLowestPremiumOfTheLifetime() {
        return theLowestPremiumOfTheLifetimeView.wrap(buffer, offset + THE_LOWEST_PREMIUM_OF_THE_LIFETIME_OFFSET);
    }

    /**
     * The Highest Premium in a Year.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView theHighestPremiumInAYear() {
        return theHighestPremiumInAYearView.wrap(buffer, offset + THE_HIGHEST_PREMIUM_IN_A_YEAR_OFFSET);
    }

    /**
     * The Lowest Premium in a Year.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView theLowestPremiumInAYear() {
        return theLowestPremiumInAYearView.wrap(buffer, offset + THE_LOWEST_PREMIUM_IN_A_YEAR_OFFSET);
    }

    /**
     * The Date of the Highest premium of the Life-time.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long theDateOfTheHighestPremiumOfTheLifetime() {
        return Codec.getClock(buffer, offset + THE_DATE_OF_THE_HIGHEST_PREMIUM_OF_THE_LIFETIME_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The Date of the Lowest premium of the Life-time.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long theDateOfTheLowestPremiumOfTheLifetime() {
        return Codec.getClock(buffer, offset + THE_DATE_OF_THE_LOWEST_PREMIUM_OF_THE_LIFETIME_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The Date of the Highest Premium in a Year.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long theDateOfTheHighestPremiumInAYear() {
        return Codec.getClock(buffer, offset + THE_DATE_OF_THE_HIGHEST_PREMIUM_IN_A_YEAR_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The Date of the Lowest Premium in a Year.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long theDateOfTheLowestPremiumInAYear() {
        return Codec.getClock(buffer, offset + THE_DATE_OF_THE_LOWEST_PREMIUM_IN_A_YEAR_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Number of Listing Days per Year.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfListingDaysPerYear() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LISTING_DAYS_PER_YEAR_OFFSET, 8);
    }

    /**
     * Number of Trading Days per Month.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfTradingDaysPerMonth() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_TRADING_DAYS_PER_MONTH_OFFSET, 8);
    }

    /**
     * Number of Trading Days per Year.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfTradingDaysPerYear() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_TRADING_DAYS_PER_YEAR_OFFSET, 8);
    }

    /**
     * Number of Previous Day's Trading.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfPreviousDaysTrading() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_PREVIOUS_DAYS_TRADING_OFFSET, 15);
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
     * Previous Day's Total Accumulated Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long previousDaysTotalAccumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + PREVIOUS_DAYS_TOTAL_ACCUMULATED_TRADING_VOLUME_OFFSET, 15);
    }

    /**
     * Previous Day's Total Accumulated Trading Value.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_TOTAL_ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDaysTotalAccumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_TOTAL_ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * -Equity Derivatives: a term structure of interest rate -FICC and products without a calculated theoretical price(VIX, KOSPI High Dividend 50 Futures, KOSPI Dividend Growth 50 Futures and Spreads): CD .
     *
     * @return the raw integer, the value times ten to the power of INTEREST_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long interestRate() {
        return Codec.getTextDecimal(buffer, offset + INTEREST_RATE_OFFSET, 11, 6, true);
    }

    /**
     * Open Interest Limit Quantity.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long openInterestLimitQuantity() {
        return Codec.getDigits(buffer, offset + OPEN_INTEREST_LIMIT_QUANTITY_OFFSET, 15);
    }

    /**
     * Underlying Asset_Product ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetProductId() {
        return underlyingAssetProductIdView.wrap(buffer, offset + UNDERLYING_ASSET_PRODUCT_ID_OFFSET);
    }

    /**
     * Underlying Asset_Product ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingAssetProductIdRaw() {
        return (Codec.getIntBE(buffer, offset + UNDERLYING_ASSET_PRODUCT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Offset Rate of Asset Group.
     *
     * @return the raw integer, the value times ten to the power of OFFSET_RATE_OF_ASSET_GROUP_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long offsetRateOfAssetGroup() {
        return Codec.getTextDecimal(buffer, offset + OFFSET_RATE_OF_ASSET_GROUP_OFFSET, 11, 2, true);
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
     * EFP Trading Item.
     *
     * @return the value, or null when the protocol declares none for {@link #efpTradingItemRaw()}
     */
    public EfpTradingItem efpTradingItem() {
        return EfpTradingItem.get(efpTradingItemRaw());
    }

    /**
     * EFP Trading Item.
     *
     * @return the value as it was sent
     */
    public char efpTradingItemRaw() {
        return (char) (buffer.getByte(offset + EFP_TRADING_ITEM_OFFSET) & 0xFF);
    }

    /**
     * FLEX Trading Item.
     *
     * @return the value, or null when the protocol declares none for {@link #flexTradingItemRaw()}
     */
    public FlexTradingItem flexTradingItem() {
        return FlexTradingItem.get(flexTradingItemRaw());
    }

    /**
     * FLEX Trading Item.
     *
     * @return the value as it was sent
     */
    public char flexTradingItemRaw() {
        return (char) (buffer.getByte(offset + FLEX_TRADING_ITEM_OFFSET) & 0xFF);
    }

    /**
     * EFP Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long efpTradingVolume() {
        return Codec.getDigits(buffer, offset + EFP_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * EFP Trading Value.
     *
     * @return the raw integer, the value times ten to the power of EFP_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long efpTradingValue() {
        return Codec.getTextDecimal(buffer, offset + EFP_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Market Holidays.
     *
     * @return the value, or null when the protocol declares none for {@link #marketHolidaysRaw()}
     */
    public MarketHolidays marketHolidays() {
        return MarketHolidays.get(marketHolidaysRaw());
    }

    /**
     * Market Holidays.
     *
     * @return the value as it was sent
     */
    public char marketHolidaysRaw() {
        return (char) (buffer.getByte(offset + MARKET_HOLIDAYS_OFFSET) & 0xFF);
    }

    /**
     * Limitation of Dynamic Price.
     *
     * @return the value, or null when the protocol declares none for {@link #limitationOfDynamicPriceRaw()}
     */
    public LimitationOfDynamicPrice limitationOfDynamicPrice() {
        return LimitationOfDynamicPrice.get(limitationOfDynamicPriceRaw());
    }

    /**
     * Limitation of Dynamic Price.
     *
     * @return the value as it was sent
     */
    public char limitationOfDynamicPriceRaw() {
        return (char) (buffer.getByte(offset + LIMITATION_OF_DYNAMIC_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Upper Limit Price of Dynamic Price=Previous trading price + Gap between Upper Limit Price of Dynamic Price and Trading Value.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue() {
        return gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValueView.wrap(buffer, offset + GAP_BETWEEN_UPPER_LIMIT_PRICE_OF_DYNAMIC_PRICE_AND_TRADING_VALUE_OFFSET);
    }

    /**
     * Lower Limit Price of Dynamic Price=Previous trading price + Gap between Lower Limit Price of Dynamic Price and Trading Value.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue() {
        return gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValueView.wrap(buffer, offset + GAP_BETWEEN_LOWER_LIMIT_PRICE_OF_DYNAMIC_PRICE_AND_TRADING_VALUE_OFFSET);
    }

    /**
     * Underlying Asset Market ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetMarketId() {
        return underlyingAssetMarketIdView.wrap(buffer, offset + UNDERLYING_ASSET_MARKET_ID_OFFSET);
    }

    /**
     * Underlying Asset Market ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingAssetMarketIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + UNDERLYING_ASSET_MARKET_ID_OFFSET);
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
     * Lower Limit Quantity.
     *
     * @return the raw integer, the value times ten to the power of LOWER_LIMIT_QUANTITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long lowerLimitQuantity() {
        return Codec.getTextDecimal(buffer, offset + LOWER_LIMIT_QUANTITY_OFFSET, 23, 3, true);
    }

    /**
     * Upper Limit Quantity for Block Trade.
     *
     * @return the raw integer, the value times ten to the power of UPPER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long upperLimitQuantityForBlockTrade() {
        return Codec.getTextDecimal(buffer, offset + UPPER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_OFFSET, 23, 3, true);
    }

    /**
     * Lower Limit Quantity for Block Trade.
     *
     * @return the raw integer, the value times ten to the power of LOWER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long lowerLimitQuantityForBlockTrade() {
        return Codec.getTextDecimal(buffer, offset + LOWER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_OFFSET, 23, 3, true);
    }

    /**
     * Base Product ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView baseProductId() {
        return baseProductIdView.wrap(buffer, offset + BASE_PRODUCT_ID_OFFSET);
    }

    /**
     * Subsidiary Product ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subsidiaryProductId() {
        return subsidiaryProductIdView.wrap(buffer, offset + SUBSIDIARY_PRODUCT_ID_OFFSET);
    }

    /**
     * Number of Issues for Base Product.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesForBaseProduct() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_FOR_BASE_PRODUCT_OFFSET, 6);
    }

    /**
     * Number of Issues for Subsidiary Product.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesForSubsidiaryProduct() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_FOR_SUBSIDIARY_PRODUCT_OFFSET, 6);
    }

    /**
     * Settlement Week.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementWeek() {
        return settlementWeekView.wrap(buffer, offset + SETTLEMENT_WEEK_OFFSET);
    }

    /**
     * Settlement Week.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementWeekRaw() {
        return (Codec.getShortBE(buffer, offset + SETTLEMENT_WEEK_OFFSET) & 0xFFFFL);
    }

    /**
     * Suspended Stocks.
     *
     * @return the value, or null when the protocol declares none for {@link #suspendedStocksRaw()}
     */
    public SuspendedStocks suspendedStocks() {
        return SuspendedStocks.get(suspendedStocksRaw());
    }

    /**
     * Suspended Stocks.
     *
     * @return the value as it was sent
     */
    public char suspendedStocksRaw() {
        return (char) (buffer.getByte(offset + SUSPENDED_STOCKS_OFFSET) & 0xFF);
    }

    /**
     * Designation Date for Suspended Stocks.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long designationDateForSuspendedStocks() {
        return Codec.getClock(buffer, offset + DESIGNATION_DATE_FOR_SUSPENDED_STOCKS_OFFSET, 8, "yyyyoodd");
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
        FuturesOptionsTypeCode futuresOptionsTypeCode = futuresOptionsTypeCode();
        if (futuresOptionsTypeCode == null) {
            builder.append(", futuresOptionsTypeCode=").append(futuresOptionsTypeCodeRaw());
        }
        else {
            builder.append(", futuresOptionsTypeCode=").append(futuresOptionsTypeCode.name());
        }
        builder.append(", productId=").append(productId());
        builder.append(", abbreviatedIssueCode=").append(abbreviatedIssueCode());
        builder.append(", issueName=").append(issueName());
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        builder.append(", englishIssueName=").append(englishIssueName());
        builder.append(", abbreviatedIssueNameInEn=").append(abbreviatedIssueNameInEn());
        builder.append(", marketOperationProductId=").append(marketOperationProductId());
        builder.append(", listingDate=");
        Codec.appendText(builder, buffer, offset + LISTING_DATE_OFFSET, 8);
        builder.append(", delistingDate=");
        Codec.appendText(builder, buffer, offset + DELISTING_DATE_OFFSET, 8);
        SpreadTypeCode spreadTypeCode = spreadTypeCode();
        if (spreadTypeCode == null) {
            builder.append(", spreadTypeCode=").append(spreadTypeCodeRaw());
        }
        else {
            builder.append(", spreadTypeCode=").append(spreadTypeCode.name());
        }
        PaymentMethods paymentMethods = paymentMethods();
        if (paymentMethods == null) {
            builder.append(", paymentMethods=").append(paymentMethodsRaw());
        }
        else {
            builder.append(", paymentMethods=").append(paymentMethods.name());
        }
        DirectionOfPriceLimitExpansionTypeCode directionOfPriceLimitExpansionTypeCode = directionOfPriceLimitExpansionTypeCode();
        if (directionOfPriceLimitExpansionTypeCode == null) {
            builder.append(", directionOfPriceLimitExpansionTypeCode=").append(directionOfPriceLimitExpansionTypeCodeRaw());
        }
        else {
            builder.append(", directionOfPriceLimitExpansionTypeCode=").append(directionOfPriceLimitExpansionTypeCode.name());
        }
        builder.append(", finalStageOfPriceLimitExpansion=");
        Codec.appendText(builder, buffer, offset + FINAL_STAGE_OF_PRICE_LIMIT_EXPANSION_OFFSET, 3);
        builder.append(", upperPriceLimit1StStage=").append(upperPriceLimit1StStage());
        builder.append(", upperPriceLimit2NdStage=").append(upperPriceLimit2NdStage());
        builder.append(", upperPriceLimit3RdStage=").append(upperPriceLimit3RdStage());
        builder.append(", lowerPriceLimit1StStage=").append(lowerPriceLimit1StStage());
        builder.append(", lowerPriceLimit2NdStage=").append(lowerPriceLimit2NdStage());
        builder.append(", lowerPriceLimit3RdStage=").append(lowerPriceLimit3RdStage());
        builder.append(", basePrice=").append(basePrice());
        builder.append(", underlyingAssetId=").append(underlyingAssetId());
        RightsExecutionTypeCode rightsExecutionTypeCode = rightsExecutionTypeCode();
        if (rightsExecutionTypeCode == null) {
            builder.append(", rightsExecutionTypeCode=").append(rightsExecutionTypeCodeRaw());
        }
        else {
            builder.append(", rightsExecutionTypeCode=").append(rightsExecutionTypeCode.name());
        }
        builder.append(", spreadCompositionCode=").append(spreadCompositionCode());
        builder.append(", spreadIssueIsin1=").append(spreadIssueIsin1());
        builder.append(", spreadIssueIsin2=").append(spreadIssueIsin2());
        builder.append(", lastTradingDate=");
        Codec.appendText(builder, buffer, offset + LAST_TRADING_DATE_OFFSET, 8);
        builder.append(", lastPaymentDate=");
        Codec.appendText(builder, buffer, offset + LAST_PAYMENT_DATE_OFFSET, 8);
        builder.append(", sequenceNumberForDeliveryMonth=");
        Codec.appendText(builder, buffer, offset + SEQUENCE_NUMBER_FOR_DELIVERY_MONTH_OFFSET, 3);
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 8);
        builder.append(", exercisePrice=");
        Codec.appendText(builder, buffer, offset + EXERCISE_PRICE_OFFSET, 18);
        BasePriceAdjustmentTypeCode basePriceAdjustmentTypeCode = basePriceAdjustmentTypeCode();
        if (basePriceAdjustmentTypeCode == null) {
            builder.append(", basePriceAdjustmentTypeCode=").append(basePriceAdjustmentTypeCodeRaw());
        }
        else {
            builder.append(", basePriceAdjustmentTypeCode=").append(basePriceAdjustmentTypeCode.name());
        }
        builder.append(", tradingUnit=");
        Codec.appendText(builder, buffer, offset + TRADING_UNIT_OFFSET, 22);
        builder.append(", tradingMultiplier=");
        Codec.appendText(builder, buffer, offset + TRADING_MULTIPLIER_OFFSET, 22);
        TypeOfLiquidityProvidingLp typeOfLiquidityProvidingLp = typeOfLiquidityProvidingLp();
        if (typeOfLiquidityProvidingLp == null) {
            builder.append(", typeOfLiquidityProvidingLp=").append(typeOfLiquidityProvidingLpRaw());
        }
        else {
            builder.append(", typeOfLiquidityProvidingLp=").append(typeOfLiquidityProvidingLp.name());
        }
        ListingTypeCode listingTypeCode = listingTypeCode();
        if (listingTypeCode == null) {
            builder.append(", listingTypeCode=").append(listingTypeCodeRaw());
        }
        else {
            builder.append(", listingTypeCode=").append(listingTypeCode.name());
        }
        builder.append(", atm=").append(atm());
        builder.append(", adjustmentReasonCode=").append(adjustmentReasonCode());
        builder.append(", isinOfUnderlyingAsset=").append(isinOfUnderlyingAsset());
        builder.append(", closingPriceOfUnderlyingAsset=").append(closingPriceOfUnderlyingAsset());
        builder.append(", remainingDays=");
        Codec.appendText(builder, buffer, offset + REMAINING_DAYS_OFFSET, 8);
        builder.append(", adjustedBasePrice=");
        Codec.appendText(builder, buffer, offset + ADJUSTED_BASE_PRICE_OFFSET, 18);
        builder.append(", basePriceTypeCode=").append(basePriceTypeCode());
        BasePriceForTradingTypeCode basePriceForTradingTypeCode = basePriceForTradingTypeCode();
        if (basePriceForTradingTypeCode == null) {
            builder.append(", basePriceForTradingTypeCode=").append(basePriceForTradingTypeCodeRaw());
        }
        else {
            builder.append(", basePriceForTradingTypeCode=").append(basePriceForTradingTypeCode.name());
        }
        builder.append(", previousDaysAdjustedClosingPrice=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_ADJUSTED_CLOSING_PRICE_OFFSET, 18);
        BlockTradingTypeCode blockTradingTypeCode = blockTradingTypeCode();
        if (blockTradingTypeCode == null) {
            builder.append(", blockTradingTypeCode=").append(blockTradingTypeCodeRaw());
        }
        else {
            builder.append(", blockTradingTypeCode=").append(blockTradingTypeCode.name());
        }
        builder.append(", previousDaysBpmm=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_BPMM_OFFSET, 23);
        builder.append(", basePriceOfClearingMarginsTypeCode=").append(basePriceOfClearingMarginsTypeCode());
        builder.append(", theoreticalSettlementPrice=");
        Codec.appendText(builder, buffer, offset + THEORETICAL_SETTLEMENT_PRICE_OFFSET, 16);
        builder.append(", baseTheoreticalPrice=");
        Codec.appendText(builder, buffer, offset + BASE_THEORETICAL_PRICE_OFFSET, 16);
        builder.append(", previousDaysSettlementPrice=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_SETTLEMENT_PRICE_OFFSET, 18);
        TradingHalt tradingHalt = tradingHalt();
        if (tradingHalt == null) {
            builder.append(", tradingHalt=").append(tradingHaltRaw());
        }
        else {
            builder.append(", tradingHalt=").append(tradingHalt.name());
        }
        builder.append(", futuresCircuitBreakersUpperLimitPrice=").append(futuresCircuitBreakersUpperLimitPrice());
        builder.append(", futuresCircuitBreakersLowerLimitPrice=").append(futuresCircuitBreakersLowerLimitPrice());
        builder.append(", exercisePriceForDisplayingNotForTrading=");
        Codec.appendText(builder, buffer, offset + EXERCISE_PRICE_FOR_DISPLAYING_NOT_FOR_TRADING_OFFSET, 18);
        AtmTypeCode atmTypeCode = atmTypeCode();
        if (atmTypeCode == null) {
            builder.append(", atmTypeCode=").append(atmTypeCodeRaw());
        }
        else {
            builder.append(", atmTypeCode=").append(atmTypeCode.name());
        }
        LastTradingDay lastTradingDay = lastTradingDay();
        if (lastTradingDay == null) {
            builder.append(", lastTradingDay=").append(lastTradingDayRaw());
        }
        else {
            builder.append(", lastTradingDay=").append(lastTradingDay.name());
        }
        builder.append(", dividendValueForSettlementPrice=");
        Codec.appendText(builder, buffer, offset + DIVIDEND_VALUE_FOR_SETTLEMENT_PRICE_OFFSET, 16);
        builder.append(", yesterdaysClosingPrice=").append(yesterdaysClosingPrice());
        YesterdaysClosingPriceTypeCode yesterdaysClosingPriceTypeCode = yesterdaysClosingPriceTypeCode();
        if (yesterdaysClosingPriceTypeCode == null) {
            builder.append(", yesterdaysClosingPriceTypeCode=").append(yesterdaysClosingPriceTypeCodeRaw());
        }
        else {
            builder.append(", yesterdaysClosingPriceTypeCode=").append(yesterdaysClosingPriceTypeCode.name());
        }
        builder.append(", previousDaysOpeningPrice=").append(previousDaysOpeningPrice());
        builder.append(", previousDaysHighPrice=").append(previousDaysHighPrice());
        builder.append(", previousDaysLowPrice=").append(previousDaysLowPrice());
        builder.append(", theFirstTradingDate=");
        Codec.appendText(builder, buffer, offset + THE_FIRST_TRADING_DATE_OFFSET, 8);
        builder.append(", theLastTradingTime=");
        Codec.appendText(builder, buffer, offset + THE_LAST_TRADING_TIME_OFFSET, 9);
        builder.append(", settlementPriceTypeCode=").append(settlementPriceTypeCode());
        builder.append(", disparateRatio=");
        Codec.appendText(builder, buffer, offset + DISPARATE_RATIO_OFFSET, 13);
        builder.append(", previousDaysOpenInterest=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_OPEN_INTEREST_OFFSET, 12);
        builder.append(", previousDaysBestAsk=").append(previousDaysBestAsk());
        builder.append(", previousDaysBestBid=").append(previousDaysBestBid());
        builder.append(", impliedVolatility=");
        Codec.appendText(builder, buffer, offset + IMPLIED_VOLATILITY_OFFSET, 11);
        builder.append(", theHighestPremiumOfTheLifetime=").append(theHighestPremiumOfTheLifetime());
        builder.append(", theLowestPremiumOfTheLifetime=").append(theLowestPremiumOfTheLifetime());
        builder.append(", theHighestPremiumInAYear=").append(theHighestPremiumInAYear());
        builder.append(", theLowestPremiumInAYear=").append(theLowestPremiumInAYear());
        builder.append(", theDateOfTheHighestPremiumOfTheLifetime=");
        Codec.appendText(builder, buffer, offset + THE_DATE_OF_THE_HIGHEST_PREMIUM_OF_THE_LIFETIME_OFFSET, 8);
        builder.append(", theDateOfTheLowestPremiumOfTheLifetime=");
        Codec.appendText(builder, buffer, offset + THE_DATE_OF_THE_LOWEST_PREMIUM_OF_THE_LIFETIME_OFFSET, 8);
        builder.append(", theDateOfTheHighestPremiumInAYear=");
        Codec.appendText(builder, buffer, offset + THE_DATE_OF_THE_HIGHEST_PREMIUM_IN_A_YEAR_OFFSET, 8);
        builder.append(", theDateOfTheLowestPremiumInAYear=");
        Codec.appendText(builder, buffer, offset + THE_DATE_OF_THE_LOWEST_PREMIUM_IN_A_YEAR_OFFSET, 8);
        builder.append(", numberOfListingDaysPerYear=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LISTING_DAYS_PER_YEAR_OFFSET, 8);
        builder.append(", numberOfTradingDaysPerMonth=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_TRADING_DAYS_PER_MONTH_OFFSET, 8);
        builder.append(", numberOfTradingDaysPerYear=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_TRADING_DAYS_PER_YEAR_OFFSET, 8);
        builder.append(", numberOfPreviousDaysTrading=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_PREVIOUS_DAYS_TRADING_OFFSET, 15);
        builder.append(", yesterdaysAccumulatedTradingAmount=");
        Codec.appendText(builder, buffer, offset + YESTERDAYS_ACCUMULATED_TRADING_AMOUNT_OFFSET, 12);
        builder.append(", yesterdaysAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + YESTERDAYS_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", previousDaysTotalAccumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_TOTAL_ACCUMULATED_TRADING_VOLUME_OFFSET, 15);
        builder.append(", previousDaysTotalAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_TOTAL_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", interestRate=");
        Codec.appendText(builder, buffer, offset + INTEREST_RATE_OFFSET, 11);
        builder.append(", openInterestLimitQuantity=");
        Codec.appendText(builder, buffer, offset + OPEN_INTEREST_LIMIT_QUANTITY_OFFSET, 15);
        builder.append(", underlyingAssetProductId=").append(underlyingAssetProductId());
        builder.append(", offsetRateOfAssetGroup=");
        Codec.appendText(builder, buffer, offset + OFFSET_RATE_OF_ASSET_GROUP_OFFSET, 11);
        builder.append(", limitOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + LIMIT_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", marketPriceOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + MARKET_PRICE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", conditionedOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + CONDITIONED_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        builder.append(", bestFavorableOrderPermissionTypeCode=");
        Codec.appendText(builder, buffer, offset + BEST_FAVORABLE_ORDER_PERMISSION_TYPE_CODE_OFFSET, 5);
        EfpTradingItem efpTradingItem = efpTradingItem();
        if (efpTradingItem == null) {
            builder.append(", efpTradingItem=").append(efpTradingItemRaw());
        }
        else {
            builder.append(", efpTradingItem=").append(efpTradingItem.name());
        }
        FlexTradingItem flexTradingItem = flexTradingItem();
        if (flexTradingItem == null) {
            builder.append(", flexTradingItem=").append(flexTradingItemRaw());
        }
        else {
            builder.append(", flexTradingItem=").append(flexTradingItem.name());
        }
        builder.append(", efpTradingVolume=");
        Codec.appendText(builder, buffer, offset + EFP_TRADING_VOLUME_OFFSET, 12);
        builder.append(", efpTradingValue=");
        Codec.appendText(builder, buffer, offset + EFP_TRADING_VALUE_OFFSET, 22);
        MarketHolidays marketHolidays = marketHolidays();
        if (marketHolidays == null) {
            builder.append(", marketHolidays=").append(marketHolidaysRaw());
        }
        else {
            builder.append(", marketHolidays=").append(marketHolidays.name());
        }
        LimitationOfDynamicPrice limitationOfDynamicPrice = limitationOfDynamicPrice();
        if (limitationOfDynamicPrice == null) {
            builder.append(", limitationOfDynamicPrice=").append(limitationOfDynamicPriceRaw());
        }
        else {
            builder.append(", limitationOfDynamicPrice=").append(limitationOfDynamicPrice.name());
        }
        builder.append(", gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue=").append(gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue());
        builder.append(", gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue=").append(gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue());
        builder.append(", underlyingAssetMarketId=").append(underlyingAssetMarketId());
        builder.append(", upperLimitQuantity=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_QUANTITY_OFFSET, 23);
        builder.append(", lowerLimitQuantity=");
        Codec.appendText(builder, buffer, offset + LOWER_LIMIT_QUANTITY_OFFSET, 23);
        builder.append(", upperLimitQuantityForBlockTrade=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_OFFSET, 23);
        builder.append(", lowerLimitQuantityForBlockTrade=");
        Codec.appendText(builder, buffer, offset + LOWER_LIMIT_QUANTITY_FOR_BLOCK_TRADE_OFFSET, 23);
        builder.append(", baseProductId=").append(baseProductId());
        builder.append(", subsidiaryProductId=").append(subsidiaryProductId());
        builder.append(", numberOfIssuesForBaseProduct=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_FOR_BASE_PRODUCT_OFFSET, 6);
        builder.append(", numberOfIssuesForSubsidiaryProduct=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_FOR_SUBSIDIARY_PRODUCT_OFFSET, 6);
        builder.append(", settlementWeek=").append(settlementWeek());
        SuspendedStocks suspendedStocks = suspendedStocks();
        if (suspendedStocks == null) {
            builder.append(", suspendedStocks=").append(suspendedStocksRaw());
        }
        else {
            builder.append(", suspendedStocks=").append(suspendedStocks.name());
        }
        builder.append(", designationDateForSuspendedStocks=");
        Codec.appendText(builder, buffer, offset + DESIGNATION_DATE_FOR_SUSPENDED_STOCKS_OFFSET, 8);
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
