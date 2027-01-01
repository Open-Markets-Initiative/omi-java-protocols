package omi.flyweights.euronext.optiq.streampro.sbe.v6_70.messages.application;

import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.BlockTradeCode;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.EffectiveDateIndicator;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.Emm;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.MessagePriceNotation;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.MmtMarketMechanism;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.MmtOffBookAutomatedIndicator;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.MmtTradingMode;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.TradeType;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.TransactionType;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.enums.TransparencyIndicator;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.groups.CommercialFullTradeInfoGroupEntry;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.groups.CommercialFullTradeInfoGroupList;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.types.Codec;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.types.DecodeException;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.types.Flyweight;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.types.Message;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_70.types.TextView;

/**
 * Represents the FullTradeInformationMessage message from the StreamPro protocol.
 *
 * <p>
 * FullTradeInformationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FullTradeInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Full Trade Information Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 454;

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
     * Where {@link #symbolIndexOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OPTIONAL_OFFSET = 18;

    /**
     * Where {@link #tradingDateTime()} starts, from the message's start.
     */
    public static final int TRADING_DATE_TIME_OFFSET = 22;

    /**
     * Where {@link #publicationDateTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_TIME_OFFSET = 49;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 76;

    /**
     * Where {@link #mifidInstrumentIdType()} starts, from the message's start.
     */
    public static final int MIFID_INSTRUMENT_ID_TYPE_OFFSET = 77;

    /**
     * Where {@link #mifidInstrumentId()} starts, from the message's start.
     */
    public static final int MIFID_INSTRUMENT_ID_OFFSET = 81;

    /**
     * Where {@link #mifidExecutionId()} starts, from the message's start.
     */
    public static final int MIFID_EXECUTION_ID_OFFSET = 93;

    /**
     * Where {@link #mifidPrice()} starts, from the message's start.
     */
    public static final int MIFID_PRICE_OFFSET = 145;

    /**
     * Where {@link #mifidQuantity()} starts, from the message's start.
     */
    public static final int MIFID_QUANTITY_OFFSET = 165;

    /**
     * Where {@link #mifidPriceNotation()} starts, from the message's start.
     */
    public static final int MIFID_PRICE_NOTATION_OFFSET = 185;

    /**
     * Where {@link #mifidCurrency()} starts, from the message's start.
     */
    public static final int MIFID_CURRENCY_OFFSET = 189;

    /**
     * Where {@link #miFidQtyinMsrmtUnitNotation()} starts, from the message's start.
     */
    public static final int MI_FID_QTYIN_MSRMT_UNIT_NOTATION_OFFSET = 192;

    /**
     * Where {@link #mifidQuantityMeasurementUnit()} starts, from the message's start.
     */
    public static final int MIFID_QUANTITY_MEASUREMENT_UNIT_OFFSET = 217;

    /**
     * Where {@link #miFidNotionalAmount()} starts, from the message's start.
     */
    public static final int MI_FID_NOTIONAL_AMOUNT_OFFSET = 237;

    /**
     * Where {@link #notionalCurrency()} starts, from the message's start.
     */
    public static final int NOTIONAL_CURRENCY_OFFSET = 257;

    /**
     * Where {@link #miFidClearingFlag()} starts, from the message's start.
     */
    public static final int MI_FID_CLEARING_FLAG_OFFSET = 260;

    /**
     * Where {@link #mmtMarketMechanism()} starts, from the message's start.
     */
    public static final int MMT_MARKET_MECHANISM_OFFSET = 265;

    /**
     * Where {@link #mmtTradingMode()} starts, from the message's start.
     */
    public static final int MMT_TRADING_MODE_OFFSET = 266;

    /**
     * Where {@link #mmtTransactionCategory()} starts, from the message's start.
     */
    public static final int MMT_TRANSACTION_CATEGORY_OFFSET = 267;

    /**
     * Where {@link #mmtNegotiationIndicator()} starts, from the message's start.
     */
    public static final int MMT_NEGOTIATION_INDICATOR_OFFSET = 271;

    /**
     * Where {@link #mmtAgencyCrossTradeIndicator()} starts, from the message's start.
     */
    public static final int MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET = 275;

    /**
     * Where {@link #mmtModificationIndicator()} starts, from the message's start.
     */
    public static final int MMT_MODIFICATION_INDICATOR_OFFSET = 279;

    /**
     * Where {@link #mmtBenchmarkIndicator()} starts, from the message's start.
     */
    public static final int MMT_BENCHMARK_INDICATOR_OFFSET = 283;

    /**
     * Where {@link #mmtSpecialDividendIndicator()} starts, from the message's start.
     */
    public static final int MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET = 287;

    /**
     * Where {@link #mmtOffBookAutomatedIndicator()} starts, from the message's start.
     */
    public static final int MMT_OFF_BOOK_AUTOMATED_INDICATOR_OFFSET = 291;

    /**
     * Where {@link #mmtContributiontoPrice()} starts, from the message's start.
     */
    public static final int MMT_CONTRIBUTIONTO_PRICE_OFFSET = 292;

    /**
     * Where {@link #mmtAlgorithmicIndicator()} starts, from the message's start.
     */
    public static final int MMT_ALGORITHMIC_INDICATOR_OFFSET = 296;

    /**
     * Where {@link #mmtPublicationMode()} starts, from the message's start.
     */
    public static final int MMT_PUBLICATION_MODE_OFFSET = 300;

    /**
     * Where {@link #mmtPostTradeDeferral()} starts, from the message's start.
     */
    public static final int MMT_POST_TRADE_DEFERRAL_OFFSET = 304;

    /**
     * Where {@link #mmtDuplicativeIndicator()} starts, from the message's start.
     */
    public static final int MMT_DUPLICATIVE_INDICATOR_OFFSET = 308;

    /**
     * Where {@link #tradeQualifier()} starts, from the message's start.
     */
    public static final int TRADE_QUALIFIER_OFFSET = 312;

    /**
     * Where {@link #transactionType()} starts, from the message's start.
     */
    public static final int TRANSACTION_TYPE_OFFSET = 313;

    /**
     * Where {@link #effectiveDateIndicator()} starts, from the message's start.
     */
    public static final int EFFECTIVE_DATE_INDICATOR_OFFSET = 314;

    /**
     * Where {@link #blockTradeCode()} starts, from the message's start.
     */
    public static final int BLOCK_TRADE_CODE_OFFSET = 315;

    /**
     * Where {@link #tradeReference()} starts, from the message's start.
     */
    public static final int TRADE_REFERENCE_OFFSET = 316;

    /**
     * Where {@link #originalReportTimestamp()} starts, from the message's start.
     */
    public static final int ORIGINAL_REPORT_TIMESTAMP_OFFSET = 346;

    /**
     * Where {@link #transparencyIndicator()} starts, from the message's start.
     */
    public static final int TRANSPARENCY_INDICATOR_OFFSET = 354;

    /**
     * Where {@link #currencyCoefficient()} starts, from the message's start.
     */
    public static final int CURRENCY_COEFFICIENT_OFFSET = 355;

    /**
     * Where {@link #priceMultiplier()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_OFFSET = 359;

    /**
     * Where {@link #priceMultiplierDecimals()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_DECIMALS_OFFSET = 363;

    /**
     * Where {@link #venue()} starts, from the message's start.
     */
    public static final int VENUE_OFFSET = 364;

    /**
     * Where {@link #startTimeVwap()} starts, from the message's start.
     */
    public static final int START_TIME_VWAP_OFFSET = 375;

    /**
     * Where {@link #endTimeVwap()} starts, from the message's start.
     */
    public static final int END_TIME_VWAP_OFFSET = 379;

    /**
     * Where {@link #miFidEmissionAllowanceType()} starts, from the message's start.
     */
    public static final int MI_FID_EMISSION_ALLOWANCE_TYPE_OFFSET = 383;

    /**
     * Where {@link #marketOfReferenceMic()} starts, from the message's start.
     */
    public static final int MARKET_OF_REFERENCE_MIC_OFFSET = 387;

    /**
     * Where {@link #evaluatedPrice()} starts, from the message's start.
     */
    public static final int EVALUATED_PRICE_OFFSET = 391;

    /**
     * Where {@link #messagePriceNotation()} starts, from the message's start.
     */
    public static final int MESSAGE_PRICE_NOTATION_OFFSET = 399;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 400;

    /**
     * Where {@link #repoSettlementDate()} starts, from the message's start.
     */
    public static final int REPO_SETTLEMENT_DATE_OFFSET = 402;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 404;

    /**
     * Where {@link #missingPrice()} starts, from the message's start.
     */
    public static final int MISSING_PRICE_OFFSET = 420;

    /**
     * Where {@link #mmtPreTradeTransparencyWaiverRelatedtoSizeandScale()} starts, from the message's start.
     */
    public static final int MMT_PRE_TRADE_TRANSPARENCY_WAIVER_RELATEDTO_SIZEAND_SCALE_OFFSET = 424;

    /**
     * Where {@link #mmtPortfolioTransactionIndicator()} starts, from the message's start.
     */
    public static final int MMT_PORTFOLIO_TRANSACTION_INDICATOR_OFFSET = 428;

    /**
     * Where {@link #mmtContingentTransactionIndicator()} starts, from the message's start.
     */
    public static final int MMT_CONTINGENT_TRANSACTION_INDICATOR_OFFSET = 432;

    /**
     * Where {@link #mmtPublicationModeIlliquid()} starts, from the message's start.
     */
    public static final int MMT_PUBLICATION_MODE_ILLIQUID_OFFSET = 436;

    /**
     * Where {@link #mmtPublicationModeSizeSpecific()} starts, from the message's start.
     */
    public static final int MMT_PUBLICATION_MODE_SIZE_SPECIFIC_OFFSET = 440;

    /**
     * Where {@link #venueofPublication()} starts, from the message's start.
     */
    public static final int VENUEOF_PUBLICATION_OFFSET = 444;

    /**
     * Where {@link #postTradeDeferralFlags()} starts, from the message's start.
     */
    public static final int POST_TRADE_DEFERRAL_FLAGS_OFFSET = 448;

    /**
     * Where {@link #commercialFullTradeInfoGroupsBlockLengthUint()} starts, from the message's start.
     */
    public static final int COMMERCIAL_FULL_TRADE_INFO_GROUPS_BLOCK_LENGTH_UINT_OFFSET = 452;

    /**
     * Where {@link #commercialFullTradeInfoGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int COMMERCIAL_FULL_TRADE_INFO_GROUPS_NUM_IN_GROUP_OFFSET = 453;

    /**
     * Where {@link #commercialFullTradeInfoGroup()} starts, from the message's start.
     */
    public static final int COMMERCIAL_FULL_TRADE_INFO_GROUP_OFFSET = 454;

    private final TextView mifidInstrumentIdTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mifidInstrumentIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView mifidExecutionIdView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView mifidPriceView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mifidQuantityView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mifidPriceNotationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mifidCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView miFidQtyinMsrmtUnitNotationView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView mifidQuantityMeasurementUnitView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView miFidNotionalAmountView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView notionalCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView miFidClearingFlagView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView mmtTransactionCategoryView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtNegotiationIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtAgencyCrossTradeIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtModificationIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtBenchmarkIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtSpecialDividendIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtContributiontoPriceView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtAlgorithmicIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtPublicationModeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtPostTradeDeferralView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtDuplicativeIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView tradeReferenceView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView venueView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView miFidEmissionAllowanceTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketOfReferenceMicView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView missingPriceView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtPreTradeTransparencyWaiverRelatedtoSizeandScaleView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtPortfolioTransactionIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtContingentTransactionIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtPublicationModeIlliquidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtPublicationModeSizeSpecificView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView venueofPublicationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView postTradeDeferralFlagsView = new TextView(4, (byte) '\u0000', false, true);

    private final CommercialFullTradeInfoGroupList commercialFullTradeInfoGroupList = new CommercialFullTradeInfoGroupList();

    private int commercialFullTradeInfoGroupStart;

    private int commercialFullTradeInfoGroupCount;

    private int commercialFullTradeInfoGroupStride;

    private int commercialFullTradeInfoGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FullTradeInformationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = COMMERCIAL_FULL_TRADE_INFO_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = commercialFullTradeInfoGroupsNumInGroup();
        stride = commercialFullTradeInfoGroupsBlockLengthUint();
        if (stride < CommercialFullTradeInfoGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Full Trade Information Message states its Commercial Full Trade Info Group entries are " + stride + " bytes, fewer than the " + CommercialFullTradeInfoGroupEntry.BYTE_LENGTH + " this library reads");
        }
        commercialFullTradeInfoGroupStart = (int) at;
        commercialFullTradeInfoGroupCount = (int) count;
        commercialFullTradeInfoGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        commercialFullTradeInfoGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndexOptional() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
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
    public TextView mifidInstrumentIdType() {
        return mifidInstrumentIdTypeView.wrap(buffer, offset + MIFID_INSTRUMENT_ID_TYPE_OFFSET);
    }

    /**
     * mifidInstrumentIdType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidInstrumentIdTypeRaw() {
        return (Codec.getIntBE(buffer, offset + MIFID_INSTRUMENT_ID_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mifidInstrumentID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidInstrumentId() {
        return mifidInstrumentIdView.wrap(buffer, offset + MIFID_INSTRUMENT_ID_OFFSET);
    }

    /**
     * mifidExecutionID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidExecutionId() {
        return mifidExecutionIdView.wrap(buffer, offset + MIFID_EXECUTION_ID_OFFSET);
    }

    /**
     * mifidPrice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidPrice() {
        return mifidPriceView.wrap(buffer, offset + MIFID_PRICE_OFFSET);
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
    public TextView miFidQtyinMsrmtUnitNotation() {
        return miFidQtyinMsrmtUnitNotationView.wrap(buffer, offset + MI_FID_QTYIN_MSRMT_UNIT_NOTATION_OFFSET);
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
    public TextView miFidNotionalAmount() {
        return miFidNotionalAmountView.wrap(buffer, offset + MI_FID_NOTIONAL_AMOUNT_OFFSET);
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
    public TextView miFidClearingFlag() {
        return miFidClearingFlagView.wrap(buffer, offset + MI_FID_CLEARING_FLAG_OFFSET);
    }

    /**
     * miFIDClearingFlag
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long miFidClearingFlagRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MI_FID_CLEARING_FLAG_OFFSET);
    }

    /**
     * mMTMarketMechanism
     *
     * @return the value, or null when the protocol declares none for {@link #mmtMarketMechanismRaw()}
     */
    public MmtMarketMechanism mmtMarketMechanism() {
        return MmtMarketMechanism.get(mmtMarketMechanismRaw());
    }

    /**
     * mMTMarketMechanism
     *
     * @return the value as it was sent
     */
    public short mmtMarketMechanismRaw() {
        return (short) (buffer.getByte(offset + MMT_MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * mMTTradingMode
     *
     * @return the value, or null when the protocol declares none for {@link #mmtTradingModeRaw()}
     */
    public MmtTradingMode mmtTradingMode() {
        return MmtTradingMode.get(mmtTradingModeRaw());
    }

    /**
     * mMTTradingMode
     *
     * @return the value as it was sent
     */
    public char mmtTradingModeRaw() {
        return (char) (buffer.getByte(offset + MMT_TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * mMTTransactionCategory
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtTransactionCategory() {
        return mmtTransactionCategoryView.wrap(buffer, offset + MMT_TRANSACTION_CATEGORY_OFFSET);
    }

    /**
     * mMTTransactionCategory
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
     * mMTNegotiationIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtNegotiationIndicator() {
        return mmtNegotiationIndicatorView.wrap(buffer, offset + MMT_NEGOTIATION_INDICATOR_OFFSET);
    }

    /**
     * mMTNegotiationIndicator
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
     * mMTAgencyCrossTradeIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtAgencyCrossTradeIndicator() {
        return mmtAgencyCrossTradeIndicatorView.wrap(buffer, offset + MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET);
    }

    /**
     * mMTAgencyCrossTradeIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtAgencyCrossTradeIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTModificationIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtModificationIndicator() {
        return mmtModificationIndicatorView.wrap(buffer, offset + MMT_MODIFICATION_INDICATOR_OFFSET);
    }

    /**
     * mMTModificationIndicator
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
     * mMTBenchmarkIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtBenchmarkIndicator() {
        return mmtBenchmarkIndicatorView.wrap(buffer, offset + MMT_BENCHMARK_INDICATOR_OFFSET);
    }

    /**
     * mMTBenchmarkIndicator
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
     * mMTSpecialDividendIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtSpecialDividendIndicator() {
        return mmtSpecialDividendIndicatorView.wrap(buffer, offset + MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET);
    }

    /**
     * mMTSpecialDividendIndicator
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
     * mMTOffBookAutomatedIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtOffBookAutomatedIndicatorRaw()}
     */
    public MmtOffBookAutomatedIndicator mmtOffBookAutomatedIndicator() {
        return MmtOffBookAutomatedIndicator.get(mmtOffBookAutomatedIndicatorRaw());
    }

    /**
     * mMTOffBookAutomatedIndicator
     *
     * @return the value as it was sent
     */
    public char mmtOffBookAutomatedIndicatorRaw() {
        return (char) (buffer.getByte(offset + MMT_OFF_BOOK_AUTOMATED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * mMTContributiontoPrice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtContributiontoPrice() {
        return mmtContributiontoPriceView.wrap(buffer, offset + MMT_CONTRIBUTIONTO_PRICE_OFFSET);
    }

    /**
     * mMTContributiontoPrice
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtContributiontoPriceRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_CONTRIBUTIONTO_PRICE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTAlgorithmicIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtAlgorithmicIndicator() {
        return mmtAlgorithmicIndicatorView.wrap(buffer, offset + MMT_ALGORITHMIC_INDICATOR_OFFSET);
    }

    /**
     * mMTAlgorithmicIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtAlgorithmicIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_ALGORITHMIC_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTPublicationMode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtPublicationMode() {
        return mmtPublicationModeView.wrap(buffer, offset + MMT_PUBLICATION_MODE_OFFSET);
    }

    /**
     * mMTPublicationMode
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
     * mMTPostTradeDeferral
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtPostTradeDeferral() {
        return mmtPostTradeDeferralView.wrap(buffer, offset + MMT_POST_TRADE_DEFERRAL_OFFSET);
    }

    /**
     * mMTPostTradeDeferral
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtPostTradeDeferralRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_POST_TRADE_DEFERRAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTDuplicativeIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtDuplicativeIndicator() {
        return mmtDuplicativeIndicatorView.wrap(buffer, offset + MMT_DUPLICATIVE_INDICATOR_OFFSET);
    }

    /**
     * mMTDuplicativeIndicator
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
     * TradeQualifier_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeQualifier() {
        return buffer.getByte(offset + TRADE_QUALIFIER_OFFSET);
    }

    /**
     * UncrossingTrade
     *
     * @return bit 0 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierUncrossingTrade() {
        return (tradeQualifier() & 1L) != 0L;
    }

    /**
     * FirstTradePrice
     *
     * @return bit 1 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierFirstTradePrice() {
        return ((tradeQualifier() >>> 1) & 1L) != 0L;
    }

    /**
     * PassiveOrder
     *
     * @return bit 2 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierPassiveOrder() {
        return ((tradeQualifier() >>> 2) & 1L) != 0L;
    }

    /**
     * AggressiveOrder
     *
     * @return bit 3 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierAggressiveOrder() {
        return ((tradeQualifier() >>> 3) & 1L) != 0L;
    }

    /**
     * TradeCreationByMarketOperations
     *
     * @return bit 4 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierTradeCreationByMarketOperations() {
        return ((tradeQualifier() >>> 4) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInBps
     *
     * @return bit 5 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierNavTradeExpressedInBps() {
        return ((tradeQualifier() >>> 5) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInPriceCurrency
     *
     * @return bit 6 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierNavTradeExpressedInPriceCurrency() {
        return ((tradeQualifier() >>> 6) & 1L) != 0L;
    }

    /**
     * DeferredPublication
     *
     * @return bit 7 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierDeferredPublication() {
        return ((tradeQualifier() >>> 7) & 1L) != 0L;
    }

    /**
     * transactionType
     *
     * @return the value, or null when the protocol declares none for {@link #transactionTypeRaw()}
     */
    public TransactionType transactionType() {
        return TransactionType.get(transactionTypeRaw());
    }

    /**
     * transactionType
     *
     * @return the value as it was sent
     */
    public short transactionTypeRaw() {
        return (short) (buffer.getByte(offset + TRANSACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * effectiveDateIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #effectiveDateIndicatorRaw()}
     */
    public EffectiveDateIndicator effectiveDateIndicator() {
        return EffectiveDateIndicator.get(effectiveDateIndicatorRaw());
    }

    /**
     * effectiveDateIndicator
     *
     * @return the value as it was sent
     */
    public short effectiveDateIndicatorRaw() {
        return (short) (buffer.getByte(offset + EFFECTIVE_DATE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * blockTradeCode
     *
     * @return the value, or null when the protocol declares none for {@link #blockTradeCodeRaw()}
     */
    public BlockTradeCode blockTradeCode() {
        return BlockTradeCode.get(blockTradeCodeRaw());
    }

    /**
     * blockTradeCode
     *
     * @return the value as it was sent
     */
    public char blockTradeCodeRaw() {
        return (char) (buffer.getByte(offset + BLOCK_TRADE_CODE_OFFSET) & 0xFF);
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
     * transparencyIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #transparencyIndicatorRaw()}
     */
    public TransparencyIndicator transparencyIndicator() {
        return TransparencyIndicator.get(transparencyIndicatorRaw());
    }

    /**
     * transparencyIndicator
     *
     * @return the value as it was sent
     */
    public short transparencyIndicatorRaw() {
        return (short) (buffer.getByte(offset + TRANSPARENCY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * currencyCoefficient
     *
     * @return the value
     */
    public long currencyCoefficient() {
        return Codec.getIntLE(buffer, offset + CURRENCY_COEFFICIENT_OFFSET) & 0xFFFFFFFFL;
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
     * startTimeVwap
     *
     * @return the value
     */
    public long startTimeVwap() {
        return Codec.getIntLE(buffer, offset + START_TIME_VWAP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * endTimeVwap
     *
     * @return the value
     */
    public long endTimeVwap() {
        return Codec.getIntLE(buffer, offset + END_TIME_VWAP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * miFIDEmissionAllowanceType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView miFidEmissionAllowanceType() {
        return miFidEmissionAllowanceTypeView.wrap(buffer, offset + MI_FID_EMISSION_ALLOWANCE_TYPE_OFFSET);
    }

    /**
     * miFIDEmissionAllowanceType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long miFidEmissionAllowanceTypeRaw() {
        return (Codec.getIntBE(buffer, offset + MI_FID_EMISSION_ALLOWANCE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * marketOfReferenceMIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketOfReferenceMic() {
        return marketOfReferenceMicView.wrap(buffer, offset + MARKET_OF_REFERENCE_MIC_OFFSET);
    }

    /**
     * marketOfReferenceMIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketOfReferenceMicRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_OF_REFERENCE_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * evaluatedPrice
     *
     * @return the value
     */
    public long evaluatedPrice() {
        return Codec.getLongLE(buffer, offset + EVALUATED_PRICE_OFFSET);
    }

    /**
     * messagePriceNotation
     *
     * @return the value, or null when the protocol declares none for {@link #messagePriceNotationRaw()}
     */
    public MessagePriceNotation messagePriceNotation() {
        return MessagePriceNotation.get(messagePriceNotationRaw());
    }

    /**
     * messagePriceNotation
     *
     * @return the value as it was sent
     */
    public short messagePriceNotationRaw() {
        return (short) (buffer.getByte(offset + MESSAGE_PRICE_NOTATION_OFFSET) & 0xFF);
    }

    /**
     * settlementDate
     *
     * @return the value
     */
    public int settlementDate() {
        return Codec.getShortLE(buffer, offset + SETTLEMENT_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * repoSettlementDate
     *
     * @return the value
     */
    public int repoSettlementDate() {
        return Codec.getShortLE(buffer, offset + REPO_SETTLEMENT_DATE_OFFSET) & 0xFFFF;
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

    /**
     * missingPrice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView missingPrice() {
        return missingPriceView.wrap(buffer, offset + MISSING_PRICE_OFFSET);
    }

    /**
     * missingPrice
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long missingPriceRaw() {
        return (Codec.getIntBE(buffer, offset + MISSING_PRICE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTPreTradeTransparencyWaiverRelatedtoSizeandScale
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtPreTradeTransparencyWaiverRelatedtoSizeandScale() {
        return mmtPreTradeTransparencyWaiverRelatedtoSizeandScaleView.wrap(buffer, offset + MMT_PRE_TRADE_TRANSPARENCY_WAIVER_RELATEDTO_SIZEAND_SCALE_OFFSET);
    }

    /**
     * mMTPreTradeTransparencyWaiverRelatedtoSizeandScale
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtPreTradeTransparencyWaiverRelatedtoSizeandScaleRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_PRE_TRADE_TRANSPARENCY_WAIVER_RELATEDTO_SIZEAND_SCALE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTPortfolioTransactionIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtPortfolioTransactionIndicator() {
        return mmtPortfolioTransactionIndicatorView.wrap(buffer, offset + MMT_PORTFOLIO_TRANSACTION_INDICATOR_OFFSET);
    }

    /**
     * mMTPortfolioTransactionIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtPortfolioTransactionIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_PORTFOLIO_TRANSACTION_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTContingentTransactionIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtContingentTransactionIndicator() {
        return mmtContingentTransactionIndicatorView.wrap(buffer, offset + MMT_CONTINGENT_TRANSACTION_INDICATOR_OFFSET);
    }

    /**
     * mMTContingentTransactionIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtContingentTransactionIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_CONTINGENT_TRANSACTION_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTPublicationModeIlliquid
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtPublicationModeIlliquid() {
        return mmtPublicationModeIlliquidView.wrap(buffer, offset + MMT_PUBLICATION_MODE_ILLIQUID_OFFSET);
    }

    /**
     * mMTPublicationModeIlliquid
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtPublicationModeIlliquidRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_PUBLICATION_MODE_ILLIQUID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTPublicationModeSizeSpecific
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtPublicationModeSizeSpecific() {
        return mmtPublicationModeSizeSpecificView.wrap(buffer, offset + MMT_PUBLICATION_MODE_SIZE_SPECIFIC_OFFSET);
    }

    /**
     * mMTPublicationModeSizeSpecific
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtPublicationModeSizeSpecificRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_PUBLICATION_MODE_SIZE_SPECIFIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * venueofPublication
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueofPublication() {
        return venueofPublicationView.wrap(buffer, offset + VENUEOF_PUBLICATION_OFFSET);
    }

    /**
     * venueofPublication
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueofPublicationRaw() {
        return (Codec.getIntBE(buffer, offset + VENUEOF_PUBLICATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * postTradeDeferralFlags
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView postTradeDeferralFlags() {
        return postTradeDeferralFlagsView.wrap(buffer, offset + POST_TRADE_DEFERRAL_FLAGS_OFFSET);
    }

    /**
     * postTradeDeferralFlags
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long postTradeDeferralFlagsRaw() {
        return (Codec.getIntBE(buffer, offset + POST_TRADE_DEFERRAL_FLAGS_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short commercialFullTradeInfoGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + COMMERCIAL_FULL_TRADE_INFO_GROUPS_BLOCK_LENGTH_UINT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short commercialFullTradeInfoGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + COMMERCIAL_FULL_TRADE_INFO_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * CommercialFullTradeInfo
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #commercialFullTradeInfoGroupsNumInGroup()} counts
     */
    public CommercialFullTradeInfoGroupList commercialFullTradeInfoGroup() {
        return commercialFullTradeInfoGroupList.wrap(buffer, offset + commercialFullTradeInfoGroupStart, commercialFullTradeInfoGroupCount, commercialFullTradeInfoGroupStride);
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
        builder.append(", symbolIndexOptional=").append(symbolIndexOptional());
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
        builder.append(", mifidInstrumentIdType=").append(mifidInstrumentIdType());
        builder.append(", mifidInstrumentId=").append(mifidInstrumentId());
        builder.append(", mifidExecutionId=").append(mifidExecutionId());
        builder.append(", mifidPrice=").append(mifidPrice());
        builder.append(", mifidQuantity=").append(mifidQuantity());
        builder.append(", mifidPriceNotation=").append(mifidPriceNotation());
        builder.append(", mifidCurrency=").append(mifidCurrency());
        builder.append(", miFidQtyinMsrmtUnitNotation=").append(miFidQtyinMsrmtUnitNotation());
        builder.append(", mifidQuantityMeasurementUnit=").append(mifidQuantityMeasurementUnit());
        builder.append(", miFidNotionalAmount=").append(miFidNotionalAmount());
        builder.append(", notionalCurrency=").append(notionalCurrency());
        builder.append(", miFidClearingFlag=").append(miFidClearingFlag());
        MmtMarketMechanism mmtMarketMechanism = mmtMarketMechanism();
        if (mmtMarketMechanism == null) {
            builder.append(", mmtMarketMechanism=").append(mmtMarketMechanismRaw());
        }
        else {
            builder.append(", mmtMarketMechanism=").append(mmtMarketMechanism.name());
        }
        MmtTradingMode mmtTradingMode = mmtTradingMode();
        if (mmtTradingMode == null) {
            builder.append(", mmtTradingMode=").append(mmtTradingModeRaw());
        }
        else {
            builder.append(", mmtTradingMode=").append(mmtTradingMode.name());
        }
        builder.append(", mmtTransactionCategory=").append(mmtTransactionCategory());
        builder.append(", mmtNegotiationIndicator=").append(mmtNegotiationIndicator());
        builder.append(", mmtAgencyCrossTradeIndicator=").append(mmtAgencyCrossTradeIndicator());
        builder.append(", mmtModificationIndicator=").append(mmtModificationIndicator());
        builder.append(", mmtBenchmarkIndicator=").append(mmtBenchmarkIndicator());
        builder.append(", mmtSpecialDividendIndicator=").append(mmtSpecialDividendIndicator());
        MmtOffBookAutomatedIndicator mmtOffBookAutomatedIndicator = mmtOffBookAutomatedIndicator();
        if (mmtOffBookAutomatedIndicator == null) {
            builder.append(", mmtOffBookAutomatedIndicator=").append(mmtOffBookAutomatedIndicatorRaw());
        }
        else {
            builder.append(", mmtOffBookAutomatedIndicator=").append(mmtOffBookAutomatedIndicator.name());
        }
        builder.append(", mmtContributiontoPrice=").append(mmtContributiontoPrice());
        builder.append(", mmtAlgorithmicIndicator=").append(mmtAlgorithmicIndicator());
        builder.append(", mmtPublicationMode=").append(mmtPublicationMode());
        builder.append(", mmtPostTradeDeferral=").append(mmtPostTradeDeferral());
        builder.append(", mmtDuplicativeIndicator=").append(mmtDuplicativeIndicator());
        builder.append(", tradeQualifier=").append(tradeQualifier());
        TransactionType transactionType = transactionType();
        if (transactionType == null) {
            builder.append(", transactionType=").append(transactionTypeRaw());
        }
        else {
            builder.append(", transactionType=").append(transactionType.name());
        }
        EffectiveDateIndicator effectiveDateIndicator = effectiveDateIndicator();
        if (effectiveDateIndicator == null) {
            builder.append(", effectiveDateIndicator=").append(effectiveDateIndicatorRaw());
        }
        else {
            builder.append(", effectiveDateIndicator=").append(effectiveDateIndicator.name());
        }
        BlockTradeCode blockTradeCode = blockTradeCode();
        if (blockTradeCode == null) {
            builder.append(", blockTradeCode=").append(blockTradeCodeRaw());
        }
        else {
            builder.append(", blockTradeCode=").append(blockTradeCode.name());
        }
        builder.append(", tradeReference=").append(tradeReference());
        builder.append(", originalReportTimestamp=").append(originalReportTimestamp());
        TransparencyIndicator transparencyIndicator = transparencyIndicator();
        if (transparencyIndicator == null) {
            builder.append(", transparencyIndicator=").append(transparencyIndicatorRaw());
        }
        else {
            builder.append(", transparencyIndicator=").append(transparencyIndicator.name());
        }
        builder.append(", currencyCoefficient=").append(currencyCoefficient());
        builder.append(", priceMultiplier=").append(priceMultiplier());
        builder.append(", priceMultiplierDecimals=").append(priceMultiplierDecimals());
        builder.append(", venue=").append(venue());
        builder.append(", startTimeVwap=").append(startTimeVwap());
        builder.append(", endTimeVwap=").append(endTimeVwap());
        builder.append(", miFidEmissionAllowanceType=").append(miFidEmissionAllowanceType());
        builder.append(", marketOfReferenceMic=").append(marketOfReferenceMic());
        builder.append(", evaluatedPrice=").append(evaluatedPrice());
        MessagePriceNotation messagePriceNotation = messagePriceNotation();
        if (messagePriceNotation == null) {
            builder.append(", messagePriceNotation=").append(messagePriceNotationRaw());
        }
        else {
            builder.append(", messagePriceNotation=").append(messagePriceNotation.name());
        }
        builder.append(", settlementDate=").append(settlementDate());
        builder.append(", repoSettlementDate=").append(repoSettlementDate());
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        builder.append(", missingPrice=").append(missingPrice());
        builder.append(", mmtPreTradeTransparencyWaiverRelatedtoSizeandScale=").append(mmtPreTradeTransparencyWaiverRelatedtoSizeandScale());
        builder.append(", mmtPortfolioTransactionIndicator=").append(mmtPortfolioTransactionIndicator());
        builder.append(", mmtContingentTransactionIndicator=").append(mmtContingentTransactionIndicator());
        builder.append(", mmtPublicationModeIlliquid=").append(mmtPublicationModeIlliquid());
        builder.append(", mmtPublicationModeSizeSpecific=").append(mmtPublicationModeSizeSpecific());
        builder.append(", venueofPublication=").append(venueofPublication());
        builder.append(", postTradeDeferralFlags=").append(postTradeDeferralFlags());
        builder.append(", commercialFullTradeInfoGroupsBlockLengthUint=").append(commercialFullTradeInfoGroupsBlockLengthUint());
        builder.append(", commercialFullTradeInfoGroupsNumInGroup=").append(commercialFullTradeInfoGroupsNumInGroup());
        builder.append(", commercialFullTradeInfoGroup=[");
        CommercialFullTradeInfoGroupList entries = commercialFullTradeInfoGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
