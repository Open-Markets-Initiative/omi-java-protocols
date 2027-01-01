package omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.IncrementalRefreshTradeSummaryGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.IncrementalRefreshTradeSummaryGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.IncrementalRefreshTradeSummaryOrderIdGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.IncrementalRefreshTradeSummaryOrderIdGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Message;

/**
 * Represents the MdIncrementalRefreshTradeSummary message from the Mdp3 protocol.
 *
 * <p>
 * MDIncrementalRefreshTradeSummary
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefreshTradeSummary extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh Trade Summary";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 22;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #incrementalRefreshTradeSummaryGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_TRADE_SUMMARY_GROUPS_BLOCK_LENGTH_OFFSET = 11;

    /**
     * Where {@link #incrementalRefreshTradeSummaryGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_TRADE_SUMMARY_GROUPS_NUM_IN_GROUP_OFFSET = 13;

    /**
     * Where {@link #incrementalRefreshTradeSummaryGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_TRADE_SUMMARY_GROUP_OFFSET = 14;

    private final IncrementalRefreshTradeSummaryGroupList incrementalRefreshTradeSummaryGroupList = new IncrementalRefreshTradeSummaryGroupList();

    private final IncrementalRefreshTradeSummaryOrderIdGroupList incrementalRefreshTradeSummaryOrderIdGroupList = new IncrementalRefreshTradeSummaryOrderIdGroupList();

    private int incrementalRefreshTradeSummaryGroupStart;

    private int incrementalRefreshTradeSummaryGroupCount;

    private int incrementalRefreshTradeSummaryGroupStride;

    private int incrementalRefreshTradeSummaryGroupEnd;

    private int incrementalRefreshTradeSummaryOrderIdGroupStart;

    private int incrementalRefreshTradeSummaryOrderIdGroupCount;

    private int incrementalRefreshTradeSummaryOrderIdGroupStride;

    private int incrementalRefreshTradeSummaryOrderIdGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefreshTradeSummary() {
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

        at = INCREMENTAL_REFRESH_TRADE_SUMMARY_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshTradeSummaryGroupsNumInGroup();
        stride = incrementalRefreshTradeSummaryGroupsBlockLength();
        if (stride < IncrementalRefreshTradeSummaryGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Trade Summary states its Incremental Refresh Trade Summary Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshTradeSummaryGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshTradeSummaryGroupStart = (int) at;
        incrementalRefreshTradeSummaryGroupCount = (int) count;
        incrementalRefreshTradeSummaryGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshTradeSummaryGroupEnd = (int) at;

        at = incrementalRefreshTradeSummaryGroupEnd + 8;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshTradeSummaryOrderIdGroupsNumInGroup();
        stride = incrementalRefreshTradeSummaryOrderIdGroupsBlockLength();
        if (stride < IncrementalRefreshTradeSummaryOrderIdGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Trade Summary states its Incremental Refresh Trade Summary Order Id Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshTradeSummaryOrderIdGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshTradeSummaryOrderIdGroupStart = (int) at;
        incrementalRefreshTradeSummaryOrderIdGroupCount = (int) count;
        incrementalRefreshTradeSummaryOrderIdGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshTradeSummaryOrderIdGroupEnd = (int) at;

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
     * Block Length
     *
     * @return the value
     */
    public int incrementalRefreshTradeSummaryGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_TRADE_SUMMARY_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short incrementalRefreshTradeSummaryGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INCREMENTAL_REFRESH_TRADE_SUMMARY_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Length
     *
     * @return the value
     */
    public int incrementalRefreshTradeSummaryOrderIdGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfIncrementalRefreshTradeSummaryOrderIdGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfIncrementalRefreshTradeSummaryOrderIdGroupsBlockLength() {
        return incrementalRefreshTradeSummaryGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short incrementalRefreshTradeSummaryOrderIdGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfIncrementalRefreshTradeSummaryOrderIdGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfIncrementalRefreshTradeSummaryOrderIdGroupsNumInGroup() {
        return incrementalRefreshTradeSummaryGroupEnd + 7;
    }

    /**
     * Number of Trade Summary entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshTradeSummaryGroupsNumInGroup()} counts
     */
    public IncrementalRefreshTradeSummaryGroupList incrementalRefreshTradeSummaryGroup() {
        return incrementalRefreshTradeSummaryGroupList.wrap(buffer, offset + incrementalRefreshTradeSummaryGroupStart, incrementalRefreshTradeSummaryGroupCount, incrementalRefreshTradeSummaryGroupStride);
    }

    /**
     * Number of OrderID entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshTradeSummaryOrderIdGroupsNumInGroup()} counts
     */
    public IncrementalRefreshTradeSummaryOrderIdGroupList incrementalRefreshTradeSummaryOrderIdGroup() {
        return incrementalRefreshTradeSummaryOrderIdGroupList.wrap(buffer, offset + incrementalRefreshTradeSummaryOrderIdGroupStart, incrementalRefreshTradeSummaryOrderIdGroupCount, incrementalRefreshTradeSummaryOrderIdGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", incrementalRefreshTradeSummaryGroupsBlockLength=").append(incrementalRefreshTradeSummaryGroupsBlockLength());
        builder.append(", incrementalRefreshTradeSummaryGroupsNumInGroup=").append(incrementalRefreshTradeSummaryGroupsNumInGroup());
        builder.append(", incrementalRefreshTradeSummaryOrderIdGroupsBlockLength=").append(incrementalRefreshTradeSummaryOrderIdGroupsBlockLength());
        builder.append(", incrementalRefreshTradeSummaryOrderIdGroupsNumInGroup=").append(incrementalRefreshTradeSummaryOrderIdGroupsNumInGroup());
        builder.append(", incrementalRefreshTradeSummaryGroup=[");
        IncrementalRefreshTradeSummaryGroupList entries = incrementalRefreshTradeSummaryGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", incrementalRefreshTradeSummaryOrderIdGroup=[");
        IncrementalRefreshTradeSummaryOrderIdGroupList entries1 = incrementalRefreshTradeSummaryOrderIdGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
