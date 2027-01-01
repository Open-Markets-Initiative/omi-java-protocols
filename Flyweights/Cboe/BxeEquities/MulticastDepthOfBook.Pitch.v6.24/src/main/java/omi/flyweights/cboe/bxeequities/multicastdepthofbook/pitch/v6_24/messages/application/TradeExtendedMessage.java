package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.messages.application;

import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.BenchmarkReferencePriceIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.CboeTradeTimingIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.CrossingTrade;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.DeferralOrEnrichementType;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.DuplicativeIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.MarketMechanism;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.ModificationIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.NegotiatedTrade;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.OffBookAutomatedIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.PriceFormationDiscoveryProcess;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.PublicationModeDeferralReason;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.TradingMode;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums.TransactionCategory;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.types.Codec;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.types.Flyweight;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.types.Message;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.types.TextView;

/**
 * Represents the TradeExtendedMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Trade — Extended
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeExtendedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Extended Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #sharesExtended()} starts, from the message's start.
     */
    public static final int SHARES_EXTENDED_OFFSET = 4;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 12;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 20;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 28;

    /**
     * Where {@link #tradeTimestamp()} starts, from the message's start.
     */
    public static final int TRADE_TIMESTAMP_OFFSET = 36;

    /**
     * Where {@link #executionVenue()} starts, from the message's start.
     */
    public static final int EXECUTION_VENUE_OFFSET = 44;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 48;

    /**
     * Where {@link #cboeTradeTimingIndicator()} starts, from the message's start.
     */
    public static final int CBOE_TRADE_TIMING_INDICATOR_OFFSET = 51;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 52;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 53;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 54;

    /**
     * Where {@link #negotiatedTrade()} starts, from the message's start.
     */
    public static final int NEGOTIATED_TRADE_OFFSET = 55;

    /**
     * Where {@link #crossingTrade()} starts, from the message's start.
     */
    public static final int CROSSING_TRADE_OFFSET = 56;

    /**
     * Where {@link #modificationIndicator()} starts, from the message's start.
     */
    public static final int MODIFICATION_INDICATOR_OFFSET = 57;

    /**
     * Where {@link #benchmarkReferencePriceIndicator()} starts, from the message's start.
     */
    public static final int BENCHMARK_REFERENCE_PRICE_INDICATOR_OFFSET = 58;

    /**
     * Where {@link #specialDividend()} starts, from the message's start.
     */
    public static final int SPECIAL_DIVIDEND_OFFSET = 59;

    /**
     * Where {@link #offBookAutomatedIndicator()} starts, from the message's start.
     */
    public static final int OFF_BOOK_AUTOMATED_INDICATOR_OFFSET = 60;

    /**
     * Where {@link #priceFormationDiscoveryProcess()} starts, from the message's start.
     */
    public static final int PRICE_FORMATION_DISCOVERY_PROCESS_OFFSET = 61;

    /**
     * Where {@link #algorithmicIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_INDICATOR_OFFSET = 62;

    /**
     * Where {@link #publicationModeDeferralReason()} starts, from the message's start.
     */
    public static final int PUBLICATION_MODE_DEFERRAL_REASON_OFFSET = 63;

    /**
     * Where {@link #deferralOrEnrichementType()} starts, from the message's start.
     */
    public static final int DEFERRAL_OR_ENRICHEMENT_TYPE_OFFSET = 64;

    /**
     * Where {@link #duplicativeIndicator()} starts, from the message's start.
     */
    public static final int DUPLICATIVE_INDICATOR_OFFSET = 65;

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    private final TextView executionVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeExtendedMessage() {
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
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares executed
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sharesExtended() {
        return Codec.getLongLE(buffer, offset + SHARES_EXTENDED_OFFSET);
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolLongRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Cboe generated identifier of this trade. This identifier is guaranteed to be unique for at least 7 calendar days.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Date/Time on which the trade occurred, encoded as the number of nanoseconds since the January 1st 1970 UTC (also known as the Unix epoch).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRADE_TIMESTAMP_OFFSET);
    }

    /**
     * The venue on which the trade executed, when applicable. This will contain the MIC representing the venue on which the trade occurred, where applicable. e.g. for Cboe NT trades, this shall be the segment MIC BATF for BXE offbook trades, CHIO for CXE off-book trades and BARO for REGM off-book trades. This will contain SINT if the trade occurred on a Systematic Internaliser or XOFF if OTC. Cboe LIS trades have the value LISX.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionVenue() {
        return executionVenueView.wrap(buffer, offset + EXECUTION_VENUE_OFFSET);
    }

    /**
     * The venue on which the trade executed, when applicable. This will contain the MIC representing the venue on which the trade occurred, where applicable. e.g. for Cboe NT trades, this shall be the segment MIC BATF for BXE offbook trades, CHIO for CXE off-book trades and BARO for REGM off-book trades. This will contain SINT if the trade occurred on a Systematic Internaliser or XOFF if OTC. Cboe LIS trades have the value LISX.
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
     * Traded currency.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Traded currency.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * ‘1’ The trade was reported to Cboe ‘late’, ‘2’ The trade was reported to Cboe out of the Main Session, ‘3’ The trade was reported to Cboe late and out of the Main Session ‘-’ otherwise. NOTE: 2 and 3 are not valid values on the Trade Reporting Facility.
     *
     * @return the value, or null when the protocol declares none for {@link #cboeTradeTimingIndicatorRaw()}
     */
    public CboeTradeTimingIndicator cboeTradeTimingIndicator() {
        return CboeTradeTimingIndicator.get(cboeTradeTimingIndicatorRaw());
    }

    /**
     * ‘1’ The trade was reported to Cboe ‘late’, ‘2’ The trade was reported to Cboe out of the Main Session, ‘3’ The trade was reported to Cboe late and out of the Main Session ‘-’ otherwise. NOTE: 2 and 3 are not valid values on the Trade Reporting Facility.
     *
     * @return the value as it was sent
     */
    public char cboeTradeTimingIndicatorRaw() {
        return (char) (buffer.getByte(offset + CBOE_TRADE_TIMING_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 1
     *
     * @return the value, or null when the protocol declares none for {@link #marketMechanismRaw()}
     */
    public MarketMechanism marketMechanism() {
        return MarketMechanism.get(marketMechanismRaw());
    }

    /**
     * MMT Level 1
     *
     * @return the value as it was sent
     */
    public char marketMechanismRaw() {
        return (char) (buffer.getByte(offset + MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 2
     *
     * @return the value, or null when the protocol declares none for {@link #tradingModeRaw()}
     */
    public TradingMode tradingMode() {
        return TradingMode.get(tradingModeRaw());
    }

    /**
     * MMT Level 2
     *
     * @return the value as it was sent
     */
    public char tradingModeRaw() {
        return (char) (buffer.getByte(offset + TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.1
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * MMT Level 3.1
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.2
     *
     * @return the value, or null when the protocol declares none for {@link #negotiatedTradeRaw()}
     */
    public NegotiatedTrade negotiatedTrade() {
        return NegotiatedTrade.get(negotiatedTradeRaw());
    }

    /**
     * MMT Level 3.2
     *
     * @return the value as it was sent
     */
    public char negotiatedTradeRaw() {
        return (char) (buffer.getByte(offset + NEGOTIATED_TRADE_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.3
     *
     * @return the value, or null when the protocol declares none for {@link #crossingTradeRaw()}
     */
    public CrossingTrade crossingTrade() {
        return CrossingTrade.get(crossingTradeRaw());
    }

    /**
     * MMT Level 3.3
     *
     * @return the value as it was sent
     */
    public char crossingTradeRaw() {
        return (char) (buffer.getByte(offset + CROSSING_TRADE_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.4
     *
     * @return the value, or null when the protocol declares none for {@link #modificationIndicatorRaw()}
     */
    public ModificationIndicator modificationIndicator() {
        return ModificationIndicator.get(modificationIndicatorRaw());
    }

    /**
     * MMT Level 3.4
     *
     * @return the value as it was sent
     */
    public char modificationIndicatorRaw() {
        return (char) (buffer.getByte(offset + MODIFICATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.5
     *
     * @return the value, or null when the protocol declares none for {@link #benchmarkReferencePriceIndicatorRaw()}
     */
    public BenchmarkReferencePriceIndicator benchmarkReferencePriceIndicator() {
        return BenchmarkReferencePriceIndicator.get(benchmarkReferencePriceIndicatorRaw());
    }

    /**
     * MMT Level 3.5
     *
     * @return the value as it was sent
     */
    public char benchmarkReferencePriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + BENCHMARK_REFERENCE_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.6
     *
     * @return the character
     */
    public char specialDividend() {
        return (char) (buffer.getByte(offset + SPECIAL_DIVIDEND_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.7
     *
     * @return the value, or null when the protocol declares none for {@link #offBookAutomatedIndicatorRaw()}
     */
    public OffBookAutomatedIndicator offBookAutomatedIndicator() {
        return OffBookAutomatedIndicator.get(offBookAutomatedIndicatorRaw());
    }

    /**
     * MMT Level 3.7
     *
     * @return the value as it was sent
     */
    public char offBookAutomatedIndicatorRaw() {
        return (char) (buffer.getByte(offset + OFF_BOOK_AUTOMATED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.8
     *
     * @return the value, or null when the protocol declares none for {@link #priceFormationDiscoveryProcessRaw()}
     */
    public PriceFormationDiscoveryProcess priceFormationDiscoveryProcess() {
        return PriceFormationDiscoveryProcess.get(priceFormationDiscoveryProcessRaw());
    }

    /**
     * MMT Level 3.8
     *
     * @return the value as it was sent
     */
    public char priceFormationDiscoveryProcessRaw() {
        return (char) (buffer.getByte(offset + PRICE_FORMATION_DISCOVERY_PROCESS_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.9
     *
     * @return the character
     */
    public char algorithmicIndicator() {
        return (char) (buffer.getByte(offset + ALGORITHMIC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 4.1
     *
     * @return the value, or null when the protocol declares none for {@link #publicationModeDeferralReasonRaw()}
     */
    public PublicationModeDeferralReason publicationModeDeferralReason() {
        return PublicationModeDeferralReason.get(publicationModeDeferralReasonRaw());
    }

    /**
     * MMT Level 4.1
     *
     * @return the value as it was sent
     */
    public char publicationModeDeferralReasonRaw() {
        return (char) (buffer.getByte(offset + PUBLICATION_MODE_DEFERRAL_REASON_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 4.2
     *
     * @return the value, or null when the protocol declares none for {@link #deferralOrEnrichementTypeRaw()}
     */
    public DeferralOrEnrichementType deferralOrEnrichementType() {
        return DeferralOrEnrichementType.get(deferralOrEnrichementTypeRaw());
    }

    /**
     * MMT Level 4.2
     *
     * @return the value as it was sent
     */
    public char deferralOrEnrichementTypeRaw() {
        return (char) (buffer.getByte(offset + DEFERRAL_OR_ENRICHEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 5
     *
     * @return the value, or null when the protocol declares none for {@link #duplicativeIndicatorRaw()}
     */
    public DuplicativeIndicator duplicativeIndicator() {
        return DuplicativeIndicator.get(duplicativeIndicatorRaw());
    }

    /**
     * MMT Level 5
     *
     * @return the value as it was sent
     */
    public char duplicativeIndicatorRaw() {
        return (char) (buffer.getByte(offset + DUPLICATIVE_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", sharesExtended=").append(Long.toUnsignedString(sharesExtended()));
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", priceLong=").append(Long.toUnsignedString(priceLong()));
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", tradeTimestamp=").append(tradeTimestamp());
        builder.append(", executionVenue=").append(executionVenue());
        builder.append(", currency=").append(currency());
        CboeTradeTimingIndicator cboeTradeTimingIndicator = cboeTradeTimingIndicator();
        if (cboeTradeTimingIndicator == null) {
            builder.append(", cboeTradeTimingIndicator=").append(cboeTradeTimingIndicatorRaw());
        }
        else {
            builder.append(", cboeTradeTimingIndicator=").append(cboeTradeTimingIndicator.name());
        }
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
        NegotiatedTrade negotiatedTrade = negotiatedTrade();
        if (negotiatedTrade == null) {
            builder.append(", negotiatedTrade=").append(negotiatedTradeRaw());
        }
        else {
            builder.append(", negotiatedTrade=").append(negotiatedTrade.name());
        }
        CrossingTrade crossingTrade = crossingTrade();
        if (crossingTrade == null) {
            builder.append(", crossingTrade=").append(crossingTradeRaw());
        }
        else {
            builder.append(", crossingTrade=").append(crossingTrade.name());
        }
        ModificationIndicator modificationIndicator = modificationIndicator();
        if (modificationIndicator == null) {
            builder.append(", modificationIndicator=").append(modificationIndicatorRaw());
        }
        else {
            builder.append(", modificationIndicator=").append(modificationIndicator.name());
        }
        BenchmarkReferencePriceIndicator benchmarkReferencePriceIndicator = benchmarkReferencePriceIndicator();
        if (benchmarkReferencePriceIndicator == null) {
            builder.append(", benchmarkReferencePriceIndicator=").append(benchmarkReferencePriceIndicatorRaw());
        }
        else {
            builder.append(", benchmarkReferencePriceIndicator=").append(benchmarkReferencePriceIndicator.name());
        }
        builder.append(", specialDividend=").append(specialDividend());
        OffBookAutomatedIndicator offBookAutomatedIndicator = offBookAutomatedIndicator();
        if (offBookAutomatedIndicator == null) {
            builder.append(", offBookAutomatedIndicator=").append(offBookAutomatedIndicatorRaw());
        }
        else {
            builder.append(", offBookAutomatedIndicator=").append(offBookAutomatedIndicator.name());
        }
        PriceFormationDiscoveryProcess priceFormationDiscoveryProcess = priceFormationDiscoveryProcess();
        if (priceFormationDiscoveryProcess == null) {
            builder.append(", priceFormationDiscoveryProcess=").append(priceFormationDiscoveryProcessRaw());
        }
        else {
            builder.append(", priceFormationDiscoveryProcess=").append(priceFormationDiscoveryProcess.name());
        }
        builder.append(", algorithmicIndicator=").append(algorithmicIndicator());
        PublicationModeDeferralReason publicationModeDeferralReason = publicationModeDeferralReason();
        if (publicationModeDeferralReason == null) {
            builder.append(", publicationModeDeferralReason=").append(publicationModeDeferralReasonRaw());
        }
        else {
            builder.append(", publicationModeDeferralReason=").append(publicationModeDeferralReason.name());
        }
        DeferralOrEnrichementType deferralOrEnrichementType = deferralOrEnrichementType();
        if (deferralOrEnrichementType == null) {
            builder.append(", deferralOrEnrichementType=").append(deferralOrEnrichementTypeRaw());
        }
        else {
            builder.append(", deferralOrEnrichementType=").append(deferralOrEnrichementType.name());
        }
        DuplicativeIndicator duplicativeIndicator = duplicativeIndicator();
        if (duplicativeIndicator == null) {
            builder.append(", duplicativeIndicator=").append(duplicativeIndicatorRaw());
        }
        else {
            builder.append(", duplicativeIndicator=").append(duplicativeIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
