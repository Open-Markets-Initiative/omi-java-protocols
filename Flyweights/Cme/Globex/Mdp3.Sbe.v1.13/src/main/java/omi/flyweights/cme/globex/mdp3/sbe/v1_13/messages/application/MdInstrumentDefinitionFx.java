package omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums.MdSecurityTradingStatus;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums.SecurityUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.EventsGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.EventsGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.FeedTypesGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.FeedTypesGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.FxLotTypeRulesGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.FxLotTypeRulesGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.InstAttribGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.InstAttribGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.TradingSessionsGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.TradingSessionsGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Message;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.TextView;

/**
 * Represents the MdInstrumentDefinitionFx message from the Mdp3 protocol.
 *
 * <p>
 * MDInstrumentDefinitionFX
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdInstrumentDefinitionFx extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Instrument Definition Fx";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 352;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #totNumReportsOptional()} starts, from the message's start.
     */
    public static final int TOT_NUM_REPORTS_OPTIONAL_OFFSET = 1;

    /**
     * Where {@link #securityUpdateAction()} starts, from the message's start.
     */
    public static final int SECURITY_UPDATE_ACTION_OFFSET = 5;

    /**
     * Where {@link #lastUpdateTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIME_OFFSET = 6;

    /**
     * Where {@link #mdSecurityTradingStatus()} starts, from the message's start.
     */
    public static final int MD_SECURITY_TRADING_STATUS_OFFSET = 14;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 15;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 17;

    /**
     * Where {@link #underlyingProduct()} starts, from the message's start.
     */
    public static final int UNDERLYING_PRODUCT_OFFSET = 18;

    /**
     * Where {@link #securityExchange()} starts, from the message's start.
     */
    public static final int SECURITY_EXCHANGE_OFFSET = 19;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 23;

    /**
     * Where {@link #asset()} starts, from the message's start.
     */
    public static final int ASSET_OFFSET = 29;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 35;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 55;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 59;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 65;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 71;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 74;

    /**
     * Where {@link #priceQuoteCurrency()} starts, from the message's start.
     */
    public static final int PRICE_QUOTE_CURRENCY_OFFSET = 77;

    /**
     * Where {@link #matchAlgorithm()} starts, from the message's start.
     */
    public static final int MATCH_ALGORITHM_OFFSET = 80;

    /**
     * Where {@link #minTradeVol()} starts, from the message's start.
     */
    public static final int MIN_TRADE_VOL_OFFSET = 81;

    /**
     * Where {@link #maxTradeVol()} starts, from the message's start.
     */
    public static final int MAX_TRADE_VOL_OFFSET = 85;

    /**
     * Where {@link #minPriceIncrementEx()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_EX_OFFSET = 89;

    /**
     * The decimal places of {@link #minPriceIncrementEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_EX_DECIMALS = 9;

    /**
     * Where {@link #displayFactor()} starts, from the message's start.
     */
    public static final int DISPLAY_FACTOR_OFFSET = 97;

    /**
     * The decimal places of {@link #displayFactor()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_FACTOR_DECIMALS = 9;

    /**
     * Where {@link #pricePrecision()} starts, from the message's start.
     */
    public static final int PRICE_PRECISION_OFFSET = 105;

    /**
     * Where {@link #unitOfMeasure()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_OFFSET = 106;

    /**
     * Where {@link #unitOfMeasureQty()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_QTY_OFFSET = 136;

    /**
     * The decimal places of {@link #unitOfMeasureQty()}: its raw integer is the value times ten to this power.
     */
    public static final int UNIT_OF_MEASURE_QTY_DECIMALS = 9;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 144;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 152;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #maxPriceVariation()} starts, from the message's start.
     */
    public static final int MAX_PRICE_VARIATION_OFFSET = 160;

    /**
     * The decimal places of {@link #maxPriceVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_VARIATION_DECIMALS = 9;

    /**
     * Where {@link #userDefinedInstrument()} starts, from the message's start.
     */
    public static final int USER_DEFINED_INSTRUMENT_OFFSET = 168;

    /**
     * Where {@link #financialInstrumentFullName()} starts, from the message's start.
     */
    public static final int FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET = 169;

    /**
     * Where {@link #fxCurrencySymbol()} starts, from the message's start.
     */
    public static final int FX_CURRENCY_SYMBOL_OFFSET = 204;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 211;

    /**
     * Where {@link #interveningDays()} starts, from the message's start.
     */
    public static final int INTERVENING_DAYS_OFFSET = 214;

    /**
     * Where {@link #fxBenchmarkRateFix()} starts, from the message's start.
     */
    public static final int FX_BENCHMARK_RATE_FIX_OFFSET = 216;

    /**
     * Where {@link #rateSource()} starts, from the message's start.
     */
    public static final int RATE_SOURCE_OFFSET = 236;

    /**
     * Where {@link #fixRateLocalTime()} starts, from the message's start.
     */
    public static final int FIX_RATE_LOCAL_TIME_OFFSET = 248;

    /**
     * Where {@link #fixRateLocalTimeZone()} starts, from the message's start.
     */
    public static final int FIX_RATE_LOCAL_TIME_ZONE_OFFSET = 256;

    /**
     * Where {@link #minQuoteLife()} starts, from the message's start.
     */
    public static final int MIN_QUOTE_LIFE_OFFSET = 276;

    /**
     * Where {@link #maxPriceDiscretionOffset()} starts, from the message's start.
     */
    public static final int MAX_PRICE_DISCRETION_OFFSET_OFFSET = 280;

    /**
     * The decimal places of {@link #maxPriceDiscretionOffset()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_DISCRETION_OFFSET_DECIMALS = 9;

    /**
     * Where {@link #instrumentGuid()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GUID_OFFSET = 288;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 296;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 298;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 299;

    /**
     * Where {@link #week()} starts, from the message's start.
     */
    public static final int WEEK_OFFSET = 300;

    /**
     * Where {@link #settlementLocale()} starts, from the message's start.
     */
    public static final int SETTLEMENT_LOCALE_OFFSET = 301;

    /**
     * Where {@link #altMinPriceIncrement()} starts, from the message's start.
     */
    public static final int ALT_MIN_PRICE_INCREMENT_OFFSET = 309;

    /**
     * The decimal places of {@link #altMinPriceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_MIN_PRICE_INCREMENT_DECIMALS = 9;

    /**
     * Where {@link #altMinQuoteLife()} starts, from the message's start.
     */
    public static final int ALT_MIN_QUOTE_LIFE_OFFSET = 317;

    /**
     * Where {@link #altPriceIncrementConstraint()} starts, from the message's start.
     */
    public static final int ALT_PRICE_INCREMENT_CONSTRAINT_OFFSET = 321;

    /**
     * The decimal places of {@link #altPriceIncrementConstraint()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_PRICE_INCREMENT_CONSTRAINT_DECIMALS = 9;

    /**
     * Where {@link #maxBidAskConstraint()} starts, from the message's start.
     */
    public static final int MAX_BID_ASK_CONSTRAINT_OFFSET = 329;

    /**
     * The decimal places of {@link #maxBidAskConstraint()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_BID_ASK_CONSTRAINT_DECIMALS = 9;

    /**
     * Where {@link #eventsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int EVENTS_GROUPS_BLOCK_LENGTH_OFFSET = 337;

    /**
     * Where {@link #eventsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int EVENTS_GROUPS_NUM_IN_GROUP_OFFSET = 339;

    /**
     * Where {@link #eventsGroup()} starts, from the message's start.
     */
    public static final int EVENTS_GROUP_OFFSET = 340;

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView assetView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView settlCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView priceQuoteCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView unitOfMeasureView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView financialInstrumentFullNameView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView fxCurrencySymbolView = new TextView(7, (byte) '\u0000', false, true);

    private final TextView settlTypeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView fxBenchmarkRateFixView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView rateSourceView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView fixRateLocalTimeZoneView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView settlementLocaleView = new TextView(8, (byte) '\u0000', false, true);

    private final EventsGroupList eventsGroupList = new EventsGroupList();

    private final FeedTypesGroupList feedTypesGroupList = new FeedTypesGroupList();

    private final InstAttribGroupList instAttribGroupList = new InstAttribGroupList();

    private final FxLotTypeRulesGroupList fxLotTypeRulesGroupList = new FxLotTypeRulesGroupList();

    private final TradingSessionsGroupList tradingSessionsGroupList = new TradingSessionsGroupList();

    private int eventsGroupStart;

    private int eventsGroupCount;

    private int eventsGroupStride;

    private int eventsGroupEnd;

    private int feedTypesGroupStart;

    private int feedTypesGroupCount;

    private int feedTypesGroupStride;

    private int feedTypesGroupEnd;

    private int instAttribGroupStart;

    private int instAttribGroupCount;

    private int instAttribGroupStride;

    private int instAttribGroupEnd;

    private int fxLotTypeRulesGroupStart;

    private int fxLotTypeRulesGroupCount;

    private int fxLotTypeRulesGroupStride;

    private int fxLotTypeRulesGroupEnd;

    private int tradingSessionsGroupStart;

    private int tradingSessionsGroupCount;

    private int tradingSessionsGroupStride;

    private int tradingSessionsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdInstrumentDefinitionFx() {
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

        at = EVENTS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = eventsGroupsNumInGroup();
        stride = eventsGroupsBlockLength();
        if (stride < EventsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Fx states its Events Group entries are " + stride + " bytes, fewer than the " + EventsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        eventsGroupStart = (int) at;
        eventsGroupCount = (int) count;
        eventsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        eventsGroupEnd = (int) at;

        at = eventsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = feedTypesGroupsNumInGroup();
        stride = feedTypesGroupsBlockLength();
        if (stride < FeedTypesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Fx states its Feed Types Group entries are " + stride + " bytes, fewer than the " + FeedTypesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        feedTypesGroupStart = (int) at;
        feedTypesGroupCount = (int) count;
        feedTypesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        feedTypesGroupEnd = (int) at;

        at = feedTypesGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = instAttribGroupsNumInGroup();
        stride = instAttribGroupsBlockLength();
        if (stride < InstAttribGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Fx states its Inst Attrib Group entries are " + stride + " bytes, fewer than the " + InstAttribGroupEntry.BYTE_LENGTH + " this library reads");
        }
        instAttribGroupStart = (int) at;
        instAttribGroupCount = (int) count;
        instAttribGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instAttribGroupEnd = (int) at;

        at = instAttribGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = fxLotTypeRulesGroupsNumInGroup();
        stride = fxLotTypeRulesGroupsBlockLength();
        if (stride < FxLotTypeRulesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Fx states its Fx Lot Type Rules Group entries are " + stride + " bytes, fewer than the " + FxLotTypeRulesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        fxLotTypeRulesGroupStart = (int) at;
        fxLotTypeRulesGroupCount = (int) count;
        fxLotTypeRulesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fxLotTypeRulesGroupEnd = (int) at;

        at = fxLotTypeRulesGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = tradingSessionsGroupsNumInGroup();
        stride = tradingSessionsGroupsBlockLength();
        if (stride < TradingSessionsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Fx states its Trading Sessions Group entries are " + stride + " bytes, fewer than the " + TradingSessionsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        tradingSessionsGroupStart = (int) at;
        tradingSessionsGroupCount = (int) count;
        tradingSessionsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        tradingSessionsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * MatchEventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte matchEventIndicator() {
        return buffer.getByte(offset + MATCH_EVENT_INDICATOR_OFFSET);
    }

    /**
     * LastTradeMsg
     *
     * @return bit 0 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastTradeMsg() {
        return (matchEventIndicator() & 1L) != 0L;
    }

    /**
     * LastVolumeMsg
     *
     * @return bit 1 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastVolumeMsg() {
        return ((matchEventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * LastQuoteMsg
     *
     * @return bit 2 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastQuoteMsg() {
        return ((matchEventIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * LastStatsMsg
     *
     * @return bit 3 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastStatsMsg() {
        return ((matchEventIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * LastImpliedMsg
     *
     * @return bit 4 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastImpliedMsg() {
        return ((matchEventIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * RecoveryMsg
     *
     * @return bit 5 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorRecoveryMsg() {
        return ((matchEventIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 6 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorReserved() {
        return ((matchEventIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * EndOfEvent
     *
     * @return bit 7 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorEndOfEvent() {
        return ((matchEventIndicator() >>> 7) & 1L) != 0L;
    }

    /**
     * Total number of instruments in the Replay loop. Used on Replay Feed only
     *
     * @return the value
     */
    public long totNumReportsOptional() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_REPORTS_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Security update action on Incremental feed, 'D' or 'M' is used when a mid-week deletion or modification (i.e. extension) occurs
     *
     * @return the value, or null when the protocol declares none for {@link #securityUpdateActionRaw()}
     */
    public SecurityUpdateAction securityUpdateAction() {
        return SecurityUpdateAction.get(securityUpdateActionRaw());
    }

    /**
     * Last Security update action on Incremental feed, 'D' or 'M' is used when a mid-week deletion or modification (i.e. extension) occurs
     *
     * @return the value as it was sent
     */
    public char securityUpdateActionRaw() {
        return (char) (buffer.getByte(offset + SECURITY_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * UTC Date and time of last Security Definition add, update or delete on a given Market Data channel
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastUpdateTime() {
        return Codec.getLongLE(buffer, offset + LAST_UPDATE_TIME_OFFSET);
    }

    /**
     * Identifies the current trading state of the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #mdSecurityTradingStatusRaw()}
     */
    public MdSecurityTradingStatus mdSecurityTradingStatus() {
        return MdSecurityTradingStatus.get(mdSecurityTradingStatusRaw());
    }

    /**
     * Identifies the current trading state of the instrument
     *
     * @return the value as it was sent
     */
    public short mdSecurityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + MD_SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The channel ID as defined in the XML Configuration file
     *
     * @return the value
     */
    public short applId() {
        return Codec.getShortLE(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * Identifies the market segment, populated for all CME Globex instruments
     *
     * @return the value
     */
    public short marketSegmentId() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * Product complex
     *
     * @return the value
     */
    public short underlyingProduct() {
        return (short) (buffer.getByte(offset + UNDERLYING_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * Exchange used to identify a security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityExchange() {
        return securityExchangeView.wrap(buffer, offset + SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * Exchange used to identify a security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityExchangeRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_EXCHANGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Security Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Security Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Product Code within Security Group specified
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView asset() {
        return assetView.wrap(buffer, offset + ASSET_OFFSET);
    }

    /**
     * Product Code within Security Group specified
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long assetRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ASSET_OFFSET);
    }

    /**
     * Instrument Name or Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Security ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Security Type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * ISO standard instrument categorization code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * ISO standard instrument categorization code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * Identifies currency used for price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Identifies currency used for price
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
     * Identifies currency used for settlement, if different from trading currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlCurrency() {
        return settlCurrencyView.wrap(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * Identifies currency used for settlement, if different from trading currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * Local (counter) currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceQuoteCurrency() {
        return priceQuoteCurrencyView.wrap(buffer, offset + PRICE_QUOTE_CURRENCY_OFFSET);
    }

    /**
     * Local (counter) currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceQuoteCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PRICE_QUOTE_CURRENCY_OFFSET);
    }

    /**
     * Matching algorithm
     *
     * @return the character
     */
    public char matchAlgorithm() {
        return (char) (buffer.getByte(offset + MATCH_ALGORITHM_OFFSET) & 0xFF);
    }

    /**
     * The minimum trading volume for a security
     *
     * @return the value
     */
    public long minTradeVol() {
        return Codec.getIntLE(buffer, offset + MIN_TRADE_VOL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The maximum trading volume for a security
     *
     * @return the value
     */
    public long maxTradeVol() {
        return Codec.getIntLE(buffer, offset + MAX_TRADE_VOL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum constant tick for the instrument, sent only if instrument is non-VTT (Variable Tick table) eligible
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_EX_DECIMALS
     */
    public long minPriceIncrementEx() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_EX_OFFSET);
    }

    /**
     * Contains the multiplier to convert the CME Globex display price to the conventional price
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_FACTOR_DECIMALS
     */
    public long displayFactor() {
        return Codec.getLongLE(buffer, offset + DISPLAY_FACTOR_OFFSET);
    }

    /**
     * Specifies price decimal precision for EBS instrument
     *
     * @return the value
     */
    public short pricePrecision() {
        return (short) (buffer.getByte(offset + PRICE_PRECISION_OFFSET) & 0xFF);
    }

    /**
     * Unit of measure for the products' original contract size. This will be populated for all products listed on CME Globex
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView unitOfMeasure() {
        return unitOfMeasureView.wrap(buffer, offset + UNIT_OF_MEASURE_OFFSET);
    }

    /**
     * This field contains the contract size for each instrument. Used in combination with tag 996-UnitofMeasure
     *
     * @return the raw integer, the value times ten to the power of UNIT_OF_MEASURE_QTY_DECIMALS
     */
    public long unitOfMeasureQty() {
        return Codec.getLongLE(buffer, offset + UNIT_OF_MEASURE_QTY_OFFSET);
    }

    /**
     * Upper price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * Lower price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * Differential value for price banding
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_VARIATION_DECIMALS
     */
    public long maxPriceVariation() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_VARIATION_OFFSET);
    }

    /**
     * User-defined instruments flag
     *
     * @return the character
     */
    public char userDefinedInstrument() {
        return (char) (buffer.getByte(offset + USER_DEFINED_INSTRUMENT_OFFSET) & 0xFF);
    }

    /**
     * Long name of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView financialInstrumentFullName() {
        return financialInstrumentFullNameView.wrap(buffer, offset + FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET);
    }

    /**
     * Base/Local. Denotes the currency pair in CCY1/CCY2 convention
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fxCurrencySymbol() {
        return fxCurrencySymbolView.wrap(buffer, offset + FX_CURRENCY_SYMBOL_OFFSET);
    }

    /**
     * Base/Local. Denotes the currency pair in CCY1/CCY2 convention
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fxCurrencySymbolRaw() {
        return Codec.getUnsigned7BE(buffer, offset + FX_CURRENCY_SYMBOL_OFFSET);
    }

    /**
     * For SPOTs will contain 0. For Fixed date NDFs will contain the value 'B'. For the standard NDFs tenors expressed using Dx, Mx, Wx, and Yx values, where 'x' does not denote business days, but calendar days
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlType() {
        return settlTypeView.wrap(buffer, offset + SETTL_TYPE_OFFSET);
    }

    /**
     * For SPOTs will contain 0. For Fixed date NDFs will contain the value 'B'. For the standard NDFs tenors expressed using Dx, Mx, Wx, and Yx values, where 'x' does not denote business days, but calendar days
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SETTL_TYPE_OFFSET);
    }

    /**
     * For SPOT, number of business days between trade date and value (settlement) date. For NDF, number of business days between NDF valuation (fixing) and settlement
     *
     * @return the value
     */
    public int interveningDays() {
        return Codec.getShortLE(buffer, offset + INTERVENING_DAYS_OFFSET) & 0xFFFF;
    }

    /**
     * Fixing Rate Description
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fxBenchmarkRateFix() {
        return fxBenchmarkRateFixView.wrap(buffer, offset + FX_BENCHMARK_RATE_FIX_OFFSET);
    }

    /**
     * Fixing Rate Source
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rateSource() {
        return rateSourceView.wrap(buffer, offset + RATE_SOURCE_OFFSET);
    }

    /**
     * Fixing Rate Local Time, denoted in HH:MM:SS format
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long fixRateLocalTime() {
        return Codec.getClock(buffer, offset + FIX_RATE_LOCAL_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Fixing Rate Local Time Zone corresponding to Fixing Local Time.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixRateLocalTimeZone() {
        return fixRateLocalTimeZoneView.wrap(buffer, offset + FIX_RATE_LOCAL_TIME_ZONE_OFFSET);
    }

    /**
     * Minimum Quote Life in number of microseconds
     *
     * @return the value
     */
    public long minQuoteLife() {
        return Codec.getIntLE(buffer, offset + MIN_QUOTE_LIFE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Max allowed discretionary offset from Limit order price. When the value in this field = 0, discretionary price cannot be submitted for the instrument
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_DISCRETION_OFFSET_DECIMALS
     */
    public long maxPriceDiscretionOffset() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_DISCRETION_OFFSET_OFFSET);
    }

    /**
     * External unique instrument ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentGuid() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_GUID_OFFSET);
    }

    /**
     * YYYY
     *
     * @return the value
     */
    public int year() {
        return Codec.getShortLE(buffer, offset + YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * MM
     *
     * @return the value
     */
    public short month() {
        return (short) (buffer.getByte(offset + MONTH_OFFSET) & 0xFF);
    }

    /**
     * DD
     *
     * @return the value
     */
    public short day() {
        return (short) (buffer.getByte(offset + DAY_OFFSET) & 0xFF);
    }

    /**
     * WW
     *
     * @return the value
     */
    public short week() {
        return (short) (buffer.getByte(offset + WEEK_OFFSET) & 0xFF);
    }

    /**
     * Settlement Locale. Optionally used to differentiate settlement location
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementLocale() {
        return settlementLocaleView.wrap(buffer, offset + SETTLEMENT_LOCALE_OFFSET);
    }

    /**
     * Settlement Locale. Optionally used to differentiate settlement location
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementLocaleRaw() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_LOCALE_OFFSET);
    }

    /**
     * New sub-tick which is only available for order entry when certain conditions are met, tick value which corresponds to the Alt Min Quote Life
     *
     * @return the raw integer, the value times ten to the power of ALT_MIN_PRICE_INCREMENT_DECIMALS
     */
    public long altMinPriceIncrement() {
        return Codec.getLongLE(buffer, offset + ALT_MIN_PRICE_INCREMENT_OFFSET);
    }

    /**
     * MQL duration in number of microseconds applied to orders at AltMinPriceIncrement
     *
     * @return the value
     */
    public long altMinQuoteLife() {
        return Codec.getIntLE(buffer, offset + ALT_MIN_QUOTE_LIFE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum price offset better than the best Standard Tick order for an order to be allowed into the market
     *
     * @return the raw integer, the value times ten to the power of ALT_PRICE_INCREMENT_CONSTRAINT_DECIMALS
     */
    public long altPriceIncrementConstraint() {
        return Codec.getLongLE(buffer, offset + ALT_PRICE_INCREMENT_CONSTRAINT_OFFSET);
    }

    /**
     * Maximum bid/ask spread for which sub-tick orders will be accepted (Sub tick orders will be rejected if bid/ask spread is greater than this value)
     *
     * @return the raw integer, the value times ten to the power of MAX_BID_ASK_CONSTRAINT_DECIMALS
     */
    public long maxBidAskConstraint() {
        return Codec.getLongLE(buffer, offset + MAX_BID_ASK_CONSTRAINT_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int eventsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + EVENTS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short eventsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + EVENTS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int feedTypesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfFeedTypesGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfFeedTypesGroupsBlockLength() {
        return eventsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short feedTypesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfFeedTypesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfFeedTypesGroupsNumInGroup() {
        return eventsGroupEnd + 2;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int instAttribGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfInstAttribGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfInstAttribGroupsBlockLength() {
        return feedTypesGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short instAttribGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfInstAttribGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfInstAttribGroupsNumInGroup() {
        return feedTypesGroupEnd + 2;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int fxLotTypeRulesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfFxLotTypeRulesGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfFxLotTypeRulesGroupsBlockLength() {
        return instAttribGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short fxLotTypeRulesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfFxLotTypeRulesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfFxLotTypeRulesGroupsNumInGroup() {
        return instAttribGroupEnd + 2;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int tradingSessionsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfTradingSessionsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfTradingSessionsGroupsBlockLength() {
        return fxLotTypeRulesGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short tradingSessionsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfTradingSessionsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfTradingSessionsGroupsNumInGroup() {
        return fxLotTypeRulesGroupEnd + 2;
    }

    /**
     * Number of repeating EventType entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #eventsGroupsNumInGroup()} counts
     */
    public EventsGroupList eventsGroup() {
        return eventsGroupList.wrap(buffer, offset + eventsGroupStart, eventsGroupCount, eventsGroupStride);
    }

    /**
     * Number of repeating FeedType entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #feedTypesGroupsNumInGroup()} counts
     */
    public FeedTypesGroupList feedTypesGroup() {
        return feedTypesGroupList.wrap(buffer, offset + feedTypesGroupStart, feedTypesGroupCount, feedTypesGroupStride);
    }

    /**
     * Number of repeating InstrAttribType entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #instAttribGroupsNumInGroup()} counts
     */
    public InstAttribGroupList instAttribGroup() {
        return instAttribGroupList.wrap(buffer, offset + instAttribGroupStart, instAttribGroupCount, instAttribGroupStride);
    }

    /**
     * Number of LotTypeRules entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #fxLotTypeRulesGroupsNumInGroup()} counts
     */
    public FxLotTypeRulesGroupList fxLotTypeRulesGroup() {
        return fxLotTypeRulesGroupList.wrap(buffer, offset + fxLotTypeRulesGroupStart, fxLotTypeRulesGroupCount, fxLotTypeRulesGroupStride);
    }

    /**
     * Number of scheduled Trading Dates
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #tradingSessionsGroupsNumInGroup()} counts
     */
    public TradingSessionsGroupList tradingSessionsGroup() {
        return tradingSessionsGroupList.wrap(buffer, offset + tradingSessionsGroupStart, tradingSessionsGroupCount, tradingSessionsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchEventIndicator=").append(matchEventIndicator());
        builder.append(", totNumReportsOptional=").append(totNumReportsOptional());
        SecurityUpdateAction securityUpdateAction = securityUpdateAction();
        if (securityUpdateAction == null) {
            builder.append(", securityUpdateAction=").append(securityUpdateActionRaw());
        }
        else {
            builder.append(", securityUpdateAction=").append(securityUpdateAction.name());
        }
        builder.append(", lastUpdateTime=").append(lastUpdateTime());
        MdSecurityTradingStatus mdSecurityTradingStatus = mdSecurityTradingStatus();
        if (mdSecurityTradingStatus == null) {
            builder.append(", mdSecurityTradingStatus=").append(mdSecurityTradingStatusRaw());
        }
        else {
            builder.append(", mdSecurityTradingStatus=").append(mdSecurityTradingStatus.name());
        }
        builder.append(", applId=").append(applId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", underlyingProduct=").append(underlyingProduct());
        builder.append(", securityExchange=").append(securityExchange());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", asset=").append(asset());
        builder.append(", symbol=").append(symbol());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityType=").append(securityType());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", currency=").append(currency());
        builder.append(", settlCurrency=").append(settlCurrency());
        builder.append(", priceQuoteCurrency=").append(priceQuoteCurrency());
        builder.append(", matchAlgorithm=").append(matchAlgorithm());
        builder.append(", minTradeVol=").append(minTradeVol());
        builder.append(", maxTradeVol=").append(maxTradeVol());
        builder.append(", minPriceIncrementEx=").append(minPriceIncrementEx());
        builder.append(", displayFactor=").append(displayFactor());
        builder.append(", pricePrecision=").append(pricePrecision());
        builder.append(", unitOfMeasure=").append(unitOfMeasure());
        builder.append(", unitOfMeasureQty=").append(unitOfMeasureQty());
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        builder.append(", maxPriceVariation=").append(maxPriceVariation());
        builder.append(", userDefinedInstrument=").append(userDefinedInstrument());
        builder.append(", financialInstrumentFullName=").append(financialInstrumentFullName());
        builder.append(", fxCurrencySymbol=").append(fxCurrencySymbol());
        builder.append(", settlType=").append(settlType());
        builder.append(", interveningDays=").append(interveningDays());
        builder.append(", fxBenchmarkRateFix=").append(fxBenchmarkRateFix());
        builder.append(", rateSource=").append(rateSource());
        builder.append(", fixRateLocalTime=");
        Codec.appendText(builder, buffer, offset + FIX_RATE_LOCAL_TIME_OFFSET, 8);
        builder.append(", fixRateLocalTimeZone=").append(fixRateLocalTimeZone());
        builder.append(", minQuoteLife=").append(minQuoteLife());
        builder.append(", maxPriceDiscretionOffset=").append(maxPriceDiscretionOffset());
        builder.append(", instrumentGuid=").append(Long.toUnsignedString(instrumentGuid()));
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", day=").append(day());
        builder.append(", week=").append(week());
        builder.append(", settlementLocale=").append(settlementLocale());
        builder.append(", altMinPriceIncrement=").append(altMinPriceIncrement());
        builder.append(", altMinQuoteLife=").append(altMinQuoteLife());
        builder.append(", altPriceIncrementConstraint=").append(altPriceIncrementConstraint());
        builder.append(", maxBidAskConstraint=").append(maxBidAskConstraint());
        builder.append(", eventsGroupsBlockLength=").append(eventsGroupsBlockLength());
        builder.append(", eventsGroupsNumInGroup=").append(eventsGroupsNumInGroup());
        builder.append(", feedTypesGroupsBlockLength=").append(feedTypesGroupsBlockLength());
        builder.append(", feedTypesGroupsNumInGroup=").append(feedTypesGroupsNumInGroup());
        builder.append(", instAttribGroupsBlockLength=").append(instAttribGroupsBlockLength());
        builder.append(", instAttribGroupsNumInGroup=").append(instAttribGroupsNumInGroup());
        builder.append(", fxLotTypeRulesGroupsBlockLength=").append(fxLotTypeRulesGroupsBlockLength());
        builder.append(", fxLotTypeRulesGroupsNumInGroup=").append(fxLotTypeRulesGroupsNumInGroup());
        builder.append(", tradingSessionsGroupsBlockLength=").append(tradingSessionsGroupsBlockLength());
        builder.append(", tradingSessionsGroupsNumInGroup=").append(tradingSessionsGroupsNumInGroup());
        builder.append(", eventsGroup=[");
        EventsGroupList entries = eventsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", feedTypesGroup=[");
        FeedTypesGroupList entries1 = feedTypesGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instAttribGroup=[");
        InstAttribGroupList entries2 = instAttribGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", fxLotTypeRulesGroup=[");
        FxLotTypeRulesGroupList entries3 = fxLotTypeRulesGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", tradingSessionsGroup=[");
        TradingSessionsGroupList entries4 = tradingSessionsGroup();
        for (int index = 0; index < entries4.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries4.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
