package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtAgencyCrossTradeIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtAlgorithmicIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtBenchmarkIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtContributiontoPrice;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtDuplicativeIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtMarketMechanism;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtModificationIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtNegotiationIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtOffBookAutomatedIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtPostTradeDeferral;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtPublicationMode;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtSpecialDividendIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtTradingMode;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.EfficientMmtTransactionCategory;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums.TradeType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.types.Message;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.types.TextView;

/**
 * Represents the ApaFullTradeInformationMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * APAFullTradeInformationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApaFullTradeInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Apa Full Trade Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 405;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 9;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 10;

    /**
     * Where {@link #tradingDateTime()} starts, from the message's start.
     */
    public static final int TRADING_DATE_TIME_OFFSET = 18;

    /**
     * Where {@link #publicationDateTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_TIME_OFFSET = 45;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 72;

    /**
     * Where {@link #mifidInstrumentIdTypeOptional()} starts, from the message's start.
     */
    public static final int MIFID_INSTRUMENT_ID_TYPE_OPTIONAL_OFFSET = 73;

    /**
     * Where {@link #mifidInstrumentIdOptional()} starts, from the message's start.
     */
    public static final int MIFID_INSTRUMENT_ID_OPTIONAL_OFFSET = 77;

    /**
     * Where {@link #mifidTransactionId()} starts, from the message's start.
     */
    public static final int MIFID_TRANSACTION_ID_OFFSET = 89;

    /**
     * Where {@link #mifidPriceOptional()} starts, from the message's start.
     */
    public static final int MIFID_PRICE_OPTIONAL_OFFSET = 141;

    /**
     * Where {@link #mifidQuantity()} starts, from the message's start.
     */
    public static final int MIFID_QUANTITY_OFFSET = 161;

    /**
     * Where {@link #mifidPriceNotation()} starts, from the message's start.
     */
    public static final int MIFID_PRICE_NOTATION_OFFSET = 181;

    /**
     * Where {@link #mifidCurrency()} starts, from the message's start.
     */
    public static final int MIFID_CURRENCY_OFFSET = 185;

    /**
     * Where {@link #mifidQtyInMsrmtUnitNotation()} starts, from the message's start.
     */
    public static final int MIFID_QTY_IN_MSRMT_UNIT_NOTATION_OFFSET = 188;

    /**
     * Where {@link #mifidQuantityMeasurementUnit()} starts, from the message's start.
     */
    public static final int MIFID_QUANTITY_MEASUREMENT_UNIT_OFFSET = 213;

    /**
     * Where {@link #mifidNotionalAmount()} starts, from the message's start.
     */
    public static final int MIFID_NOTIONAL_AMOUNT_OFFSET = 233;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 253;

    /**
     * Where {@link #mifidClearingFlag()} starts, from the message's start.
     */
    public static final int MIFID_CLEARING_FLAG_OFFSET = 256;

    /**
     * Where {@link #efficientMmtMarketMechanism()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_MARKET_MECHANISM_OFFSET = 261;

    /**
     * Where {@link #efficientMmtTradingMode()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_TRADING_MODE_OFFSET = 262;

    /**
     * Where {@link #efficientMmtTransactionCategory()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_TRANSACTION_CATEGORY_OFFSET = 263;

    /**
     * Where {@link #efficientMmtNegotiationIndicator()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_NEGOTIATION_INDICATOR_OFFSET = 264;

    /**
     * Where {@link #efficientMmtAgencyCrossTradeIndicator()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET = 265;

    /**
     * Where {@link #efficientMmtModificationIndicator()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_MODIFICATION_INDICATOR_OFFSET = 266;

    /**
     * Where {@link #efficientMmtBenchmarkIndicator()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_BENCHMARK_INDICATOR_OFFSET = 267;

    /**
     * Where {@link #efficientMmtSpecialDividendIndicator()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET = 268;

    /**
     * Where {@link #efficientMmtOffBookAutomatedIndicator()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_OFF_BOOK_AUTOMATED_INDICATOR_OFFSET = 269;

    /**
     * Where {@link #efficientMmtContributiontoPrice()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_CONTRIBUTIONTO_PRICE_OFFSET = 270;

    /**
     * Where {@link #efficientMmtAlgorithmicIndicator()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_ALGORITHMIC_INDICATOR_OFFSET = 271;

    /**
     * Where {@link #efficientMmtPublicationMode()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_PUBLICATION_MODE_OFFSET = 272;

    /**
     * Where {@link #efficientMmtPostTradeDeferral()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_POST_TRADE_DEFERRAL_OFFSET = 273;

    /**
     * Where {@link #efficientMmtDuplicativeIndicator()} starts, from the message's start.
     */
    public static final int EFFICIENT_MMT_DUPLICATIVE_INDICATOR_OFFSET = 274;

    /**
     * Where {@link #tradeReference()} starts, from the message's start.
     */
    public static final int TRADE_REFERENCE_OFFSET = 275;

    /**
     * Where {@link #originalReportTimestamp()} starts, from the message's start.
     */
    public static final int ORIGINAL_REPORT_TIMESTAMP_OFFSET = 305;

    /**
     * Where {@link #priceMultiplier()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_OFFSET = 313;

    /**
     * Where {@link #priceMultiplierDecimals()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_DECIMALS_OFFSET = 317;

    /**
     * Where {@link #venue()} starts, from the message's start.
     */
    public static final int VENUE_OFFSET = 318;

    /**
     * Where {@link #mifidEmissionAllowanceType()} starts, from the message's start.
     */
    public static final int MIFID_EMISSION_ALLOWANCE_TYPE_OFFSET = 329;

    /**
     * Where {@link #longTradeReference()} starts, from the message's start.
     */
    public static final int LONG_TRADE_REFERENCE_OFFSET = 333;

    /**
     * Where {@link #apaOrigin()} starts, from the message's start.
     */
    public static final int APA_ORIGIN_OFFSET = 385;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 389;

    private final TextView mifidInstrumentIdTypeOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mifidInstrumentIdOptionalView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView mifidTransactionIdView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView mifidPriceOptionalView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mifidQuantityView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mifidPriceNotationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mifidCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView mifidQtyInMsrmtUnitNotationView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView mifidQuantityMeasurementUnitView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mifidNotionalAmountView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView notionalCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView mifidClearingFlagView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView tradeReferenceView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView venueView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView mifidEmissionAllowanceTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView longTradeReferenceView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView apaOriginView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApaFullTradeInformationMessage() {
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
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * tradingDateTime
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingDateTime() {
        return Codec.getClock(buffer, offset + TRADING_DATE_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * publicationDateTime
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long publicationDateTime() {
        return Codec.getClock(buffer, offset + PUBLICATION_DATE_TIME_OFFSET, 27, "yyyy-oo-ddThh:ii:ss.ffffffZ");
    }

    /**
     * tradeType
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * tradeType
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * mifidInstrumentIdType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidInstrumentIdTypeOptional() {
        return mifidInstrumentIdTypeOptionalView.wrap(buffer, offset + MIFID_INSTRUMENT_ID_TYPE_OPTIONAL_OFFSET);
    }

    /**
     * mifidInstrumentIdType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidInstrumentIdTypeOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + MIFID_INSTRUMENT_ID_TYPE_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mifidInstrumentID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidInstrumentIdOptional() {
        return mifidInstrumentIdOptionalView.wrap(buffer, offset + MIFID_INSTRUMENT_ID_OPTIONAL_OFFSET);
    }

    /**
     * miFIDTransactionID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidTransactionId() {
        return mifidTransactionIdView.wrap(buffer, offset + MIFID_TRANSACTION_ID_OFFSET);
    }

    /**
     * mifidPrice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidPriceOptional() {
        return mifidPriceOptionalView.wrap(buffer, offset + MIFID_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * mifidQuantity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidQuantity() {
        return mifidQuantityView.wrap(buffer, offset + MIFID_QUANTITY_OFFSET);
    }

    /**
     * mifidPriceNotation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidPriceNotation() {
        return mifidPriceNotationView.wrap(buffer, offset + MIFID_PRICE_NOTATION_OFFSET);
    }

    /**
     * mifidPriceNotation
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidPriceNotationRaw() {
        return (Codec.getIntBE(buffer, offset + MIFID_PRICE_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mifidCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidCurrency() {
        return mifidCurrencyView.wrap(buffer, offset + MIFID_CURRENCY_OFFSET);
    }

    /**
     * mifidCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MIFID_CURRENCY_OFFSET);
    }

    /**
     * miFIDQtyinMsrmtUnitNotation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidQtyInMsrmtUnitNotation() {
        return mifidQtyInMsrmtUnitNotationView.wrap(buffer, offset + MIFID_QTY_IN_MSRMT_UNIT_NOTATION_OFFSET);
    }

    /**
     * mifidQuantityMeasurementUnit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidQuantityMeasurementUnit() {
        return mifidQuantityMeasurementUnitView.wrap(buffer, offset + MIFID_QUANTITY_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * miFIDNotionalAmount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidNotionalAmount() {
        return mifidNotionalAmountView.wrap(buffer, offset + MIFID_NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * notionalCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notionalCurrency() {
        return notionalCurrencyView.wrap(buffer, offset + NOTIONAL_CURRENCY_OFFSET);
    }

    /**
     * notionalCurrency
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
     * miFIDClearingFlag
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidClearingFlag() {
        return mifidClearingFlagView.wrap(buffer, offset + MIFID_CLEARING_FLAG_OFFSET);
    }

    /**
     * miFIDClearingFlag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidClearingFlagRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MIFID_CLEARING_FLAG_OFFSET);
    }

    /**
     * efficientMMTMarketMechanism
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtMarketMechanismRaw()}
     */
    public EfficientMmtMarketMechanism efficientMmtMarketMechanism() {
        return EfficientMmtMarketMechanism.get(efficientMmtMarketMechanismRaw());
    }

    /**
     * efficientMMTMarketMechanism
     *
     * @return the value as it was sent
     */
    public short efficientMmtMarketMechanismRaw() {
        return (short) (buffer.getByte(offset + EFFICIENT_MMT_MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTTradingMode
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtTradingModeRaw()}
     */
    public EfficientMmtTradingMode efficientMmtTradingMode() {
        return EfficientMmtTradingMode.get(efficientMmtTradingModeRaw());
    }

    /**
     * efficientMMTTradingMode
     *
     * @return the value as it was sent
     */
    public char efficientMmtTradingModeRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTTransactionCategory
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtTransactionCategoryRaw()}
     */
    public EfficientMmtTransactionCategory efficientMmtTransactionCategory() {
        return EfficientMmtTransactionCategory.get(efficientMmtTransactionCategoryRaw());
    }

    /**
     * efficientMMTTransactionCategory
     *
     * @return the value as it was sent
     */
    public char efficientMmtTransactionCategoryRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTNegotiationIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtNegotiationIndicatorRaw()}
     */
    public EfficientMmtNegotiationIndicator efficientMmtNegotiationIndicator() {
        return EfficientMmtNegotiationIndicator.get(efficientMmtNegotiationIndicatorRaw());
    }

    /**
     * efficientMMTNegotiationIndicator
     *
     * @return the value as it was sent
     */
    public char efficientMmtNegotiationIndicatorRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_NEGOTIATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTAgencyCrossTradeIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtAgencyCrossTradeIndicatorRaw()}
     */
    public EfficientMmtAgencyCrossTradeIndicator efficientMmtAgencyCrossTradeIndicator() {
        return EfficientMmtAgencyCrossTradeIndicator.get(efficientMmtAgencyCrossTradeIndicatorRaw());
    }

    /**
     * efficientMMTAgencyCrossTradeIndicator
     *
     * @return the value as it was sent
     */
    public char efficientMmtAgencyCrossTradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTModificationIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtModificationIndicatorRaw()}
     */
    public EfficientMmtModificationIndicator efficientMmtModificationIndicator() {
        return EfficientMmtModificationIndicator.get(efficientMmtModificationIndicatorRaw());
    }

    /**
     * efficientMMTModificationIndicator
     *
     * @return the value as it was sent
     */
    public char efficientMmtModificationIndicatorRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_MODIFICATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTBenchmarkIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtBenchmarkIndicatorRaw()}
     */
    public EfficientMmtBenchmarkIndicator efficientMmtBenchmarkIndicator() {
        return EfficientMmtBenchmarkIndicator.get(efficientMmtBenchmarkIndicatorRaw());
    }

    /**
     * efficientMMTBenchmarkIndicator
     *
     * @return the value as it was sent
     */
    public char efficientMmtBenchmarkIndicatorRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_BENCHMARK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTSpecialDividendIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtSpecialDividendIndicatorRaw()}
     */
    public EfficientMmtSpecialDividendIndicator efficientMmtSpecialDividendIndicator() {
        return EfficientMmtSpecialDividendIndicator.get(efficientMmtSpecialDividendIndicatorRaw());
    }

    /**
     * efficientMMTSpecialDividendIndicator
     *
     * @return the value as it was sent
     */
    public char efficientMmtSpecialDividendIndicatorRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTOffBookAutomatedIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtOffBookAutomatedIndicatorRaw()}
     */
    public EfficientMmtOffBookAutomatedIndicator efficientMmtOffBookAutomatedIndicator() {
        return EfficientMmtOffBookAutomatedIndicator.get(efficientMmtOffBookAutomatedIndicatorRaw());
    }

    /**
     * efficientMMTOffBookAutomatedIndicator
     *
     * @return the value as it was sent
     */
    public char efficientMmtOffBookAutomatedIndicatorRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_OFF_BOOK_AUTOMATED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTContributiontoPrice
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtContributiontoPriceRaw()}
     */
    public EfficientMmtContributiontoPrice efficientMmtContributiontoPrice() {
        return EfficientMmtContributiontoPrice.get(efficientMmtContributiontoPriceRaw());
    }

    /**
     * efficientMMTContributiontoPrice
     *
     * @return the value as it was sent
     */
    public char efficientMmtContributiontoPriceRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_CONTRIBUTIONTO_PRICE_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTAlgorithmicIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtAlgorithmicIndicatorRaw()}
     */
    public EfficientMmtAlgorithmicIndicator efficientMmtAlgorithmicIndicator() {
        return EfficientMmtAlgorithmicIndicator.get(efficientMmtAlgorithmicIndicatorRaw());
    }

    /**
     * efficientMMTAlgorithmicIndicator
     *
     * @return the value as it was sent
     */
    public char efficientMmtAlgorithmicIndicatorRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_ALGORITHMIC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTPublicationMode
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtPublicationModeRaw()}
     */
    public EfficientMmtPublicationMode efficientMmtPublicationMode() {
        return EfficientMmtPublicationMode.get(efficientMmtPublicationModeRaw());
    }

    /**
     * efficientMMTPublicationMode
     *
     * @return the value as it was sent
     */
    public char efficientMmtPublicationModeRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_PUBLICATION_MODE_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTPostTradeDeferral
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtPostTradeDeferralRaw()}
     */
    public EfficientMmtPostTradeDeferral efficientMmtPostTradeDeferral() {
        return EfficientMmtPostTradeDeferral.get(efficientMmtPostTradeDeferralRaw());
    }

    /**
     * efficientMMTPostTradeDeferral
     *
     * @return the value as it was sent
     */
    public char efficientMmtPostTradeDeferralRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_POST_TRADE_DEFERRAL_OFFSET) & 0xFF);
    }

    /**
     * efficientMMTDuplicativeIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #efficientMmtDuplicativeIndicatorRaw()}
     */
    public EfficientMmtDuplicativeIndicator efficientMmtDuplicativeIndicator() {
        return EfficientMmtDuplicativeIndicator.get(efficientMmtDuplicativeIndicatorRaw());
    }

    /**
     * efficientMMTDuplicativeIndicator
     *
     * @return the value as it was sent
     */
    public char efficientMmtDuplicativeIndicatorRaw() {
        return (char) (buffer.getByte(offset + EFFICIENT_MMT_DUPLICATIVE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * tradeReference
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReference() {
        return tradeReferenceView.wrap(buffer, offset + TRADE_REFERENCE_OFFSET);
    }

    /**
     * originalReportTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long originalReportTimestamp() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_REPORT_TIMESTAMP_OFFSET);
    }

    /**
     * priceMultiplier
     *
     * @return the value
     */
    public long priceMultiplier() {
        return Codec.getIntLE(buffer, offset + PRICE_MULTIPLIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * priceMultiplierDecimals
     *
     * @return the value
     */
    public short priceMultiplierDecimals() {
        return (short) (buffer.getByte(offset + PRICE_MULTIPLIER_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * venue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venue() {
        return venueView.wrap(buffer, offset + VENUE_OFFSET);
    }

    /**
     * miFIDEmissionAllowanceType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidEmissionAllowanceType() {
        return mifidEmissionAllowanceTypeView.wrap(buffer, offset + MIFID_EMISSION_ALLOWANCE_TYPE_OFFSET);
    }

    /**
     * miFIDEmissionAllowanceType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidEmissionAllowanceTypeRaw() {
        return (Codec.getIntBE(buffer, offset + MIFID_EMISSION_ALLOWANCE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * longTradeReference
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longTradeReference() {
        return longTradeReferenceView.wrap(buffer, offset + LONG_TRADE_REFERENCE_OFFSET);
    }

    /**
     * aPAOrigin
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView apaOrigin() {
        return apaOriginView.wrap(buffer, offset + APA_ORIGIN_OFFSET);
    }

    /**
     * aPAOrigin
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long apaOriginRaw() {
        return (Codec.getIntBE(buffer, offset + APA_ORIGIN_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * tradeUniqueIdentifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeUniqueIdentifier() {
        return tradeUniqueIdentifierView.wrap(buffer, offset + TRADE_UNIQUE_IDENTIFIER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventTime=").append(eventTime());
        builder.append(", tradingDateTime=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_TIME_OFFSET, 27);
        builder.append(", publicationDateTime=");
        Codec.appendText(builder, buffer, offset + PUBLICATION_DATE_TIME_OFFSET, 27);
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", mifidInstrumentIdTypeOptional=").append(mifidInstrumentIdTypeOptional());
        builder.append(", mifidInstrumentIdOptional=").append(mifidInstrumentIdOptional());
        builder.append(", mifidTransactionId=").append(mifidTransactionId());
        builder.append(", mifidPriceOptional=").append(mifidPriceOptional());
        builder.append(", mifidQuantity=").append(mifidQuantity());
        builder.append(", mifidPriceNotation=").append(mifidPriceNotation());
        builder.append(", mifidCurrency=").append(mifidCurrency());
        builder.append(", mifidQtyInMsrmtUnitNotation=").append(mifidQtyInMsrmtUnitNotation());
        builder.append(", mifidQuantityMeasurementUnit=").append(mifidQuantityMeasurementUnit());
        builder.append(", mifidNotionalAmount=").append(mifidNotionalAmount());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", mifidClearingFlag=").append(mifidClearingFlag());
        EfficientMmtMarketMechanism efficientMmtMarketMechanism = efficientMmtMarketMechanism();
        if (efficientMmtMarketMechanism == null) {
            builder.append(", efficientMmtMarketMechanism=").append(efficientMmtMarketMechanismRaw());
        }
        else {
            builder.append(", efficientMmtMarketMechanism=").append(efficientMmtMarketMechanism.name());
        }
        EfficientMmtTradingMode efficientMmtTradingMode = efficientMmtTradingMode();
        if (efficientMmtTradingMode == null) {
            builder.append(", efficientMmtTradingMode=").append(efficientMmtTradingModeRaw());
        }
        else {
            builder.append(", efficientMmtTradingMode=").append(efficientMmtTradingMode.name());
        }
        EfficientMmtTransactionCategory efficientMmtTransactionCategory = efficientMmtTransactionCategory();
        if (efficientMmtTransactionCategory == null) {
            builder.append(", efficientMmtTransactionCategory=").append(efficientMmtTransactionCategoryRaw());
        }
        else {
            builder.append(", efficientMmtTransactionCategory=").append(efficientMmtTransactionCategory.name());
        }
        EfficientMmtNegotiationIndicator efficientMmtNegotiationIndicator = efficientMmtNegotiationIndicator();
        if (efficientMmtNegotiationIndicator == null) {
            builder.append(", efficientMmtNegotiationIndicator=").append(efficientMmtNegotiationIndicatorRaw());
        }
        else {
            builder.append(", efficientMmtNegotiationIndicator=").append(efficientMmtNegotiationIndicator.name());
        }
        EfficientMmtAgencyCrossTradeIndicator efficientMmtAgencyCrossTradeIndicator = efficientMmtAgencyCrossTradeIndicator();
        if (efficientMmtAgencyCrossTradeIndicator == null) {
            builder.append(", efficientMmtAgencyCrossTradeIndicator=").append(efficientMmtAgencyCrossTradeIndicatorRaw());
        }
        else {
            builder.append(", efficientMmtAgencyCrossTradeIndicator=").append(efficientMmtAgencyCrossTradeIndicator.name());
        }
        EfficientMmtModificationIndicator efficientMmtModificationIndicator = efficientMmtModificationIndicator();
        if (efficientMmtModificationIndicator == null) {
            builder.append(", efficientMmtModificationIndicator=").append(efficientMmtModificationIndicatorRaw());
        }
        else {
            builder.append(", efficientMmtModificationIndicator=").append(efficientMmtModificationIndicator.name());
        }
        EfficientMmtBenchmarkIndicator efficientMmtBenchmarkIndicator = efficientMmtBenchmarkIndicator();
        if (efficientMmtBenchmarkIndicator == null) {
            builder.append(", efficientMmtBenchmarkIndicator=").append(efficientMmtBenchmarkIndicatorRaw());
        }
        else {
            builder.append(", efficientMmtBenchmarkIndicator=").append(efficientMmtBenchmarkIndicator.name());
        }
        EfficientMmtSpecialDividendIndicator efficientMmtSpecialDividendIndicator = efficientMmtSpecialDividendIndicator();
        if (efficientMmtSpecialDividendIndicator == null) {
            builder.append(", efficientMmtSpecialDividendIndicator=").append(efficientMmtSpecialDividendIndicatorRaw());
        }
        else {
            builder.append(", efficientMmtSpecialDividendIndicator=").append(efficientMmtSpecialDividendIndicator.name());
        }
        EfficientMmtOffBookAutomatedIndicator efficientMmtOffBookAutomatedIndicator = efficientMmtOffBookAutomatedIndicator();
        if (efficientMmtOffBookAutomatedIndicator == null) {
            builder.append(", efficientMmtOffBookAutomatedIndicator=").append(efficientMmtOffBookAutomatedIndicatorRaw());
        }
        else {
            builder.append(", efficientMmtOffBookAutomatedIndicator=").append(efficientMmtOffBookAutomatedIndicator.name());
        }
        EfficientMmtContributiontoPrice efficientMmtContributiontoPrice = efficientMmtContributiontoPrice();
        if (efficientMmtContributiontoPrice == null) {
            builder.append(", efficientMmtContributiontoPrice=").append(efficientMmtContributiontoPriceRaw());
        }
        else {
            builder.append(", efficientMmtContributiontoPrice=").append(efficientMmtContributiontoPrice.name());
        }
        EfficientMmtAlgorithmicIndicator efficientMmtAlgorithmicIndicator = efficientMmtAlgorithmicIndicator();
        if (efficientMmtAlgorithmicIndicator == null) {
            builder.append(", efficientMmtAlgorithmicIndicator=").append(efficientMmtAlgorithmicIndicatorRaw());
        }
        else {
            builder.append(", efficientMmtAlgorithmicIndicator=").append(efficientMmtAlgorithmicIndicator.name());
        }
        EfficientMmtPublicationMode efficientMmtPublicationMode = efficientMmtPublicationMode();
        if (efficientMmtPublicationMode == null) {
            builder.append(", efficientMmtPublicationMode=").append(efficientMmtPublicationModeRaw());
        }
        else {
            builder.append(", efficientMmtPublicationMode=").append(efficientMmtPublicationMode.name());
        }
        EfficientMmtPostTradeDeferral efficientMmtPostTradeDeferral = efficientMmtPostTradeDeferral();
        if (efficientMmtPostTradeDeferral == null) {
            builder.append(", efficientMmtPostTradeDeferral=").append(efficientMmtPostTradeDeferralRaw());
        }
        else {
            builder.append(", efficientMmtPostTradeDeferral=").append(efficientMmtPostTradeDeferral.name());
        }
        EfficientMmtDuplicativeIndicator efficientMmtDuplicativeIndicator = efficientMmtDuplicativeIndicator();
        if (efficientMmtDuplicativeIndicator == null) {
            builder.append(", efficientMmtDuplicativeIndicator=").append(efficientMmtDuplicativeIndicatorRaw());
        }
        else {
            builder.append(", efficientMmtDuplicativeIndicator=").append(efficientMmtDuplicativeIndicator.name());
        }
        builder.append(", tradeReference=").append(tradeReference());
        builder.append(", originalReportTimestamp=").append(originalReportTimestamp());
        builder.append(", priceMultiplier=").append(priceMultiplier());
        builder.append(", priceMultiplierDecimals=").append(priceMultiplierDecimals());
        builder.append(", venue=").append(venue());
        builder.append(", mifidEmissionAllowanceType=").append(mifidEmissionAllowanceType());
        builder.append(", longTradeReference=").append(longTradeReference());
        builder.append(", apaOrigin=").append(apaOrigin());
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
