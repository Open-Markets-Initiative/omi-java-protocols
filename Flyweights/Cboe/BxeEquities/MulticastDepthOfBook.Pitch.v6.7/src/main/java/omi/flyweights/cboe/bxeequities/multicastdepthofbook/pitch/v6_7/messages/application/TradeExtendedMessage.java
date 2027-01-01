package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.messages.application;

import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.BatsTradeTimingIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.BenchmarkIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.CrossingTrade;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.ExCumDividend;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.MarketMechanism;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.ModificationIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.NegotiatedTrade;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.OffBookAutomatedIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.PublicationMode;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.TradingMode;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.enums.TransactionCategory;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.types.Codec;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.types.Flyweight;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.types.Message;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_7.types.TextView;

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
    public static final int BYTE_LENGTH = 62;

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
     * Where {@link #batsTradeTimingIndicator()} starts, from the message's start.
     */
    public static final int BATS_TRADE_TIMING_INDICATOR_OFFSET = 51;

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
     * Where {@link #benchmarkIndicator()} starts, from the message's start.
     */
    public static final int BENCHMARK_INDICATOR_OFFSET = 58;

    /**
     * Where {@link #exCumDividend()} starts, from the message's start.
     */
    public static final int EX_CUM_DIVIDEND_OFFSET = 59;

    /**
     * Where {@link #publicationMode()} starts, from the message's start.
     */
    public static final int PUBLICATION_MODE_OFFSET = 60;

    /**
     * Where {@link #offBookAutomatedIndicator()} starts, from the message's start.
     */
    public static final int OFF_BOOK_AUTOMATED_INDICATOR_OFFSET = 61;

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
     * BATS Chi-X Europe generated identifier of this trade. This identifier is guaranteed to be unique for at least 7 calendar days.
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
     * The venue on which the trade executed, when applicable. This will contain the MIC representing the venue on which the trade occurred, where applicable. e.g. for BATS Chi-X Europe NT trades, this shall be BATE or CHIX as applicable. Where no MIC is applicable, this field will be blank. A special value of AUT can be used to identify OTC trades executed in an automated manner, until 25 September, 2015, at which time the value of AUT will be discontinued. Market Data consumers should utilise the relevant MMT flag instead.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionVenue() {
        return executionVenueView.wrap(buffer, offset + EXECUTION_VENUE_OFFSET);
    }

    /**
     * The venue on which the trade executed, when applicable. This will contain the MIC representing the venue on which the trade occurred, where applicable. e.g. for BATS Chi-X Europe NT trades, this shall be BATE or CHIX as applicable. Where no MIC is applicable, this field will be blank. A special value of AUT can be used to identify OTC trades executed in an automated manner, until 25 September, 2015, at which time the value of AUT will be discontinued. Market Data consumers should utilise the relevant MMT flag instead.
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
     * MMT Level n/a
     *
     * @return the value, or null when the protocol declares none for {@link #batsTradeTimingIndicatorRaw()}
     */
    public BatsTradeTimingIndicator batsTradeTimingIndicator() {
        return BatsTradeTimingIndicator.get(batsTradeTimingIndicatorRaw());
    }

    /**
     * MMT Level n/a
     *
     * @return the value as it was sent
     */
    public char batsTradeTimingIndicatorRaw() {
        return (char) (buffer.getByte(offset + BATS_TRADE_TIMING_INDICATOR_OFFSET) & 0xFF);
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
     * @return the value, or null when the protocol declares none for {@link #benchmarkIndicatorRaw()}
     */
    public BenchmarkIndicator benchmarkIndicator() {
        return BenchmarkIndicator.get(benchmarkIndicatorRaw());
    }

    /**
     * MMT Level 3.5
     *
     * @return the value as it was sent
     */
    public char benchmarkIndicatorRaw() {
        return (char) (buffer.getByte(offset + BENCHMARK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 3.6
     *
     * @return the value, or null when the protocol declares none for {@link #exCumDividendRaw()}
     */
    public ExCumDividend exCumDividend() {
        return ExCumDividend.get(exCumDividendRaw());
    }

    /**
     * MMT Level 3.6
     *
     * @return the value as it was sent
     */
    public char exCumDividendRaw() {
        return (char) (buffer.getByte(offset + EX_CUM_DIVIDEND_OFFSET) & 0xFF);
    }

    /**
     * MMT Level 4
     *
     * @return the value, or null when the protocol declares none for {@link #publicationModeRaw()}
     */
    public PublicationMode publicationMode() {
        return PublicationMode.get(publicationModeRaw());
    }

    /**
     * MMT Level 4
     *
     * @return the value as it was sent
     */
    public char publicationModeRaw() {
        return (char) (buffer.getByte(offset + PUBLICATION_MODE_OFFSET) & 0xFF);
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
        BatsTradeTimingIndicator batsTradeTimingIndicator = batsTradeTimingIndicator();
        if (batsTradeTimingIndicator == null) {
            builder.append(", batsTradeTimingIndicator=").append(batsTradeTimingIndicatorRaw());
        }
        else {
            builder.append(", batsTradeTimingIndicator=").append(batsTradeTimingIndicator.name());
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
        BenchmarkIndicator benchmarkIndicator = benchmarkIndicator();
        if (benchmarkIndicator == null) {
            builder.append(", benchmarkIndicator=").append(benchmarkIndicatorRaw());
        }
        else {
            builder.append(", benchmarkIndicator=").append(benchmarkIndicator.name());
        }
        ExCumDividend exCumDividend = exCumDividend();
        if (exCumDividend == null) {
            builder.append(", exCumDividend=").append(exCumDividendRaw());
        }
        else {
            builder.append(", exCumDividend=").append(exCumDividend.name());
        }
        PublicationMode publicationMode = publicationMode();
        if (publicationMode == null) {
            builder.append(", publicationMode=").append(publicationModeRaw());
        }
        else {
            builder.append(", publicationMode=").append(publicationMode.name());
        }
        OffBookAutomatedIndicator offBookAutomatedIndicator = offBookAutomatedIndicator();
        if (offBookAutomatedIndicator == null) {
            builder.append(", offBookAutomatedIndicator=").append(offBookAutomatedIndicatorRaw());
        }
        else {
            builder.append(", offBookAutomatedIndicator=").append(offBookAutomatedIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
