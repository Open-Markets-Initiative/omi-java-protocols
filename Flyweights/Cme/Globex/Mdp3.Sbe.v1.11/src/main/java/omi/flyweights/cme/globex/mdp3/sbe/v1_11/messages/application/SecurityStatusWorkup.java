package omi.flyweights.cme.globex.mdp3.sbe.v1_11.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums.HaltReason;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums.SecurityTradingEvent;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums.WorkupTradingStatus;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.groups.SecurityStatusWorkupGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.groups.SecurityStatusWorkupGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Message;

/**
 * Represents the SecurityStatusWorkup message from the Mdp3 protocol.
 *
 * <p>
 * SecurityStatusWorkup
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusWorkup extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Workup";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #mdEntryPxOptionalEx()} starts, from the message's start.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_EX_OFFSET = 8;

    /**
     * The decimal places of {@link #mdEntryPxOptionalEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_EX_DECIMALS = 9;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 16;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 20;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 21;

    /**
     * Where {@link #tradeLinkId()} starts, from the message's start.
     */
    public static final int TRADE_LINK_ID_OFFSET = 23;

    /**
     * Where {@link #workupTradingStatus()} starts, from the message's start.
     */
    public static final int WORKUP_TRADING_STATUS_OFFSET = 27;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 28;

    /**
     * Where {@link #securityTradingEvent()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_EVENT_OFFSET = 29;

    /**
     * Where {@link #securityStatusWorkupGroupsBlockLength()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_WORKUP_GROUPS_BLOCK_LENGTH_OFFSET = 30;

    /**
     * Where {@link #securityStatusWorkupGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_WORKUP_GROUPS_NUM_IN_GROUP_OFFSET = 32;

    /**
     * Where {@link #securityStatusWorkupGroup()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_WORKUP_GROUP_OFFSET = 33;

    private final SecurityStatusWorkupGroupList securityStatusWorkupGroupList = new SecurityStatusWorkupGroupList();

    private int securityStatusWorkupGroupStart;

    private int securityStatusWorkupGroupCount;

    private int securityStatusWorkupGroupStride;

    private int securityStatusWorkupGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusWorkup() {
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

        at = SECURITY_STATUS_WORKUP_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityStatusWorkupGroupsNumInGroup();
        stride = securityStatusWorkupGroupsBlockLength();
        if (stride < SecurityStatusWorkupGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Status Workup states its Security Status Workup Group entries are " + stride + " bytes, fewer than the " + SecurityStatusWorkupGroupEntry.BYTE_LENGTH + " this library reads");
        }
        securityStatusWorkupGroupStart = (int) at;
        securityStatusWorkupGroupCount = (int) count;
        securityStatusWorkupGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityStatusWorkupGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Start of event processing time in number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Workup price
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_OPTIONAL_EX_DECIMALS
     */
    public long mdEntryPxOptionalEx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OPTIONAL_EX_OFFSET);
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
     * Trade Session Date
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Contains the workup ID; unique per instrument per day
     *
     * @return the value
     */
    public long tradeLinkId() {
        return Codec.getIntLE(buffer, offset + TRADE_LINK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the trading status applicable to the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #workupTradingStatusRaw()}
     */
    public WorkupTradingStatus workupTradingStatus() {
        return WorkupTradingStatus.get(workupTradingStatusRaw());
    }

    /**
     * Identifies the trading status applicable to the instrument
     *
     * @return the value as it was sent
     */
    public short workupTradingStatusRaw() {
        return (short) (buffer.getByte(offset + WORKUP_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Identifies the reason for the status change
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * Identifies the reason for the status change
     *
     * @return the value as it was sent
     */
    public short haltReasonRaw() {
        return (short) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Identifies an additional event or a rule related to the status
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingEventRaw()}
     */
    public SecurityTradingEvent securityTradingEvent() {
        return SecurityTradingEvent.get(securityTradingEventRaw());
    }

    /**
     * Identifies an additional event or a rule related to the status
     *
     * @return the value as it was sent
     */
    public short securityTradingEventRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_EVENT_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int securityStatusWorkupGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + SECURITY_STATUS_WORKUP_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short securityStatusWorkupGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SECURITY_STATUS_WORKUP_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of OrderID entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #securityStatusWorkupGroupsNumInGroup()} counts
     */
    public SecurityStatusWorkupGroupList securityStatusWorkupGroup() {
        return securityStatusWorkupGroupList.wrap(buffer, offset + securityStatusWorkupGroupStart, securityStatusWorkupGroupCount, securityStatusWorkupGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", mdEntryPxOptionalEx=").append(mdEntryPxOptionalEx());
        builder.append(", securityId=").append(securityId());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeLinkId=").append(tradeLinkId());
        WorkupTradingStatus workupTradingStatus = workupTradingStatus();
        if (workupTradingStatus == null) {
            builder.append(", workupTradingStatus=").append(workupTradingStatusRaw());
        }
        else {
            builder.append(", workupTradingStatus=").append(workupTradingStatus.name());
        }
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        SecurityTradingEvent securityTradingEvent = securityTradingEvent();
        if (securityTradingEvent == null) {
            builder.append(", securityTradingEvent=").append(securityTradingEventRaw());
        }
        else {
            builder.append(", securityTradingEvent=").append(securityTradingEvent.name());
        }
        builder.append(", securityStatusWorkupGroupsBlockLength=").append(securityStatusWorkupGroupsBlockLength());
        builder.append(", securityStatusWorkupGroupsNumInGroup=").append(securityStatusWorkupGroupsNumInGroup());
        builder.append(", securityStatusWorkupGroup=[");
        SecurityStatusWorkupGroupList entries = securityStatusWorkupGroup();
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
