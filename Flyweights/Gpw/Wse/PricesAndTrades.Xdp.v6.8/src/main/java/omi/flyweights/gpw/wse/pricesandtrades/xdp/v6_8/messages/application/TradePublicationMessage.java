package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.messages.application;

import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Message;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.TextView;

/**
 * Represents the TradePublicationMessage message from the PricesAndTrades protocol.
 *
 * <p>
 * A trade publication message is sent by the reporting system whenever a trade is reported
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradePublicationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Publication Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 284;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 12;

    /**
     * Where {@link #instrumentIdCodeType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_CODE_TYPE_OFFSET = 16;

    /**
     * Where {@link #priceMultiplier()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_OFFSET = 20;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 24;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 28;

    /**
     * Where {@link #tradingDateTime()} starts, from the message's start.
     */
    public static final int TRADING_DATE_TIME_OFFSET = 30;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 57;

    /**
     * Where {@link #instrumentIdCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_CODE_OFFSET = 60;

    /**
     * Where {@link #publicationDateTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_TIME_OFFSET = 72;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 99;

    /**
     * Where {@link #tcsTradeId()} starts, from the message's start.
     */
    public static final int TCS_TRADE_ID_OFFSET = 102;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 118;

    /**
     * Where {@link #transactionToBeCleared()} starts, from the message's start.
     */
    public static final int TRANSACTION_TO_BE_CLEARED_OFFSET = 123;

    /**
     * Where {@link #mmtBenchmarkIndicator()} starts, from the message's start.
     */
    public static final int MMT_BENCHMARK_INDICATOR_OFFSET = 127;

    /**
     * Where {@link #mmtContributionToPrice()} starts, from the message's start.
     */
    public static final int MMT_CONTRIBUTION_TO_PRICE_OFFSET = 131;

    /**
     * Where {@link #multiplierScaleCode()} starts, from the message's start.
     */
    public static final int MULTIPLIER_SCALE_CODE_OFFSET = 135;

    /**
     * Where {@link #tradedPrice()} starts, from the message's start.
     */
    public static final int TRADED_PRICE_OFFSET = 136;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 156;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 176;

    /**
     * Where {@link #transactionIdCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_CODE_OFFSET = 196;

    /**
     * Where {@link #mmtMarketMechanism()} starts, from the message's start.
     */
    public static final int MMT_MARKET_MECHANISM_OFFSET = 248;

    /**
     * Where {@link #mmtTradingMode()} starts, from the message's start.
     */
    public static final int MMT_TRADING_MODE_OFFSET = 249;

    /**
     * Where {@link #mmtSpecialDividendIndicator()} starts, from the message's start.
     */
    public static final int MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET = 250;

    /**
     * Where {@link #mmtNegotiationIndicator()} starts, from the message's start.
     */
    public static final int MMT_NEGOTIATION_INDICATOR_OFFSET = 254;

    /**
     * Where {@link #mmtAgencyCrossIndicator()} starts, from the message's start.
     */
    public static final int MMT_AGENCY_CROSS_INDICATOR_OFFSET = 258;

    /**
     * Where {@link #mmtTransactionCategory()} starts, from the message's start.
     */
    public static final int MMT_TRANSACTION_CATEGORY_OFFSET = 262;

    /**
     * Where {@link #mmtModificationIndicator()} starts, from the message's start.
     */
    public static final int MMT_MODIFICATION_INDICATOR_OFFSET = 266;

    /**
     * Where {@link #mmtDuplicativeIndicator()} starts, from the message's start.
     */
    public static final int MMT_DUPLICATIVE_INDICATOR_OFFSET = 270;

    /**
     * Where {@link #mmtPublicationMode()} starts, from the message's start.
     */
    public static final int MMT_PUBLICATION_MODE_OFFSET = 274;

    /**
     * Where {@link #mmtAlgorithmicIndicator()} starts, from the message's start.
     */
    public static final int MMT_ALGORITHMIC_INDICATOR_OFFSET = 278;

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentIdCodeTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView instrumentIdCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView notionalCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView tcsTradeIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView transactionToBeClearedView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtBenchmarkIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtContributionToPriceView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradedPriceView = new TextView(20, (byte) ' ', false, true);

    private final TextView quantityView = new TextView(20, (byte) ' ', false, true);

    private final TextView notionalAmountView = new TextView(20, (byte) ' ', false, true);

    private final TextView transactionIdCodeView = new TextView(52, (byte) ' ', false, true);

    private final TextView mmtSpecialDividendIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtNegotiationIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtAgencyCrossIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtTransactionCategoryView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtModificationIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtDuplicativeIndicatorView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtPublicationModeView = new TextView(4, (byte) ' ', false, true);

    private final TextView mmtAlgorithmicIndicatorView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradePublicationMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the Trade generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * Code type used to identify the financial instrument Always equal to 'ISIN'
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdCodeType() {
        return instrumentIdCodeTypeView.wrap(buffer, offset + INSTRUMENT_ID_CODE_TYPE_OFFSET);
    }

    /**
     * Code type used to identify the financial instrument Always equal to 'ISIN'
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentIdCodeTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_ID_CODE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Number of units of the financial instrument that are contained a trading lot (to be calculated with the MultiplierScaleCode)
     *
     * @return the value
     */
    public long priceMultiplier() {
        return Codec.getIntBE(buffer, offset + PRICE_MULTIPLIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Date and time when the transaction was executed
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingDateTime() {
        return Codec.getClock(buffer, offset + TRADING_DATE_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * Currency in which the price is expressed as defined by ISO 4217 (applicable if the price is expressed as monetary value)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCurrency() {
        return priceCurrencyView.wrap(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Currency in which the price is expressed as defined by ISO 4217 (applicable if the price is expressed as monetary value)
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
     * ISIN code used to identify the financial instrument, as defined in ISO 6166
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdCode() {
        return instrumentIdCodeView.wrap(buffer, offset + INSTRUMENT_ID_CODE_OFFSET);
    }

    /**
     * Date and time when the transaction was published by a trading venue
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long publicationDateTime() {
        return Codec.getClock(buffer, offset + PUBLICATION_DATE_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * Currency in which the notional is denominated as defined by ISO 4217
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * Currency in which the notional is denominated as defined by ISO 4217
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
     * Unique reference of the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tcsTradeId() {
        return tcsTradeIdView.wrap(buffer, offset + TCS_TRADE_ID_OFFSET);
    }

    /**
     * Indication as to whether the price is expressed in monetary value, in percentage or in yield
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * Indication as to whether the price is expressed in monetary value, in percentage or in yield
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
     * Code to identify whether the transaction will be cleared
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionToBeCleared() {
        return transactionToBeClearedView.wrap(buffer, offset + TRANSACTION_TO_BE_CLEARED_OFFSET);
    }

    /**
     * Code to identify whether the transaction will be cleared
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long transactionToBeClearedRaw() {
        return (Codec.getIntBE(buffer, offset + TRANSACTION_TO_BE_CLEARED_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Defines the benchmark indicator or the reference price indicator following MMT level 3.5
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtBenchmarkIndicator() {
        return mmtBenchmarkIndicatorView.wrap(buffer, offset + MMT_BENCHMARK_INDICATOR_OFFSET);
    }

    /**
     * Defines the benchmark indicator or the reference price indicator following MMT level 3.5
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtBenchmarkIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_BENCHMARK_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Defines the contribution to price or the price discovery process following MMT level 3.8
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtContributionToPrice() {
        return mmtContributionToPriceView.wrap(buffer, offset + MMT_CONTRIBUTION_TO_PRICE_OFFSET);
    }

    /**
     * Defines the contribution to price or the price discovery process following MMT level 3.8
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtContributionToPriceRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_CONTRIBUTION_TO_PRICE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * To be combined with PriceMultiplier
     *
     * @return the value
     */
    public short multiplierScaleCode() {
        return (short) (buffer.getByte(offset + MULTIPLIER_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Traded price of the transaction excluding, where applicable, commission and accrued interest
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradedPrice() {
        return tradedPriceView.wrap(buffer, offset + TRADED_PRICE_OFFSET);
    }

    /**
     * Number of units of the financial instrument, or the number of derivative contracts in the transaction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantity() {
        return quantityView.wrap(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Nominal amount or notional amount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalAmount() {
        return notionalAmountView.wrap(buffer, offset + NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * Alphanumerical code assigned by trading venue used in any subsequent reference to the specific trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionIdCode() {
        return transactionIdCodeView.wrap(buffer, offset + TRANSACTION_ID_CODE_OFFSET);
    }

    /**
     * Defines the market mechanism following MMT level 1
     *
     * @return the character
     */
    public char mmtMarketMechanism() {
        return (char) (buffer.getByte(offset + MMT_MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * Defines the trading Mode mechanism following MMT level 2 Possible values: - '1': Undefined Auction (not used) - 'O': Scheduled Opening Auction - 'K': Scheduled Closing Auction - 'I': Scheduled Intraday Auction (not used) - 'U': Unscheduled Auction - '2': Continuous Trading - '3': At Market Close Trading - '4': Out of Main Session Trading (not used) - '5': Trade Reporting (On Exchange) - '6': Trade Reporting (Off Exchange) - '7': Trade Reporting (Systematic Internaliser) (not used)
     *
     * @return the character
     */
    public char mmtTradingMode() {
        return (char) (buffer.getByte(offset + MMT_TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * Defines the special dividend indicator following MMT level 3.6
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtSpecialDividendIndicator() {
        return mmtSpecialDividendIndicatorView.wrap(buffer, offset + MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET);
    }

    /**
     * Defines the special dividend indicator following MMT level 3.6
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtSpecialDividendIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Defines the negotiation indicator or pre-trade transparency waiver following MMT level 3.2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtNegotiationIndicator() {
        return mmtNegotiationIndicatorView.wrap(buffer, offset + MMT_NEGOTIATION_INDICATOR_OFFSET);
    }

    /**
     * Defines the negotiation indicator or pre-trade transparency waiver following MMT level 3.2
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtNegotiationIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_NEGOTIATION_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Transactions where an investment firm has brought together clients' orders with the purchase and the sale conducted as one transaction and involving the same volume and price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtAgencyCrossIndicator() {
        return mmtAgencyCrossIndicatorView.wrap(buffer, offset + MMT_AGENCY_CROSS_INDICATOR_OFFSET);
    }

    /**
     * Transactions where an investment firm has brought together clients' orders with the purchase and the sale conducted as one transaction and involving the same volume and price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtAgencyCrossIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_AGENCY_CROSS_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Defines the transaction category following MMT level 3.1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtTransactionCategory() {
        return mmtTransactionCategoryView.wrap(buffer, offset + MMT_TRANSACTION_CATEGORY_OFFSET);
    }

    /**
     * Defines the transaction category following MMT level 3.1
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtTransactionCategoryRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_TRANSACTION_CATEGORY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Defines the modification indicator following MMT level 3.4
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtModificationIndicator() {
        return mmtModificationIndicatorView.wrap(buffer, offset + MMT_MODIFICATION_INDICATOR_OFFSET);
    }

    /**
     * Defines the modification indicator following MMT level 3.4
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtModificationIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_MODIFICATION_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Defines the duplicative indicator following MMT level 5
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtDuplicativeIndicator() {
        return mmtDuplicativeIndicatorView.wrap(buffer, offset + MMT_DUPLICATIVE_INDICATOR_OFFSET);
    }

    /**
     * Defines the duplicative indicator following MMT level 5
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtDuplicativeIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_DUPLICATIVE_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Defines the publication mode or post- trade deferral reason following MMT level 4.1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtPublicationMode() {
        return mmtPublicationModeView.wrap(buffer, offset + MMT_PUBLICATION_MODE_OFFSET);
    }

    /**
     * Defines the publication mode or post- trade deferral reason following MMT level 4.1
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtPublicationModeRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_PUBLICATION_MODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Defines the algorithmic indicator following MMT level 3.9
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtAlgorithmicIndicator() {
        return mmtAlgorithmicIndicatorView.wrap(buffer, offset + MMT_ALGORITHMIC_INDICATOR_OFFSET);
    }

    /**
     * Defines the algorithmic indicator following MMT level 3.9
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtAlgorithmicIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_ALGORITHMIC_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", venueOfExecution=").append(venueOfExecution());
        builder.append(", instrumentIdCodeType=").append(instrumentIdCodeType());
        builder.append(", priceMultiplier=").append(priceMultiplier());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", tradingDateTime=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_TIME_OFFSET, 27);
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", instrumentIdCode=").append(instrumentIdCode());
        builder.append(", publicationDateTime=");
        Codec.appendText(builder, buffer, offset + PUBLICATION_DATE_TIME_OFFSET, 27);
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", tcsTradeId=").append(tcsTradeId());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", transactionToBeCleared=").append(transactionToBeCleared());
        builder.append(", mmtBenchmarkIndicator=").append(mmtBenchmarkIndicator());
        builder.append(", mmtContributionToPrice=").append(mmtContributionToPrice());
        builder.append(", multiplierScaleCode=").append(multiplierScaleCode());
        builder.append(", tradedPrice=").append(tradedPrice());
        builder.append(", quantity=").append(quantity());
        builder.append(", notionalAmount=").append(notionalAmount());
        builder.append(", transactionIdCode=").append(transactionIdCode());
        builder.append(", mmtMarketMechanism=").append(mmtMarketMechanism());
        builder.append(", mmtTradingMode=").append(mmtTradingMode());
        builder.append(", mmtSpecialDividendIndicator=").append(mmtSpecialDividendIndicator());
        builder.append(", mmtNegotiationIndicator=").append(mmtNegotiationIndicator());
        builder.append(", mmtAgencyCrossIndicator=").append(mmtAgencyCrossIndicator());
        builder.append(", mmtTransactionCategory=").append(mmtTransactionCategory());
        builder.append(", mmtModificationIndicator=").append(mmtModificationIndicator());
        builder.append(", mmtDuplicativeIndicator=").append(mmtDuplicativeIndicator());
        builder.append(", mmtPublicationMode=").append(mmtPublicationMode());
        builder.append(", mmtAlgorithmicIndicator=").append(mmtAlgorithmicIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
