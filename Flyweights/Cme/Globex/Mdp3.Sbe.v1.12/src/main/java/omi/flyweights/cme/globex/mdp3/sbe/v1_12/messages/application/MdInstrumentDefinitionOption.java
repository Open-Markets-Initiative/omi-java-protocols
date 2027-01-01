package omi.flyweights.cme.globex.mdp3.sbe.v1_12.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.MdSecurityTradingStatus;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.PutOrCall;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.SecurityUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.EventsGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.EventsGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.FeedTypesGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.FeedTypesGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.InstAttribGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.InstAttribGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.LotTypeRulesGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.LotTypeRulesGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.OptionRelatedInstrumentsGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.OptionRelatedInstrumentsGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.OptionUnderlyingsGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.OptionUnderlyingsGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Message;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.TextView;

/**
 * Represents the MdInstrumentDefinitionOption message from the Mdp3 protocol.
 *
 * <p>
 * MDInstrumentDefinitionOption
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdInstrumentDefinitionOption extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Instrument Definition Option";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 239;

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
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 71;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 72;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 74;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 75;

    /**
     * Where {@link #week()} starts, from the message's start.
     */
    public static final int WEEK_OFFSET = 76;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 77;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 80;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #strikeCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_CURRENCY_OFFSET = 88;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 91;

    /**
     * Where {@link #minCabPrice()} starts, from the message's start.
     */
    public static final int MIN_CAB_PRICE_OFFSET = 94;

    /**
     * The decimal places of {@link #minCabPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_CAB_PRICE_DECIMALS = 9;

    /**
     * Where {@link #matchAlgorithm()} starts, from the message's start.
     */
    public static final int MATCH_ALGORITHM_OFFSET = 102;

    /**
     * Where {@link #minTradeVol()} starts, from the message's start.
     */
    public static final int MIN_TRADE_VOL_OFFSET = 103;

    /**
     * Where {@link #maxTradeVol()} starts, from the message's start.
     */
    public static final int MAX_TRADE_VOL_OFFSET = 107;

    /**
     * Where {@link #minPriceIncrementOptionalEx()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_OPTIONAL_EX_OFFSET = 111;

    /**
     * The decimal places of {@link #minPriceIncrementOptionalEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_OPTIONAL_EX_DECIMALS = 9;

    /**
     * Where {@link #minPriceIncrementAmount()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_AMOUNT_OFFSET = 119;

    /**
     * The decimal places of {@link #minPriceIncrementAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_AMOUNT_DECIMALS = 9;

    /**
     * Where {@link #displayFactor()} starts, from the message's start.
     */
    public static final int DISPLAY_FACTOR_OFFSET = 127;

    /**
     * The decimal places of {@link #displayFactor()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_FACTOR_DECIMALS = 9;

    /**
     * Where {@link #tickRule()} starts, from the message's start.
     */
    public static final int TICK_RULE_OFFSET = 135;

    /**
     * Where {@link #mainFraction()} starts, from the message's start.
     */
    public static final int MAIN_FRACTION_OFFSET = 136;

    /**
     * Where {@link #subFraction()} starts, from the message's start.
     */
    public static final int SUB_FRACTION_OFFSET = 137;

    /**
     * Where {@link #priceDisplayFormat()} starts, from the message's start.
     */
    public static final int PRICE_DISPLAY_FORMAT_OFFSET = 138;

    /**
     * Where {@link #unitOfMeasure()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_OFFSET = 139;

    /**
     * Where {@link #unitOfMeasureQty()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_QTY_OFFSET = 169;

    /**
     * The decimal places of {@link #unitOfMeasureQty()}: its raw integer is the value times ten to this power.
     */
    public static final int UNIT_OF_MEASURE_QTY_DECIMALS = 9;

    /**
     * Where {@link #tradingReferencePrice()} starts, from the message's start.
     */
    public static final int TRADING_REFERENCE_PRICE_OFFSET = 177;

    /**
     * The decimal places of {@link #tradingReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADING_REFERENCE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #settlPriceType()} starts, from the message's start.
     */
    public static final int SETTL_PRICE_TYPE_OFFSET = 185;

    /**
     * Where {@link #clearedVolume()} starts, from the message's start.
     */
    public static final int CLEARED_VOLUME_OFFSET = 186;

    /**
     * Where {@link #openInterestQty()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_QTY_OFFSET = 190;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 194;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 202;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #userDefinedInstrument()} starts, from the message's start.
     */
    public static final int USER_DEFINED_INSTRUMENT_OFFSET = 210;

    /**
     * Where {@link #tradingReferenceDate()} starts, from the message's start.
     */
    public static final int TRADING_REFERENCE_DATE_OFFSET = 211;

    /**
     * Where {@link #instrumentGuid()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GUID_OFFSET = 213;

    /**
     * Where {@link #eventsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int EVENTS_GROUPS_BLOCK_LENGTH_OFFSET = 221;

    /**
     * Where {@link #eventsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int EVENTS_GROUPS_NUM_IN_GROUP_OFFSET = 223;

    /**
     * Where {@link #eventsGroup()} starts, from the message's start.
     */
    public static final int EVENTS_GROUP_OFFSET = 224;

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView assetView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView strikeCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView settlCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView unitOfMeasureView = new TextView(30, (byte) '\u0000', false, true);

    private final EventsGroupList eventsGroupList = new EventsGroupList();

    private final FeedTypesGroupList feedTypesGroupList = new FeedTypesGroupList();

    private final InstAttribGroupList instAttribGroupList = new InstAttribGroupList();

    private final LotTypeRulesGroupList lotTypeRulesGroupList = new LotTypeRulesGroupList();

    private final OptionUnderlyingsGroupList optionUnderlyingsGroupList = new OptionUnderlyingsGroupList();

    private final OptionRelatedInstrumentsGroupList optionRelatedInstrumentsGroupList = new OptionRelatedInstrumentsGroupList();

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

    private int lotTypeRulesGroupStart;

    private int lotTypeRulesGroupCount;

    private int lotTypeRulesGroupStride;

    private int lotTypeRulesGroupEnd;

    private int optionUnderlyingsGroupStart;

    private int optionUnderlyingsGroupCount;

    private int optionUnderlyingsGroupStride;

    private int optionUnderlyingsGroupEnd;

    private int optionRelatedInstrumentsGroupStart;

    private int optionRelatedInstrumentsGroupCount;

    private int optionRelatedInstrumentsGroupStride;

    private int optionRelatedInstrumentsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdInstrumentDefinitionOption() {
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
            throw new DecodeException("Md Instrument Definition Option states its Events Group entries are " + stride + " bytes, fewer than the " + EventsGroupEntry.BYTE_LENGTH + " this library reads");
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
            throw new DecodeException("Md Instrument Definition Option states its Feed Types Group entries are " + stride + " bytes, fewer than the " + FeedTypesGroupEntry.BYTE_LENGTH + " this library reads");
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
            throw new DecodeException("Md Instrument Definition Option states its Inst Attrib Group entries are " + stride + " bytes, fewer than the " + InstAttribGroupEntry.BYTE_LENGTH + " this library reads");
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
        count = lotTypeRulesGroupsNumInGroup();
        stride = lotTypeRulesGroupsBlockLength();
        if (stride < LotTypeRulesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Option states its Lot Type Rules Group entries are " + stride + " bytes, fewer than the " + LotTypeRulesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        lotTypeRulesGroupStart = (int) at;
        lotTypeRulesGroupCount = (int) count;
        lotTypeRulesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        lotTypeRulesGroupEnd = (int) at;

        at = lotTypeRulesGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = optionUnderlyingsGroupsNumInGroup();
        stride = optionUnderlyingsGroupsBlockLength();
        if (stride < OptionUnderlyingsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Option states its Option Underlyings Group entries are " + stride + " bytes, fewer than the " + OptionUnderlyingsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        optionUnderlyingsGroupStart = (int) at;
        optionUnderlyingsGroupCount = (int) count;
        optionUnderlyingsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        optionUnderlyingsGroupEnd = (int) at;

        at = optionUnderlyingsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = optionRelatedInstrumentsGroupsNumInGroup();
        stride = optionRelatedInstrumentsGroupsBlockLength();
        if (stride < OptionRelatedInstrumentsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Option states its Option Related Instruments Group entries are " + stride + " bytes, fewer than the " + OptionRelatedInstrumentsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        optionRelatedInstrumentsGroupStart = (int) at;
        optionRelatedInstrumentsGroupCount = (int) count;
        optionRelatedInstrumentsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        optionRelatedInstrumentsGroupEnd = (int) at;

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
     * Indicates whether an option instrument is a put or call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Indicates whether an option instrument is a put or call
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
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
     * Strike Price for an option instrument
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Currency in which the StrikePrice is denominated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikeCurrency() {
        return strikeCurrencyView.wrap(buffer, offset + STRIKE_CURRENCY_OFFSET);
    }

    /**
     * Currency in which the StrikePrice is denominated
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strikeCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + STRIKE_CURRENCY_OFFSET);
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
     * Defines cabinet price for outright options products
     *
     * @return the raw integer, the value times ten to the power of MIN_CAB_PRICE_DECIMALS
     */
    public long minCabPrice() {
        return Codec.getLongLE(buffer, offset + MIN_CAB_PRICE_OFFSET);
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
     * Minimum constant tick for the instrument
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_OPTIONAL_EX_DECIMALS
     */
    public long minPriceIncrementOptionalEx() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_OPTIONAL_EX_OFFSET);
    }

    /**
     * Monetary value equivalent to the minimum price fluctuation
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_AMOUNT_DECIMALS
     */
    public long minPriceIncrementAmount() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_AMOUNT_OFFSET);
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
     * VTT code referencing variable tick table
     *
     * @return the value
     */
    public byte tickRule() {
        return buffer.getByte(offset + TICK_RULE_OFFSET);
    }

    /**
     * Price Denominator of Main Fraction
     *
     * @return the value
     */
    public short mainFraction() {
        return (short) (buffer.getByte(offset + MAIN_FRACTION_OFFSET) & 0xFF);
    }

    /**
     * Price Denominator of Sub Fraction
     *
     * @return the value
     */
    public short subFraction() {
        return (short) (buffer.getByte(offset + SUB_FRACTION_OFFSET) & 0xFF);
    }

    /**
     * Number of decimals in fractional display price
     *
     * @return the value
     */
    public short priceDisplayFormat() {
        return (short) (buffer.getByte(offset + PRICE_DISPLAY_FORMAT_OFFSET) & 0xFF);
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
     * Reference price for prelisted instruments or the last calculated Settlement whether it be Theoretical, Preliminary or a Final Settle of the session.
     *
     * @return the raw integer, the value times ten to the power of TRADING_REFERENCE_PRICE_DECIMALS
     */
    public long tradingReferencePrice() {
        return Codec.getLongLE(buffer, offset + TRADING_REFERENCE_PRICE_OFFSET);
    }

    /**
     * SettlPriceType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte settlPriceType() {
        return buffer.getByte(offset + SETTL_PRICE_TYPE_OFFSET);
    }

    /**
     * FinalDaily
     *
     * @return bit 0 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeFinalDaily() {
        return (settlPriceType() & 1L) != 0L;
    }

    /**
     * Actual
     *
     * @return bit 1 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeActual() {
        return ((settlPriceType() >>> 1) & 1L) != 0L;
    }

    /**
     * Rounded
     *
     * @return bit 2 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeRounded() {
        return ((settlPriceType() >>> 2) & 1L) != 0L;
    }

    /**
     * Intraday
     *
     * @return bit 3 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeIntraday() {
        return ((settlPriceType() >>> 3) & 1L) != 0L;
    }

    /**
     * 3 reserved bits
     *
     * @return bits 4 through 6 of {@link #settlPriceType()}
     */
    public int settlPriceTypeReserved5To() {
        return (int) ((settlPriceType() >>> 4) & 0x7L);
    }

    /**
     * NullValue
     *
     * @return bit 7 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeNullValue() {
        return ((settlPriceType() >>> 7) & 1L) != 0L;
    }

    /**
     * The total cleared volume of instrument traded during the prior trading session.
     *
     * @return the value
     */
    public int clearedVolume() {
        return Codec.getIntLE(buffer, offset + CLEARED_VOLUME_OFFSET);
    }

    /**
     * The total open interest for the market at the close of the prior trading session.
     *
     * @return the value
     */
    public int openInterestQty() {
        return Codec.getIntLE(buffer, offset + OPEN_INTEREST_QTY_OFFSET);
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
     * Upper price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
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
     * Indicates session date corresponding to the settlement price in tag 1150-TradingReferencePrice
     *
     * @return the value
     */
    public int tradingReferenceDate() {
        return Codec.getShortLE(buffer, offset + TRADING_REFERENCE_DATE_OFFSET) & 0xFFFF;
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
    public int lotTypeRulesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfLotTypeRulesGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfLotTypeRulesGroupsBlockLength() {
        return instAttribGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short lotTypeRulesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLotTypeRulesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLotTypeRulesGroupsNumInGroup() {
        return instAttribGroupEnd + 2;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int optionUnderlyingsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfOptionUnderlyingsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfOptionUnderlyingsGroupsBlockLength() {
        return lotTypeRulesGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short optionUnderlyingsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfOptionUnderlyingsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfOptionUnderlyingsGroupsNumInGroup() {
        return lotTypeRulesGroupEnd + 2;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int optionRelatedInstrumentsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfOptionRelatedInstrumentsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfOptionRelatedInstrumentsGroupsBlockLength() {
        return optionUnderlyingsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short optionRelatedInstrumentsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfOptionRelatedInstrumentsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfOptionRelatedInstrumentsGroupsNumInGroup() {
        return optionUnderlyingsGroupEnd + 2;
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
     * Number of entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #lotTypeRulesGroupsNumInGroup()} counts
     */
    public LotTypeRulesGroupList lotTypeRulesGroup() {
        return lotTypeRulesGroupList.wrap(buffer, offset + lotTypeRulesGroupStart, lotTypeRulesGroupCount, lotTypeRulesGroupStride);
    }

    /**
     * Number of underlying instruments
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #optionUnderlyingsGroupsNumInGroup()} counts
     */
    public OptionUnderlyingsGroupList optionUnderlyingsGroup() {
        return optionUnderlyingsGroupList.wrap(buffer, offset + optionUnderlyingsGroupStart, optionUnderlyingsGroupCount, optionUnderlyingsGroupStride);
    }

    /**
     * Number of related instruments group
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #optionRelatedInstrumentsGroupsNumInGroup()} counts
     */
    public OptionRelatedInstrumentsGroupList optionRelatedInstrumentsGroup() {
        return optionRelatedInstrumentsGroupList.wrap(buffer, offset + optionRelatedInstrumentsGroupStart, optionRelatedInstrumentsGroupCount, optionRelatedInstrumentsGroupStride);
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
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", day=").append(day());
        builder.append(", week=").append(week());
        builder.append(", currency=").append(currency());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", strikeCurrency=").append(strikeCurrency());
        builder.append(", settlCurrency=").append(settlCurrency());
        builder.append(", minCabPrice=").append(minCabPrice());
        builder.append(", matchAlgorithm=").append(matchAlgorithm());
        builder.append(", minTradeVol=").append(minTradeVol());
        builder.append(", maxTradeVol=").append(maxTradeVol());
        builder.append(", minPriceIncrementOptionalEx=").append(minPriceIncrementOptionalEx());
        builder.append(", minPriceIncrementAmount=").append(minPriceIncrementAmount());
        builder.append(", displayFactor=").append(displayFactor());
        builder.append(", tickRule=").append(tickRule());
        builder.append(", mainFraction=").append(mainFraction());
        builder.append(", subFraction=").append(subFraction());
        builder.append(", priceDisplayFormat=").append(priceDisplayFormat());
        builder.append(", unitOfMeasure=").append(unitOfMeasure());
        builder.append(", unitOfMeasureQty=").append(unitOfMeasureQty());
        builder.append(", tradingReferencePrice=").append(tradingReferencePrice());
        builder.append(", settlPriceType=").append(settlPriceType());
        builder.append(", clearedVolume=").append(clearedVolume());
        builder.append(", openInterestQty=").append(openInterestQty());
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", userDefinedInstrument=").append(userDefinedInstrument());
        builder.append(", tradingReferenceDate=").append(tradingReferenceDate());
        builder.append(", instrumentGuid=").append(Long.toUnsignedString(instrumentGuid()));
        builder.append(", eventsGroupsBlockLength=").append(eventsGroupsBlockLength());
        builder.append(", eventsGroupsNumInGroup=").append(eventsGroupsNumInGroup());
        builder.append(", feedTypesGroupsBlockLength=").append(feedTypesGroupsBlockLength());
        builder.append(", feedTypesGroupsNumInGroup=").append(feedTypesGroupsNumInGroup());
        builder.append(", instAttribGroupsBlockLength=").append(instAttribGroupsBlockLength());
        builder.append(", instAttribGroupsNumInGroup=").append(instAttribGroupsNumInGroup());
        builder.append(", lotTypeRulesGroupsBlockLength=").append(lotTypeRulesGroupsBlockLength());
        builder.append(", lotTypeRulesGroupsNumInGroup=").append(lotTypeRulesGroupsNumInGroup());
        builder.append(", optionUnderlyingsGroupsBlockLength=").append(optionUnderlyingsGroupsBlockLength());
        builder.append(", optionUnderlyingsGroupsNumInGroup=").append(optionUnderlyingsGroupsNumInGroup());
        builder.append(", optionRelatedInstrumentsGroupsBlockLength=").append(optionRelatedInstrumentsGroupsBlockLength());
        builder.append(", optionRelatedInstrumentsGroupsNumInGroup=").append(optionRelatedInstrumentsGroupsNumInGroup());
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
        builder.append(", lotTypeRulesGroup=[");
        LotTypeRulesGroupList entries3 = lotTypeRulesGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", optionUnderlyingsGroup=[");
        OptionUnderlyingsGroupList entries4 = optionUnderlyingsGroup();
        for (int index = 0; index < entries4.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries4.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", optionRelatedInstrumentsGroup=[");
        OptionRelatedInstrumentsGroupList entries5 = optionRelatedInstrumentsGroup();
        for (int index = 0; index < entries5.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries5.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
