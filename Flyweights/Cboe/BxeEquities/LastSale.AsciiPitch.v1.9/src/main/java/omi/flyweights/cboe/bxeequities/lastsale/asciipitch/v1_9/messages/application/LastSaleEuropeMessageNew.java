package omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_9.messages.application;

import omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_9.types.Codec;
import omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_9.types.Flyweight;
import omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_9.types.Message;
import omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_9.types.TextView;

/**
 * Represents the LastSaleEuropeMessageNew message from the LastSale protocol.
 *
 * <p>
 * Last Sale Europe Messages are sent when an order on a Cboe order book is executed in whole or in part, or when a reported trade is submitted to Cboe
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LastSaleEuropeMessageNew extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Last Sale Europe Message New";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 239;

    /**
     * Where {@link #tradingDateTime()} starts, from the message's start.
     */
    public static final int TRADING_DATE_TIME_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 27;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 39;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 57;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 61;

    /**
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 64;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 76;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 94;

    /**
     * Where {@link #executionVenue()} starts, from the message's start.
     */
    public static final int EXECUTION_VENUE_OFFSET = 97;

    /**
     * Where {@link #thirdCountryTradingVenue()} starts, from the message's start.
     */
    public static final int THIRD_COUNTRY_TRADING_VENUE_OFFSET = 101;

    /**
     * Where {@link #publicationDateTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_TIME_OFFSET = 105;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 132;

    /**
     * Where {@link #transactionToBeCleared()} starts, from the message's start.
     */
    public static final int TRANSACTION_TO_BE_CLEARED_OFFSET = 144;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 149;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 153;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 157;

    /**
     * Where {@link #negotiationFlag()} starts, from the message's start.
     */
    public static final int NEGOTIATION_FLAG_OFFSET = 161;

    /**
     * Where {@link #agencyCrossTrade()} starts, from the message's start.
     */
    public static final int AGENCY_CROSS_TRADE_OFFSET = 165;

    /**
     * Where {@link #modificationIndicator()} starts, from the message's start.
     */
    public static final int MODIFICATION_INDICATOR_OFFSET = 169;

    /**
     * Where {@link #benchmarkIndicator()} starts, from the message's start.
     */
    public static final int BENCHMARK_INDICATOR_OFFSET = 173;

    /**
     * Where {@link #specialDividend()} starts, from the message's start.
     */
    public static final int SPECIAL_DIVIDEND_OFFSET = 177;

    /**
     * Where {@link #offBookAutomated()} starts, from the message's start.
     */
    public static final int OFF_BOOK_AUTOMATED_OFFSET = 181;

    /**
     * Where {@link #priceDiscoveryProcess()} starts, from the message's start.
     */
    public static final int PRICE_DISCOVERY_PROCESS_OFFSET = 185;

    /**
     * Where {@link #algorithmicIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_INDICATOR_OFFSET = 189;

    /**
     * Where {@link #preTradeTransparencyWaiver()} starts, from the message's start.
     */
    public static final int PRE_TRADE_TRANSPARENCY_WAIVER_OFFSET = 193;

    /**
     * Where {@link #portfolioFlag()} starts, from the message's start.
     */
    public static final int PORTFOLIO_FLAG_OFFSET = 197;

    /**
     * Where {@link #contingentFlag()} starts, from the message's start.
     */
    public static final int CONTINGENT_FLAG_OFFSET = 201;

    /**
     * Where {@link #giveUpFlag()} starts, from the message's start.
     */
    public static final int GIVE_UP_FLAG_OFFSET = 205;

    /**
     * Where {@link #postTradeDeferralReason()} starts, from the message's start.
     */
    public static final int POST_TRADE_DEFERRAL_REASON_OFFSET = 209;

    /**
     * Where {@link #deferralOrEnrichmentType()} starts, from the message's start.
     */
    public static final int DEFERRAL_OR_ENRICHMENT_TYPE_OFFSET = 213;

    /**
     * Where {@link #deferralIlliquidInstrument()} starts, from the message's start.
     */
    public static final int DEFERRAL_ILLIQUID_INSTRUMENT_OFFSET = 217;

    /**
     * Where {@link #deferralSizeSpecific()} starts, from the message's start.
     */
    public static final int DEFERRAL_SIZE_SPECIFIC_OFFSET = 221;

    /**
     * Where {@link #duplicativeWithinJurisdiction()} starts, from the message's start.
     */
    public static final int DUPLICATIVE_WITHIN_JURISDICTION_OFFSET = 225;

    /**
     * Where {@link #duplicativeAcrossJurisdiction()} starts, from the message's start.
     */
    public static final int DUPLICATIVE_ACROSS_JURISDICTION_OFFSET = 229;

    /**
     * Where {@link #intraGroupIndicator()} starts, from the message's start.
     */
    public static final int INTRA_GROUP_INDICATOR_OFFSET = 233;

    /**
     * Where {@link #jurisdiction()} starts, from the message's start.
     */
    public static final int JURISDICTION_OFFSET = 237;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView priceView = new TextView(18, (byte) '0', true, false);

    private final TextView priceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView notionalAmountView = new TextView(18, (byte) '0', true, false);

    private final TextView notionalCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView executionVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView thirdCountryTradingVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradeIdView = new TextView(12, (byte) '0', true, false);

    private final TextView transactionToBeClearedView = new TextView(5, (byte) ' ', false, true);

    private final TextView marketMechanismView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradingModeView = new TextView(4, (byte) ' ', false, true);

    private final TextView transactionCategoryView = new TextView(4, (byte) ' ', false, true);

    private final TextView negotiationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView agencyCrossTradeView = new TextView(4, (byte) ' ', false, true);

    private final TextView modificationIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView benchmarkIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView specialDividendView = new TextView(4, (byte) ' ', false, true);

    private final TextView offBookAutomatedView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceDiscoveryProcessView = new TextView(4, (byte) ' ', false, true);

    private final TextView algorithmicIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView preTradeTransparencyWaiverView = new TextView(4, (byte) ' ', false, true);

    private final TextView portfolioFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView contingentFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView giveUpFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView postTradeDeferralReasonView = new TextView(4, (byte) ' ', false, true);

    private final TextView deferralOrEnrichmentTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView deferralIlliquidInstrumentView = new TextView(4, (byte) ' ', false, true);

    private final TextView deferralSizeSpecificView = new TextView(4, (byte) ' ', false, true);

    private final TextView duplicativeWithinJurisdictionView = new TextView(4, (byte) ' ', false, true);

    private final TextView duplicativeAcrossJurisdictionView = new TextView(4, (byte) ' ', false, true);

    private final TextView intraGroupIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView jurisdictionView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LastSaleEuropeMessageNew() {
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
     * Date and time the trade occurred
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingDateTime() {
        return Codec.getClock(buffer, offset + TRADING_DATE_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * ISIN Code that identifies the financial instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Price of the trade. This may be zero if the price is pending, as denoted by the “Price Discovery Process” field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Price Notation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * Price Notation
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
     * ISO 3-letter Currency code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCurrency() {
        return priceCurrencyView.wrap(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * ISO 3-letter Currency code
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
     * Number of shares executed
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executedShares() {
        return Codec.getDigits(buffer, offset + EXECUTED_SHARES_OFFSET, 12);
    }

    /**
     * Value of the trade, in the major currency. Price times Executed Shares
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalAmount() {
        return notionalAmountView.wrap(buffer, offset + NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * ISO 3-letter Currency code representing the major currency in which the notional amount is denominated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * ISO 3-letter Currency code representing the major currency in which the notional amount is denominated.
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
     * ISO 10383 segment MIC, and SINT for Systematic internalisers, XOFF for OTC trades
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionVenue() {
        return executionVenueView.wrap(buffer, offset + EXECUTION_VENUE_OFFSET);
    }

    /**
     * ISO 10383 segment MIC, and SINT for Systematic internalisers, XOFF for OTC trades
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executionVenueRaw() {
        return (Codec.getIntBE(buffer, offset + EXECUTION_VENUE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * When populated, indicates the trade was executed on a venue not deemed equivalent under ESMA Opinion on determining third-country trading venues for the purpose of transparency under Mifid II/Mifir. The column contains the venue MIC, and the execution venue will contain the value ”XOFF”. Not applicable to reports from Cboe’s UK APA.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView thirdCountryTradingVenue() {
        return thirdCountryTradingVenueView.wrap(buffer, offset + THIRD_COUNTRY_TRADING_VENUE_OFFSET);
    }

    /**
     * When populated, indicates the trade was executed on a venue not deemed equivalent under ESMA Opinion on determining third-country trading venues for the purpose of transparency under Mifid II/Mifir. The column contains the venue MIC, and the execution venue will contain the value ”XOFF”. Not applicable to reports from Cboe’s UK APA.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long thirdCountryTradingVenueRaw() {
        return (Codec.getIntBE(buffer, offset + THIRD_COUNTRY_TRADING_VENUE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Date and time the trade was published
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long publicationDateTime() {
        return Codec.getClock(buffer, offset + PUBLICATION_DATE_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * Cboe generated day-unique execution/trade identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeId() {
        return tradeIdView.wrap(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Code to identify whether the transaction will be cleared. “TRUE” = Transaction to be cleared “FALSE” = Transaction not to be cleared
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionToBeCleared() {
        return transactionToBeClearedView.wrap(buffer, offset + TRANSACTION_TO_BE_CLEARED_OFFSET);
    }

    /**
     * Code to identify whether the transaction will be cleared. “TRUE” = Transaction to be cleared “FALSE” = Transaction not to be cleared
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long transactionToBeClearedRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TRANSACTION_TO_BE_CLEARED_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 1 “LB” = Central Limit Order Book “QB” = Quote Driven Market “DB” = Dark Order Book “OB” = Oﬀ Book (including Voice or Messaging Trading) “PA” = Periodic Auction “RQ” = Request for Quotes “AH” = Any Other, Including Hybrid (original ESMA definition in RTSs 1 and 2) “HS” = Hybrid System (revised ESMA definition, replacing ’Any Other, Including Hybrid’) “AO” = Any Other, Excluding Hybrid (revised ESMA definition, replacing ’Any Other, Including Hybrid’)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMechanism() {
        return marketMechanismView.wrap(buffer, offset + MARKET_MECHANISM_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 1 “LB” = Central Limit Order Book “QB” = Quote Driven Market “DB” = Dark Order Book “OB” = Oﬀ Book (including Voice or Messaging Trading) “PA” = Periodic Auction “RQ” = Request for Quotes “AH” = Any Other, Including Hybrid (original ESMA definition in RTSs 1 and 2) “HS” = Hybrid System (revised ESMA definition, replacing ’Any Other, Including Hybrid’) “AO” = Any Other, Excluding Hybrid (revised ESMA definition, replacing ’Any Other, Including Hybrid’)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketMechanismRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_MECHANISM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingMode() {
        return tradingModeView.wrap(buffer, offset + TRADING_MODE_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 2
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingModeRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_MODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionCategory() {
        return transactionCategoryView.wrap(buffer, offset + TRANSACTION_CATEGORY_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.1
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long transactionCategoryRaw() {
        return (Codec.getIntBE(buffer, offset + TRANSACTION_CATEGORY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView negotiationFlag() {
        return negotiationFlagView.wrap(buffer, offset + NEGOTIATION_FLAG_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.2
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long negotiationFlagRaw() {
        return (Codec.getIntBE(buffer, offset + NEGOTIATION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView agencyCrossTrade() {
        return agencyCrossTradeView.wrap(buffer, offset + AGENCY_CROSS_TRADE_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.3
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long agencyCrossTradeRaw() {
        return (Codec.getIntBE(buffer, offset + AGENCY_CROSS_TRADE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.4
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView modificationIndicator() {
        return modificationIndicatorView.wrap(buffer, offset + MODIFICATION_INDICATOR_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.4
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long modificationIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MODIFICATION_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 3.5
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView benchmarkIndicator() {
        return benchmarkIndicatorView.wrap(buffer, offset + BENCHMARK_INDICATOR_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 3.5
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long benchmarkIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + BENCHMARK_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.6
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView specialDividend() {
        return specialDividendView.wrap(buffer, offset + SPECIAL_DIVIDEND_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.6
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long specialDividendRaw() {
        return (Codec.getIntBE(buffer, offset + SPECIAL_DIVIDEND_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 3.7
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView offBookAutomated() {
        return offBookAutomatedView.wrap(buffer, offset + OFF_BOOK_AUTOMATED_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 3.7
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long offBookAutomatedRaw() {
        return (Codec.getIntBE(buffer, offset + OFF_BOOK_AUTOMATED_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.8
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceDiscoveryProcess() {
        return priceDiscoveryProcessView.wrap(buffer, offset + PRICE_DISCOVERY_PROCESS_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.8
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceDiscoveryProcessRaw() {
        return (Codec.getIntBE(buffer, offset + PRICE_DISCOVERY_PROCESS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.9
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algorithmicIndicator() {
        return algorithmicIndicatorView.wrap(buffer, offset + ALGORITHMIC_INDICATOR_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.9
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long algorithmicIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + ALGORITHMIC_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.10
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView preTradeTransparencyWaiver() {
        return preTradeTransparencyWaiverView.wrap(buffer, offset + PRE_TRADE_TRANSPARENCY_WAIVER_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.10
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long preTradeTransparencyWaiverRaw() {
        return (Codec.getIntBE(buffer, offset + PRE_TRADE_TRANSPARENCY_WAIVER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.11
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView portfolioFlag() {
        return portfolioFlagView.wrap(buffer, offset + PORTFOLIO_FLAG_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.11
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long portfolioFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PORTFOLIO_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.12
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contingentFlag() {
        return contingentFlagView.wrap(buffer, offset + CONTINGENT_FLAG_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.12
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contingentFlagRaw() {
        return (Codec.getIntBE(buffer, offset + CONTINGENT_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.13
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveUpFlag() {
        return giveUpFlagView.wrap(buffer, offset + GIVE_UP_FLAG_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.13
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveUpFlagRaw() {
        return (Codec.getIntBE(buffer, offset + GIVE_UP_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 4.1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView postTradeDeferralReason() {
        return postTradeDeferralReasonView.wrap(buffer, offset + POST_TRADE_DEFERRAL_REASON_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 4.1
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long postTradeDeferralReasonRaw() {
        return (Codec.getIntBE(buffer, offset + POST_TRADE_DEFERRAL_REASON_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 4.2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView deferralOrEnrichmentType() {
        return deferralOrEnrichmentTypeView.wrap(buffer, offset + DEFERRAL_OR_ENRICHMENT_TYPE_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 4.2
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long deferralOrEnrichmentTypeRaw() {
        return (Codec.getIntBE(buffer, offset + DEFERRAL_OR_ENRICHMENT_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 4.3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView deferralIlliquidInstrument() {
        return deferralIlliquidInstrumentView.wrap(buffer, offset + DEFERRAL_ILLIQUID_INSTRUMENT_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 4.3
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long deferralIlliquidInstrumentRaw() {
        return (Codec.getIntBE(buffer, offset + DEFERRAL_ILLIQUID_INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 4.4
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView deferralSizeSpecific() {
        return deferralSizeSpecificView.wrap(buffer, offset + DEFERRAL_SIZE_SPECIFIC_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 4.4
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long deferralSizeSpecificRaw() {
        return (Codec.getIntBE(buffer, offset + DEFERRAL_SIZE_SPECIFIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 5.1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView duplicativeWithinJurisdiction() {
        return duplicativeWithinJurisdictionView.wrap(buffer, offset + DUPLICATIVE_WITHIN_JURISDICTION_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 5.1
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long duplicativeWithinJurisdictionRaw() {
        return (Codec.getIntBE(buffer, offset + DUPLICATIVE_WITHIN_JURISDICTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 5.2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView duplicativeAcrossJurisdiction() {
        return duplicativeAcrossJurisdictionView.wrap(buffer, offset + DUPLICATIVE_ACROSS_JURISDICTION_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 5.2
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long duplicativeAcrossJurisdictionRaw() {
        return (Codec.getIntBE(buffer, offset + DUPLICATIVE_ACROSS_JURISDICTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v4.1 Level 5.3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView intraGroupIndicator() {
        return intraGroupIndicatorView.wrap(buffer, offset + INTRA_GROUP_INDICATOR_OFFSET);
    }

    /**
     * Corresponds to MMT v4.1 Level 5.3
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long intraGroupIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + INTRA_GROUP_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to venue where the trade was executed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView jurisdiction() {
        return jurisdictionView.wrap(buffer, offset + JURISDICTION_OFFSET);
    }

    /**
     * Corresponds to venue where the trade was executed
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long jurisdictionRaw() {
        return (Codec.getShortBE(buffer, offset + JURISDICTION_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingDateTime=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_TIME_OFFSET, 27);
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(price());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", executedShares=");
        Codec.appendText(builder, buffer, offset + EXECUTED_SHARES_OFFSET, 12);
        builder.append(", notionalAmount=").append(notionalAmount());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", executionVenue=").append(executionVenue());
        builder.append(", thirdCountryTradingVenue=").append(thirdCountryTradingVenue());
        builder.append(", publicationDateTime=");
        Codec.appendText(builder, buffer, offset + PUBLICATION_DATE_TIME_OFFSET, 27);
        builder.append(", tradeId=").append(tradeId());
        builder.append(", transactionToBeCleared=").append(transactionToBeCleared());
        builder.append(", marketMechanism=").append(marketMechanism());
        builder.append(", tradingMode=").append(tradingMode());
        builder.append(", transactionCategory=").append(transactionCategory());
        builder.append(", negotiationFlag=").append(negotiationFlag());
        builder.append(", agencyCrossTrade=").append(agencyCrossTrade());
        builder.append(", modificationIndicator=").append(modificationIndicator());
        builder.append(", benchmarkIndicator=").append(benchmarkIndicator());
        builder.append(", specialDividend=").append(specialDividend());
        builder.append(", offBookAutomated=").append(offBookAutomated());
        builder.append(", priceDiscoveryProcess=").append(priceDiscoveryProcess());
        builder.append(", algorithmicIndicator=").append(algorithmicIndicator());
        builder.append(", preTradeTransparencyWaiver=").append(preTradeTransparencyWaiver());
        builder.append(", portfolioFlag=").append(portfolioFlag());
        builder.append(", contingentFlag=").append(contingentFlag());
        builder.append(", giveUpFlag=").append(giveUpFlag());
        builder.append(", postTradeDeferralReason=").append(postTradeDeferralReason());
        builder.append(", deferralOrEnrichmentType=").append(deferralOrEnrichmentType());
        builder.append(", deferralIlliquidInstrument=").append(deferralIlliquidInstrument());
        builder.append(", deferralSizeSpecific=").append(deferralSizeSpecific());
        builder.append(", duplicativeWithinJurisdiction=").append(duplicativeWithinJurisdiction());
        builder.append(", duplicativeAcrossJurisdiction=").append(duplicativeAcrossJurisdiction());
        builder.append(", intraGroupIndicator=").append(intraGroupIndicator());
        builder.append(", jurisdiction=").append(jurisdiction());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
