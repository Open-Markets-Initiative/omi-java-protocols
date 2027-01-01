package omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.messages.application;

import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.AgencyCrossIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.AlgorithmicIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.AuctionType;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.DeferralEnrichmentType;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.DuplicativeIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.MarketMechanism;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.MifidTradeType;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.ModificationIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.NegotiationIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.OffBookAutomatedIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.PostTradeDeferralReason;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.PriceFormationIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.ReferencePriceIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.SpecialDividendIndicator;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.TradeQualifier;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.TradingMode;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums.TransactionCategory;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.types.Codec;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.types.Flyweight;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.types.Message;
import omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.types.TextView;

/**
 * Represents the MifidIiTradeMessage message from the Mifid2PostTradeRecovery protocol.
 *
 * <p>
 * Sent to represent different types of MiFID compliant trades published by markets.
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
     * Where {@link #mifidTradeType()} starts, from the message's start.
     */
    public static final int MIFID_TRADE_TYPE_OFFSET = 70;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 71;

    /**
     * Where {@link #mifidPrice()} starts, from the message's start.
     */
    public static final int MIFID_PRICE_OFFSET = 72;

    /**
     * Where {@link #mifidQuantity()} starts, from the message's start.
     */
    public static final int MIFID_QUANTITY_OFFSET = 92;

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

    private final TextView mifidPriceView = new TextView(20, (byte) ' ', false, true);

    private final TextView mifidQuantityView = new TextView(20, (byte) ' ', false, true);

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
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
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
     * Type of the trade.
     *
     * @return the value, or null when the protocol declares none for {@link #mifidTradeTypeRaw()}
     */
    public MifidTradeType mifidTradeType() {
        return MifidTradeType.get(mifidTradeTypeRaw());
    }

    /**
     * Type of the trade.
     *
     * @return the value as it was sent
     */
    public short mifidTradeTypeRaw() {
        return (short) (buffer.getByte(offset + MIFID_TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The value in this field is only relevant when Trade Type is 1.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * The value in this field is only relevant when Trade Type is 1.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * MiFID compliant Price field populated using either Price or Percentage. {DECIMAL-18/13} in case the price is expressed as monetary value. {DECIMAL-11/10} in case the price is expressed as percentage.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidPrice() {
        return mifidPriceView.wrap(buffer, offset + MIFID_PRICE_OFFSET);
    }

    /**
     * Number of units of the financial instrument. {DECIMAL-18/17} Will be set to default value (20 spaces) if the traded security is a bond.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidQuantity() {
        return mifidQuantityView.wrap(buffer, offset + MIFID_QUANTITY_OFFSET);
    }

    /**
     * Date and time when the transaction was executed/agreed upon. If a trade is cancelled or amended, this field will contain the Trading Date and Time of the original trade.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingDateAndTime() {
        return Codec.getClock(buffer, offset + TRADING_DATE_AND_TIME_OFFSET, 30, "yyyy-oo-ddThh:ii:ss.fffffffffZ");
    }

    /**
     * Only relevant for non-equity instruments. Empty for equity and equity-like instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCodeType() {
        return instrumentIdentificationCodeTypeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_TYPE_OFFSET);
    }

    /**
     * Only relevant for non-equity instruments. Empty for equity and equity-like instruments.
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
     * Indicates if the price is expressed in monetary value or in percentage. Only relevant for non-equity instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * Indicates if the price is expressed in monetary value or in percentage. Only relevant for non-equity instruments.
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
     * Major currency in which the price is expressed (applicable if the price is expressed as monetary value). Currency Code as per ISO 4217.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceMajorCurrency() {
        return priceMajorCurrencyView.wrap(buffer, offset + PRICE_MAJOR_CURRENCY_OFFSET);
    }

    /**
     * Major currency in which the price is expressed (applicable if the price is expressed as monetary value). Currency Code as per ISO 4217.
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
     * Notional value relevant to the security. {DECIMAL-18/5} Only relevant for non-equity instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalAmount() {
        return notionalAmountView.wrap(buffer, offset + NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * Major Currency in which the notional amount is denominated. Only relevant for non-equity instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * Major Currency in which the notional amount is denominated. Only relevant for non-equity instruments.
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
     * Not Applicable to LSE.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptRefPriceWaiverFlag() {
        return ptRefPriceWaiverFlagView.wrap(buffer, offset + PT_REF_PRICE_WAIVER_FLAG_OFFSET);
    }

    /**
     * Not Applicable to LSE.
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
     * Not Applicable to LSE
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystem() {
        return tradingSystemView.wrap(buffer, offset + TRADING_SYSTEM_OFFSET);
    }

    /**
     * Not Applicable to LSE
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
     * Market closing price flag.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketClosingPriceFlag() {
        return marketClosingPriceFlagView.wrap(buffer, offset + MARKET_CLOSING_PRICE_FLAG_OFFSET);
    }

    /**
     * Market closing price flag.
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
     * Algorithmic trade flag.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptAlgoTrade() {
        return ptAlgoTradeView.wrap(buffer, offset + PT_ALGO_TRADE_OFFSET);
    }

    /**
     * Algorithmic trade flag.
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
     * Trade cancellation flag.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptCancellationFlag() {
        return ptCancellationFlagView.wrap(buffer, offset + PT_CANCELLATION_FLAG_OFFSET);
    }

    /**
     * Trade cancellation flag.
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
     * Trade amendment flag.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptAmendmentFlag() {
        return ptAmendmentFlagView.wrap(buffer, offset + PT_AMENDMENT_FLAG_OFFSET);
    }

    /**
     * Trade amendment flag.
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
     * Qualifier of the trade.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeQualifierRaw()}
     */
    public TradeQualifier tradeQualifier() {
        return TradeQualifier.get(tradeQualifierRaw());
    }

    /**
     * Qualifier of the trade.
     *
     * @return the value as it was sent
     */
    public char tradeQualifierRaw() {
        return (char) (buffer.getByte(offset + TRADE_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Market mechanism the trade was executed under.
     *
     * @return the value, or null when the protocol declares none for {@link #marketMechanismRaw()}
     */
    public MarketMechanism marketMechanism() {
        return MarketMechanism.get(marketMechanismRaw());
    }

    /**
     * Market mechanism the trade was executed under.
     *
     * @return the value as it was sent
     */
    public char marketMechanismRaw() {
        return (char) (buffer.getByte(offset + MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * Trading mode the trade was executed under.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingModeRaw()}
     */
    public TradingMode tradingMode() {
        return TradingMode.get(tradingModeRaw());
    }

    /**
     * Trading mode the trade was executed under.
     *
     * @return the value as it was sent
     */
    public char tradingModeRaw() {
        return (char) (buffer.getByte(offset + TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * Category of the transaction.
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * Category of the transaction.
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade was negotiated.
     *
     * @return the value, or null when the protocol declares none for {@link #negotiationIndicatorRaw()}
     */
    public NegotiationIndicator negotiationIndicator() {
        return NegotiationIndicator.get(negotiationIndicatorRaw());
    }

    /**
     * Indicates whether the trade was negotiated.
     *
     * @return the value as it was sent
     */
    public char negotiationIndicatorRaw() {
        return (char) (buffer.getByte(offset + NEGOTIATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade was an agency cross.
     *
     * @return the value, or null when the protocol declares none for {@link #agencyCrossIndicatorRaw()}
     */
    public AgencyCrossIndicator agencyCrossIndicator() {
        return AgencyCrossIndicator.get(agencyCrossIndicatorRaw());
    }

    /**
     * Indicates whether the trade was an agency cross.
     *
     * @return the value as it was sent
     */
    public char agencyCrossIndicatorRaw() {
        return (char) (buffer.getByte(offset + AGENCY_CROSS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the report cancels or amends a previous report.
     *
     * @return the value, or null when the protocol declares none for {@link #modificationIndicatorRaw()}
     */
    public ModificationIndicator modificationIndicator() {
        return ModificationIndicator.get(modificationIndicatorRaw());
    }

    /**
     * Indicates whether the report cancels or amends a previous report.
     *
     * @return the value as it was sent
     */
    public char modificationIndicatorRaw() {
        return (char) (buffer.getByte(offset + MODIFICATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade was a reference price trade.
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceIndicatorRaw()}
     */
    public ReferencePriceIndicator referencePriceIndicator() {
        return ReferencePriceIndicator.get(referencePriceIndicatorRaw());
    }

    /**
     * Indicates whether the trade was a reference price trade.
     *
     * @return the value as it was sent
     */
    public char referencePriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade was a special dividend trade.
     *
     * @return the value, or null when the protocol declares none for {@link #specialDividendIndicatorRaw()}
     */
    public SpecialDividendIndicator specialDividendIndicator() {
        return SpecialDividendIndicator.get(specialDividendIndicatorRaw());
    }

    /**
     * Indicates whether the trade was a special dividend trade.
     *
     * @return the value as it was sent
     */
    public char specialDividendIndicatorRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_DIVIDEND_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the off book trade was automated.
     *
     * @return the value, or null when the protocol declares none for {@link #offBookAutomatedIndicatorRaw()}
     */
    public OffBookAutomatedIndicator offBookAutomatedIndicator() {
        return OffBookAutomatedIndicator.get(offBookAutomatedIndicatorRaw());
    }

    /**
     * Indicates whether the off book trade was automated.
     *
     * @return the value as it was sent
     */
    public char offBookAutomatedIndicatorRaw() {
        return (char) (buffer.getByte(offset + OFF_BOOK_AUTOMATED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the price was formed.
     *
     * @return the value, or null when the protocol declares none for {@link #priceFormationIndicatorRaw()}
     */
    public PriceFormationIndicator priceFormationIndicator() {
        return PriceFormationIndicator.get(priceFormationIndicatorRaw());
    }

    /**
     * Indicates how the price was formed.
     *
     * @return the value as it was sent
     */
    public char priceFormationIndicatorRaw() {
        return (char) (buffer.getByte(offset + PRICE_FORMATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade was algorithmic.
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicIndicatorRaw()}
     */
    public AlgorithmicIndicator algorithmicIndicator() {
        return AlgorithmicIndicator.get(algorithmicIndicatorRaw());
    }

    /**
     * Indicates whether the trade was algorithmic.
     *
     * @return the value as it was sent
     */
    public char algorithmicIndicatorRaw() {
        return (char) (buffer.getByte(offset + ALGORITHMIC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reason publication of the trade was deferred.
     *
     * @return the value, or null when the protocol declares none for {@link #postTradeDeferralReasonRaw()}
     */
    public PostTradeDeferralReason postTradeDeferralReason() {
        return PostTradeDeferralReason.get(postTradeDeferralReasonRaw());
    }

    /**
     * Reason publication of the trade was deferred.
     *
     * @return the value as it was sent
     */
    public char postTradeDeferralReasonRaw() {
        return (char) (buffer.getByte(offset + POST_TRADE_DEFERRAL_REASON_OFFSET) & 0xFF);
    }

    /**
     * Type of deferral or enrichment applied.
     *
     * @return the value, or null when the protocol declares none for {@link #deferralEnrichmentTypeRaw()}
     */
    public DeferralEnrichmentType deferralEnrichmentType() {
        return DeferralEnrichmentType.get(deferralEnrichmentTypeRaw());
    }

    /**
     * Type of deferral or enrichment applied.
     *
     * @return the value as it was sent
     */
    public char deferralEnrichmentTypeRaw() {
        return (char) (buffer.getByte(offset + DEFERRAL_ENRICHMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade report is duplicative.
     *
     * @return the value, or null when the protocol declares none for {@link #duplicativeIndicatorRaw()}
     */
    public DuplicativeIndicator duplicativeIndicator() {
        return DuplicativeIndicator.get(duplicativeIndicatorRaw());
    }

    /**
     * Indicates whether the trade report is duplicative.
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
        MifidTradeType mifidTradeType = mifidTradeType();
        if (mifidTradeType == null) {
            builder.append(", mifidTradeType=").append(mifidTradeTypeRaw());
        }
        else {
            builder.append(", mifidTradeType=").append(mifidTradeType.name());
        }
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", mifidPrice=").append(mifidPrice());
        builder.append(", mifidQuantity=").append(mifidQuantity());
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
