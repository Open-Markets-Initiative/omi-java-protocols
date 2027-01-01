package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.messages.application;

import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.AgencyCrossIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.AlgorithmicIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.DeferralEnrichmentType;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.DuplicativeIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.MarketMechanism;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.ModificationIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.NegotiationIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.OffBookAutomatedIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.PostTradeDeferralReason;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.PriceFormationIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.ReferencePriceIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.SourceVenue;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.SpecialDividendIndicator;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.TradingMode;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.TransactionCategory;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.TransactionToBeCleared;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.VenueBookDefinitionId;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums.VenueType;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.types.Codec;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.types.Flyweight;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.types.Message;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.types.TextView;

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
    public static final int BYTE_LENGTH = 433;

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
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 80;

    /**
     * Where {@link #miFidPrice()} starts, from the message's start.
     */
    public static final int MI_FID_PRICE_OFFSET = 82;

    /**
     * Where {@link #miFidQuantity()} starts, from the message's start.
     */
    public static final int MI_FID_QUANTITY_OFFSET = 102;

    /**
     * Where {@link #miFidTradingDateAndTime()} starts, from the message's start.
     */
    public static final int MI_FID_TRADING_DATE_AND_TIME_OFFSET = 122;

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
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 169;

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
     * Where {@link #agencyCrossTradeFlag()} starts, from the message's start.
     */
    public static final int AGENCY_CROSS_TRADE_FLAG_OFFSET = 230;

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
     * Where {@link #priceImprovementFlag()} starts, from the message's start.
     */
    public static final int PRICE_IMPROVEMENT_FLAG_OFFSET = 270;

    /**
     * Where {@link #cancellationFlag()} starts, from the message's start.
     */
    public static final int CANCELLATION_FLAG_OFFSET = 274;

    /**
     * Where {@link #amendmentFlag()} starts, from the message's start.
     */
    public static final int AMENDMENT_FLAG_OFFSET = 278;

    /**
     * Where {@link #duplicateFlag()} starts, from the message's start.
     */
    public static final int DUPLICATE_FLAG_OFFSET = 282;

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
     * Where {@link #indefiniteAggregationFlag()} starts, from the message's start.
     */
    public static final int INDEFINITE_AGGREGATION_FLAG_OFFSET = 322;

    /**
     * Where {@link #volumeOmissionForSovereignDebtFlag()} starts, from the message's start.
     */
    public static final int VOLUME_OMISSION_FOR_SOVEREIGN_DEBT_FLAG_OFFSET = 326;

    /**
     * Where {@link #consecutiveAggregationFlag()} starts, from the message's start.
     */
    public static final int CONSECUTIVE_AGGREGATION_FLAG_OFFSET = 330;

    /**
     * Where {@link #venueType()} starts, from the message's start.
     */
    public static final int VENUE_TYPE_OFFSET = 335;

    /**
     * Where {@link #venueBookDefinitionId()} starts, from the message's start.
     */
    public static final int VENUE_BOOK_DEFINITION_ID_OFFSET = 336;

    /**
     * Where {@link #venueMeasurementUnitNotation()} starts, from the message's start.
     */
    public static final int VENUE_MEASUREMENT_UNIT_NOTATION_OFFSET = 337;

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
     * Where {@link #priceConditions()} starts, from the message's start.
     */
    public static final int PRICE_CONDITIONS_OFFSET = 417;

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

    private final TextView transactionIdentificationCodeView = new TextView(52, (byte) ' ', false, true);

    private final TextView miFidPriceView = new TextView(20, (byte) ' ', false, true);

    private final TextView miFidQuantityView = new TextView(20, (byte) ' ', false, true);

    private final TextView instrumentIdentificationCodeTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentIdentificationCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView notionalAmountView = new TextView(20, (byte) ' ', false, true);

    private final TextView notionalCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView benchmarkTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView agencyCrossTradeFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView nonPriceFormingTransactionsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView nonPriceContributionToDiscoveryView = new TextView(4, (byte) ' ', false, true);

    private final TextView specialDividendFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptDeferralReasonFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView referencePriceTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ntLiquidityFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ntPriceConditionsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView algoTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptIlliquidFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceImprovementFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView cancellationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView amendmentFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView duplicateFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView exchangeForPhysicalsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView limitedDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ldFullDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView dailyAggregatedTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView daFullDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView volumeOmissionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView voFullDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView fourWeeksAggregationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView faFullDetailsFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView indefiniteAggregationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView volumeOmissionForSovereignDebtFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView consecutiveAggregationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView venueMeasurementUnitNotationView = new TextView(25, (byte) ' ', false, true);

    private final TextView quantityInMeasurementUnitView = new TextView(20, (byte) ' ', false, true);

    private final TextView emissionAllowanceTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView venueOfPublicationView = new TextView(4, (byte) ' ', false, true);

    private final TextView thirdCountryTradingVenueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView portfolioTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView contingentTransactionFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceConditionsView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketClosingPriceFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ntLargeInScaleFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ntPreTradeTransparencyFlagView = new TextView(4, (byte) ' ', false, true);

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
     * Time the message was generated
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
     * A unique trade identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionIdentificationCode() {
        return transactionIdentificationCodeView.wrap(buffer, offset + TRANSACTION_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * Total Number of Transactions of aggregated trade
     *
     * @return the value
     */
    public long totalNumberOfTransactions() {
        return Codec.getIntLE(buffer, offset + TOTAL_NUMBER_OF_TRANSACTIONS_OFFSET) & 0xFFFFFFFFL;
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
     * MiFID compliant Price field populated using either Price or Yield. Will be set to default value (20 spaces) if there is a pending price (PNDG)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView miFidPrice() {
        return miFidPriceView.wrap(buffer, offset + MI_FID_PRICE_OFFSET);
    }

    /**
     * Number of units of the financial instrument. {DECIMAL-18/17}
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView miFidQuantity() {
        return miFidQuantityView.wrap(buffer, offset + MI_FID_QUANTITY_OFFSET);
    }

    /**
     * Date and time when the transaction was executed/ agreed upon.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long miFidTradingDateAndTime() {
        return Codec.getClock(buffer, offset + MI_FID_TRADING_DATE_AND_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * Instrument Identification Code Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCodeType() {
        return instrumentIdentificationCodeTypeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET);
    }

    /**
     * Instrument Identification Code Type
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
     * Instrument identification number (ISIN code).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCode() {
        return instrumentIdentificationCodeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * Indicates if the price is expressed in monetary value, in percentage or yield.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * Indicates if the price is expressed in monetary value, in percentage or yield.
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
     * Currency Code as per ISO 4217
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCurrency() {
        return priceCurrencyView.wrap(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Currency Code as per ISO 4217
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Notional value relevant to the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalAmount() {
        return notionalAmountView.wrap(buffer, offset + NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * Major currency in which the notional amount is denominated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * Major currency in which the notional amount is denominated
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
     * Identification of the venue where the transaction was executed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfExecution() {
        return venueOfExecutionView.wrap(buffer, offset + VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Identification of the venue where the transaction was executed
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
     * Date and time when the transaction was published
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long publicationDateAndTime() {
        return Codec.getClock(buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * Benchmark Transaction Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView benchmarkTransactionFlag() {
        return benchmarkTransactionFlagView.wrap(buffer, offset + BENCHMARK_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * Benchmark Transaction Flag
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
     * Agency Cross Trade Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView agencyCrossTradeFlag() {
        return agencyCrossTradeFlagView.wrap(buffer, offset + AGENCY_CROSS_TRADE_FLAG_OFFSET);
    }

    /**
     * Agency Cross Trade Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long agencyCrossTradeFlagRaw() {
        return (Codec.getIntBE(buffer, offset + AGENCY_CROSS_TRADE_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Non Price Forming Transactions Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nonPriceFormingTransactionsFlag() {
        return nonPriceFormingTransactionsFlagView.wrap(buffer, offset + NON_PRICE_FORMING_TRANSACTIONS_FLAG_OFFSET);
    }

    /**
     * Non Price Forming Transactions Flag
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
     * Non Price Contribution to Discovery
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nonPriceContributionToDiscovery() {
        return nonPriceContributionToDiscoveryView.wrap(buffer, offset + NON_PRICE_CONTRIBUTION_TO_DISCOVERY_OFFSET);
    }

    /**
     * Non Price Contribution to Discovery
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
     * Special Dividend Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView specialDividendFlag() {
        return specialDividendFlagView.wrap(buffer, offset + SPECIAL_DIVIDEND_FLAG_OFFSET);
    }

    /**
     * Special Dividend Flag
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
     * PT Deferral Reason Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptDeferralReasonFlag() {
        return ptDeferralReasonFlagView.wrap(buffer, offset + PT_DEFERRAL_REASON_FLAG_OFFSET);
    }

    /**
     * PT Deferral Reason Flag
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
     * Reference Price Transaction Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referencePriceTransactionFlag() {
        return referencePriceTransactionFlagView.wrap(buffer, offset + REFERENCE_PRICE_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * Reference Price Transaction Flag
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
     * NT Liquidity Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ntLiquidityFlag() {
        return ntLiquidityFlagView.wrap(buffer, offset + NT_LIQUIDITY_FLAG_OFFSET);
    }

    /**
     * NT Liquidity Flag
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
     * NT Price Conditions Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ntPriceConditionsFlag() {
        return ntPriceConditionsFlagView.wrap(buffer, offset + NT_PRICE_CONDITIONS_FLAG_OFFSET);
    }

    /**
     * NT Price Conditions Flag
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
     * Algo Transaction Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algoTransactionFlag() {
        return algoTransactionFlagView.wrap(buffer, offset + ALGO_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * Algo Transaction Flag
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
     * PT Illiquid Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptIlliquidFlag() {
        return ptIlliquidFlagView.wrap(buffer, offset + PT_ILLIQUID_FLAG_OFFSET);
    }

    /**
     * PT Illiquid Flag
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
     * Price Improvement Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceImprovementFlag() {
        return priceImprovementFlagView.wrap(buffer, offset + PRICE_IMPROVEMENT_FLAG_OFFSET);
    }

    /**
     * Price Improvement Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceImprovementFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PRICE_IMPROVEMENT_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Cancellation Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cancellationFlag() {
        return cancellationFlagView.wrap(buffer, offset + CANCELLATION_FLAG_OFFSET);
    }

    /**
     * Cancellation Flag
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
     * Amendment Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView amendmentFlag() {
        return amendmentFlagView.wrap(buffer, offset + AMENDMENT_FLAG_OFFSET);
    }

    /**
     * Amendment Flag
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
     * Duplicate Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView duplicateFlag() {
        return duplicateFlagView.wrap(buffer, offset + DUPLICATE_FLAG_OFFSET);
    }

    /**
     * Duplicate Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long duplicateFlagRaw() {
        return (Codec.getIntBE(buffer, offset + DUPLICATE_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Exchange For Physicals Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeForPhysicalsFlag() {
        return exchangeForPhysicalsFlagView.wrap(buffer, offset + EXCHANGE_FOR_PHYSICALS_FLAG_OFFSET);
    }

    /**
     * Exchange For Physicals Flag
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
     * Limited Details Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView limitedDetailsFlag() {
        return limitedDetailsFlagView.wrap(buffer, offset + LIMITED_DETAILS_FLAG_OFFSET);
    }

    /**
     * Limited Details Flag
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
     * LD Full Details Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ldFullDetailsFlag() {
        return ldFullDetailsFlagView.wrap(buffer, offset + LD_FULL_DETAILS_FLAG_OFFSET);
    }

    /**
     * LD Full Details Flag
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
     * Daily Aggregated Transaction Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dailyAggregatedTransactionFlag() {
        return dailyAggregatedTransactionFlagView.wrap(buffer, offset + DAILY_AGGREGATED_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * Daily Aggregated Transaction Flag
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
     * DA Full Details Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView daFullDetailsFlag() {
        return daFullDetailsFlagView.wrap(buffer, offset + DA_FULL_DETAILS_FLAG_OFFSET);
    }

    /**
     * DA Full Details Flag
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
     * Volume Omission Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView volumeOmissionFlag() {
        return volumeOmissionFlagView.wrap(buffer, offset + VOLUME_OMISSION_FLAG_OFFSET);
    }

    /**
     * Volume Omission Flag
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
     * VO Full Details Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView voFullDetailsFlag() {
        return voFullDetailsFlagView.wrap(buffer, offset + VO_FULL_DETAILS_FLAG_OFFSET);
    }

    /**
     * VO Full Details Flag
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
     * Four Weeks Aggregation Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fourWeeksAggregationFlag() {
        return fourWeeksAggregationFlagView.wrap(buffer, offset + FOUR_WEEKS_AGGREGATION_FLAG_OFFSET);
    }

    /**
     * Four Weeks Aggregation Flag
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
     * FA Full Details Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView faFullDetailsFlag() {
        return faFullDetailsFlagView.wrap(buffer, offset + FA_FULL_DETAILS_FLAG_OFFSET);
    }

    /**
     * FA Full Details Flag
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
     * Indefinite Aggregation Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indefiniteAggregationFlag() {
        return indefiniteAggregationFlagView.wrap(buffer, offset + INDEFINITE_AGGREGATION_FLAG_OFFSET);
    }

    /**
     * Indefinite Aggregation Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indefiniteAggregationFlagRaw() {
        return (Codec.getIntBE(buffer, offset + INDEFINITE_AGGREGATION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Volume Omission For Sovereign Debt Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView volumeOmissionForSovereignDebtFlag() {
        return volumeOmissionForSovereignDebtFlagView.wrap(buffer, offset + VOLUME_OMISSION_FOR_SOVEREIGN_DEBT_FLAG_OFFSET);
    }

    /**
     * Volume Omission For Sovereign Debt Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long volumeOmissionForSovereignDebtFlagRaw() {
        return (Codec.getIntBE(buffer, offset + VOLUME_OMISSION_FOR_SOVEREIGN_DEBT_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Consecutive Aggregation Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView consecutiveAggregationFlag() {
        return consecutiveAggregationFlagView.wrap(buffer, offset + CONSECUTIVE_AGGREGATION_FLAG_OFFSET);
    }

    /**
     * Consecutive Aggregation Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long consecutiveAggregationFlagRaw() {
        return (Codec.getIntBE(buffer, offset + CONSECUTIVE_AGGREGATION_FLAG_OFFSET) & 0xFFFFFFFFL);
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
     * Notation of the Quantity in Measurement Unit.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueMeasurementUnitNotation() {
        return venueMeasurementUnitNotationView.wrap(buffer, offset + VENUE_MEASUREMENT_UNIT_NOTATION_OFFSET);
    }

    /**
     * The Quantity in Measurement Unit.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityInMeasurementUnit() {
        return quantityInMeasurementUnitView.wrap(buffer, offset + QUANTITY_IN_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * Identifies if the firm intends to clear the transaction. ESMA field for derivatives.
     *
     * @return the value, or null when the protocol declares none for {@link #transactionToBeClearedRaw()}
     */
    public TransactionToBeCleared transactionToBeCleared() {
        return TransactionToBeCleared.get(transactionToBeClearedRaw());
    }

    /**
     * Identifies if the firm intends to clear the transaction. ESMA field for derivatives.
     *
     * @return the value as it was sent
     */
    public char transactionToBeClearedRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TO_BE_CLEARED_OFFSET) & 0xFF);
    }

    /**
     * Emission Allowance Type.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView emissionAllowanceType() {
        return emissionAllowanceTypeView.wrap(buffer, offset + EMISSION_ALLOWANCE_TYPE_OFFSET);
    }

    /**
     * Emission Allowance Type.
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
     * Identification of the regulatory regime under which the transaction was published. The value sent by the source venue is passed on.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfPublication() {
        return venueOfPublicationView.wrap(buffer, offset + VENUE_OF_PUBLICATION_OFFSET);
    }

    /**
     * Identification of the regulatory regime under which the transaction was published. The value sent by the source venue is passed on.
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
     * Market Mechanism
     *
     * @return the value, or null when the protocol declares none for {@link #marketMechanismRaw()}
     */
    public MarketMechanism marketMechanism() {
        return MarketMechanism.get(marketMechanismRaw());
    }

    /**
     * Market Mechanism
     *
     * @return the value as it was sent
     */
    public char marketMechanismRaw() {
        return (char) (buffer.getByte(offset + MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * Trading Mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradingModeRaw()}
     */
    public TradingMode tradingMode() {
        return TradingMode.get(tradingModeRaw());
    }

    /**
     * Trading Mode
     *
     * @return the value as it was sent
     */
    public char tradingModeRaw() {
        return (char) (buffer.getByte(offset + TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * Transaction Category
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * Transaction Category
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Negotiation Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #negotiationIndicatorRaw()}
     */
    public NegotiationIndicator negotiationIndicator() {
        return NegotiationIndicator.get(negotiationIndicatorRaw());
    }

    /**
     * Negotiation Indicator
     *
     * @return the value as it was sent
     */
    public char negotiationIndicatorRaw() {
        return (char) (buffer.getByte(offset + NEGOTIATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Agency Cross Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #agencyCrossIndicatorRaw()}
     */
    public AgencyCrossIndicator agencyCrossIndicator() {
        return AgencyCrossIndicator.get(agencyCrossIndicatorRaw());
    }

    /**
     * Agency Cross Indicator
     *
     * @return the value as it was sent
     */
    public char agencyCrossIndicatorRaw() {
        return (char) (buffer.getByte(offset + AGENCY_CROSS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Modification Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #modificationIndicatorRaw()}
     */
    public ModificationIndicator modificationIndicator() {
        return ModificationIndicator.get(modificationIndicatorRaw());
    }

    /**
     * Modification Indicator
     *
     * @return the value as it was sent
     */
    public char modificationIndicatorRaw() {
        return (char) (buffer.getByte(offset + MODIFICATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reference Price Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceIndicatorRaw()}
     */
    public ReferencePriceIndicator referencePriceIndicator() {
        return ReferencePriceIndicator.get(referencePriceIndicatorRaw());
    }

    /**
     * Reference Price Indicator
     *
     * @return the value as it was sent
     */
    public char referencePriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Special Dividend Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #specialDividendIndicatorRaw()}
     */
    public SpecialDividendIndicator specialDividendIndicator() {
        return SpecialDividendIndicator.get(specialDividendIndicatorRaw());
    }

    /**
     * Special Dividend Indicator
     *
     * @return the value as it was sent
     */
    public char specialDividendIndicatorRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_DIVIDEND_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Off Book Automated Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #offBookAutomatedIndicatorRaw()}
     */
    public OffBookAutomatedIndicator offBookAutomatedIndicator() {
        return OffBookAutomatedIndicator.get(offBookAutomatedIndicatorRaw());
    }

    /**
     * Off Book Automated Indicator
     *
     * @return the value as it was sent
     */
    public char offBookAutomatedIndicatorRaw() {
        return (char) (buffer.getByte(offset + OFF_BOOK_AUTOMATED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Price Formation Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #priceFormationIndicatorRaw()}
     */
    public PriceFormationIndicator priceFormationIndicator() {
        return PriceFormationIndicator.get(priceFormationIndicatorRaw());
    }

    /**
     * Price Formation Indicator
     *
     * @return the value as it was sent
     */
    public char priceFormationIndicatorRaw() {
        return (char) (buffer.getByte(offset + PRICE_FORMATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicIndicatorRaw()}
     */
    public AlgorithmicIndicator algorithmicIndicator() {
        return AlgorithmicIndicator.get(algorithmicIndicatorRaw());
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value as it was sent
     */
    public char algorithmicIndicatorRaw() {
        return (char) (buffer.getByte(offset + ALGORITHMIC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Post-Trade Deferral Reason
     *
     * @return the value, or null when the protocol declares none for {@link #postTradeDeferralReasonRaw()}
     */
    public PostTradeDeferralReason postTradeDeferralReason() {
        return PostTradeDeferralReason.get(postTradeDeferralReasonRaw());
    }

    /**
     * Post-Trade Deferral Reason
     *
     * @return the value as it was sent
     */
    public char postTradeDeferralReasonRaw() {
        return (char) (buffer.getByte(offset + POST_TRADE_DEFERRAL_REASON_OFFSET) & 0xFF);
    }

    /**
     * Deferral/ Enrichment Type
     *
     * @return the value, or null when the protocol declares none for {@link #deferralEnrichmentTypeRaw()}
     */
    public DeferralEnrichmentType deferralEnrichmentType() {
        return DeferralEnrichmentType.get(deferralEnrichmentTypeRaw());
    }

    /**
     * Deferral/ Enrichment Type
     *
     * @return the value as it was sent
     */
    public char deferralEnrichmentTypeRaw() {
        return (char) (buffer.getByte(offset + DEFERRAL_ENRICHMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Duplicative Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #duplicativeIndicatorRaw()}
     */
    public DuplicativeIndicator duplicativeIndicator() {
        return DuplicativeIndicator.get(duplicativeIndicatorRaw());
    }

    /**
     * Duplicative Indicator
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
     * Portfolio Transaction Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView portfolioTransactionFlag() {
        return portfolioTransactionFlagView.wrap(buffer, offset + PORTFOLIO_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * Portfolio Transaction Flag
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
     * Contingent Transaction Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contingentTransactionFlag() {
        return contingentTransactionFlagView.wrap(buffer, offset + CONTINGENT_TRANSACTION_FLAG_OFFSET);
    }

    /**
     * Contingent Transaction Flag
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
     * Missing Price (ESMA) / Price Conditions (FCA)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceConditions() {
        return priceConditionsView.wrap(buffer, offset + PRICE_CONDITIONS_OFFSET);
    }

    /**
     * Missing Price (ESMA) / Price Conditions (FCA)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceConditionsRaw() {
        return (Codec.getIntBE(buffer, offset + PRICE_CONDITIONS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market Closing Price Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketClosingPriceFlag() {
        return marketClosingPriceFlagView.wrap(buffer, offset + MARKET_CLOSING_PRICE_FLAG_OFFSET);
    }

    /**
     * Market Closing Price Flag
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
     * NT Large in Scale Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ntLargeInScaleFlag() {
        return ntLargeInScaleFlagView.wrap(buffer, offset + NT_LARGE_IN_SCALE_FLAG_OFFSET);
    }

    /**
     * NT Large in Scale Flag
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
     * NT Pre-Trade Transparency Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ntPreTradeTransparencyFlag() {
        return ntPreTradeTransparencyFlagView.wrap(buffer, offset + NT_PRE_TRADE_TRANSPARENCY_FLAG_OFFSET);
    }

    /**
     * NT Pre-Trade Transparency Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ntPreTradeTransparencyFlagRaw() {
        return (Codec.getIntBE(buffer, offset + NT_PRE_TRADE_TRANSPARENCY_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", transactionIdentificationCode=").append(transactionIdentificationCode());
        builder.append(", totalNumberOfTransactions=").append(totalNumberOfTransactions());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", miFidPrice=").append(miFidPrice());
        builder.append(", miFidQuantity=").append(miFidQuantity());
        builder.append(", miFidTradingDateAndTime=");
        Codec.appendText(builder, buffer, offset + MI_FID_TRADING_DATE_AND_TIME_OFFSET, 27);
        builder.append(", instrumentIdentificationCodeType=").append(instrumentIdentificationCodeType());
        builder.append(", instrumentIdentificationCode=").append(instrumentIdentificationCode());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", notionalAmount=").append(notionalAmount());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", venueOfExecution=").append(venueOfExecution());
        builder.append(", publicationDateAndTime=");
        Codec.appendText(builder, buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET, 27);
        builder.append(", benchmarkTransactionFlag=").append(benchmarkTransactionFlag());
        builder.append(", agencyCrossTradeFlag=").append(agencyCrossTradeFlag());
        builder.append(", nonPriceFormingTransactionsFlag=").append(nonPriceFormingTransactionsFlag());
        builder.append(", nonPriceContributionToDiscovery=").append(nonPriceContributionToDiscovery());
        builder.append(", specialDividendFlag=").append(specialDividendFlag());
        builder.append(", ptDeferralReasonFlag=").append(ptDeferralReasonFlag());
        builder.append(", referencePriceTransactionFlag=").append(referencePriceTransactionFlag());
        builder.append(", ntLiquidityFlag=").append(ntLiquidityFlag());
        builder.append(", ntPriceConditionsFlag=").append(ntPriceConditionsFlag());
        builder.append(", algoTransactionFlag=").append(algoTransactionFlag());
        builder.append(", ptIlliquidFlag=").append(ptIlliquidFlag());
        builder.append(", priceImprovementFlag=").append(priceImprovementFlag());
        builder.append(", cancellationFlag=").append(cancellationFlag());
        builder.append(", amendmentFlag=").append(amendmentFlag());
        builder.append(", duplicateFlag=").append(duplicateFlag());
        builder.append(", exchangeForPhysicalsFlag=").append(exchangeForPhysicalsFlag());
        builder.append(", limitedDetailsFlag=").append(limitedDetailsFlag());
        builder.append(", ldFullDetailsFlag=").append(ldFullDetailsFlag());
        builder.append(", dailyAggregatedTransactionFlag=").append(dailyAggregatedTransactionFlag());
        builder.append(", daFullDetailsFlag=").append(daFullDetailsFlag());
        builder.append(", volumeOmissionFlag=").append(volumeOmissionFlag());
        builder.append(", voFullDetailsFlag=").append(voFullDetailsFlag());
        builder.append(", fourWeeksAggregationFlag=").append(fourWeeksAggregationFlag());
        builder.append(", faFullDetailsFlag=").append(faFullDetailsFlag());
        builder.append(", indefiniteAggregationFlag=").append(indefiniteAggregationFlag());
        builder.append(", volumeOmissionForSovereignDebtFlag=").append(volumeOmissionForSovereignDebtFlag());
        builder.append(", consecutiveAggregationFlag=").append(consecutiveAggregationFlag());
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
        builder.append(", venueMeasurementUnitNotation=").append(venueMeasurementUnitNotation());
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
        builder.append(", priceConditions=").append(priceConditions());
        builder.append(", marketClosingPriceFlag=").append(marketClosingPriceFlag());
        builder.append(", ntLargeInScaleFlag=").append(ntLargeInScaleFlag());
        builder.append(", ntPreTradeTransparencyFlag=").append(ntPreTradeTransparencyFlag());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
