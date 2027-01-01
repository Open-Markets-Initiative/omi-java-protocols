package omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_5.messages.application;

import omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_5.types.Codec;
import omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_5.types.Flyweight;
import omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_5.types.Message;
import omi.flyweights.cboe.bxeequities.lastsale.asciipitch.v1_5.types.TextView;

/**
 * Represents the LastSaleEuropeMessage message from the LastSale protocol.
 *
 * <p>
 * Last Sale Europe Messages are sent when an order on a Cboe order book is executed in whole or in part, or when a reported trade is submitted to Cboe
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LastSaleEuropeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Last Sale Europe Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 157;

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
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 57;

    /**
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 60;

    /**
     * Where {@link #executionVenue()} starts, from the message's start.
     */
    public static final int EXECUTION_VENUE_OFFSET = 72;

    /**
     * Where {@link #publicationDateTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_TIME_OFFSET = 76;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 103;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 115;

    /**
     * Where {@link #negotiationFlag()} starts, from the message's start.
     */
    public static final int NEGOTIATION_FLAG_OFFSET = 119;

    /**
     * Where {@link #agencyCrossTrade()} starts, from the message's start.
     */
    public static final int AGENCY_CROSS_TRADE_OFFSET = 123;

    /**
     * Where {@link #modificationIndicator()} starts, from the message's start.
     */
    public static final int MODIFICATION_INDICATOR_OFFSET = 127;

    /**
     * Where {@link #benchmarkReferenceIndicator()} starts, from the message's start.
     */
    public static final int BENCHMARK_REFERENCE_INDICATOR_OFFSET = 131;

    /**
     * Where {@link #specialDividend()} starts, from the message's start.
     */
    public static final int SPECIAL_DIVIDEND_OFFSET = 135;

    /**
     * Where {@link #priceDiscoveryProcess()} starts, from the message's start.
     */
    public static final int PRICE_DISCOVERY_PROCESS_OFFSET = 139;

    /**
     * Where {@link #algorithmicIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_INDICATOR_OFFSET = 143;

    /**
     * Where {@link #postTradeDeferralReason()} starts, from the message's start.
     */
    public static final int POST_TRADE_DEFERRAL_REASON_OFFSET = 147;

    /**
     * Where {@link #duplicativeIndicator()} starts, from the message's start.
     */
    public static final int DUPLICATIVE_INDICATOR_OFFSET = 151;

    /**
     * Where {@link #jurisdiction()} starts, from the message's start.
     */
    public static final int JURISDICTION_OFFSET = 155;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView priceView = new TextView(18, (byte) '0', true, false);

    private final TextView priceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView executionVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradeIdView = new TextView(12, (byte) '0', true, false);

    private final TextView transactionCategoryView = new TextView(4, (byte) ' ', false, true);

    private final TextView negotiationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView agencyCrossTradeView = new TextView(4, (byte) ' ', false, true);

    private final TextView modificationIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView benchmarkReferenceIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView specialDividendView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceDiscoveryProcessView = new TextView(4, (byte) ' ', false, true);

    private final TextView algorithmicIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView postTradeDeferralReasonView = new TextView(4, (byte) ' ', false, true);

    private final TextView duplicativeIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView jurisdictionView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LastSaleEuropeMessage() {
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
     * Date and time the trade occured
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
     * Date and time the trade was published
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long publicationDateTime() {
        return Codec.getClock(buffer, offset + PUBLICATION_DATE_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * Cboe generated day-unique execution/trade identifier. Left padded with zeroes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeId() {
        return tradeIdView.wrap(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.1 “RPRI” = Trade that has Received Price Improvement “TPAC” = Package Trade “XFPH” = Exchange For Physical Trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionCategory() {
        return transactionCategoryView.wrap(buffer, offset + TRANSACTION_CATEGORY_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.1 “RPRI” = Trade that has Received Price Improvement “TPAC” = Package Trade “XFPH” = Exchange For Physical Trade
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
     * Corresponds to MMT v3 Level 3.2 “NLIQ” = Negotiated Trade in Liquid Instruments “OILQ” = Negotiated Trade in Illiquid Instruments “PRIC” = Negotiated Trade Subject to Conditions Other Than The Current Market Price “ILQD” = Pre-Trade Transparency Waiver for Illiquid Instrument on an SI “SIZE” = Pre-Trade Transparency Waiver for Above Standard Size on an SI If the Pre-Trade Transparency Waivers of “ILQD” and “SIZE” both apply to the trade, “SIZE” will be published in this field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView negotiationFlag() {
        return negotiationFlagView.wrap(buffer, offset + NEGOTIATION_FLAG_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.2 “NLIQ” = Negotiated Trade in Liquid Instruments “OILQ” = Negotiated Trade in Illiquid Instruments “PRIC” = Negotiated Trade Subject to Conditions Other Than The Current Market Price “ILQD” = Pre-Trade Transparency Waiver for Illiquid Instrument on an SI “SIZE” = Pre-Trade Transparency Waiver for Above Standard Size on an SI If the Pre-Trade Transparency Waivers of “ILQD” and “SIZE” both apply to the trade, “SIZE” will be published in this field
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
     * Corresponds to MMT v3 Level 3.3 “ACTX” = Agency Cross Trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView agencyCrossTrade() {
        return agencyCrossTradeView.wrap(buffer, offset + AGENCY_CROSS_TRADE_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.3 “ACTX” = Agency Cross Trade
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
     * Corresponds to MMT v3 Level 3.4 “CANC” = Trade Cancellation “AMND” = Trade Amendment
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView modificationIndicator() {
        return modificationIndicatorView.wrap(buffer, offset + MODIFICATION_INDICATOR_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.4 “CANC” = Trade Cancellation “AMND” = Trade Amendment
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
     * Corresponds to MMT v3 Level 3.5 “BENC” = Benchmark Trade “RFPT” = Reference Price Trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView benchmarkReferenceIndicator() {
        return benchmarkReferenceIndicatorView.wrap(buffer, offset + BENCHMARK_REFERENCE_INDICATOR_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.5 “BENC” = Benchmark Trade “RFPT” = Reference Price Trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long benchmarkReferenceIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + BENCHMARK_REFERENCE_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to MMT v3 Level 3.6 “SDIV” = Special Dividend Trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView specialDividend() {
        return specialDividendView.wrap(buffer, offset + SPECIAL_DIVIDEND_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.6 “SDIV” = Special Dividend Trade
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
     * Corresponds to MMT v3 Level 3.8 “NPFT” = Non-Price Forming Trade “TNCP” = Trade not Contributing to the Price Discovery Process “PNDG” = Price is Pending
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceDiscoveryProcess() {
        return priceDiscoveryProcessView.wrap(buffer, offset + PRICE_DISCOVERY_PROCESS_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.8 “NPFT” = Non-Price Forming Trade “TNCP” = Trade not Contributing to the Price Discovery Process “PNDG” = Price is Pending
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
     * Corresponds to MMT v3 Level 3.9 “ALGO” = Algorithmic Trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algorithmicIndicator() {
        return algorithmicIndicatorView.wrap(buffer, offset + ALGORITHMIC_INDICATOR_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 3.9 “ALGO” = Algorithmic Trade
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
     * Corresponds to MMT v3 Level 4.1 “LRGS” = Deferral for “Large in Scale” “ILQD” = Deferral for “Illiquid Instrument” “SIZE” = Deferral for “Size Specific” If the Post-Trade Deferral Reasons of “ILQD” and “SIZE” or “ILQD” and “LRGS” both apply to the trade, “ILQD” will be published in this field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView postTradeDeferralReason() {
        return postTradeDeferralReasonView.wrap(buffer, offset + POST_TRADE_DEFERRAL_REASON_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 4.1 “LRGS” = Deferral for “Large in Scale” “ILQD” = Deferral for “Illiquid Instrument” “SIZE” = Deferral for “Size Specific” If the Post-Trade Deferral Reasons of “ILQD” and “SIZE” or “ILQD” and “LRGS” both apply to the trade, “ILQD” will be published in this field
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
     * Corresponds to MMT v3 Level 5 “DUPL” = Duplicative Trade Report
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView duplicativeIndicator() {
        return duplicativeIndicatorView.wrap(buffer, offset + DUPLICATIVE_INDICATOR_OFFSET);
    }

    /**
     * Corresponds to MMT v3 Level 5 “DUPL” = Duplicative Trade Report
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long duplicativeIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + DUPLICATIVE_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corresponds to venue where the trade was executed “EU” = Trade executed on an EU regulated venue” “UK” = Trade executed on a non-EU regulated venue”
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView jurisdiction() {
        return jurisdictionView.wrap(buffer, offset + JURISDICTION_OFFSET);
    }

    /**
     * Corresponds to venue where the trade was executed “EU” = Trade executed on an EU regulated venue” “UK” = Trade executed on a non-EU regulated venue”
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
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", executedShares=");
        Codec.appendText(builder, buffer, offset + EXECUTED_SHARES_OFFSET, 12);
        builder.append(", executionVenue=").append(executionVenue());
        builder.append(", publicationDateTime=");
        Codec.appendText(builder, buffer, offset + PUBLICATION_DATE_TIME_OFFSET, 27);
        builder.append(", tradeId=").append(tradeId());
        builder.append(", transactionCategory=").append(transactionCategory());
        builder.append(", negotiationFlag=").append(negotiationFlag());
        builder.append(", agencyCrossTrade=").append(agencyCrossTrade());
        builder.append(", modificationIndicator=").append(modificationIndicator());
        builder.append(", benchmarkReferenceIndicator=").append(benchmarkReferenceIndicator());
        builder.append(", specialDividend=").append(specialDividend());
        builder.append(", priceDiscoveryProcess=").append(priceDiscoveryProcess());
        builder.append(", algorithmicIndicator=").append(algorithmicIndicator());
        builder.append(", postTradeDeferralReason=").append(postTradeDeferralReason());
        builder.append(", duplicativeIndicator=").append(duplicativeIndicator());
        builder.append(", jurisdiction=").append(jurisdiction());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
