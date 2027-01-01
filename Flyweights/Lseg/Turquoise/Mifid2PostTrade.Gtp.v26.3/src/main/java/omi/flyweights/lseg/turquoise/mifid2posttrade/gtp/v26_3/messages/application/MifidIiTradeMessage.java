package omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.messages.application;

import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.AgencyCrossIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.AlgorithmicIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.AuctionType;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.DeferralEnrichmentType;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.DuplicativeIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.MarketMechanism;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.ModificationIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.NegotiationIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.OffBookAutomatedIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.PostTradeDeferralReason;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.PriceFormationIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.ReferencePriceIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.SourceVenue;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.SpecialDividendIndicator;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.TradeQualifier;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.TradeType;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.TradingMode;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums.TransactionCategory;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.types.Codec;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.types.Flyweight;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.types.Message;
import omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.types.TextView;

/**
 * Represents the MifidIiTradeMessage message from the Mifid2PostTrade protocol.
 *
 * <p>
 * Sent to represent different types of MiFID compliant trades published by markets
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MifidIiTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mifid Ii Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 289;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 8;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 10;

    /**
     * Where {@link #transactionIdentificationCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_IDENTIFICATION_CODE_OFFSET = 18;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 70;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 71;

    /**
     * Where {@link #miFidPrice()} starts, from the message's start.
     */
    public static final int MI_FID_PRICE_OFFSET = 72;

    /**
     * Where {@link #miFidQuantity()} starts, from the message's start.
     */
    public static final int MI_FID_QUANTITY_OFFSET = 92;

    /**
     * Where {@link #tradingDateAndTime()} starts, from the message's start.
     */
    public static final int TRADING_DATE_AND_TIME_OFFSET = 112;

    /**
     * Where {@link #instrumentIdentificationCodeType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET = 142;

    /**
     * Where {@link #instrumentIdentificationCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_OFFSET = 146;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 158;

    /**
     * Where {@link #priceMajorCurrency()} starts, from the message's start.
     */
    public static final int PRICE_MAJOR_CURRENCY_OFFSET = 162;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 165;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 185;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 188;

    /**
     * Where {@link #publicationDateAndTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_AND_TIME_OFFSET = 192;

    /**
     * Where {@link #ptRefPriceWaiverFlag()} starts, from the message's start.
     */
    public static final int PT_REF_PRICE_WAIVER_FLAG_OFFSET = 222;

    /**
     * Where {@link #tradingSystem()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_OFFSET = 226;

    /**
     * Where {@link #marketClosingPriceFlag()} starts, from the message's start.
     */
    public static final int MARKET_CLOSING_PRICE_FLAG_OFFSET = 230;

    /**
     * Where {@link #ptAlgoTrade()} starts, from the message's start.
     */
    public static final int PT_ALGO_TRADE_OFFSET = 234;

    /**
     * Where {@link #ptCancellationFlag()} starts, from the message's start.
     */
    public static final int PT_CANCELLATION_FLAG_OFFSET = 238;

    /**
     * Where {@link #ptAmendmentFlag()} starts, from the message's start.
     */
    public static final int PT_AMENDMENT_FLAG_OFFSET = 242;

    /**
     * Where {@link #tradeQualifier()} starts, from the message's start.
     */
    public static final int TRADE_QUALIFIER_OFFSET = 274;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 275;

    /**
     * Where {@link #tradingMode()} starts, from the message's start.
     */
    public static final int TRADING_MODE_OFFSET = 276;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 277;

    /**
     * Where {@link #negotiationIndicator()} starts, from the message's start.
     */
    public static final int NEGOTIATION_INDICATOR_OFFSET = 278;

    /**
     * Where {@link #agencyCrossIndicator()} starts, from the message's start.
     */
    public static final int AGENCY_CROSS_INDICATOR_OFFSET = 279;

    /**
     * Where {@link #modificationIndicator()} starts, from the message's start.
     */
    public static final int MODIFICATION_INDICATOR_OFFSET = 280;

    /**
     * Where {@link #referencePriceIndicator()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_INDICATOR_OFFSET = 281;

    /**
     * Where {@link #specialDividendIndicator()} starts, from the message's start.
     */
    public static final int SPECIAL_DIVIDEND_INDICATOR_OFFSET = 282;

    /**
     * Where {@link #offBookAutomatedIndicator()} starts, from the message's start.
     */
    public static final int OFF_BOOK_AUTOMATED_INDICATOR_OFFSET = 283;

    /**
     * Where {@link #priceFormationIndicator()} starts, from the message's start.
     */
    public static final int PRICE_FORMATION_INDICATOR_OFFSET = 284;

    /**
     * Where {@link #algorithmicIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_INDICATOR_OFFSET = 285;

    /**
     * Where {@link #postTradeDeferralReason()} starts, from the message's start.
     */
    public static final int POST_TRADE_DEFERRAL_REASON_OFFSET = 286;

    /**
     * Where {@link #deferralEnrichmentType()} starts, from the message's start.
     */
    public static final int DEFERRAL_ENRICHMENT_TYPE_OFFSET = 287;

    /**
     * Where {@link #duplicativeIndicator()} starts, from the message's start.
     */
    public static final int DUPLICATIVE_INDICATOR_OFFSET = 288;

    private final TextView transactionIdentificationCodeView = new TextView(52, (byte) ' ', false, true);

    private final TextView miFidPriceView = new TextView(20, (byte) ' ', false, true);

    private final TextView miFidQuantityView = new TextView(20, (byte) ' ', false, true);

    private final TextView instrumentIdentificationCodeTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentIdentificationCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceMajorCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView notionalAmountView = new TextView(20, (byte) ' ', false, true);

    private final TextView notionalCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptRefPriceWaiverFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradingSystemView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketClosingPriceFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptAlgoTradeView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptCancellationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptAmendmentFlagView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MifidIiTradeMessage() {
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
     * Venue from which market data is received for the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * GTP Instrument identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * A unique trade identifier. The value will be right aligned.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionIdentificationCode() {
        return transactionIdentificationCodeView.wrap(buffer, offset + TRANSACTION_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * Trade Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Trade Type
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Not Applicable to Turquoise
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Not Applicable to Turquoise
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * MiFID compliant Price field populated using executed price.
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
     * Date and time when the transaction was executed/agreed upon.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingDateAndTime() {
        return Codec.getClock(buffer, offset + TRADING_DATE_AND_TIME_OFFSET, 30, "yyyy-oo-ddThh:ii:ss.fffffffffZ");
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
     * Major currency in which the price is expressed (applicable if the price is expressed as monetary value).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceMajorCurrency() {
        return priceMajorCurrencyView.wrap(buffer, offset + PRICE_MAJOR_CURRENCY_OFFSET);
    }

    /**
     * Major currency in which the price is expressed (applicable if the price is expressed as monetary value).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceMajorCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PRICE_MAJOR_CURRENCY_OFFSET);
    }

    /**
     * Notional value relevant to the security.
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
     * Identification of the venue where the transaction was executed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfExecution() {
        return venueOfExecutionView.wrap(buffer, offset + VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Identification of the venue where the transaction was executed.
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
        return Codec.getClock(buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET, 30, "yyyy-oo-ddThh:ii:ss.fffffffffZ");
    }

    /**
     * PT Ref Price Waiver Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptRefPriceWaiverFlag() {
        return ptRefPriceWaiverFlagView.wrap(buffer, offset + PT_REF_PRICE_WAIVER_FLAG_OFFSET);
    }

    /**
     * PT Ref Price Waiver Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptRefPriceWaiverFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PT_REF_PRICE_WAIVER_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Type of trading system where the transaction was executed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystem() {
        return tradingSystemView.wrap(buffer, offset + TRADING_SYSTEM_OFFSET);
    }

    /**
     * Type of trading system where the transaction was executed.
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
     * PT Algo Trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptAlgoTrade() {
        return ptAlgoTradeView.wrap(buffer, offset + PT_ALGO_TRADE_OFFSET);
    }

    /**
     * PT Algo Trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptAlgoTradeRaw() {
        return (Codec.getIntBE(buffer, offset + PT_ALGO_TRADE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * PT Cancellation Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptCancellationFlag() {
        return ptCancellationFlagView.wrap(buffer, offset + PT_CANCELLATION_FLAG_OFFSET);
    }

    /**
     * PT Cancellation Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptCancellationFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PT_CANCELLATION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * PT Amendment Flag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptAmendmentFlag() {
        return ptAmendmentFlagView.wrap(buffer, offset + PT_AMENDMENT_FLAG_OFFSET);
    }

    /**
     * PT Amendment Flag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptAmendmentFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PT_AMENDMENT_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trade Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #tradeQualifierRaw()}
     */
    public TradeQualifier tradeQualifier() {
        return TradeQualifier.get(tradeQualifierRaw());
    }

    /**
     * Trade Qualifier
     *
     * @return the value as it was sent
     */
    public char tradeQualifierRaw() {
        return (char) (buffer.getByte(offset + TRADE_QUALIFIER_OFFSET) & 0xFF);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", transactionIdentificationCode=").append(transactionIdentificationCode());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", miFidPrice=").append(miFidPrice());
        builder.append(", miFidQuantity=").append(miFidQuantity());
        builder.append(", tradingDateAndTime=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_AND_TIME_OFFSET, 30);
        builder.append(", instrumentIdentificationCodeType=").append(instrumentIdentificationCodeType());
        builder.append(", instrumentIdentificationCode=").append(instrumentIdentificationCode());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", priceMajorCurrency=").append(priceMajorCurrency());
        builder.append(", notionalAmount=").append(notionalAmount());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", venueOfExecution=").append(venueOfExecution());
        builder.append(", publicationDateAndTime=");
        Codec.appendText(builder, buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET, 30);
        builder.append(", ptRefPriceWaiverFlag=").append(ptRefPriceWaiverFlag());
        builder.append(", tradingSystem=").append(tradingSystem());
        builder.append(", marketClosingPriceFlag=").append(marketClosingPriceFlag());
        builder.append(", ptAlgoTrade=").append(ptAlgoTrade());
        builder.append(", ptCancellationFlag=").append(ptCancellationFlag());
        builder.append(", ptAmendmentFlag=").append(ptAmendmentFlag());
        TradeQualifier tradeQualifier = tradeQualifier();
        if (tradeQualifier == null) {
            builder.append(", tradeQualifier=").append(tradeQualifierRaw());
        }
        else {
            builder.append(", tradeQualifier=").append(tradeQualifier.name());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
