package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AbbreviatedIssueCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AbbreviatedIssueNameField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AbbreviatedIssueNameInEnField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AdjustedBasePriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AdjustmentReasonCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AtmField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AtmTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BasePriceAdjustmentTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BasePriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BasePriceForTradingTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BasePriceOfClearingMarginsTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BasePriceTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BaseProductIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BaseTheoreticalPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BestFavorableOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BlockTradingTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BusinessDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ClosingPriceOfUnderlyingAssetField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ConditionedOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.DelistingDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.DesignationDateForSuspendedStocksField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.DirectionOfPriceLimitExpansionTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.DisparateRatioField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.DividendValueForSettlementPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EfpTradingItemField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EfpTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EfpTradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EnglishIssueNameField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ExercisePriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ExercisePriceForDisplayingNotForTradingField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ExpirationDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.FinalStageOfPriceLimitExpansionField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.FlexTradingItemField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.FuturesCircuitBreakersLowerLimitPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.FuturesCircuitBreakersUpperLimitPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.FuturesOptionsTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.GapBetweenLowerLimitPriceOfDynamicPriceAndTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.GapBetweenUpperLimitPriceOfDynamicPriceAndTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ImpliedVolatilityField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.InterestRateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.IsinOfUnderlyingAssetField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.IssueNameField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LastPaymentDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LastTradingDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LastTradingDayField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LimitOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LimitationOfDynamicPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ListingDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ListingTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LowerLimitQuantityField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LowerLimitQuantityForBlockTradeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LowerPriceLimit1StStageField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LowerPriceLimit2NdStageField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.LowerPriceLimit3RdStageField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.MarketHolidaysField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.MarketOperationProductIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.MarketPriceOrderPermissionTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.NumberOfIssuesForBaseProductField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.NumberOfIssuesForSubsidiaryProductField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.NumberOfListingDaysPerYearField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.NumberOfPreviousDaysTradingField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.NumberOfTradingDaysPerMonthField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.NumberOfTradingDaysPerYearField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.OffsetRateOfAssetGroupField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.OpenInterestLimitQuantityField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PaymentMethodsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysAdjustedClosingPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysBestAskField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysBestBidField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysBpmmField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysHighPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysLowPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysOpenInterestField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysOpeningPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysSettlementPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysTotalAccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PreviousDaysTotalAccumulatedTradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ProductIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.RemainingDaysField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.RightsExecutionTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SequenceNumberForDeliveryMonthField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SettlementPriceTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SettlementWeekField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SpreadCompositionCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SpreadIssueIsin1Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SpreadIssueIsin2Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SpreadTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SubsidiaryProductIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SuspendedStocksField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheDateOfTheHighestPremiumInAYearField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheDateOfTheHighestPremiumOfTheLifetimeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheDateOfTheLowestPremiumInAYearField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheDateOfTheLowestPremiumOfTheLifetimeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheFirstTradingDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheHighestPremiumInAYearField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheHighestPremiumOfTheLifetimeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheLastTradingTimeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheLowestPremiumInAYearField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheLowestPremiumOfTheLifetimeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TheoreticalSettlementPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TotalNumberOfInstrumentsOfTheContractField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TradingHaltField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TradingMultiplierField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TradingUnitField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TypeOfLiquidityProvidingLpField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UnderlyingAssetIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UnderlyingAssetMarketIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UnderlyingAssetProductIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UpperLimitQuantityField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UpperLimitQuantityForBlockTradeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UpperPriceLimit1StStageField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UpperPriceLimit2NdStageField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UpperPriceLimit3RdStageField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.YesterdaysAccumulatedTradingAmountField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.YesterdaysAccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.YesterdaysClosingPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.YesterdaysClosingPriceTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the DerivativesBatchDataMessage message from the NightDerivatives protocol.
 *
 * <p>Derivatives Batch Data. Comprehensive per-issue reference data dumped at start-of-day for futures, options, and other derivatives.</p>
 */
public final class DerivativesBatchDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1313;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Derivatives Batch Data Message";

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
     * 0: N/A C: Call Options F: Futures P: Put Options.
     */
    private final FuturesOptionsTypeCodeField futuresOptionsTypeCode = new FuturesOptionsTypeCodeField();

    /**
     * Product ID.
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Abbreviated Issue Code.
     */
    private final AbbreviatedIssueCodeField abbreviatedIssueCode = new AbbreviatedIssueCodeField();

    /**
     * Issue Name.
     */
    private final IssueNameField issueName = new IssueNameField();

    /**
     * Abbreviated issue Name.
     */
    private final AbbreviatedIssueNameField abbreviatedIssueName = new AbbreviatedIssueNameField();

    /**
     * English Issue Name.
     */
    private final EnglishIssueNameField englishIssueName = new EnglishIssueNameField();

    /**
     * Abbreviated issue Name in EN.
     */
    private final AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn = new AbbreviatedIssueNameInEnField();

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     */
    private final MarketOperationProductIdField marketOperationProductId = new MarketOperationProductIdField();

    /**
     * Listing Date of derivatives(CLASS) or issues.
     */
    private final ListingDateField listingDate = new ListingDateField();

    /**
     * Delisting date for Issues (Spot: the next of a last trading date, Derv: the last payment date).
     */
    private final DelistingDateField delistingDate = new DelistingDateField();

    /**
     * F: Farther month contract(Time spread) N: Nearby month contract(Time spread H: High Price Contract (Money Spread) L: Low Price Contract (Money Spread) C: Short-term contract(Intercommodity spread).
     */
    private final SpreadTypeCodeField spreadTypeCode = new SpreadTypeCodeField();

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     */
    private final PaymentMethodsField paymentMethods = new PaymentMethodsField();

    /**
     * A direction of a price limit to expand, if it expands by several stages. X: N/A F: Forward B: Backward T: Two-way.
     */
    private final DirectionOfPriceLimitExpansionTypeCodeField directionOfPriceLimitExpansionTypeCode = new DirectionOfPriceLimitExpansionTypeCodeField();

    /**
     * Final stage of price limit expansion when a limit expands by several stages.
     */
    private final FinalStageOfPriceLimitExpansionField finalStageOfPriceLimitExpansion = new FinalStageOfPriceLimitExpansionField();

    /**
     * A price adding the first stage of the price limit to the base price.
     */
    private final UpperPriceLimit1StStageField upperPriceLimit1StStage = new UpperPriceLimit1StStageField();

    /**
     * A price adding the second stage of the price limit to the base price.
     */
    private final UpperPriceLimit2NdStageField upperPriceLimit2NdStage = new UpperPriceLimit2NdStageField();

    /**
     * A price adding the third stage of the price limit to the base price.
     */
    private final UpperPriceLimit3RdStageField upperPriceLimit3RdStage = new UpperPriceLimit3RdStageField();

    /**
     * A price subtracting the first stage of the price limit from the base price.
     */
    private final LowerPriceLimit1StStageField lowerPriceLimit1StStage = new LowerPriceLimit1StStageField();

    /**
     * A price subtracting the second stage of the price limit from the base price.
     */
    private final LowerPriceLimit2NdStageField lowerPriceLimit2NdStage = new LowerPriceLimit2NdStageField();

    /**
     * A price subtracting the third stage of the price limit from the base price.
     */
    private final LowerPriceLimit3RdStageField lowerPriceLimit3RdStage = new LowerPriceLimit3RdStageField();

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     */
    private final BasePriceField basePrice = new BasePriceField();

    /**
     * Underlying Asset ID of Derivatives.
     */
    private final UnderlyingAssetIdField underlyingAssetId = new UnderlyingAssetIdField();

    /**
     * Rights Execution_Type Code A: American E: European Z: Others.
     */
    private final RightsExecutionTypeCodeField rightsExecutionTypeCode = new RightsExecutionTypeCodeField();

    /**
     * A composition of spread contract replaing combination quote. The composition method varies depends on the type of spread. ▦▦Code Value▦▦ 1. Time Spread - T1: The nearest month contract + the next-near.
     */
    private final SpreadCompositionCodeField spreadCompositionCode = new SpreadCompositionCodeField();

    /**
     * Nearby month contract in case of time spread ATM contract in case of money spread ISIN of base product contract in case of intercommodity spread.
     */
    private final SpreadIssueIsin1Field spreadIssueIsin1 = new SpreadIssueIsin1Field();

    /**
     * Farther month contract in case of time spread Non-ATM contract in case of time spread ISIN of subsidiary product contract in case of intercommodity spread.
     */
    private final SpreadIssueIsin2Field spreadIssueIsin2 = new SpreadIssueIsin2Field();

    /**
     * Last Trading Date.
     */
    private final LastTradingDateField lastTradingDate = new LastTradingDateField();

    /**
     * Last Payment Date.
     */
    private final LastPaymentDateField lastPaymentDate = new LastPaymentDateField();

    /**
     * e.g.) The nearest-month contract: 1 The next nearest-month contract: 2.
     */
    private final SequenceNumberForDeliveryMonthField sequenceNumberForDeliveryMonth = new SequenceNumberForDeliveryMonthField();

    /**
     * Expiration Date.
     */
    private final ExpirationDateField expirationDate = new ExpirationDateField();

    /**
     * Exercise Price.
     */
    private final ExercisePriceField exercisePrice = new ExercisePriceField();

    /**
     * To distinguish whether the base price of underlying asset is adjusted by integral multiple(open interest) or non-integral multiple(trading multipler) N: Normal O: Open interest C: Trading multiplier.
     */
    private final BasePriceAdjustmentTypeCodeField basePriceAdjustmentTypeCode = new BasePriceAdjustmentTypeCodeField();

    /**
     * Trading Unit.
     */
    private final TradingUnitField tradingUnit = new TradingUnitField();

    /**
     * A multiplier used for calculating trading value and settlement.
     */
    private final TradingMultiplierField tradingMultiplier = new TradingMultiplierField();

    /**
     * 0: An issue which is not designated as a subject to the LP until the effective date. 1: An issues which is designated as a subject to the LP on the effective date 2: An issues which had been designate.
     */
    private final TypeOfLiquidityProvidingLpField typeOfLiquidityProvidingLp = new TypeOfLiquidityProvidingLpField();

    /**
     * 1: New listing 2: Additional Listing 3: Existing Issue 4: Initial Listing 5: Adjusted Issue 6: Special Case.
     */
    private final ListingTypeCodeField listingTypeCode = new ListingTypeCodeField();

    /**
     * An exercise price almost the same as base price of underlying asset.
     */
    private final AtmField atm = new AtmField();

    /**
     * 10: Paid-in capital increase (given to the existing shareholders) 11: Paid-in capital increase (given to the third party) 12: Paid-in capital increase (by public offering) 13: Paid-in capital increase.
     */
    private final AdjustmentReasonCodeField adjustmentReasonCode = new AdjustmentReasonCodeField();

    /**
     * ISIN of Underlying Asset.
     */
    private final IsinOfUnderlyingAssetField isinOfUnderlyingAsset = new IsinOfUnderlyingAssetField();

    /**
     * Closing Price of underlying Asset.
     */
    private final ClosingPriceOfUnderlyingAssetField closingPriceOfUnderlyingAsset = new ClosingPriceOfUnderlyingAssetField();

    /**
     * number of remaining days before the last trading day of derivatives.
     */
    private final RemainingDaysField remainingDays = new RemainingDaysField();

    /**
     * Adjusted Base Price.
     */
    private final AdjustedBasePriceField adjustedBasePrice = new AdjustedBasePriceField();

    /**
     * A code for a base price of derivatives products decided based on the condition of adjustment, transaction, theoretical value. * Futures 11: Previous day's settlement price 12: Previous day's base pric.
     */
    private final BasePriceTypeCodeField basePriceTypeCode = new BasePriceTypeCodeField();

    /**
     * 0: N/A 1: Regular Price 2: Price change with no trade 3: theoretical price 4: closing price of underlying asset.
     */
    private final BasePriceForTradingTypeCodeField basePriceForTradingTypeCode = new BasePriceForTradingTypeCodeField();

    /**
     * Previous Day's Adjusted Closing Price.
     */
    private final PreviousDaysAdjustedClosingPriceField previousDaysAdjustedClosingPrice = new PreviousDaysAdjustedClosingPriceField();

    /**
     * Y: Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures) N: No relevant to block trading.
     */
    private final BlockTradingTypeCodeField blockTradingTypeCode = new BlockTradingTypeCodeField();

    /**
     * Previous Day's BPMM.
     */
    private final PreviousDaysBpmmField previousDaysBpmm = new PreviousDaysBpmmField();

    /**
     * 10: No BPMM 11: Today's Closing Price (regular price) 12: Today's quote with no trade (a quote with no trade made after trade) 13: Previous day’s BPMM (no closing price after trade) 14: Today’s theore.
     */
    private final BasePriceOfClearingMarginsTypeCodeField basePriceOfClearingMarginsTypeCode = new BasePriceOfClearingMarginsTypeCodeField();

    /**
     * Theoretical Settlement Price.
     */
    private final TheoreticalSettlementPriceField theoreticalSettlementPrice = new TheoreticalSettlementPriceField();

    /**
     * Base Theoretical Price.
     */
    private final BaseTheoreticalPriceField baseTheoreticalPrice = new BaseTheoreticalPriceField();

    /**
     * Previous Day’s Settlement Price.
     */
    private final PreviousDaysSettlementPriceField previousDaysSettlementPrice = new PreviousDaysSettlementPriceField();

    /**
     * Y/N to Trading Halt.
     */
    private final TradingHaltField tradingHalt = new TradingHaltField();

    /**
     * high limit pirce to exercise Futures CB (If the "base price +/-5%" is the condition to exercise CB, base price +5% is high limit price) ex) 9999999999.99.
     */
    private final FuturesCircuitBreakersUpperLimitPriceField futuresCircuitBreakersUpperLimitPrice = new FuturesCircuitBreakersUpperLimitPriceField();

    /**
     * low limit pirce to exercise Futures CB (If the "base price +/-5%" is the condition to exercise CB, base price -5% is low limit price) ex) 9999999999.99.
     */
    private final FuturesCircuitBreakersLowerLimitPriceField futuresCircuitBreakersLowerLimitPrice = new FuturesCircuitBreakersLowerLimitPriceField();

    /**
     * Exercise Price for Displaying (not for trading).
     */
    private final ExercisePriceForDisplayingNotForTradingField exercisePriceForDisplayingNotForTrading = new ExercisePriceForDisplayingNotForTradingField();

    /**
     * 0: Futures 1: ATM 2: ITM 3: OTM.
     */
    private final AtmTypeCodeField atmTypeCode = new AtmTypeCodeField();

    /**
     * Y/N to whether it is the last trading day.
     */
    private final LastTradingDayField lastTradingDay = new LastTradingDayField();

    /**
     * - the Future value of a settlement price (Futures) - the present value of a settlement price (Options).
     */
    private final DividendValueForSettlementPriceField dividendValueForSettlementPrice = new DividendValueForSettlementPriceField();

    /**
     * Yesterday's Closing Price.
     */
    private final YesterdaysClosingPriceField yesterdaysClosingPrice = new YesterdaysClosingPriceField();

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     */
    private final YesterdaysClosingPriceTypeCodeField yesterdaysClosingPriceTypeCode = new YesterdaysClosingPriceTypeCodeField();

    /**
     * Previous Day's Opening Price.
     */
    private final PreviousDaysOpeningPriceField previousDaysOpeningPrice = new PreviousDaysOpeningPriceField();

    /**
     * Previous Day's High Price.
     */
    private final PreviousDaysHighPriceField previousDaysHighPrice = new PreviousDaysHighPriceField();

    /**
     * Previous Day's Low price.
     */
    private final PreviousDaysLowPriceField previousDaysLowPrice = new PreviousDaysLowPriceField();

    /**
     * The First Trading Date.
     */
    private final TheFirstTradingDateField theFirstTradingDate = new TheFirstTradingDateField();

    /**
     * The Last Trading Time.
     */
    private final TheLastTradingTimeField theLastTradingTime = new TheLastTradingTimeField();

    /**
     * 10: No settlement price 11: Today’s closing price(real trade) 12: today's quote with no trade 13: previous day's settled price 14: Today’s theoretical price(no closing price after traded) 15: Closing .
     */
    private final SettlementPriceTypeCodeField settlementPriceTypeCode = new SettlementPriceTypeCodeField();

    /**
     * Disparate Ratio.
     */
    private final DisparateRatioField disparateRatio = new DisparateRatioField();

    /**
     * Previous Day's Open Interest.
     */
    private final PreviousDaysOpenInterestField previousDaysOpenInterest = new PreviousDaysOpenInterestField();

    /**
     * Previous Day’s Best Ask.
     */
    private final PreviousDaysBestAskField previousDaysBestAsk = new PreviousDaysBestAskField();

    /**
     * Previous Day’s Best Bid.
     */
    private final PreviousDaysBestBidField previousDaysBestBid = new PreviousDaysBestBidField();

    /**
     * Implied Volatility.
     */
    private final ImpliedVolatilityField impliedVolatility = new ImpliedVolatilityField();

    /**
     * The Highest premium of the Life-time.
     */
    private final TheHighestPremiumOfTheLifetimeField theHighestPremiumOfTheLifetime = new TheHighestPremiumOfTheLifetimeField();

    /**
     * The Lowest premium of the Life-time.
     */
    private final TheLowestPremiumOfTheLifetimeField theLowestPremiumOfTheLifetime = new TheLowestPremiumOfTheLifetimeField();

    /**
     * The Highest Premium in a Year.
     */
    private final TheHighestPremiumInAYearField theHighestPremiumInAYear = new TheHighestPremiumInAYearField();

    /**
     * The Lowest Premium in a Year.
     */
    private final TheLowestPremiumInAYearField theLowestPremiumInAYear = new TheLowestPremiumInAYearField();

    /**
     * The Date of the Highest premium of the Life-time.
     */
    private final TheDateOfTheHighestPremiumOfTheLifetimeField theDateOfTheHighestPremiumOfTheLifetime = new TheDateOfTheHighestPremiumOfTheLifetimeField();

    /**
     * The Date of the Lowest premium of the Life-time.
     */
    private final TheDateOfTheLowestPremiumOfTheLifetimeField theDateOfTheLowestPremiumOfTheLifetime = new TheDateOfTheLowestPremiumOfTheLifetimeField();

    /**
     * The Date of the Highest Premium in a Year.
     */
    private final TheDateOfTheHighestPremiumInAYearField theDateOfTheHighestPremiumInAYear = new TheDateOfTheHighestPremiumInAYearField();

    /**
     * The Date of the Lowest Premium in a Year.
     */
    private final TheDateOfTheLowestPremiumInAYearField theDateOfTheLowestPremiumInAYear = new TheDateOfTheLowestPremiumInAYearField();

    /**
     * Number of Listing Days per Year.
     */
    private final NumberOfListingDaysPerYearField numberOfListingDaysPerYear = new NumberOfListingDaysPerYearField();

    /**
     * Number of Trading Days per Month.
     */
    private final NumberOfTradingDaysPerMonthField numberOfTradingDaysPerMonth = new NumberOfTradingDaysPerMonthField();

    /**
     * Number of Trading Days per Year.
     */
    private final NumberOfTradingDaysPerYearField numberOfTradingDaysPerYear = new NumberOfTradingDaysPerYearField();

    /**
     * Number of Previous Day's Trading.
     */
    private final NumberOfPreviousDaysTradingField numberOfPreviousDaysTrading = new NumberOfPreviousDaysTradingField();

    /**
     * Yesterday's Accumulated Trading Amount.
     */
    private final YesterdaysAccumulatedTradingAmountField yesterdaysAccumulatedTradingAmount = new YesterdaysAccumulatedTradingAmountField();

    /**
     * Yesterday's Accumulated Trading Value.
     */
    private final YesterdaysAccumulatedTradingValueField yesterdaysAccumulatedTradingValue = new YesterdaysAccumulatedTradingValueField();

    /**
     * Previous Day's Total Accumulated Trading Volume.
     */
    private final PreviousDaysTotalAccumulatedTradingVolumeField previousDaysTotalAccumulatedTradingVolume = new PreviousDaysTotalAccumulatedTradingVolumeField();

    /**
     * Previous Day's Total Accumulated Trading Value.
     */
    private final PreviousDaysTotalAccumulatedTradingValueField previousDaysTotalAccumulatedTradingValue = new PreviousDaysTotalAccumulatedTradingValueField();

    /**
     * -Equity Derivatives: a term structure of interest rate -FICC and products without a calculated theoretical price(VIX, KOSPI High Dividend 50 Futures, KOSPI Dividend Growth 50 Futures and Spreads): CD .
     */
    private final InterestRateField interestRate = new InterestRateField();

    /**
     * Open Interest Limit Quantity.
     */
    private final OpenInterestLimitQuantityField openInterestLimitQuantity = new OpenInterestLimitQuantityField();

    /**
     * Underlying Asset_Product ID.
     */
    private final UnderlyingAssetProductIdField underlyingAssetProductId = new UnderlyingAssetProductIdField();

    /**
     * Offset Rate of Asset Group.
     */
    private final OffsetRateOfAssetGroupField offsetRateOfAssetGroup = new OffsetRateOfAssetGroupField();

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
     * EFP Trading Item.
     */
    private final EfpTradingItemField efpTradingItem = new EfpTradingItemField();

    /**
     * FLEX Trading Item.
     */
    private final FlexTradingItemField flexTradingItem = new FlexTradingItemField();

    /**
     * EFP Trading Volume.
     */
    private final EfpTradingVolumeField efpTradingVolume = new EfpTradingVolumeField();

    /**
     * EFP Trading Value.
     */
    private final EfpTradingValueField efpTradingValue = new EfpTradingValueField();

    /**
     * Market Holidays.
     */
    private final MarketHolidaysField marketHolidays = new MarketHolidaysField();

    /**
     * Limitation of Dynamic Price.
     */
    private final LimitationOfDynamicPriceField limitationOfDynamicPrice = new LimitationOfDynamicPriceField();

    /**
     * Upper Limit Price of Dynamic Price=Previous trading price + Gap between Upper Limit Price of Dynamic Price and Trading Value.
     */
    private final GapBetweenUpperLimitPriceOfDynamicPriceAndTradingValueField gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue = new GapBetweenUpperLimitPriceOfDynamicPriceAndTradingValueField();

    /**
     * Lower Limit Price of Dynamic Price=Previous trading price + Gap between Lower Limit Price of Dynamic Price and Trading Value.
     */
    private final GapBetweenLowerLimitPriceOfDynamicPriceAndTradingValueField gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue = new GapBetweenLowerLimitPriceOfDynamicPriceAndTradingValueField();

    /**
     * Underlying Asset Market ID.
     */
    private final UnderlyingAssetMarketIdField underlyingAssetMarketId = new UnderlyingAssetMarketIdField();

    /**
     * Upper Limit Quantity.
     */
    private final UpperLimitQuantityField upperLimitQuantity = new UpperLimitQuantityField();

    /**
     * Lower Limit Quantity.
     */
    private final LowerLimitQuantityField lowerLimitQuantity = new LowerLimitQuantityField();

    /**
     * Upper Limit Quantity for Block Trade.
     */
    private final UpperLimitQuantityForBlockTradeField upperLimitQuantityForBlockTrade = new UpperLimitQuantityForBlockTradeField();

    /**
     * Lower Limit Quantity for Block Trade.
     */
    private final LowerLimitQuantityForBlockTradeField lowerLimitQuantityForBlockTrade = new LowerLimitQuantityForBlockTradeField();

    /**
     * Base Product ID.
     */
    private final BaseProductIdField baseProductId = new BaseProductIdField();

    /**
     * Subsidiary Product ID.
     */
    private final SubsidiaryProductIdField subsidiaryProductId = new SubsidiaryProductIdField();

    /**
     * Number of Issues for Base Product.
     */
    private final NumberOfIssuesForBaseProductField numberOfIssuesForBaseProduct = new NumberOfIssuesForBaseProductField();

    /**
     * Number of Issues for Subsidiary Product.
     */
    private final NumberOfIssuesForSubsidiaryProductField numberOfIssuesForSubsidiaryProduct = new NumberOfIssuesForSubsidiaryProductField();

    /**
     * Settlement Week.
     */
    private final SettlementWeekField settlementWeek = new SettlementWeekField();

    /**
     * Suspended Stocks.
     */
    private final SuspendedStocksField suspendedStocks = new SuspendedStocksField();

    /**
     * Designation Date for Suspended Stocks.
     */
    private final DesignationDateForSuspendedStocksField designationDateForSuspendedStocks = new DesignationDateForSuspendedStocksField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, totalNumberOfInstrumentsOfTheContract, businessDate, isinCode, aDesignatedNumberForAnIssue, futuresOptionsTypeCode, productId, abbreviatedIssueCode, issueName, abbreviatedIssueName, englishIssueName, abbreviatedIssueNameInEn, marketOperationProductId, listingDate, delistingDate, spreadTypeCode, paymentMethods, directionOfPriceLimitExpansionTypeCode, finalStageOfPriceLimitExpansion, upperPriceLimit1StStage, upperPriceLimit2NdStage, upperPriceLimit3RdStage, lowerPriceLimit1StStage, lowerPriceLimit2NdStage, lowerPriceLimit3RdStage, basePrice, underlyingAssetId, rightsExecutionTypeCode, spreadCompositionCode, spreadIssueIsin1, spreadIssueIsin2, lastTradingDate, lastPaymentDate, sequenceNumberForDeliveryMonth, expirationDate, exercisePrice, basePriceAdjustmentTypeCode, tradingUnit, tradingMultiplier, typeOfLiquidityProvidingLp, listingTypeCode, atm, adjustmentReasonCode, isinOfUnderlyingAsset, closingPriceOfUnderlyingAsset, remainingDays, adjustedBasePrice, basePriceTypeCode, basePriceForTradingTypeCode, previousDaysAdjustedClosingPrice, blockTradingTypeCode, previousDaysBpmm, basePriceOfClearingMarginsTypeCode, theoreticalSettlementPrice, baseTheoreticalPrice, previousDaysSettlementPrice, tradingHalt, futuresCircuitBreakersUpperLimitPrice, futuresCircuitBreakersLowerLimitPrice, exercisePriceForDisplayingNotForTrading, atmTypeCode, lastTradingDay, dividendValueForSettlementPrice, yesterdaysClosingPrice, yesterdaysClosingPriceTypeCode, previousDaysOpeningPrice, previousDaysHighPrice, previousDaysLowPrice, theFirstTradingDate, theLastTradingTime, settlementPriceTypeCode, disparateRatio, previousDaysOpenInterest, previousDaysBestAsk, previousDaysBestBid, impliedVolatility, theHighestPremiumOfTheLifetime, theLowestPremiumOfTheLifetime, theHighestPremiumInAYear, theLowestPremiumInAYear, theDateOfTheHighestPremiumOfTheLifetime, theDateOfTheLowestPremiumOfTheLifetime, theDateOfTheHighestPremiumInAYear, theDateOfTheLowestPremiumInAYear, numberOfListingDaysPerYear, numberOfTradingDaysPerMonth, numberOfTradingDaysPerYear, numberOfPreviousDaysTrading, yesterdaysAccumulatedTradingAmount, yesterdaysAccumulatedTradingValue, previousDaysTotalAccumulatedTradingVolume, previousDaysTotalAccumulatedTradingValue, interestRate, openInterestLimitQuantity, underlyingAssetProductId, offsetRateOfAssetGroup, limitOrderPermissionTypeCode, marketPriceOrderPermissionTypeCode, conditionedOrderPermissionTypeCode, bestFavorableOrderPermissionTypeCode, efpTradingItem, flexTradingItem, efpTradingVolume, efpTradingValue, marketHolidays, limitationOfDynamicPrice, gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue, gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue, underlyingAssetMarketId, upperLimitQuantity, lowerLimitQuantity, upperLimitQuantityForBlockTrade, lowerLimitQuantityForBlockTrade, baseProductId, subsidiaryProductId, numberOfIssuesForBaseProduct, numberOfIssuesForSubsidiaryProduct, settlementWeek, suspendedStocks, designationDateForSuspendedStocks, endKeyword);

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
     * 0: N/A C: Call Options F: Futures P: Put Options.
     *
     * @return the FuturesOptionsTypeCode field
     */
    public FuturesOptionsTypeCodeField futuresOptionsTypeCode() {
        return futuresOptionsTypeCode;
    }

    /**
     * Product ID.
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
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
     * Issue Name.
     *
     * @return the IssueName field
     */
    public IssueNameField issueName() {
        return issueName;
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
     * English Issue Name.
     *
     * @return the EnglishIssueName field
     */
    public EnglishIssueNameField englishIssueName() {
        return englishIssueName;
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
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * @return the MarketOperationProductId field
     */
    public MarketOperationProductIdField marketOperationProductId() {
        return marketOperationProductId;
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
     * Delisting date for Issues (Spot: the next of a last trading date, Derv: the last payment date).
     *
     * @return the DelistingDate field
     */
    public DelistingDateField delistingDate() {
        return delistingDate;
    }

    /**
     * F: Farther month contract(Time spread) N: Nearby month contract(Time spread H: High Price Contract (Money Spread) L: Low Price Contract (Money Spread) C: Short-term contract(Intercommodity spread).
     *
     * @return the SpreadTypeCode field
     */
    public SpreadTypeCodeField spreadTypeCode() {
        return spreadTypeCode;
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the PaymentMethods field
     */
    public PaymentMethodsField paymentMethods() {
        return paymentMethods;
    }

    /**
     * A direction of a price limit to expand, if it expands by several stages. X: N/A F: Forward B: Backward T: Two-way.
     *
     * @return the DirectionOfPriceLimitExpansionTypeCode field
     */
    public DirectionOfPriceLimitExpansionTypeCodeField directionOfPriceLimitExpansionTypeCode() {
        return directionOfPriceLimitExpansionTypeCode;
    }

    /**
     * Final stage of price limit expansion when a limit expands by several stages.
     *
     * @return the FinalStageOfPriceLimitExpansion field
     */
    public FinalStageOfPriceLimitExpansionField finalStageOfPriceLimitExpansion() {
        return finalStageOfPriceLimitExpansion;
    }

    /**
     * A price adding the first stage of the price limit to the base price.
     *
     * @return the UpperPriceLimit1StStage field
     */
    public UpperPriceLimit1StStageField upperPriceLimit1StStage() {
        return upperPriceLimit1StStage;
    }

    /**
     * A price adding the second stage of the price limit to the base price.
     *
     * @return the UpperPriceLimit2NdStage field
     */
    public UpperPriceLimit2NdStageField upperPriceLimit2NdStage() {
        return upperPriceLimit2NdStage;
    }

    /**
     * A price adding the third stage of the price limit to the base price.
     *
     * @return the UpperPriceLimit3RdStage field
     */
    public UpperPriceLimit3RdStageField upperPriceLimit3RdStage() {
        return upperPriceLimit3RdStage;
    }

    /**
     * A price subtracting the first stage of the price limit from the base price.
     *
     * @return the LowerPriceLimit1StStage field
     */
    public LowerPriceLimit1StStageField lowerPriceLimit1StStage() {
        return lowerPriceLimit1StStage;
    }

    /**
     * A price subtracting the second stage of the price limit from the base price.
     *
     * @return the LowerPriceLimit2NdStage field
     */
    public LowerPriceLimit2NdStageField lowerPriceLimit2NdStage() {
        return lowerPriceLimit2NdStage;
    }

    /**
     * A price subtracting the third stage of the price limit from the base price.
     *
     * @return the LowerPriceLimit3RdStage field
     */
    public LowerPriceLimit3RdStageField lowerPriceLimit3RdStage() {
        return lowerPriceLimit3RdStage;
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
     * Underlying Asset ID of Derivatives.
     *
     * @return the UnderlyingAssetId field
     */
    public UnderlyingAssetIdField underlyingAssetId() {
        return underlyingAssetId;
    }

    /**
     * Rights Execution_Type Code A: American E: European Z: Others.
     *
     * @return the RightsExecutionTypeCode field
     */
    public RightsExecutionTypeCodeField rightsExecutionTypeCode() {
        return rightsExecutionTypeCode;
    }

    /**
     * A composition of spread contract replaing combination quote. The composition method varies depends on the type of spread. ▦▦Code Value▦▦ 1. Time Spread - T1: The nearest month contract + the next-near.
     *
     * @return the SpreadCompositionCode field
     */
    public SpreadCompositionCodeField spreadCompositionCode() {
        return spreadCompositionCode;
    }

    /**
     * Nearby month contract in case of time spread ATM contract in case of money spread ISIN of base product contract in case of intercommodity spread.
     *
     * @return the SpreadIssueIsin1 field
     */
    public SpreadIssueIsin1Field spreadIssueIsin1() {
        return spreadIssueIsin1;
    }

    /**
     * Farther month contract in case of time spread Non-ATM contract in case of time spread ISIN of subsidiary product contract in case of intercommodity spread.
     *
     * @return the SpreadIssueIsin2 field
     */
    public SpreadIssueIsin2Field spreadIssueIsin2() {
        return spreadIssueIsin2;
    }

    /**
     * Last Trading Date.
     *
     * @return the LastTradingDate field
     */
    public LastTradingDateField lastTradingDate() {
        return lastTradingDate;
    }

    /**
     * Last Payment Date.
     *
     * @return the LastPaymentDate field
     */
    public LastPaymentDateField lastPaymentDate() {
        return lastPaymentDate;
    }

    /**
     * e.g.) The nearest-month contract: 1 The next nearest-month contract: 2.
     *
     * @return the SequenceNumberForDeliveryMonth field
     */
    public SequenceNumberForDeliveryMonthField sequenceNumberForDeliveryMonth() {
        return sequenceNumberForDeliveryMonth;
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
     * Exercise Price.
     *
     * @return the ExercisePrice field
     */
    public ExercisePriceField exercisePrice() {
        return exercisePrice;
    }

    /**
     * To distinguish whether the base price of underlying asset is adjusted by integral multiple(open interest) or non-integral multiple(trading multipler) N: Normal O: Open interest C: Trading multiplier.
     *
     * @return the BasePriceAdjustmentTypeCode field
     */
    public BasePriceAdjustmentTypeCodeField basePriceAdjustmentTypeCode() {
        return basePriceAdjustmentTypeCode;
    }

    /**
     * Trading Unit.
     *
     * @return the TradingUnit field
     */
    public TradingUnitField tradingUnit() {
        return tradingUnit;
    }

    /**
     * A multiplier used for calculating trading value and settlement.
     *
     * @return the TradingMultiplier field
     */
    public TradingMultiplierField tradingMultiplier() {
        return tradingMultiplier;
    }

    /**
     * 0: An issue which is not designated as a subject to the LP until the effective date. 1: An issues which is designated as a subject to the LP on the effective date 2: An issues which had been designate.
     *
     * @return the TypeOfLiquidityProvidingLp field
     */
    public TypeOfLiquidityProvidingLpField typeOfLiquidityProvidingLp() {
        return typeOfLiquidityProvidingLp;
    }

    /**
     * 1: New listing 2: Additional Listing 3: Existing Issue 4: Initial Listing 5: Adjusted Issue 6: Special Case.
     *
     * @return the ListingTypeCode field
     */
    public ListingTypeCodeField listingTypeCode() {
        return listingTypeCode;
    }

    /**
     * An exercise price almost the same as base price of underlying asset.
     *
     * @return the Atm field
     */
    public AtmField atm() {
        return atm;
    }

    /**
     * 10: Paid-in capital increase (given to the existing shareholders) 11: Paid-in capital increase (given to the third party) 12: Paid-in capital increase (by public offering) 13: Paid-in capital increase.
     *
     * @return the AdjustmentReasonCode field
     */
    public AdjustmentReasonCodeField adjustmentReasonCode() {
        return adjustmentReasonCode;
    }

    /**
     * ISIN of Underlying Asset.
     *
     * @return the IsinOfUnderlyingAsset field
     */
    public IsinOfUnderlyingAssetField isinOfUnderlyingAsset() {
        return isinOfUnderlyingAsset;
    }

    /**
     * Closing Price of underlying Asset.
     *
     * @return the ClosingPriceOfUnderlyingAsset field
     */
    public ClosingPriceOfUnderlyingAssetField closingPriceOfUnderlyingAsset() {
        return closingPriceOfUnderlyingAsset;
    }

    /**
     * number of remaining days before the last trading day of derivatives.
     *
     * @return the RemainingDays field
     */
    public RemainingDaysField remainingDays() {
        return remainingDays;
    }

    /**
     * Adjusted Base Price.
     *
     * @return the AdjustedBasePrice field
     */
    public AdjustedBasePriceField adjustedBasePrice() {
        return adjustedBasePrice;
    }

    /**
     * A code for a base price of derivatives products decided based on the condition of adjustment, transaction, theoretical value. * Futures 11: Previous day's settlement price 12: Previous day's base pric.
     *
     * @return the BasePriceTypeCode field
     */
    public BasePriceTypeCodeField basePriceTypeCode() {
        return basePriceTypeCode;
    }

    /**
     * 0: N/A 1: Regular Price 2: Price change with no trade 3: theoretical price 4: closing price of underlying asset.
     *
     * @return the BasePriceForTradingTypeCode field
     */
    public BasePriceForTradingTypeCodeField basePriceForTradingTypeCode() {
        return basePriceForTradingTypeCode;
    }

    /**
     * Previous Day's Adjusted Closing Price.
     *
     * @return the PreviousDaysAdjustedClosingPrice field
     */
    public PreviousDaysAdjustedClosingPriceField previousDaysAdjustedClosingPrice() {
        return previousDaysAdjustedClosingPrice;
    }

    /**
     * Y: Relevant to block trading (CLASS: 3year KTB Futures, USD Futures, Euro Futures and JPY Futures) N: No relevant to block trading.
     *
     * @return the BlockTradingTypeCode field
     */
    public BlockTradingTypeCodeField blockTradingTypeCode() {
        return blockTradingTypeCode;
    }

    /**
     * Previous Day's BPMM.
     *
     * @return the PreviousDaysBpmm field
     */
    public PreviousDaysBpmmField previousDaysBpmm() {
        return previousDaysBpmm;
    }

    /**
     * 10: No BPMM 11: Today's Closing Price (regular price) 12: Today's quote with no trade (a quote with no trade made after trade) 13: Previous day’s BPMM (no closing price after trade) 14: Today’s theore.
     *
     * @return the BasePriceOfClearingMarginsTypeCode field
     */
    public BasePriceOfClearingMarginsTypeCodeField basePriceOfClearingMarginsTypeCode() {
        return basePriceOfClearingMarginsTypeCode;
    }

    /**
     * Theoretical Settlement Price.
     *
     * @return the TheoreticalSettlementPrice field
     */
    public TheoreticalSettlementPriceField theoreticalSettlementPrice() {
        return theoreticalSettlementPrice;
    }

    /**
     * Base Theoretical Price.
     *
     * @return the BaseTheoreticalPrice field
     */
    public BaseTheoreticalPriceField baseTheoreticalPrice() {
        return baseTheoreticalPrice;
    }

    /**
     * Previous Day’s Settlement Price.
     *
     * @return the PreviousDaysSettlementPrice field
     */
    public PreviousDaysSettlementPriceField previousDaysSettlementPrice() {
        return previousDaysSettlementPrice;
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
     * high limit pirce to exercise Futures CB (If the "base price +/-5%" is the condition to exercise CB, base price +5% is high limit price) ex) 9999999999.99.
     *
     * @return the FuturesCircuitBreakersUpperLimitPrice field
     */
    public FuturesCircuitBreakersUpperLimitPriceField futuresCircuitBreakersUpperLimitPrice() {
        return futuresCircuitBreakersUpperLimitPrice;
    }

    /**
     * low limit pirce to exercise Futures CB (If the "base price +/-5%" is the condition to exercise CB, base price -5% is low limit price) ex) 9999999999.99.
     *
     * @return the FuturesCircuitBreakersLowerLimitPrice field
     */
    public FuturesCircuitBreakersLowerLimitPriceField futuresCircuitBreakersLowerLimitPrice() {
        return futuresCircuitBreakersLowerLimitPrice;
    }

    /**
     * Exercise Price for Displaying (not for trading).
     *
     * @return the ExercisePriceForDisplayingNotForTrading field
     */
    public ExercisePriceForDisplayingNotForTradingField exercisePriceForDisplayingNotForTrading() {
        return exercisePriceForDisplayingNotForTrading;
    }

    /**
     * 0: Futures 1: ATM 2: ITM 3: OTM.
     *
     * @return the AtmTypeCode field
     */
    public AtmTypeCodeField atmTypeCode() {
        return atmTypeCode;
    }

    /**
     * Y/N to whether it is the last trading day.
     *
     * @return the LastTradingDay field
     */
    public LastTradingDayField lastTradingDay() {
        return lastTradingDay;
    }

    /**
     * - the Future value of a settlement price (Futures) - the present value of a settlement price (Options).
     *
     * @return the DividendValueForSettlementPrice field
     */
    public DividendValueForSettlementPriceField dividendValueForSettlementPrice() {
        return dividendValueForSettlementPrice;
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
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the YesterdaysClosingPriceTypeCode field
     */
    public YesterdaysClosingPriceTypeCodeField yesterdaysClosingPriceTypeCode() {
        return yesterdaysClosingPriceTypeCode;
    }

    /**
     * Previous Day's Opening Price.
     *
     * @return the PreviousDaysOpeningPrice field
     */
    public PreviousDaysOpeningPriceField previousDaysOpeningPrice() {
        return previousDaysOpeningPrice;
    }

    /**
     * Previous Day's High Price.
     *
     * @return the PreviousDaysHighPrice field
     */
    public PreviousDaysHighPriceField previousDaysHighPrice() {
        return previousDaysHighPrice;
    }

    /**
     * Previous Day's Low price.
     *
     * @return the PreviousDaysLowPrice field
     */
    public PreviousDaysLowPriceField previousDaysLowPrice() {
        return previousDaysLowPrice;
    }

    /**
     * The First Trading Date.
     *
     * @return the TheFirstTradingDate field
     */
    public TheFirstTradingDateField theFirstTradingDate() {
        return theFirstTradingDate;
    }

    /**
     * The Last Trading Time.
     *
     * @return the TheLastTradingTime field
     */
    public TheLastTradingTimeField theLastTradingTime() {
        return theLastTradingTime;
    }

    /**
     * 10: No settlement price 11: Today’s closing price(real trade) 12: today's quote with no trade 13: previous day's settled price 14: Today’s theoretical price(no closing price after traded) 15: Closing .
     *
     * @return the SettlementPriceTypeCode field
     */
    public SettlementPriceTypeCodeField settlementPriceTypeCode() {
        return settlementPriceTypeCode;
    }

    /**
     * Disparate Ratio.
     *
     * @return the DisparateRatio field
     */
    public DisparateRatioField disparateRatio() {
        return disparateRatio;
    }

    /**
     * Previous Day's Open Interest.
     *
     * @return the PreviousDaysOpenInterest field
     */
    public PreviousDaysOpenInterestField previousDaysOpenInterest() {
        return previousDaysOpenInterest;
    }

    /**
     * Previous Day’s Best Ask.
     *
     * @return the PreviousDaysBestAsk field
     */
    public PreviousDaysBestAskField previousDaysBestAsk() {
        return previousDaysBestAsk;
    }

    /**
     * Previous Day’s Best Bid.
     *
     * @return the PreviousDaysBestBid field
     */
    public PreviousDaysBestBidField previousDaysBestBid() {
        return previousDaysBestBid;
    }

    /**
     * Implied Volatility.
     *
     * @return the ImpliedVolatility field
     */
    public ImpliedVolatilityField impliedVolatility() {
        return impliedVolatility;
    }

    /**
     * The Highest premium of the Life-time.
     *
     * @return the TheHighestPremiumOfTheLifetime field
     */
    public TheHighestPremiumOfTheLifetimeField theHighestPremiumOfTheLifetime() {
        return theHighestPremiumOfTheLifetime;
    }

    /**
     * The Lowest premium of the Life-time.
     *
     * @return the TheLowestPremiumOfTheLifetime field
     */
    public TheLowestPremiumOfTheLifetimeField theLowestPremiumOfTheLifetime() {
        return theLowestPremiumOfTheLifetime;
    }

    /**
     * The Highest Premium in a Year.
     *
     * @return the TheHighestPremiumInAYear field
     */
    public TheHighestPremiumInAYearField theHighestPremiumInAYear() {
        return theHighestPremiumInAYear;
    }

    /**
     * The Lowest Premium in a Year.
     *
     * @return the TheLowestPremiumInAYear field
     */
    public TheLowestPremiumInAYearField theLowestPremiumInAYear() {
        return theLowestPremiumInAYear;
    }

    /**
     * The Date of the Highest premium of the Life-time.
     *
     * @return the TheDateOfTheHighestPremiumOfTheLifetime field
     */
    public TheDateOfTheHighestPremiumOfTheLifetimeField theDateOfTheHighestPremiumOfTheLifetime() {
        return theDateOfTheHighestPremiumOfTheLifetime;
    }

    /**
     * The Date of the Lowest premium of the Life-time.
     *
     * @return the TheDateOfTheLowestPremiumOfTheLifetime field
     */
    public TheDateOfTheLowestPremiumOfTheLifetimeField theDateOfTheLowestPremiumOfTheLifetime() {
        return theDateOfTheLowestPremiumOfTheLifetime;
    }

    /**
     * The Date of the Highest Premium in a Year.
     *
     * @return the TheDateOfTheHighestPremiumInAYear field
     */
    public TheDateOfTheHighestPremiumInAYearField theDateOfTheHighestPremiumInAYear() {
        return theDateOfTheHighestPremiumInAYear;
    }

    /**
     * The Date of the Lowest Premium in a Year.
     *
     * @return the TheDateOfTheLowestPremiumInAYear field
     */
    public TheDateOfTheLowestPremiumInAYearField theDateOfTheLowestPremiumInAYear() {
        return theDateOfTheLowestPremiumInAYear;
    }

    /**
     * Number of Listing Days per Year.
     *
     * @return the NumberOfListingDaysPerYear field
     */
    public NumberOfListingDaysPerYearField numberOfListingDaysPerYear() {
        return numberOfListingDaysPerYear;
    }

    /**
     * Number of Trading Days per Month.
     *
     * @return the NumberOfTradingDaysPerMonth field
     */
    public NumberOfTradingDaysPerMonthField numberOfTradingDaysPerMonth() {
        return numberOfTradingDaysPerMonth;
    }

    /**
     * Number of Trading Days per Year.
     *
     * @return the NumberOfTradingDaysPerYear field
     */
    public NumberOfTradingDaysPerYearField numberOfTradingDaysPerYear() {
        return numberOfTradingDaysPerYear;
    }

    /**
     * Number of Previous Day's Trading.
     *
     * @return the NumberOfPreviousDaysTrading field
     */
    public NumberOfPreviousDaysTradingField numberOfPreviousDaysTrading() {
        return numberOfPreviousDaysTrading;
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
     * Previous Day's Total Accumulated Trading Volume.
     *
     * @return the PreviousDaysTotalAccumulatedTradingVolume field
     */
    public PreviousDaysTotalAccumulatedTradingVolumeField previousDaysTotalAccumulatedTradingVolume() {
        return previousDaysTotalAccumulatedTradingVolume;
    }

    /**
     * Previous Day's Total Accumulated Trading Value.
     *
     * @return the PreviousDaysTotalAccumulatedTradingValue field
     */
    public PreviousDaysTotalAccumulatedTradingValueField previousDaysTotalAccumulatedTradingValue() {
        return previousDaysTotalAccumulatedTradingValue;
    }

    /**
     * -Equity Derivatives: a term structure of interest rate -FICC and products without a calculated theoretical price(VIX, KOSPI High Dividend 50 Futures, KOSPI Dividend Growth 50 Futures and Spreads): CD .
     *
     * @return the InterestRate field
     */
    public InterestRateField interestRate() {
        return interestRate;
    }

    /**
     * Open Interest Limit Quantity.
     *
     * @return the OpenInterestLimitQuantity field
     */
    public OpenInterestLimitQuantityField openInterestLimitQuantity() {
        return openInterestLimitQuantity;
    }

    /**
     * Underlying Asset_Product ID.
     *
     * @return the UnderlyingAssetProductId field
     */
    public UnderlyingAssetProductIdField underlyingAssetProductId() {
        return underlyingAssetProductId;
    }

    /**
     * Offset Rate of Asset Group.
     *
     * @return the OffsetRateOfAssetGroup field
     */
    public OffsetRateOfAssetGroupField offsetRateOfAssetGroup() {
        return offsetRateOfAssetGroup;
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
     * EFP Trading Item.
     *
     * @return the EfpTradingItem field
     */
    public EfpTradingItemField efpTradingItem() {
        return efpTradingItem;
    }

    /**
     * FLEX Trading Item.
     *
     * @return the FlexTradingItem field
     */
    public FlexTradingItemField flexTradingItem() {
        return flexTradingItem;
    }

    /**
     * EFP Trading Volume.
     *
     * @return the EfpTradingVolume field
     */
    public EfpTradingVolumeField efpTradingVolume() {
        return efpTradingVolume;
    }

    /**
     * EFP Trading Value.
     *
     * @return the EfpTradingValue field
     */
    public EfpTradingValueField efpTradingValue() {
        return efpTradingValue;
    }

    /**
     * Market Holidays.
     *
     * @return the MarketHolidays field
     */
    public MarketHolidaysField marketHolidays() {
        return marketHolidays;
    }

    /**
     * Limitation of Dynamic Price.
     *
     * @return the LimitationOfDynamicPrice field
     */
    public LimitationOfDynamicPriceField limitationOfDynamicPrice() {
        return limitationOfDynamicPrice;
    }

    /**
     * Upper Limit Price of Dynamic Price=Previous trading price + Gap between Upper Limit Price of Dynamic Price and Trading Value.
     *
     * @return the GapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue field
     */
    public GapBetweenUpperLimitPriceOfDynamicPriceAndTradingValueField gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue() {
        return gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue;
    }

    /**
     * Lower Limit Price of Dynamic Price=Previous trading price + Gap between Lower Limit Price of Dynamic Price and Trading Value.
     *
     * @return the GapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue field
     */
    public GapBetweenLowerLimitPriceOfDynamicPriceAndTradingValueField gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue() {
        return gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue;
    }

    /**
     * Underlying Asset Market ID.
     *
     * @return the UnderlyingAssetMarketId field
     */
    public UnderlyingAssetMarketIdField underlyingAssetMarketId() {
        return underlyingAssetMarketId;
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
     * Lower Limit Quantity.
     *
     * @return the LowerLimitQuantity field
     */
    public LowerLimitQuantityField lowerLimitQuantity() {
        return lowerLimitQuantity;
    }

    /**
     * Upper Limit Quantity for Block Trade.
     *
     * @return the UpperLimitQuantityForBlockTrade field
     */
    public UpperLimitQuantityForBlockTradeField upperLimitQuantityForBlockTrade() {
        return upperLimitQuantityForBlockTrade;
    }

    /**
     * Lower Limit Quantity for Block Trade.
     *
     * @return the LowerLimitQuantityForBlockTrade field
     */
    public LowerLimitQuantityForBlockTradeField lowerLimitQuantityForBlockTrade() {
        return lowerLimitQuantityForBlockTrade;
    }

    /**
     * Base Product ID.
     *
     * @return the BaseProductId field
     */
    public BaseProductIdField baseProductId() {
        return baseProductId;
    }

    /**
     * Subsidiary Product ID.
     *
     * @return the SubsidiaryProductId field
     */
    public SubsidiaryProductIdField subsidiaryProductId() {
        return subsidiaryProductId;
    }

    /**
     * Number of Issues for Base Product.
     *
     * @return the NumberOfIssuesForBaseProduct field
     */
    public NumberOfIssuesForBaseProductField numberOfIssuesForBaseProduct() {
        return numberOfIssuesForBaseProduct;
    }

    /**
     * Number of Issues for Subsidiary Product.
     *
     * @return the NumberOfIssuesForSubsidiaryProduct field
     */
    public NumberOfIssuesForSubsidiaryProductField numberOfIssuesForSubsidiaryProduct() {
        return numberOfIssuesForSubsidiaryProduct;
    }

    /**
     * Settlement Week.
     *
     * @return the SettlementWeek field
     */
    public SettlementWeekField settlementWeek() {
        return settlementWeek;
    }

    /**
     * Suspended Stocks.
     *
     * @return the SuspendedStocks field
     */
    public SuspendedStocksField suspendedStocks() {
        return suspendedStocks;
    }

    /**
     * Designation Date for Suspended Stocks.
     *
     * @return the DesignationDateForSuspendedStocks field
     */
    public DesignationDateForSuspendedStocksField designationDateForSuspendedStocks() {
        return designationDateForSuspendedStocks;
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
        if (!futuresOptionsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += FuturesOptionsTypeCodeField.BYTE_LENGTH;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!abbreviatedIssueCode.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueCodeField.BYTE_LENGTH;
        if (!issueName.parse(data, cursor)) {
            return false;
        }
        cursor += IssueNameField.BYTE_LENGTH;
        if (!abbreviatedIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameField.BYTE_LENGTH;
        if (!englishIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += EnglishIssueNameField.BYTE_LENGTH;
        if (!abbreviatedIssueNameInEn.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameInEnField.BYTE_LENGTH;
        if (!marketOperationProductId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOperationProductIdField.BYTE_LENGTH;
        if (!listingDate.parse(data, cursor)) {
            return false;
        }
        cursor += ListingDateField.BYTE_LENGTH;
        if (!delistingDate.parse(data, cursor)) {
            return false;
        }
        cursor += DelistingDateField.BYTE_LENGTH;
        if (!spreadTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadTypeCodeField.BYTE_LENGTH;
        if (!paymentMethods.parse(data, cursor)) {
            return false;
        }
        cursor += PaymentMethodsField.BYTE_LENGTH;
        if (!directionOfPriceLimitExpansionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += DirectionOfPriceLimitExpansionTypeCodeField.BYTE_LENGTH;
        if (!finalStageOfPriceLimitExpansion.parse(data, cursor)) {
            return false;
        }
        cursor += FinalStageOfPriceLimitExpansionField.BYTE_LENGTH;
        if (!upperPriceLimit1StStage.parse(data, cursor)) {
            return false;
        }
        cursor += UpperPriceLimit1StStageField.BYTE_LENGTH;
        if (!upperPriceLimit2NdStage.parse(data, cursor)) {
            return false;
        }
        cursor += UpperPriceLimit2NdStageField.BYTE_LENGTH;
        if (!upperPriceLimit3RdStage.parse(data, cursor)) {
            return false;
        }
        cursor += UpperPriceLimit3RdStageField.BYTE_LENGTH;
        if (!lowerPriceLimit1StStage.parse(data, cursor)) {
            return false;
        }
        cursor += LowerPriceLimit1StStageField.BYTE_LENGTH;
        if (!lowerPriceLimit2NdStage.parse(data, cursor)) {
            return false;
        }
        cursor += LowerPriceLimit2NdStageField.BYTE_LENGTH;
        if (!lowerPriceLimit3RdStage.parse(data, cursor)) {
            return false;
        }
        cursor += LowerPriceLimit3RdStageField.BYTE_LENGTH;
        if (!basePrice.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceField.BYTE_LENGTH;
        if (!underlyingAssetId.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetIdField.BYTE_LENGTH;
        if (!rightsExecutionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += RightsExecutionTypeCodeField.BYTE_LENGTH;
        if (!spreadCompositionCode.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadCompositionCodeField.BYTE_LENGTH;
        if (!spreadIssueIsin1.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadIssueIsin1Field.BYTE_LENGTH;
        if (!spreadIssueIsin2.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadIssueIsin2Field.BYTE_LENGTH;
        if (!lastTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradingDateField.BYTE_LENGTH;
        if (!lastPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastPaymentDateField.BYTE_LENGTH;
        if (!sequenceNumberForDeliveryMonth.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNumberForDeliveryMonthField.BYTE_LENGTH;
        if (!expirationDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDateField.BYTE_LENGTH;
        if (!exercisePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ExercisePriceField.BYTE_LENGTH;
        if (!basePriceAdjustmentTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceAdjustmentTypeCodeField.BYTE_LENGTH;
        if (!tradingUnit.parse(data, cursor)) {
            return false;
        }
        cursor += TradingUnitField.BYTE_LENGTH;
        if (!tradingMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += TradingMultiplierField.BYTE_LENGTH;
        if (!typeOfLiquidityProvidingLp.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfLiquidityProvidingLpField.BYTE_LENGTH;
        if (!listingTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ListingTypeCodeField.BYTE_LENGTH;
        if (!atm.parse(data, cursor)) {
            return false;
        }
        cursor += AtmField.BYTE_LENGTH;
        if (!adjustmentReasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += AdjustmentReasonCodeField.BYTE_LENGTH;
        if (!isinOfUnderlyingAsset.parse(data, cursor)) {
            return false;
        }
        cursor += IsinOfUnderlyingAssetField.BYTE_LENGTH;
        if (!closingPriceOfUnderlyingAsset.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceOfUnderlyingAssetField.BYTE_LENGTH;
        if (!remainingDays.parse(data, cursor)) {
            return false;
        }
        cursor += RemainingDaysField.BYTE_LENGTH;
        if (!adjustedBasePrice.parse(data, cursor)) {
            return false;
        }
        cursor += AdjustedBasePriceField.BYTE_LENGTH;
        if (!basePriceTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceTypeCodeField.BYTE_LENGTH;
        if (!basePriceForTradingTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceForTradingTypeCodeField.BYTE_LENGTH;
        if (!previousDaysAdjustedClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysAdjustedClosingPriceField.BYTE_LENGTH;
        if (!blockTradingTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BlockTradingTypeCodeField.BYTE_LENGTH;
        if (!previousDaysBpmm.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysBpmmField.BYTE_LENGTH;
        if (!basePriceOfClearingMarginsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceOfClearingMarginsTypeCodeField.BYTE_LENGTH;
        if (!theoreticalSettlementPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TheoreticalSettlementPriceField.BYTE_LENGTH;
        if (!baseTheoreticalPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BaseTheoreticalPriceField.BYTE_LENGTH;
        if (!previousDaysSettlementPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysSettlementPriceField.BYTE_LENGTH;
        if (!tradingHalt.parse(data, cursor)) {
            return false;
        }
        cursor += TradingHaltField.BYTE_LENGTH;
        if (!futuresCircuitBreakersUpperLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FuturesCircuitBreakersUpperLimitPriceField.BYTE_LENGTH;
        if (!futuresCircuitBreakersLowerLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FuturesCircuitBreakersLowerLimitPriceField.BYTE_LENGTH;
        if (!exercisePriceForDisplayingNotForTrading.parse(data, cursor)) {
            return false;
        }
        cursor += ExercisePriceForDisplayingNotForTradingField.BYTE_LENGTH;
        if (!atmTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += AtmTypeCodeField.BYTE_LENGTH;
        if (!lastTradingDay.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradingDayField.BYTE_LENGTH;
        if (!dividendValueForSettlementPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DividendValueForSettlementPriceField.BYTE_LENGTH;
        if (!yesterdaysClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysClosingPriceField.BYTE_LENGTH;
        if (!yesterdaysClosingPriceTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysClosingPriceTypeCodeField.BYTE_LENGTH;
        if (!previousDaysOpeningPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysOpeningPriceField.BYTE_LENGTH;
        if (!previousDaysHighPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysHighPriceField.BYTE_LENGTH;
        if (!previousDaysLowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysLowPriceField.BYTE_LENGTH;
        if (!theFirstTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += TheFirstTradingDateField.BYTE_LENGTH;
        if (!theLastTradingTime.parse(data, cursor)) {
            return false;
        }
        cursor += TheLastTradingTimeField.BYTE_LENGTH;
        if (!settlementPriceTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPriceTypeCodeField.BYTE_LENGTH;
        if (!disparateRatio.parse(data, cursor)) {
            return false;
        }
        cursor += DisparateRatioField.BYTE_LENGTH;
        if (!previousDaysOpenInterest.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysOpenInterestField.BYTE_LENGTH;
        if (!previousDaysBestAsk.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysBestAskField.BYTE_LENGTH;
        if (!previousDaysBestBid.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysBestBidField.BYTE_LENGTH;
        if (!impliedVolatility.parse(data, cursor)) {
            return false;
        }
        cursor += ImpliedVolatilityField.BYTE_LENGTH;
        if (!theHighestPremiumOfTheLifetime.parse(data, cursor)) {
            return false;
        }
        cursor += TheHighestPremiumOfTheLifetimeField.BYTE_LENGTH;
        if (!theLowestPremiumOfTheLifetime.parse(data, cursor)) {
            return false;
        }
        cursor += TheLowestPremiumOfTheLifetimeField.BYTE_LENGTH;
        if (!theHighestPremiumInAYear.parse(data, cursor)) {
            return false;
        }
        cursor += TheHighestPremiumInAYearField.BYTE_LENGTH;
        if (!theLowestPremiumInAYear.parse(data, cursor)) {
            return false;
        }
        cursor += TheLowestPremiumInAYearField.BYTE_LENGTH;
        if (!theDateOfTheHighestPremiumOfTheLifetime.parse(data, cursor)) {
            return false;
        }
        cursor += TheDateOfTheHighestPremiumOfTheLifetimeField.BYTE_LENGTH;
        if (!theDateOfTheLowestPremiumOfTheLifetime.parse(data, cursor)) {
            return false;
        }
        cursor += TheDateOfTheLowestPremiumOfTheLifetimeField.BYTE_LENGTH;
        if (!theDateOfTheHighestPremiumInAYear.parse(data, cursor)) {
            return false;
        }
        cursor += TheDateOfTheHighestPremiumInAYearField.BYTE_LENGTH;
        if (!theDateOfTheLowestPremiumInAYear.parse(data, cursor)) {
            return false;
        }
        cursor += TheDateOfTheLowestPremiumInAYearField.BYTE_LENGTH;
        if (!numberOfListingDaysPerYear.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfListingDaysPerYearField.BYTE_LENGTH;
        if (!numberOfTradingDaysPerMonth.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTradingDaysPerMonthField.BYTE_LENGTH;
        if (!numberOfTradingDaysPerYear.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTradingDaysPerYearField.BYTE_LENGTH;
        if (!numberOfPreviousDaysTrading.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfPreviousDaysTradingField.BYTE_LENGTH;
        if (!yesterdaysAccumulatedTradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysAccumulatedTradingAmountField.BYTE_LENGTH;
        if (!yesterdaysAccumulatedTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysAccumulatedTradingValueField.BYTE_LENGTH;
        if (!previousDaysTotalAccumulatedTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysTotalAccumulatedTradingVolumeField.BYTE_LENGTH;
        if (!previousDaysTotalAccumulatedTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousDaysTotalAccumulatedTradingValueField.BYTE_LENGTH;
        if (!interestRate.parse(data, cursor)) {
            return false;
        }
        cursor += InterestRateField.BYTE_LENGTH;
        if (!openInterestLimitQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += OpenInterestLimitQuantityField.BYTE_LENGTH;
        if (!underlyingAssetProductId.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetProductIdField.BYTE_LENGTH;
        if (!offsetRateOfAssetGroup.parse(data, cursor)) {
            return false;
        }
        cursor += OffsetRateOfAssetGroupField.BYTE_LENGTH;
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
        if (!efpTradingItem.parse(data, cursor)) {
            return false;
        }
        cursor += EfpTradingItemField.BYTE_LENGTH;
        if (!flexTradingItem.parse(data, cursor)) {
            return false;
        }
        cursor += FlexTradingItemField.BYTE_LENGTH;
        if (!efpTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += EfpTradingVolumeField.BYTE_LENGTH;
        if (!efpTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += EfpTradingValueField.BYTE_LENGTH;
        if (!marketHolidays.parse(data, cursor)) {
            return false;
        }
        cursor += MarketHolidaysField.BYTE_LENGTH;
        if (!limitationOfDynamicPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LimitationOfDynamicPriceField.BYTE_LENGTH;
        if (!gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += GapBetweenUpperLimitPriceOfDynamicPriceAndTradingValueField.BYTE_LENGTH;
        if (!gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += GapBetweenLowerLimitPriceOfDynamicPriceAndTradingValueField.BYTE_LENGTH;
        if (!underlyingAssetMarketId.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetMarketIdField.BYTE_LENGTH;
        if (!upperLimitQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitQuantityField.BYTE_LENGTH;
        if (!lowerLimitQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLimitQuantityField.BYTE_LENGTH;
        if (!upperLimitQuantityForBlockTrade.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitQuantityForBlockTradeField.BYTE_LENGTH;
        if (!lowerLimitQuantityForBlockTrade.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLimitQuantityForBlockTradeField.BYTE_LENGTH;
        if (!baseProductId.parse(data, cursor)) {
            return false;
        }
        cursor += BaseProductIdField.BYTE_LENGTH;
        if (!subsidiaryProductId.parse(data, cursor)) {
            return false;
        }
        cursor += SubsidiaryProductIdField.BYTE_LENGTH;
        if (!numberOfIssuesForBaseProduct.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesForBaseProductField.BYTE_LENGTH;
        if (!numberOfIssuesForSubsidiaryProduct.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesForSubsidiaryProductField.BYTE_LENGTH;
        if (!settlementWeek.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementWeekField.BYTE_LENGTH;
        if (!suspendedStocks.parse(data, cursor)) {
            return false;
        }
        cursor += SuspendedStocksField.BYTE_LENGTH;
        if (!designationDateForSuspendedStocks.parse(data, cursor)) {
            return false;
        }
        cursor += DesignationDateForSuspendedStocksField.BYTE_LENGTH;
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
        cursor = futuresOptionsTypeCode.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = abbreviatedIssueCode.encode(data, cursor);
        cursor = issueName.encode(data, cursor);
        cursor = abbreviatedIssueName.encode(data, cursor);
        cursor = englishIssueName.encode(data, cursor);
        cursor = abbreviatedIssueNameInEn.encode(data, cursor);
        cursor = marketOperationProductId.encode(data, cursor);
        cursor = listingDate.encode(data, cursor);
        cursor = delistingDate.encode(data, cursor);
        cursor = spreadTypeCode.encode(data, cursor);
        cursor = paymentMethods.encode(data, cursor);
        cursor = directionOfPriceLimitExpansionTypeCode.encode(data, cursor);
        cursor = finalStageOfPriceLimitExpansion.encode(data, cursor);
        cursor = upperPriceLimit1StStage.encode(data, cursor);
        cursor = upperPriceLimit2NdStage.encode(data, cursor);
        cursor = upperPriceLimit3RdStage.encode(data, cursor);
        cursor = lowerPriceLimit1StStage.encode(data, cursor);
        cursor = lowerPriceLimit2NdStage.encode(data, cursor);
        cursor = lowerPriceLimit3RdStage.encode(data, cursor);
        cursor = basePrice.encode(data, cursor);
        cursor = underlyingAssetId.encode(data, cursor);
        cursor = rightsExecutionTypeCode.encode(data, cursor);
        cursor = spreadCompositionCode.encode(data, cursor);
        cursor = spreadIssueIsin1.encode(data, cursor);
        cursor = spreadIssueIsin2.encode(data, cursor);
        cursor = lastTradingDate.encode(data, cursor);
        cursor = lastPaymentDate.encode(data, cursor);
        cursor = sequenceNumberForDeliveryMonth.encode(data, cursor);
        cursor = expirationDate.encode(data, cursor);
        cursor = exercisePrice.encode(data, cursor);
        cursor = basePriceAdjustmentTypeCode.encode(data, cursor);
        cursor = tradingUnit.encode(data, cursor);
        cursor = tradingMultiplier.encode(data, cursor);
        cursor = typeOfLiquidityProvidingLp.encode(data, cursor);
        cursor = listingTypeCode.encode(data, cursor);
        cursor = atm.encode(data, cursor);
        cursor = adjustmentReasonCode.encode(data, cursor);
        cursor = isinOfUnderlyingAsset.encode(data, cursor);
        cursor = closingPriceOfUnderlyingAsset.encode(data, cursor);
        cursor = remainingDays.encode(data, cursor);
        cursor = adjustedBasePrice.encode(data, cursor);
        cursor = basePriceTypeCode.encode(data, cursor);
        cursor = basePriceForTradingTypeCode.encode(data, cursor);
        cursor = previousDaysAdjustedClosingPrice.encode(data, cursor);
        cursor = blockTradingTypeCode.encode(data, cursor);
        cursor = previousDaysBpmm.encode(data, cursor);
        cursor = basePriceOfClearingMarginsTypeCode.encode(data, cursor);
        cursor = theoreticalSettlementPrice.encode(data, cursor);
        cursor = baseTheoreticalPrice.encode(data, cursor);
        cursor = previousDaysSettlementPrice.encode(data, cursor);
        cursor = tradingHalt.encode(data, cursor);
        cursor = futuresCircuitBreakersUpperLimitPrice.encode(data, cursor);
        cursor = futuresCircuitBreakersLowerLimitPrice.encode(data, cursor);
        cursor = exercisePriceForDisplayingNotForTrading.encode(data, cursor);
        cursor = atmTypeCode.encode(data, cursor);
        cursor = lastTradingDay.encode(data, cursor);
        cursor = dividendValueForSettlementPrice.encode(data, cursor);
        cursor = yesterdaysClosingPrice.encode(data, cursor);
        cursor = yesterdaysClosingPriceTypeCode.encode(data, cursor);
        cursor = previousDaysOpeningPrice.encode(data, cursor);
        cursor = previousDaysHighPrice.encode(data, cursor);
        cursor = previousDaysLowPrice.encode(data, cursor);
        cursor = theFirstTradingDate.encode(data, cursor);
        cursor = theLastTradingTime.encode(data, cursor);
        cursor = settlementPriceTypeCode.encode(data, cursor);
        cursor = disparateRatio.encode(data, cursor);
        cursor = previousDaysOpenInterest.encode(data, cursor);
        cursor = previousDaysBestAsk.encode(data, cursor);
        cursor = previousDaysBestBid.encode(data, cursor);
        cursor = impliedVolatility.encode(data, cursor);
        cursor = theHighestPremiumOfTheLifetime.encode(data, cursor);
        cursor = theLowestPremiumOfTheLifetime.encode(data, cursor);
        cursor = theHighestPremiumInAYear.encode(data, cursor);
        cursor = theLowestPremiumInAYear.encode(data, cursor);
        cursor = theDateOfTheHighestPremiumOfTheLifetime.encode(data, cursor);
        cursor = theDateOfTheLowestPremiumOfTheLifetime.encode(data, cursor);
        cursor = theDateOfTheHighestPremiumInAYear.encode(data, cursor);
        cursor = theDateOfTheLowestPremiumInAYear.encode(data, cursor);
        cursor = numberOfListingDaysPerYear.encode(data, cursor);
        cursor = numberOfTradingDaysPerMonth.encode(data, cursor);
        cursor = numberOfTradingDaysPerYear.encode(data, cursor);
        cursor = numberOfPreviousDaysTrading.encode(data, cursor);
        cursor = yesterdaysAccumulatedTradingAmount.encode(data, cursor);
        cursor = yesterdaysAccumulatedTradingValue.encode(data, cursor);
        cursor = previousDaysTotalAccumulatedTradingVolume.encode(data, cursor);
        cursor = previousDaysTotalAccumulatedTradingValue.encode(data, cursor);
        cursor = interestRate.encode(data, cursor);
        cursor = openInterestLimitQuantity.encode(data, cursor);
        cursor = underlyingAssetProductId.encode(data, cursor);
        cursor = offsetRateOfAssetGroup.encode(data, cursor);
        cursor = limitOrderPermissionTypeCode.encode(data, cursor);
        cursor = marketPriceOrderPermissionTypeCode.encode(data, cursor);
        cursor = conditionedOrderPermissionTypeCode.encode(data, cursor);
        cursor = bestFavorableOrderPermissionTypeCode.encode(data, cursor);
        cursor = efpTradingItem.encode(data, cursor);
        cursor = flexTradingItem.encode(data, cursor);
        cursor = efpTradingVolume.encode(data, cursor);
        cursor = efpTradingValue.encode(data, cursor);
        cursor = marketHolidays.encode(data, cursor);
        cursor = limitationOfDynamicPrice.encode(data, cursor);
        cursor = gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue.encode(data, cursor);
        cursor = gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue.encode(data, cursor);
        cursor = underlyingAssetMarketId.encode(data, cursor);
        cursor = upperLimitQuantity.encode(data, cursor);
        cursor = lowerLimitQuantity.encode(data, cursor);
        cursor = upperLimitQuantityForBlockTrade.encode(data, cursor);
        cursor = lowerLimitQuantityForBlockTrade.encode(data, cursor);
        cursor = baseProductId.encode(data, cursor);
        cursor = subsidiaryProductId.encode(data, cursor);
        cursor = numberOfIssuesForBaseProduct.encode(data, cursor);
        cursor = numberOfIssuesForSubsidiaryProduct.encode(data, cursor);
        cursor = settlementWeek.encode(data, cursor);
        cursor = suspendedStocks.encode(data, cursor);
        cursor = designationDateForSuspendedStocks.encode(data, cursor);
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
            case "FuturesOptionsTypeCode" -> Optional.of(futuresOptionsTypeCode);
            case "ProductId" -> Optional.of(productId);
            case "AbbreviatedIssueCode" -> Optional.of(abbreviatedIssueCode);
            case "IssueName" -> Optional.of(issueName);
            case "AbbreviatedIssueName" -> Optional.of(abbreviatedIssueName);
            case "EnglishIssueName" -> Optional.of(englishIssueName);
            case "AbbreviatedIssueNameInEn" -> Optional.of(abbreviatedIssueNameInEn);
            case "MarketOperationProductId" -> Optional.of(marketOperationProductId);
            case "ListingDate" -> Optional.of(listingDate);
            case "DelistingDate" -> Optional.of(delistingDate);
            case "SpreadTypeCode" -> Optional.of(spreadTypeCode);
            case "PaymentMethods" -> Optional.of(paymentMethods);
            case "DirectionOfPriceLimitExpansionTypeCode" -> Optional.of(directionOfPriceLimitExpansionTypeCode);
            case "FinalStageOfPriceLimitExpansion" -> Optional.of(finalStageOfPriceLimitExpansion);
            case "UpperPriceLimit1StStage" -> Optional.of(upperPriceLimit1StStage);
            case "UpperPriceLimit2NdStage" -> Optional.of(upperPriceLimit2NdStage);
            case "UpperPriceLimit3RdStage" -> Optional.of(upperPriceLimit3RdStage);
            case "LowerPriceLimit1StStage" -> Optional.of(lowerPriceLimit1StStage);
            case "LowerPriceLimit2NdStage" -> Optional.of(lowerPriceLimit2NdStage);
            case "LowerPriceLimit3RdStage" -> Optional.of(lowerPriceLimit3RdStage);
            case "BasePrice" -> Optional.of(basePrice);
            case "UnderlyingAssetId" -> Optional.of(underlyingAssetId);
            case "RightsExecutionTypeCode" -> Optional.of(rightsExecutionTypeCode);
            case "SpreadCompositionCode" -> Optional.of(spreadCompositionCode);
            case "SpreadIssueIsin1" -> Optional.of(spreadIssueIsin1);
            case "SpreadIssueIsin2" -> Optional.of(spreadIssueIsin2);
            case "LastTradingDate" -> Optional.of(lastTradingDate);
            case "LastPaymentDate" -> Optional.of(lastPaymentDate);
            case "SequenceNumberForDeliveryMonth" -> Optional.of(sequenceNumberForDeliveryMonth);
            case "ExpirationDate" -> Optional.of(expirationDate);
            case "ExercisePrice" -> Optional.of(exercisePrice);
            case "BasePriceAdjustmentTypeCode" -> Optional.of(basePriceAdjustmentTypeCode);
            case "TradingUnit" -> Optional.of(tradingUnit);
            case "TradingMultiplier" -> Optional.of(tradingMultiplier);
            case "TypeOfLiquidityProvidingLp" -> Optional.of(typeOfLiquidityProvidingLp);
            case "ListingTypeCode" -> Optional.of(listingTypeCode);
            case "Atm" -> Optional.of(atm);
            case "AdjustmentReasonCode" -> Optional.of(adjustmentReasonCode);
            case "IsinOfUnderlyingAsset" -> Optional.of(isinOfUnderlyingAsset);
            case "ClosingPriceOfUnderlyingAsset" -> Optional.of(closingPriceOfUnderlyingAsset);
            case "RemainingDays" -> Optional.of(remainingDays);
            case "AdjustedBasePrice" -> Optional.of(adjustedBasePrice);
            case "BasePriceTypeCode" -> Optional.of(basePriceTypeCode);
            case "BasePriceForTradingTypeCode" -> Optional.of(basePriceForTradingTypeCode);
            case "PreviousDaysAdjustedClosingPrice" -> Optional.of(previousDaysAdjustedClosingPrice);
            case "BlockTradingTypeCode" -> Optional.of(blockTradingTypeCode);
            case "PreviousDaysBpmm" -> Optional.of(previousDaysBpmm);
            case "BasePriceOfClearingMarginsTypeCode" -> Optional.of(basePriceOfClearingMarginsTypeCode);
            case "TheoreticalSettlementPrice" -> Optional.of(theoreticalSettlementPrice);
            case "BaseTheoreticalPrice" -> Optional.of(baseTheoreticalPrice);
            case "PreviousDaysSettlementPrice" -> Optional.of(previousDaysSettlementPrice);
            case "TradingHalt" -> Optional.of(tradingHalt);
            case "FuturesCircuitBreakersUpperLimitPrice" -> Optional.of(futuresCircuitBreakersUpperLimitPrice);
            case "FuturesCircuitBreakersLowerLimitPrice" -> Optional.of(futuresCircuitBreakersLowerLimitPrice);
            case "ExercisePriceForDisplayingNotForTrading" -> Optional.of(exercisePriceForDisplayingNotForTrading);
            case "AtmTypeCode" -> Optional.of(atmTypeCode);
            case "LastTradingDay" -> Optional.of(lastTradingDay);
            case "DividendValueForSettlementPrice" -> Optional.of(dividendValueForSettlementPrice);
            case "YesterdaysClosingPrice" -> Optional.of(yesterdaysClosingPrice);
            case "YesterdaysClosingPriceTypeCode" -> Optional.of(yesterdaysClosingPriceTypeCode);
            case "PreviousDaysOpeningPrice" -> Optional.of(previousDaysOpeningPrice);
            case "PreviousDaysHighPrice" -> Optional.of(previousDaysHighPrice);
            case "PreviousDaysLowPrice" -> Optional.of(previousDaysLowPrice);
            case "TheFirstTradingDate" -> Optional.of(theFirstTradingDate);
            case "TheLastTradingTime" -> Optional.of(theLastTradingTime);
            case "SettlementPriceTypeCode" -> Optional.of(settlementPriceTypeCode);
            case "DisparateRatio" -> Optional.of(disparateRatio);
            case "PreviousDaysOpenInterest" -> Optional.of(previousDaysOpenInterest);
            case "PreviousDaysBestAsk" -> Optional.of(previousDaysBestAsk);
            case "PreviousDaysBestBid" -> Optional.of(previousDaysBestBid);
            case "ImpliedVolatility" -> Optional.of(impliedVolatility);
            case "TheHighestPremiumOfTheLifetime" -> Optional.of(theHighestPremiumOfTheLifetime);
            case "TheLowestPremiumOfTheLifetime" -> Optional.of(theLowestPremiumOfTheLifetime);
            case "TheHighestPremiumInAYear" -> Optional.of(theHighestPremiumInAYear);
            case "TheLowestPremiumInAYear" -> Optional.of(theLowestPremiumInAYear);
            case "TheDateOfTheHighestPremiumOfTheLifetime" -> Optional.of(theDateOfTheHighestPremiumOfTheLifetime);
            case "TheDateOfTheLowestPremiumOfTheLifetime" -> Optional.of(theDateOfTheLowestPremiumOfTheLifetime);
            case "TheDateOfTheHighestPremiumInAYear" -> Optional.of(theDateOfTheHighestPremiumInAYear);
            case "TheDateOfTheLowestPremiumInAYear" -> Optional.of(theDateOfTheLowestPremiumInAYear);
            case "NumberOfListingDaysPerYear" -> Optional.of(numberOfListingDaysPerYear);
            case "NumberOfTradingDaysPerMonth" -> Optional.of(numberOfTradingDaysPerMonth);
            case "NumberOfTradingDaysPerYear" -> Optional.of(numberOfTradingDaysPerYear);
            case "NumberOfPreviousDaysTrading" -> Optional.of(numberOfPreviousDaysTrading);
            case "YesterdaysAccumulatedTradingAmount" -> Optional.of(yesterdaysAccumulatedTradingAmount);
            case "YesterdaysAccumulatedTradingValue" -> Optional.of(yesterdaysAccumulatedTradingValue);
            case "PreviousDaysTotalAccumulatedTradingVolume" -> Optional.of(previousDaysTotalAccumulatedTradingVolume);
            case "PreviousDaysTotalAccumulatedTradingValue" -> Optional.of(previousDaysTotalAccumulatedTradingValue);
            case "InterestRate" -> Optional.of(interestRate);
            case "OpenInterestLimitQuantity" -> Optional.of(openInterestLimitQuantity);
            case "UnderlyingAssetProductId" -> Optional.of(underlyingAssetProductId);
            case "OffsetRateOfAssetGroup" -> Optional.of(offsetRateOfAssetGroup);
            case "LimitOrderPermissionTypeCode" -> Optional.of(limitOrderPermissionTypeCode);
            case "MarketPriceOrderPermissionTypeCode" -> Optional.of(marketPriceOrderPermissionTypeCode);
            case "ConditionedOrderPermissionTypeCode" -> Optional.of(conditionedOrderPermissionTypeCode);
            case "BestFavorableOrderPermissionTypeCode" -> Optional.of(bestFavorableOrderPermissionTypeCode);
            case "EfpTradingItem" -> Optional.of(efpTradingItem);
            case "FlexTradingItem" -> Optional.of(flexTradingItem);
            case "EfpTradingVolume" -> Optional.of(efpTradingVolume);
            case "EfpTradingValue" -> Optional.of(efpTradingValue);
            case "MarketHolidays" -> Optional.of(marketHolidays);
            case "LimitationOfDynamicPrice" -> Optional.of(limitationOfDynamicPrice);
            case "GapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue" -> Optional.of(gapBetweenUpperLimitPriceOfDynamicPriceAndTradingValue);
            case "GapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue" -> Optional.of(gapBetweenLowerLimitPriceOfDynamicPriceAndTradingValue);
            case "UnderlyingAssetMarketId" -> Optional.of(underlyingAssetMarketId);
            case "UpperLimitQuantity" -> Optional.of(upperLimitQuantity);
            case "LowerLimitQuantity" -> Optional.of(lowerLimitQuantity);
            case "UpperLimitQuantityForBlockTrade" -> Optional.of(upperLimitQuantityForBlockTrade);
            case "LowerLimitQuantityForBlockTrade" -> Optional.of(lowerLimitQuantityForBlockTrade);
            case "BaseProductId" -> Optional.of(baseProductId);
            case "SubsidiaryProductId" -> Optional.of(subsidiaryProductId);
            case "NumberOfIssuesForBaseProduct" -> Optional.of(numberOfIssuesForBaseProduct);
            case "NumberOfIssuesForSubsidiaryProduct" -> Optional.of(numberOfIssuesForSubsidiaryProduct);
            case "SettlementWeek" -> Optional.of(settlementWeek);
            case "SuspendedStocks" -> Optional.of(suspendedStocks);
            case "DesignationDateForSuspendedStocks" -> Optional.of(designationDateForSuspendedStocks);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DerivativesBatchDataMessage message)) {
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
        if (!(other instanceof DerivativesBatchDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
