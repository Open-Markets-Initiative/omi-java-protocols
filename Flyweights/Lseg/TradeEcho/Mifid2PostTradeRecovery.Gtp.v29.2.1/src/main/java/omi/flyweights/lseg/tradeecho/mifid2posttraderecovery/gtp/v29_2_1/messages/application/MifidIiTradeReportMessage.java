package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.messages.application;

import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.AgencyCrossIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.AlgorithmicIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.DeferralEnrichmentType;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.DuplicativeIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.MarketMechanism;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.ModificationIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.NegotiationIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.OffBookAutomatedIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.PostTradeDeferralReason;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.PriceFormationIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.ReferencePriceIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.SourceVenue;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.SpecialDividendIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.TradingMode;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.TransactionCategory;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.TransactionToBeCleared;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.VenueBookDefinitionId;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.enums.VenueType;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.types.Codec;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.types.Flyweight;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.types.Message;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v29_2_1.types.TextView;

/**
 * Represents the MifidIiTradeReportMessage message from the Mifid2PostTradeRecovery protocol.
 *
 * <p>
 * Sent to report the MiFID compliant details of a privately negotiated trade
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MifidIiTradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mifid Ii Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 609;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 8;

    /**
     * Where {@link #transactionIdentificationCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_IDENTIFICATION_CODE_OFFSET = 16;

    /**
     * Where {@link #totalNumberOfTransactions()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_TRANSACTIONS_OFFSET = 68;

    /**
     * Where {@link #assetClass()} starts, from the message's start.
     */
    public static final int ASSET_CLASS_OFFSET = 72;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 76;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 80;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 82;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 102;

    /**
     * Where {@link #tradingDateAndTime()} starts, from the message's start.
     */
    public static final int TRADING_DATE_AND_TIME_OFFSET = 122;

    /**
     * Where {@link #instrumentIdentificationCodeType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET = 149;

    /**
     * Where {@link #instrumentIdentificationCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_OFFSET = 153;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 165;

    /**
     * Where {@link #priceMajorCurrencyPriceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_MAJOR_CURRENCY_PRICE_CURRENCY_OFFSET = 169;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 172;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 192;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 195;

    /**
     * Where {@link #publicationDateAndTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_AND_TIME_OFFSET = 199;

    /**
     * Where {@link #benchmarkTransactionFlag()} starts, from the message's start.
     */
    public static final int BENCHMARK_TRANSACTION_FLAG_OFFSET = 226;

    /**
     * Where {@link #underlyingAssetType()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_TYPE_OFFSET = 230;

    /**
     * Where {@link #nonPriceFormingTransactionsFlag()} starts, from the message's start.
     */
    public static final int NON_PRICE_FORMING_TRANSACTIONS_FLAG_OFFSET = 234;

    /**
     * Where {@link #nonPriceContributionToDiscovery()} starts, from the message's start.
     */
    public static final int NON_PRICE_CONTRIBUTION_TO_DISCOVERY_OFFSET = 238;

    /**
     * Where {@link #specialDividendFlag()} starts, from the message's start.
     */
    public static final int SPECIAL_DIVIDEND_FLAG_OFFSET = 242;

    /**
     * Where {@link #ptDeferralReasonFlag()} starts, from the message's start.
     */
    public static final int PT_DEFERRAL_REASON_FLAG_OFFSET = 246;

    /**
     * Where {@link #referencePriceTransactionFlag()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_TRANSACTION_FLAG_OFFSET = 250;

    /**
     * Where {@link #ntLiquidityFlag()} starts, from the message's start.
     */
    public static final int NT_LIQUIDITY_FLAG_OFFSET = 254;

    /**
     * Where {@link #ntPriceConditionsFlag()} starts, from the message's start.
     */
    public static final int NT_PRICE_CONDITIONS_FLAG_OFFSET = 258;

    /**
     * Where {@link #algoTransactionFlag()} starts, from the message's start.
     */
    public static final int ALGO_TRANSACTION_FLAG_OFFSET = 262;

    /**
     * Where {@link #ptIlliquidFlag()} starts, from the message's start.
     */
    public static final int PT_ILLIQUID_FLAG_OFFSET = 266;

    /**
     * Where {@link #deliveryType()} starts, from the message's start.
     */
    public static final int DELIVERY_TYPE_OFFSET = 270;

    /**
     * Where {@link #cancellationFlag()} starts, from the message's start.
     */
    public static final int CANCELLATION_FLAG_OFFSET = 274;

    /**
     * Where {@link #amendmentFlag()} starts, from the message's start.
     */
    public static final int AMENDMENT_FLAG_OFFSET = 278;

    /**
     * Where {@link #notionalSchedule()} starts, from the message's start.
     */
    public static final int NOTIONAL_SCHEDULE_OFFSET = 282;

    /**
     * Where {@link #exchangeForPhysicalsFlag()} starts, from the message's start.
     */
    public static final int EXCHANGE_FOR_PHYSICALS_FLAG_OFFSET = 286;

    /**
     * Where {@link #limitedDetailsFlag()} starts, from the message's start.
     */
    public static final int LIMITED_DETAILS_FLAG_OFFSET = 290;

    /**
     * Where {@link #ldFullDetailsFlag()} starts, from the message's start.
     */
    public static final int LD_FULL_DETAILS_FLAG_OFFSET = 294;

    /**
     * Where {@link #dailyAggregatedTransactionFlag()} starts, from the message's start.
     */
    public static final int DAILY_AGGREGATED_TRANSACTION_FLAG_OFFSET = 298;

    /**
     * Where {@link #daFullDetailsFlag()} starts, from the message's start.
     */
    public static final int DA_FULL_DETAILS_FLAG_OFFSET = 302;

    /**
     * Where {@link #volumeOmissionFlag()} starts, from the message's start.
     */
    public static final int VOLUME_OMISSION_FLAG_OFFSET = 306;

    /**
     * Where {@link #voFullDetailsFlag()} starts, from the message's start.
     */
    public static final int VO_FULL_DETAILS_FLAG_OFFSET = 310;

    /**
     * Where {@link #fourWeeksAggregationFlag()} starts, from the message's start.
     */
    public static final int FOUR_WEEKS_AGGREGATION_FLAG_OFFSET = 314;

    /**
     * Where {@link #faFullDetailsFlag()} starts, from the message's start.
     */
    public static final int FA_FULL_DETAILS_FLAG_OFFSET = 318;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 322;

    /**
     * Where {@link #venueType()} starts, from the message's start.
     */
    public static final int VENUE_TYPE_OFFSET = 335;

    /**
     * Where {@link #venueBookDefinitionId()} starts, from the message's start.
     */
    public static final int VENUE_BOOK_DEFINITION_ID_OFFSET = 336;

    /**
     * Where {@link #notationOfTheQuantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int NOTATION_OF_THE_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 337;

    /**
     * Where {@link #quantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 362;

    /**
     * Where {@link #transactionToBeCleared()} starts, from the message's start.
     */
    public static final int TRANSACTION_TO_BE_CLEARED_OFFSET = 382;

    /**
     * Where {@link #emissionAllowanceType()} starts, from the message's start.
     */
    public static final int EMISSION_ALLOWANCE_TYPE_OFFSET = 383;

    /**
     * Where {@link #venueOfPublication()} starts, from the message's start.
     */
    public static final int VENUE_OF_PUBLICATION_OFFSET = 387;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 391;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 392;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 393;

    /**
     * Where {@link #negotiationIndicator()} starts, from the message's start.
     */
    public static final int NEGOTIATION_INDICATOR_OFFSET = 394;

    /**
     * Where {@link #agencyCrossIndicator()} starts, from the message's start.
     */
    public static final int AGENCY_CROSS_INDICATOR_OFFSET = 395;

    /**
     * Where {@link #modificationIndicator()} starts, from the message's start.
     */
    public static final int MODIFICATION_INDICATOR_OFFSET = 396;

    /**
     * Where {@link #referencePriceIndicator()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_INDICATOR_OFFSET = 397;

    /**
     * Where {@link #specialDividendIndicator()} starts, from the message's start.
     */
    public static final int SPECIAL_DIVIDEND_INDICATOR_OFFSET = 398;

    /**
     * Where {@link #offBookAutomatedIndicator()} starts, from the message's start.
     */
    public static final int OFF_BOOK_AUTOMATED_INDICATOR_OFFSET = 399;

    /**
     * Where {@link #priceFormationIndicator()} starts, from the message's start.
     */
    public static final int PRICE_FORMATION_INDICATOR_OFFSET = 400;

    /**
     * Where {@link #algorithmicIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_INDICATOR_OFFSET = 401;

    /**
     * Where {@link #postTradeDeferralReason()} starts, from the message's start.
     */
    public static final int POST_TRADE_DEFERRAL_REASON_OFFSET = 402;

    /**
     * Where {@link #deferralEnrichmentType()} starts, from the message's start.
     */
    public static final int DEFERRAL_ENRICHMENT_TYPE_OFFSET = 403;

    /**
     * Where {@link #duplicativeIndicator()} starts, from the message's start.
     */
    public static final int DUPLICATIVE_INDICATOR_OFFSET = 404;

    /**
     * Where {@link #thirdCountryTradingVenueOfExecution()} starts, from the message's start.
     */
    public static final int THIRD_COUNTRY_TRADING_VENUE_OF_EXECUTION_OFFSET = 405;

    /**
     * Where {@link #portfolioTransactionFlag()} starts, from the message's start.
     */
    public static final int PORTFOLIO_TRANSACTION_FLAG_OFFSET = 409;

    /**
     * Where {@link #contingentTransactionFlag()} starts, from the message's start.
     */
    public static final int CONTINGENT_TRANSACTION_FLAG_OFFSET = 413;

    /**
     * Where {@link #missingPricePriceConditions()} starts, from the message's start.
     */
    public static final int MISSING_PRICE_PRICE_CONDITIONS_OFFSET = 417;

    /**
     * Where {@link #marketClosingPriceFlag()} starts, from the message's start.
     */
    public static final int MARKET_CLOSING_PRICE_FLAG_OFFSET = 421;

    /**
     * Where {@link #ntLargeInScaleFlag()} starts, from the message's start.
     */
    public static final int NT_LARGE_IN_SCALE_FLAG_OFFSET = 425;

    /**
     * Where {@link #ntPreTradeTransparencyFlag()} starts, from the message's start.
     */
    public static final int NT_PRE_TRADE_TRANSPARENCY_FLAG_OFFSET = 429;

    /**
     * Where {@link #effectiveDateOfTheContract()} starts, from the message's start.
     */
    public static final int EFFECTIVE_DATE_OF_THE_CONTRACT_OFFSET = 433;

    /**
     * Where {@link #maturityDateOfTheContract()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OF_THE_CONTRACT_OFFSET = 443;

    /**
     * Where {@link #spread()} starts, from the message's start.
     */
    public static final int SPREAD_OFFSET = 453;

    /**
     * Where {@link #upfrontPayment()} starts, from the message's start.
     */
    public static final int UPFRONT_PAYMENT_OFFSET = 473;

    /**
     * Where {@link #leiOfClearingHouse()} starts, from the message's start.
     */
    public static final int LEI_OF_CLEARING_HOUSE_OFFSET = 493;

    /**
     * Where {@link #matchedPrincipalTradeFlag()} starts, from the message's start.
     */
    public static final int MATCHED_PRINCIPAL_TRADE_FLAG_OFFSET = 513;

    /**
     * Where {@link #esmaStandardDeferralFlags()} starts, from the message's start.
     */
    public static final int ESMA_STANDARD_DEFERRAL_FLAGS_OFFSET = 517;

    /**
     * Where {@link #negotiationTradeFlag()} starts, from the message's start.
     */
    public static final int NEGOTIATION_TRADE_FLAG_OFFSET = 521;

    /**
     * Where {@link #esmaSupplementaryDeferralFlags()} starts, from the message's start.
     */
    public static final int ESMA_SUPPLEMENTARY_DEFERRAL_FLAGS_OFFSET = 525;

    /**
     * Where {@link #tradingSystem()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_OFFSET = 529;

    /**
     * Where {@link #apaReceivedDateAndTime()} starts, from the message's start.
     */
    public static final int APA_RECEIVED_DATE_AND_TIME_OFFSET = 533;

    /**
     * Where {@link #underlyingReferenceRate()} starts, from the message's start.
     */
    public static final int UNDERLYING_REFERENCE_RATE_OFFSET = 560;

    /**
     * Where {@link #termOfUnderlyingReferenceRate()} starts, from the message's start.
     */
    public static final int TERM_OF_UNDERLYING_REFERENCE_RATE_OFFSET = 585;

    /**
     * Where {@link #contractualTerm()} starts, from the message's start.
     */
    public static final int CONTRACTUAL_TERM_OFFSET = 592;

    /**
     * Where {@link #effectiveDateOffset()} starts, from the message's start.
     */
    public static final int EFFECTIVE_DATE_OFFSET_OFFSET = 596;

    /**
     * Where {@link #standardBusinessTerms()} starts, from the message's start.
     */
    public static final int STANDARD_BUSINESS_TERMS_OFFSET = 600;

    /**
     * Where {@link #rollConvention()} starts, from the message's start.
     */
    public static final int ROLL_CONVENTION_OFFSET = 605;

    private final TextView transactionIdentificationCodeView = new TextView(52, (byte) ' ', false, true);

    private final TextView assetClassView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceView = new TextView(20, (byte) ' ', false, true);

    private final TextView quantityView = new TextView(20, (byte) ' ', false, true);

    private final TextView instrumentIdentificationCodeTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentIdentificationCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceMajorCurrencyPriceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView notionalAmountView = new TextView(20, (byte) ' ', false, true);

    private final TextView notionalCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView benchmarkTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingAssetTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView nonPriceFormingTransactionsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView nonPriceContributionToDiscoveryView = new TextView(4, (byte) ' ', false, true);

    private final TextView specialDividendFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptDeferralReasonFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView referencePriceTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ntLiquidityFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ntPriceConditionsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView algoTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptIlliquidFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView deliveryTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView cancellationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView amendmentFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView notionalScheduleView = new TextView(4, (byte) ' ', false, true);

    private final TextView exchangeForPhysicalsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView limitedDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ldFullDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView dailyAggregatedTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView daFullDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView volumeOmissionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView voFullDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView fourWeeksAggregationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView faFullDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView notationOfTheQuantityInMeasurementUnitView = new TextView(25, (byte) ' ', false, true);

    private final TextView quantityInMeasurementUnitView = new TextView(20, (byte) ' ', false, true);

    private final TextView emissionAllowanceTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView venueOfPublicationView = new TextView(4, (byte) ' ', false, true);

    private final TextView thirdCountryTradingVenueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView portfolioTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView contingentTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView missingPricePriceConditionsView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketClosingPriceFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ntLargeInScaleFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ntPreTradeTransparencyFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView spreadView = new TextView(20, (byte) ' ', false, true);

    private final TextView upfrontPaymentView = new TextView(20, (byte) ' ', false, true);

    private final TextView leiOfClearingHouseView = new TextView(20, (byte) ' ', false, true);

    private final TextView matchedPrincipalTradeFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView esmaStandardDeferralFlagsView = new TextView(4, (byte) ' ', false, true);

    private final TextView negotiationTradeFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView esmaSupplementaryDeferralFlagsView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradingSystemView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingReferenceRateView = new TextView(25, (byte) ' ', false, true);

    private final TextView termOfUnderlyingReferenceRateView = new TextView(7, (byte) ' ', false, true);

    private final TextView contractualTermView = new TextView(4, (byte) ' ', false, true);

    private final TextView effectiveDateOffsetView = new TextView(4, (byte) ' ', false, true);

    private final TextView standardBusinessTermsView = new TextView(5, (byte) ' ', false, true);

    private final TextView rollConventionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MifidIiTradeReportMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * GTP Instrument identifier if Request Level is 0. Blank if not.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * A unique trade identifier. This identifier will be same across the trade life cycle (new, amend, cancel). The value will be right aligned.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionIdentificationCode() {
        return transactionIdentificationCodeView.wrap(buffer, offset + TRANSACTION_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * Total Number of Transactions of aggregated trade.
     *
     * @return the value
     */
    public long totalNumberOfTransactions() {
        return Codec.getIntLE(buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the asset class referenced by the OTC derivative. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView assetClass() {
        return assetClassView.wrap(buffer, offset + ASSET_CLASS_OFFSET);
    }

    /**
     * Indicates the asset class referenced by the OTC derivative. Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long assetClassRaw() {
        return (Codec.getIntBE(buffer, offset + ASSET_CLASS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether an OTC derivative is a swap, an option, or a forward. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentType() {
        return instrumentTypeView.wrap(buffer, offset + INSTRUMENT_TYPE_OFFSET);
    }

    /**
     * Indicates whether an OTC derivative is a swap, an option, or a forward. Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * The trade price, limited to a precision of {DECIMAL-19/18}. Will be set to default value (20 spaces) if there is a pending price (PNDG). In case of transactions under ESMA jurisdiction, will be set to default value (20 spaces) if price is not available (NOAP).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The number of units of the financial instrument or the number of derivative contracts in the trade, limited to a precision of {DECIMAL-19/18}. Will be set to default value (20 spaces) if quantity is not available. In case of transactions under FCA jurisdiction, will be set to default value (20 spaces) if the traded security is a bond.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantity() {
        return quantityView.wrap(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Date and time when the transaction was executed or agreed upon. If a trade is cancelled or amended, this field will contain the trading date and time of the original trade. Blank for aggregated publications: DATF, FWAF, AGFW.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingDateAndTime() {
        return Codec.getClock(buffer, offset + TRADING_DATE_AND_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * Type of the instrument identification code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCodeType() {
        return instrumentIdentificationCodeTypeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET);
    }

    /**
     * Type of the instrument identification code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentIdentificationCodeTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Instrument identification number (UPI or ISIN code).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCode() {
        return instrumentIdentificationCodeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * Indicates if the price is expressed in monetary value, in percentage or yield. Will be set to default value (4 spaces) if not available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * Indicates if the price is expressed in monetary value, in percentage or yield. Will be set to default value (4 spaces) if not available.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceNotationRaw() {
        return (Codec.getIntBE(buffer, offset + PRICE_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Major currency in which the price is expressed (applicable if the price is expressed as monetary value). Currency Code as per ISO 4217. Price Major Currency (FCA 2017/587) / Price Currency (ESMA, FCA 2017/583).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceMajorCurrencyPriceCurrency() {
        return priceMajorCurrencyPriceCurrencyView.wrap(buffer, offset + PRICE_MAJOR_CURRENCY_PRICE_CURRENCY_OFFSET);
    }

    /**
     * Major currency in which the price is expressed (applicable if the price is expressed as monetary value). Currency Code as per ISO 4217. Price Major Currency (FCA 2017/587) / Price Currency (ESMA, FCA 2017/583).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceMajorCurrencyPriceCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PRICE_MAJOR_CURRENCY_PRICE_CURRENCY_OFFSET);
    }

    /**
     * Notional value relevant to the security, limited to a precision of {DECIMAL-19/18}.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalAmount() {
        return notionalAmountView.wrap(buffer, offset + NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * Major currency in which the notional amount is denominated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * Major currency in which the notional amount is denominated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long notionalCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * Identification of the venue where the transaction was executed. XOFF = OTC, SINT = Systematic Internaliser, or the MIC corresponding to the relevant RM/MTF/OTF.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfExecution() {
        return venueOfExecutionView.wrap(buffer, offset + VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Identification of the venue where the transaction was executed. XOFF = OTC, SINT = Systematic Internaliser, or the MIC corresponding to the relevant RM/MTF/OTF.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueOfExecutionRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_OF_EXECUTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Date and time when the transaction was published.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long publicationDateAndTime() {
        return Codec.getClock(buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * BENC when the trade is a benchmark trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView benchmarkTransactionFlag() {
        return benchmarkTransactionFlagView.wrap(buffer, offset + BENCHMARK_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * BENC when the trade is a benchmark trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long benchmarkTransactionFlagRaw() {
        return (Codec.getIntBE(buffer, offset + BENCHMARK_TRANSACTION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether an OTC interest rate swap is a fixed-to-floating, a fixed-to-fixed, or a floating-to-floating (basis) swap. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetType() {
        return underlyingAssetTypeView.wrap(buffer, offset + UNDERLYING_ASSET_TYPE_OFFSET);
    }

    /**
     * Indicates whether an OTC interest rate swap is a fixed-to-floating, a fixed-to-fixed, or a floating-to-floating (basis) swap. Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingAssetTypeRaw() {
        return (Codec.getIntBE(buffer, offset + UNDERLYING_ASSET_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * NPFT when the trade is a non-price forming trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nonPriceFormingTransactionsFlag() {
        return nonPriceFormingTransactionsFlagView.wrap(buffer, offset + NON_PRICE_FORMING_TRANSACTIONS_FLAG_OFFSET);
    }

    /**
     * NPFT when the trade is a non-price forming trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long nonPriceFormingTransactionsFlagRaw() {
        return (Codec.getIntBE(buffer, offset + NON_PRICE_FORMING_TRANSACTIONS_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * TNCP when the trade does not contribute to the price discovery process.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nonPriceContributionToDiscovery() {
        return nonPriceContributionToDiscoveryView.wrap(buffer, offset + NON_PRICE_CONTRIBUTION_TO_DISCOVERY_OFFSET);
    }

    /**
     * TNCP when the trade does not contribute to the price discovery process.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long nonPriceContributionToDiscoveryRaw() {
        return (Codec.getIntBE(buffer, offset + NON_PRICE_CONTRIBUTION_TO_DISCOVERY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * SDIV when the trade is a special dividend trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView specialDividendFlag() {
        return specialDividendFlagView.wrap(buffer, offset + SPECIAL_DIVIDEND_FLAG_OFFSET);
    }

    /**
     * SDIV when the trade is a special dividend trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long specialDividendFlagRaw() {
        return (Codec.getIntBE(buffer, offset + SPECIAL_DIVIDEND_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Post trade deferral reason, SIZE or LRGS.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptDeferralReasonFlag() {
        return ptDeferralReasonFlagView.wrap(buffer, offset + PT_DEFERRAL_REASON_FLAG_OFFSET);
    }

    /**
     * Post trade deferral reason, SIZE or LRGS.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptDeferralReasonFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PT_DEFERRAL_REASON_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * RFPT when the trade is a reference price trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referencePriceTransactionFlag() {
        return referencePriceTransactionFlagView.wrap(buffer, offset + REFERENCE_PRICE_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * RFPT when the trade is a reference price trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referencePriceTransactionFlagRaw() {
        return (Codec.getIntBE(buffer, offset + REFERENCE_PRICE_TRANSACTION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Negotiated trade liquidity indication, NLIQ or OILQ.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ntLiquidityFlag() {
        return ntLiquidityFlagView.wrap(buffer, offset + NT_LIQUIDITY_FLAG_OFFSET);
    }

    /**
     * Negotiated trade liquidity indication, NLIQ or OILQ.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ntLiquidityFlagRaw() {
        return (Codec.getIntBE(buffer, offset + NT_LIQUIDITY_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * PRIC when the negotiated trade is subject to conditions other than the current market price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ntPriceConditionsFlag() {
        return ntPriceConditionsFlagView.wrap(buffer, offset + NT_PRICE_CONDITIONS_FLAG_OFFSET);
    }

    /**
     * PRIC when the negotiated trade is subject to conditions other than the current market price.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ntPriceConditionsFlagRaw() {
        return (Codec.getIntBE(buffer, offset + NT_PRICE_CONDITIONS_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * ALGO when the trade is an algorithmic trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algoTransactionFlag() {
        return algoTransactionFlagView.wrap(buffer, offset + ALGO_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * ALGO when the trade is an algorithmic trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long algoTransactionFlagRaw() {
        return (Codec.getIntBE(buffer, offset + ALGO_TRANSACTION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * ILQD when publication is deferred for an illiquid instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptIlliquidFlag() {
        return ptIlliquidFlagView.wrap(buffer, offset + PT_ILLIQUID_FLAG_OFFSET);
    }

    /**
     * ILQD when publication is deferred for an illiquid instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptIlliquidFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PT_ILLIQUID_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether an OTC interest rate swap is deliverable (physical) or non-deliverable (cash). Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView deliveryType() {
        return deliveryTypeView.wrap(buffer, offset + DELIVERY_TYPE_OFFSET);
    }

    /**
     * Indicates whether an OTC interest rate swap is deliverable (physical) or non-deliverable (cash). Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long deliveryTypeRaw() {
        return (Codec.getIntBE(buffer, offset + DELIVERY_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * CANC when the trade is a cancellation.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cancellationFlag() {
        return cancellationFlagView.wrap(buffer, offset + CANCELLATION_FLAG_OFFSET);
    }

    /**
     * CANC when the trade is a cancellation.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cancellationFlagRaw() {
        return (Codec.getIntBE(buffer, offset + CANCELLATION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * AMND when the trade is an amendment.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView amendmentFlag() {
        return amendmentFlagView.wrap(buffer, offset + AMENDMENT_FLAG_OFFSET);
    }

    /**
     * AMND when the trade is an amendment.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long amendmentFlagRaw() {
        return (Codec.getIntBE(buffer, offset + AMENDMENT_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether the swap has a constant, accreting, amortising or customised notional schedule. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalSchedule() {
        return notionalScheduleView.wrap(buffer, offset + NOTIONAL_SCHEDULE_OFFSET);
    }

    /**
     * Indicates whether the swap has a constant, accreting, amortising or customised notional schedule. Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long notionalScheduleRaw() {
        return (Codec.getIntBE(buffer, offset + NOTIONAL_SCHEDULE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Package or exchange for physicals trade, TPAC or XFPH.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeForPhysicalsFlag() {
        return exchangeForPhysicalsFlagView.wrap(buffer, offset + EXCHANGE_FOR_PHYSICALS_FLAG_OFFSET);
    }

    /**
     * Package or exchange for physicals trade, TPAC or XFPH.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeForPhysicalsFlagRaw() {
        return (Codec.getIntBE(buffer, offset + EXCHANGE_FOR_PHYSICALS_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * LMTF when the trade is a limited details trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView limitedDetailsFlag() {
        return limitedDetailsFlagView.wrap(buffer, offset + LIMITED_DETAILS_FLAG_OFFSET);
    }

    /**
     * LMTF when the trade is a limited details trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long limitedDetailsFlagRaw() {
        return (Codec.getIntBE(buffer, offset + LIMITED_DETAILS_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * FULF for full details of an earlier limited details trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ldFullDetailsFlag() {
        return ldFullDetailsFlagView.wrap(buffer, offset + LD_FULL_DETAILS_FLAG_OFFSET);
    }

    /**
     * FULF for full details of an earlier limited details trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ldFullDetailsFlagRaw() {
        return (Codec.getIntBE(buffer, offset + LD_FULL_DETAILS_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * DATF when the trade is a daily aggregated trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dailyAggregatedTransactionFlag() {
        return dailyAggregatedTransactionFlagView.wrap(buffer, offset + DAILY_AGGREGATED_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * DATF when the trade is a daily aggregated trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long dailyAggregatedTransactionFlagRaw() {
        return (Codec.getIntBE(buffer, offset + DAILY_AGGREGATED_TRANSACTION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * FULA for full details of an earlier daily aggregated trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView daFullDetailsFlag() {
        return daFullDetailsFlagView.wrap(buffer, offset + DA_FULL_DETAILS_FLAG_OFFSET);
    }

    /**
     * FULA for full details of an earlier daily aggregated trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long daFullDetailsFlagRaw() {
        return (Codec.getIntBE(buffer, offset + DA_FULL_DETAILS_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * VOLO when the trade is a volume omission trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView volumeOmissionFlag() {
        return volumeOmissionFlagView.wrap(buffer, offset + VOLUME_OMISSION_FLAG_OFFSET);
    }

    /**
     * VOLO when the trade is a volume omission trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long volumeOmissionFlagRaw() {
        return (Codec.getIntBE(buffer, offset + VOLUME_OMISSION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * FULV for full details of an earlier volume omission trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView voFullDetailsFlag() {
        return voFullDetailsFlagView.wrap(buffer, offset + VO_FULL_DETAILS_FLAG_OFFSET);
    }

    /**
     * FULV for full details of an earlier volume omission trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long voFullDetailsFlagRaw() {
        return (Codec.getIntBE(buffer, offset + VO_FULL_DETAILS_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * FWAF when the trade is a four weeks aggregation trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fourWeeksAggregationFlag() {
        return fourWeeksAggregationFlagView.wrap(buffer, offset + FOUR_WEEKS_AGGREGATION_FLAG_OFFSET);
    }

    /**
     * FWAF when the trade is a four weeks aggregation trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fourWeeksAggregationFlagRaw() {
        return (Codec.getIntBE(buffer, offset + FOUR_WEEKS_AGGREGATION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * FULJ for full details of an earlier four weeks aggregation trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView faFullDetailsFlag() {
        return faFullDetailsFlagView.wrap(buffer, offset + FA_FULL_DETAILS_FLAG_OFFSET);
    }

    /**
     * FULJ for full details of an earlier four weeks aggregation trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long faFullDetailsFlagRaw() {
        return (Codec.getIntBE(buffer, offset + FA_FULL_DETAILS_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Unique Identifier generated for each trade report publication. A distinct identifier will be assigned for every life cycle events (new, amend and cancel).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Type sent by the venue.
     *
     * @return the value, or null when the protocol declares none for {@link #venueTypeRaw()}
     */
    public VenueType venueType() {
        return VenueType.get(venueTypeRaw());
    }

    /**
     * Type sent by the venue.
     *
     * @return the value as it was sent
     */
    public short venueTypeRaw() {
        return (short) (buffer.getByte(offset + VENUE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Book Definition ID sent by the venue.
     *
     * @return the value, or null when the protocol declares none for {@link #venueBookDefinitionIdRaw()}
     */
    public VenueBookDefinitionId venueBookDefinitionId() {
        return VenueBookDefinitionId.get(venueBookDefinitionIdRaw());
    }

    /**
     * Book Definition ID sent by the venue.
     *
     * @return the value as it was sent
     */
    public short venueBookDefinitionIdRaw() {
        return (short) (buffer.getByte(offset + VENUE_BOOK_DEFINITION_ID_OFFSET) & 0xFF);
    }

    /**
     * Indication of measurement units used to represent the value in the Quantity in Measurement Unit.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notationOfTheQuantityInMeasurementUnit() {
        return notationOfTheQuantityInMeasurementUnitView.wrap(buffer, offset + NOTATION_OF_THE_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * The Quantity in Measurement Unit, limited to a precision of IEEE 754 Double Standard.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityInMeasurementUnit() {
        return quantityInMeasurementUnitView.wrap(buffer, offset + QUANTITY_IN_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * Identifies if the firm intends to clear the transaction. ESMA field for derivatives. Blank if not applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #transactionToBeClearedRaw()}
     */
    public TransactionToBeCleared transactionToBeCleared() {
        return TransactionToBeCleared.get(transactionToBeClearedRaw());
    }

    /**
     * Identifies if the firm intends to clear the transaction. ESMA field for derivatives. Blank if not applicable.
     *
     * @return the value as it was sent
     */
    public char transactionToBeClearedRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TO_BE_CLEARED_OFFSET) & 0xFF);
    }

    /**
     * Emission Allowance Type. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView emissionAllowanceType() {
        return emissionAllowanceTypeView.wrap(buffer, offset + EMISSION_ALLOWANCE_TYPE_OFFSET);
    }

    /**
     * Emission Allowance Type. Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long emissionAllowanceTypeRaw() {
        return (Codec.getIntBE(buffer, offset + EMISSION_ALLOWANCE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identification of the regulatory regime under which the transaction was published. The value sent by the source venue is passed on. ECHO = UK APA Regulation, ECEU = EU APA Regulation, or the MIC corresponding to the relevant RM/MTF/OTF.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfPublication() {
        return venueOfPublicationView.wrap(buffer, offset + VENUE_OF_PUBLICATION_OFFSET);
    }

    /**
     * Identification of the regulatory regime under which the transaction was published. The value sent by the source venue is passed on. ECHO = UK APA Regulation, ECEU = EU APA Regulation, or the MIC corresponding to the relevant RM/MTF/OTF.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueOfPublicationRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_OF_PUBLICATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market mechanism on which the transaction was executed.
     *
     * @return the value, or null when the protocol declares none for {@link #marketMechanismRaw()}
     */
    public MarketMechanism marketMechanism() {
        return MarketMechanism.get(marketMechanismRaw());
    }

    /**
     * Market mechanism on which the transaction was executed.
     *
     * @return the value as it was sent
     */
    public char marketMechanismRaw() {
        return (char) (buffer.getByte(offset + MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * Trading mode in which the transaction was executed.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingModeRaw()}
     */
    public TradingMode tradingMode() {
        return TradingMode.get(tradingModeRaw());
    }

    /**
     * Trading mode in which the transaction was executed.
     *
     * @return the value as it was sent
     */
    public char tradingModeRaw() {
        return (char) (buffer.getByte(offset + TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * Transaction category short code.
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * Transaction category short code.
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Negotiation indicator short code.
     *
     * @return the value, or null when the protocol declares none for {@link #negotiationIndicatorRaw()}
     */
    public NegotiationIndicator negotiationIndicator() {
        return NegotiationIndicator.get(negotiationIndicatorRaw());
    }

    /**
     * Negotiation indicator short code.
     *
     * @return the value as it was sent
     */
    public char negotiationIndicatorRaw() {
        return (char) (buffer.getByte(offset + NEGOTIATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Agency cross indicator short code.
     *
     * @return the value, or null when the protocol declares none for {@link #agencyCrossIndicatorRaw()}
     */
    public AgencyCrossIndicator agencyCrossIndicator() {
        return AgencyCrossIndicator.get(agencyCrossIndicatorRaw());
    }

    /**
     * Agency cross indicator short code.
     *
     * @return the value as it was sent
     */
    public char agencyCrossIndicatorRaw() {
        return (char) (buffer.getByte(offset + AGENCY_CROSS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Modification indicator short code.
     *
     * @return the value, or null when the protocol declares none for {@link #modificationIndicatorRaw()}
     */
    public ModificationIndicator modificationIndicator() {
        return ModificationIndicator.get(modificationIndicatorRaw());
    }

    /**
     * Modification indicator short code.
     *
     * @return the value as it was sent
     */
    public char modificationIndicatorRaw() {
        return (char) (buffer.getByte(offset + MODIFICATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reference price indicator short code.
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceIndicatorRaw()}
     */
    public ReferencePriceIndicator referencePriceIndicator() {
        return ReferencePriceIndicator.get(referencePriceIndicatorRaw());
    }

    /**
     * Reference price indicator short code.
     *
     * @return the value as it was sent
     */
    public char referencePriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Special dividend indicator short code.
     *
     * @return the value, or null when the protocol declares none for {@link #specialDividendIndicatorRaw()}
     */
    public SpecialDividendIndicator specialDividendIndicator() {
        return SpecialDividendIndicator.get(specialDividendIndicatorRaw());
    }

    /**
     * Special dividend indicator short code.
     *
     * @return the value as it was sent
     */
    public char specialDividendIndicatorRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_DIVIDEND_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Off book automated indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #offBookAutomatedIndicatorRaw()}
     */
    public OffBookAutomatedIndicator offBookAutomatedIndicator() {
        return OffBookAutomatedIndicator.get(offBookAutomatedIndicatorRaw());
    }

    /**
     * Off book automated indicator.
     *
     * @return the value as it was sent
     */
    public char offBookAutomatedIndicatorRaw() {
        return (char) (buffer.getByte(offset + OFF_BOOK_AUTOMATED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Price formation indicator short code.
     *
     * @return the value, or null when the protocol declares none for {@link #priceFormationIndicatorRaw()}
     */
    public PriceFormationIndicator priceFormationIndicator() {
        return PriceFormationIndicator.get(priceFormationIndicatorRaw());
    }

    /**
     * Price formation indicator short code.
     *
     * @return the value as it was sent
     */
    public char priceFormationIndicatorRaw() {
        return (char) (buffer.getByte(offset + PRICE_FORMATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Algorithmic indicator short code.
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicIndicatorRaw()}
     */
    public AlgorithmicIndicator algorithmicIndicator() {
        return AlgorithmicIndicator.get(algorithmicIndicatorRaw());
    }

    /**
     * Algorithmic indicator short code.
     *
     * @return the value as it was sent
     */
    public char algorithmicIndicatorRaw() {
        return (char) (buffer.getByte(offset + ALGORITHMIC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Post trade deferral reason short code.
     *
     * @return the value, or null when the protocol declares none for {@link #postTradeDeferralReasonRaw()}
     */
    public PostTradeDeferralReason postTradeDeferralReason() {
        return PostTradeDeferralReason.get(postTradeDeferralReasonRaw());
    }

    /**
     * Post trade deferral reason short code.
     *
     * @return the value as it was sent
     */
    public char postTradeDeferralReasonRaw() {
        return (char) (buffer.getByte(offset + POST_TRADE_DEFERRAL_REASON_OFFSET) & 0xFF);
    }

    /**
     * Deferral or enrichment type short code.
     *
     * @return the value, or null when the protocol declares none for {@link #deferralEnrichmentTypeRaw()}
     */
    public DeferralEnrichmentType deferralEnrichmentType() {
        return DeferralEnrichmentType.get(deferralEnrichmentTypeRaw());
    }

    /**
     * Deferral or enrichment type short code.
     *
     * @return the value as it was sent
     */
    public char deferralEnrichmentTypeRaw() {
        return (char) (buffer.getByte(offset + DEFERRAL_ENRICHMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Duplicative indicator short code.
     *
     * @return the value, or null when the protocol declares none for {@link #duplicativeIndicatorRaw()}
     */
    public DuplicativeIndicator duplicativeIndicator() {
        return DuplicativeIndicator.get(duplicativeIndicatorRaw());
    }

    /**
     * Duplicative indicator short code.
     *
     * @return the value as it was sent
     */
    public char duplicativeIndicatorRaw() {
        return (char) (buffer.getByte(offset + DUPLICATIVE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identification of the third-country trading venue where the transaction was executed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView thirdCountryTradingVenueOfExecution() {
        return thirdCountryTradingVenueOfExecutionView.wrap(buffer, offset + THIRD_COUNTRY_TRADING_VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Identification of the third-country trading venue where the transaction was executed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long thirdCountryTradingVenueOfExecutionRaw() {
        return (Codec.getIntBE(buffer, offset + THIRD_COUNTRY_TRADING_VENUE_OF_EXECUTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * PORT when the trade is a portfolio trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView portfolioTransactionFlag() {
        return portfolioTransactionFlagView.wrap(buffer, offset + PORTFOLIO_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * PORT when the trade is a portfolio trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long portfolioTransactionFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PORTFOLIO_TRANSACTION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * CONT when the trade is a contingent trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contingentTransactionFlag() {
        return contingentTransactionFlagView.wrap(buffer, offset + CONTINGENT_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * CONT when the trade is a contingent trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contingentTransactionFlagRaw() {
        return (Codec.getIntBE(buffer, offset + CONTINGENT_TRANSACTION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Missing Price (ESMA) / Price Conditions (FCA), PNDG or NOAP.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView missingPricePriceConditions() {
        return missingPricePriceConditionsView.wrap(buffer, offset + MISSING_PRICE_PRICE_CONDITIONS_OFFSET);
    }

    /**
     * Missing Price (ESMA) / Price Conditions (FCA), PNDG or NOAP.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long missingPricePriceConditionsRaw() {
        return (Codec.getIntBE(buffer, offset + MISSING_PRICE_PRICE_CONDITIONS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * CLSE for a benchmark transaction executed at the market closing price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketClosingPriceFlag() {
        return marketClosingPriceFlagView.wrap(buffer, offset + MARKET_CLOSING_PRICE_FLAG_OFFSET);
    }

    /**
     * CLSE for a benchmark transaction executed at the market closing price.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketClosingPriceFlagRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_CLOSING_PRICE_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * NTLS for a negotiated trade larger than LIS brought onto a venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ntLargeInScaleFlag() {
        return ntLargeInScaleFlagView.wrap(buffer, offset + NT_LARGE_IN_SCALE_FLAG_OFFSET);
    }

    /**
     * NTLS for a negotiated trade larger than LIS brought onto a venue.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ntLargeInScaleFlagRaw() {
        return (Codec.getIntBE(buffer, offset + NT_LARGE_IN_SCALE_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * NETW for a negotiated trade with a pre trade transparency waiver.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ntPreTradeTransparencyFlag() {
        return ntPreTradeTransparencyFlagView.wrap(buffer, offset + NT_PRE_TRADE_TRANSPARENCY_FLAG_OFFSET);
    }

    /**
     * NETW for a negotiated trade with a pre trade transparency waiver.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ntPreTradeTransparencyFlagRaw() {
        return (Codec.getIntBE(buffer, offset + NT_PRE_TRADE_TRANSPARENCY_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Start date of the contract. Blank if not applicable.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long effectiveDateOfTheContract() {
        return Codec.getClock(buffer, offset + EFFECTIVE_DATE_OF_THE_CONTRACT_OFFSET, 10, "yyyy-oo-dd");
    }

    /**
     * Termination date of the financial instrument's contract. Blank if not applicable.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDateOfTheContract() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OF_THE_CONTRACT_OFFSET, 10, "yyyy-oo-dd");
    }

    /**
     * The spread on the floating leg, limited to a precision of IEEE 754 Double Standard. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView spread() {
        return spreadView.wrap(buffer, offset + SPREAD_OFFSET);
    }

    /**
     * The upfront payment exchanged as part of CDS transactions, limited to a precision of {DECIMAL-19/18}. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upfrontPayment() {
        return upfrontPaymentView.wrap(buffer, offset + UPFRONT_PAYMENT_OFFSET);
    }

    /**
     * Clearing house which the transaction will be cleared through. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leiOfClearingHouse() {
        return leiOfClearingHouseView.wrap(buffer, offset + LEI_OF_CLEARING_HOUSE_OFFSET);
    }

    /**
     * MTCH when the trade is a matched principal trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView matchedPrincipalTradeFlag() {
        return matchedPrincipalTradeFlagView.wrap(buffer, offset + MATCHED_PRINCIPAL_TRADE_FLAG_OFFSET);
    }

    /**
     * MTCH when the trade is a matched principal trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long matchedPrincipalTradeFlagRaw() {
        return (Codec.getIntBE(buffer, offset + MATCHED_PRINCIPAL_TRADE_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * ESMA standard deferral flag.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView esmaStandardDeferralFlags() {
        return esmaStandardDeferralFlagsView.wrap(buffer, offset + ESMA_STANDARD_DEFERRAL_FLAGS_OFFSET);
    }

    /**
     * ESMA standard deferral flag.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long esmaStandardDeferralFlagsRaw() {
        return (Codec.getIntBE(buffer, offset + ESMA_STANDARD_DEFERRAL_FLAGS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * NEGO when the trade is a negotiation trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView negotiationTradeFlag() {
        return negotiationTradeFlagView.wrap(buffer, offset + NEGOTIATION_TRADE_FLAG_OFFSET);
    }

    /**
     * NEGO when the trade is a negotiation trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long negotiationTradeFlagRaw() {
        return (Codec.getIntBE(buffer, offset + NEGOTIATION_TRADE_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * ESMA supplementary deferral flag.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView esmaSupplementaryDeferralFlags() {
        return esmaSupplementaryDeferralFlagsView.wrap(buffer, offset + ESMA_SUPPLEMENTARY_DEFERRAL_FLAGS_OFFSET);
    }

    /**
     * ESMA supplementary deferral flag.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long esmaSupplementaryDeferralFlagsRaw() {
        return (Codec.getIntBE(buffer, offset + ESMA_SUPPLEMENTARY_DEFERRAL_FLAGS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Type of trading system on which the transaction was executed. Blank if not specified in the underlying trade report or Venue of Execution is populated with SINT or XOFF.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystem() {
        return tradingSystemView.wrap(buffer, offset + TRADING_SYSTEM_OFFSET);
    }

    /**
     * Type of trading system on which the transaction was executed. Blank if not specified in the underlying trade report or Venue of Execution is populated with SINT or XOFF.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingSystemRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_SYSTEM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Date and time when the transaction was received by an APA.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long apaReceivedDateAndTime() {
        return Codec.getClock(buffer, offset + APA_RECEIVED_DATE_AND_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * Indicates the rate that the OTC interest rate swap references.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingReferenceRate() {
        return underlyingReferenceRateView.wrap(buffer, offset + UNDERLYING_REFERENCE_RATE_OFFSET);
    }

    /**
     * Indicates the term of the rate that the OTC interest rate swap references: an integer of up to 3 digits followed by the unit of term, DAYS, WEEK, MNTH or YEAR (for example 132DAYS). Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView termOfUnderlyingReferenceRate() {
        return termOfUnderlyingReferenceRateView.wrap(buffer, offset + TERM_OF_UNDERLYING_REFERENCE_RATE_OFFSET);
    }

    /**
     * Indicates the term of the rate that the OTC interest rate swap references: an integer of up to 3 digits followed by the unit of term, DAYS, WEEK, MNTH or YEAR (for example 132DAYS). Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long termOfUnderlyingReferenceRateRaw() {
        return Codec.getUnsigned7BE(buffer, offset + TERM_OF_UNDERLYING_REFERENCE_RATE_OFFSET);
    }

    /**
     * Indicates the contractual term of an OTC interest rate swap as one of the full whole year term. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractualTerm() {
        return contractualTermView.wrap(buffer, offset + CONTRACTUAL_TERM_OFFSET);
    }

    /**
     * Indicates the contractual term of an OTC interest rate swap as one of the full whole year term. Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contractualTermRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRACTUAL_TERM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether an OTC interest rate swap is spot (usually two business days after conclusion) or forward starting (any other agreed starting date). Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView effectiveDateOffset() {
        return effectiveDateOffsetView.wrap(buffer, offset + EFFECTIVE_DATE_OFFSET_OFFSET);
    }

    /**
     * Indicates whether an OTC interest rate swap is spot (usually two business days after conclusion) or forward starting (any other agreed starting date). Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long effectiveDateOffsetRaw() {
        return (Codec.getIntBE(buffer, offset + EFFECTIVE_DATE_OFFSET_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether the interest rate derivative contract conforms to the standard business terms associated with its underlying reference rate. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView standardBusinessTerms() {
        return standardBusinessTermsView.wrap(buffer, offset + STANDARD_BUSINESS_TERMS_OFFSET);
    }

    /**
     * Indicates whether the interest rate derivative contract conforms to the standard business terms associated with its underlying reference rate. Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long standardBusinessTermsRaw() {
        return Codec.getUnsigned5BE(buffer, offset + STANDARD_BUSINESS_TERMS_OFFSET);
    }

    /**
     * Code used to determine whether an OTC interest derivative contract uses the calendar, the IMM or any other (non-standard) roll convention. Blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rollConvention() {
        return rollConventionView.wrap(buffer, offset + ROLL_CONVENTION_OFFSET);
    }

    /**
     * Code used to determine whether an OTC interest derivative contract uses the calendar, the IMM or any other (non-standard) roll convention. Blank if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rollConventionRaw() {
        return (Codec.getIntBE(buffer, offset + ROLL_CONVENTION_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", transactionIdentificationCode=").append(transactionIdentificationCode());
        builder.append(", totalNumberOfTransactions=").append(totalNumberOfTransactions());
        builder.append(", assetClass=").append(assetClass());
        builder.append(", instrumentType=").append(instrumentType());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        builder.append(", tradingDateAndTime=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_AND_TIME_OFFSET, 27);
        builder.append(", instrumentIdentificationCodeType=").append(instrumentIdentificationCodeType());
        builder.append(", instrumentIdentificationCode=").append(instrumentIdentificationCode());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", priceMajorCurrencyPriceCurrency=").append(priceMajorCurrencyPriceCurrency());
        builder.append(", notionalAmount=").append(notionalAmount());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", venueOfExecution=").append(venueOfExecution());
        builder.append(", publicationDateAndTime=");
        Codec.appendText(builder, buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET, 27);
        builder.append(", benchmarkTransactionFlag=").append(benchmarkTransactionFlag());
        builder.append(", underlyingAssetType=").append(underlyingAssetType());
        builder.append(", nonPriceFormingTransactionsFlag=").append(nonPriceFormingTransactionsFlag());
        builder.append(", nonPriceContributionToDiscovery=").append(nonPriceContributionToDiscovery());
        builder.append(", specialDividendFlag=").append(specialDividendFlag());
        builder.append(", ptDeferralReasonFlag=").append(ptDeferralReasonFlag());
        builder.append(", referencePriceTransactionFlag=").append(referencePriceTransactionFlag());
        builder.append(", ntLiquidityFlag=").append(ntLiquidityFlag());
        builder.append(", ntPriceConditionsFlag=").append(ntPriceConditionsFlag());
        builder.append(", algoTransactionFlag=").append(algoTransactionFlag());
        builder.append(", ptIlliquidFlag=").append(ptIlliquidFlag());
        builder.append(", deliveryType=").append(deliveryType());
        builder.append(", cancellationFlag=").append(cancellationFlag());
        builder.append(", amendmentFlag=").append(amendmentFlag());
        builder.append(", notionalSchedule=").append(notionalSchedule());
        builder.append(", exchangeForPhysicalsFlag=").append(exchangeForPhysicalsFlag());
        builder.append(", limitedDetailsFlag=").append(limitedDetailsFlag());
        builder.append(", ldFullDetailsFlag=").append(ldFullDetailsFlag());
        builder.append(", dailyAggregatedTransactionFlag=").append(dailyAggregatedTransactionFlag());
        builder.append(", daFullDetailsFlag=").append(daFullDetailsFlag());
        builder.append(", volumeOmissionFlag=").append(volumeOmissionFlag());
        builder.append(", voFullDetailsFlag=").append(voFullDetailsFlag());
        builder.append(", fourWeeksAggregationFlag=").append(fourWeeksAggregationFlag());
        builder.append(", faFullDetailsFlag=").append(faFullDetailsFlag());
        builder.append(", tradeReportId=").append(tradeReportId());
        VenueType venueType = venueType();
        if (venueType == null) {
            builder.append(", venueType=").append(venueTypeRaw());
        }
        else {
            builder.append(", venueType=").append(venueType.name());
        }
        VenueBookDefinitionId venueBookDefinitionId = venueBookDefinitionId();
        if (venueBookDefinitionId == null) {
            builder.append(", venueBookDefinitionId=").append(venueBookDefinitionIdRaw());
        }
        else {
            builder.append(", venueBookDefinitionId=").append(venueBookDefinitionId.name());
        }
        builder.append(", notationOfTheQuantityInMeasurementUnit=").append(notationOfTheQuantityInMeasurementUnit());
        builder.append(", quantityInMeasurementUnit=").append(quantityInMeasurementUnit());
        TransactionToBeCleared transactionToBeCleared = transactionToBeCleared();
        if (transactionToBeCleared == null) {
            builder.append(", transactionToBeCleared=").append(transactionToBeClearedRaw());
        }
        else {
            builder.append(", transactionToBeCleared=").append(transactionToBeCleared.name());
        }
        builder.append(", emissionAllowanceType=").append(emissionAllowanceType());
        builder.append(", venueOfPublication=").append(venueOfPublication());
        MarketMechanism marketMechanism = marketMechanism();
        if (marketMechanism == null) {
            builder.append(", marketMechanism=").append(marketMechanismRaw());
        }
        else {
            builder.append(", marketMechanism=").append(marketMechanism.name());
        }
        TradingMode tradingMode = tradingMode();
        if (tradingMode == null) {
            builder.append(", tradingMode=").append(tradingModeRaw());
        }
        else {
            builder.append(", tradingMode=").append(tradingMode.name());
        }
        TransactionCategory transactionCategory = transactionCategory();
        if (transactionCategory == null) {
            builder.append(", transactionCategory=").append(transactionCategoryRaw());
        }
        else {
            builder.append(", transactionCategory=").append(transactionCategory.name());
        }
        NegotiationIndicator negotiationIndicator = negotiationIndicator();
        if (negotiationIndicator == null) {
            builder.append(", negotiationIndicator=").append(negotiationIndicatorRaw());
        }
        else {
            builder.append(", negotiationIndicator=").append(negotiationIndicator.name());
        }
        AgencyCrossIndicator agencyCrossIndicator = agencyCrossIndicator();
        if (agencyCrossIndicator == null) {
            builder.append(", agencyCrossIndicator=").append(agencyCrossIndicatorRaw());
        }
        else {
            builder.append(", agencyCrossIndicator=").append(agencyCrossIndicator.name());
        }
        ModificationIndicator modificationIndicator = modificationIndicator();
        if (modificationIndicator == null) {
            builder.append(", modificationIndicator=").append(modificationIndicatorRaw());
        }
        else {
            builder.append(", modificationIndicator=").append(modificationIndicator.name());
        }
        ReferencePriceIndicator referencePriceIndicator = referencePriceIndicator();
        if (referencePriceIndicator == null) {
            builder.append(", referencePriceIndicator=").append(referencePriceIndicatorRaw());
        }
        else {
            builder.append(", referencePriceIndicator=").append(referencePriceIndicator.name());
        }
        SpecialDividendIndicator specialDividendIndicator = specialDividendIndicator();
        if (specialDividendIndicator == null) {
            builder.append(", specialDividendIndicator=").append(specialDividendIndicatorRaw());
        }
        else {
            builder.append(", specialDividendIndicator=").append(specialDividendIndicator.name());
        }
        OffBookAutomatedIndicator offBookAutomatedIndicator = offBookAutomatedIndicator();
        if (offBookAutomatedIndicator == null) {
            builder.append(", offBookAutomatedIndicator=").append(offBookAutomatedIndicatorRaw());
        }
        else {
            builder.append(", offBookAutomatedIndicator=").append(offBookAutomatedIndicator.name());
        }
        PriceFormationIndicator priceFormationIndicator = priceFormationIndicator();
        if (priceFormationIndicator == null) {
            builder.append(", priceFormationIndicator=").append(priceFormationIndicatorRaw());
        }
        else {
            builder.append(", priceFormationIndicator=").append(priceFormationIndicator.name());
        }
        AlgorithmicIndicator algorithmicIndicator = algorithmicIndicator();
        if (algorithmicIndicator == null) {
            builder.append(", algorithmicIndicator=").append(algorithmicIndicatorRaw());
        }
        else {
            builder.append(", algorithmicIndicator=").append(algorithmicIndicator.name());
        }
        PostTradeDeferralReason postTradeDeferralReason = postTradeDeferralReason();
        if (postTradeDeferralReason == null) {
            builder.append(", postTradeDeferralReason=").append(postTradeDeferralReasonRaw());
        }
        else {
            builder.append(", postTradeDeferralReason=").append(postTradeDeferralReason.name());
        }
        DeferralEnrichmentType deferralEnrichmentType = deferralEnrichmentType();
        if (deferralEnrichmentType == null) {
            builder.append(", deferralEnrichmentType=").append(deferralEnrichmentTypeRaw());
        }
        else {
            builder.append(", deferralEnrichmentType=").append(deferralEnrichmentType.name());
        }
        DuplicativeIndicator duplicativeIndicator = duplicativeIndicator();
        if (duplicativeIndicator == null) {
            builder.append(", duplicativeIndicator=").append(duplicativeIndicatorRaw());
        }
        else {
            builder.append(", duplicativeIndicator=").append(duplicativeIndicator.name());
        }
        builder.append(", thirdCountryTradingVenueOfExecution=").append(thirdCountryTradingVenueOfExecution());
        builder.append(", portfolioTransactionFlag=").append(portfolioTransactionFlag());
        builder.append(", contingentTransactionFlag=").append(contingentTransactionFlag());
        builder.append(", missingPricePriceConditions=").append(missingPricePriceConditions());
        builder.append(", marketClosingPriceFlag=").append(marketClosingPriceFlag());
        builder.append(", ntLargeInScaleFlag=").append(ntLargeInScaleFlag());
        builder.append(", ntPreTradeTransparencyFlag=").append(ntPreTradeTransparencyFlag());
        builder.append(", effectiveDateOfTheContract=");
        Codec.appendText(builder, buffer, offset + EFFECTIVE_DATE_OF_THE_CONTRACT_OFFSET, 10);
        builder.append(", maturityDateOfTheContract=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OF_THE_CONTRACT_OFFSET, 10);
        builder.append(", spread=").append(spread());
        builder.append(", upfrontPayment=").append(upfrontPayment());
        builder.append(", leiOfClearingHouse=").append(leiOfClearingHouse());
        builder.append(", matchedPrincipalTradeFlag=").append(matchedPrincipalTradeFlag());
        builder.append(", esmaStandardDeferralFlags=").append(esmaStandardDeferralFlags());
        builder.append(", negotiationTradeFlag=").append(negotiationTradeFlag());
        builder.append(", esmaSupplementaryDeferralFlags=").append(esmaSupplementaryDeferralFlags());
        builder.append(", tradingSystem=").append(tradingSystem());
        builder.append(", apaReceivedDateAndTime=");
        Codec.appendText(builder, buffer, offset + APA_RECEIVED_DATE_AND_TIME_OFFSET, 27);
        builder.append(", underlyingReferenceRate=").append(underlyingReferenceRate());
        builder.append(", termOfUnderlyingReferenceRate=").append(termOfUnderlyingReferenceRate());
        builder.append(", contractualTerm=").append(contractualTerm());
        builder.append(", effectiveDateOffset=").append(effectiveDateOffset());
        builder.append(", standardBusinessTerms=").append(standardBusinessTerms());
        builder.append(", rollConvention=").append(rollConvention());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
