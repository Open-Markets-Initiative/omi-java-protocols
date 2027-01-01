package omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups.IncrementalRefreshBookLegacyGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups.IncrementalRefreshBookLegacyGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups.IncrementalRefreshBookOrderIdGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups.IncrementalRefreshBookOrderIdGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Message;

/**
 * Represents the MdIncrementalRefreshBookLegacy message from the Mdp3 protocol.
 *
 * <p>
 * MDIncrementalRefreshBook
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefreshBookLegacy extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh Book Legacy";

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
     * Where {@link #incrementalRefreshBookLegacyGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_BOOK_LEGACY_GROUPS_BLOCK_LENGTH_OFFSET = 11;

    /**
     * Where {@link #incrementalRefreshBookLegacyGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_BOOK_LEGACY_GROUPS_NUM_IN_GROUP_OFFSET = 13;

    /**
     * Where {@link #incrementalRefreshBookLegacyGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_BOOK_LEGACY_GROUP_OFFSET = 14;

    private final IncrementalRefreshBookLegacyGroupList incrementalRefreshBookLegacyGroupList = new IncrementalRefreshBookLegacyGroupList();

    private final IncrementalRefreshBookOrderIdGroupList incrementalRefreshBookOrderIdGroupList = new IncrementalRefreshBookOrderIdGroupList();

    private int incrementalRefreshBookLegacyGroupStart;

    private int incrementalRefreshBookLegacyGroupCount;

    private int incrementalRefreshBookLegacyGroupStride;

    private int incrementalRefreshBookLegacyGroupEnd;

    private int incrementalRefreshBookOrderIdGroupStart;

    private int incrementalRefreshBookOrderIdGroupCount;

    private int incrementalRefreshBookOrderIdGroupStride;

    private int incrementalRefreshBookOrderIdGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefreshBookLegacy() {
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

        at = INCREMENTAL_REFRESH_BOOK_LEGACY_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshBookLegacyGroupsNumInGroup();
        stride = incrementalRefreshBookLegacyGroupsBlockLength();
        if (stride < IncrementalRefreshBookLegacyGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Book Legacy states its Incremental Refresh Book Legacy Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshBookLegacyGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshBookLegacyGroupStart = (int) at;
        incrementalRefreshBookLegacyGroupCount = (int) count;
        incrementalRefreshBookLegacyGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshBookLegacyGroupEnd = (int) at;

        at = incrementalRefreshBookLegacyGroupEnd + 8;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshBookOrderIdGroupsNumInGroup();
        stride = incrementalRefreshBookOrderIdGroupsBlockLength();
        if (stride < IncrementalRefreshBookOrderIdGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Book Legacy states its Incremental Refresh Book Order Id Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshBookOrderIdGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshBookOrderIdGroupStart = (int) at;
        incrementalRefreshBookOrderIdGroupCount = (int) count;
        incrementalRefreshBookOrderIdGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshBookOrderIdGroupEnd = (int) at;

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
    public int incrementalRefreshBookLegacyGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_BOOK_LEGACY_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short incrementalRefreshBookLegacyGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INCREMENTAL_REFRESH_BOOK_LEGACY_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Length
     *
     * @return the value
     */
    public int incrementalRefreshBookOrderIdGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfIncrementalRefreshBookOrderIdGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfIncrementalRefreshBookOrderIdGroupsBlockLength() {
        return incrementalRefreshBookLegacyGroupEnd;
    }

    /**
     * NumInGroup
     *
     * @return the value
     */
    public short incrementalRefreshBookOrderIdGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfIncrementalRefreshBookOrderIdGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfIncrementalRefreshBookOrderIdGroupsNumInGroup() {
        return incrementalRefreshBookLegacyGroupEnd + 7;
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshBookLegacyGroupsNumInGroup()} counts
     */
    public IncrementalRefreshBookLegacyGroupList incrementalRefreshBookLegacyGroup() {
        return incrementalRefreshBookLegacyGroupList.wrap(buffer, offset + incrementalRefreshBookLegacyGroupStart, incrementalRefreshBookLegacyGroupCount, incrementalRefreshBookLegacyGroupStride);
    }

    /**
     * Number of OrderID entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshBookOrderIdGroupsNumInGroup()} counts
     */
    public IncrementalRefreshBookOrderIdGroupList incrementalRefreshBookOrderIdGroup() {
        return incrementalRefreshBookOrderIdGroupList.wrap(buffer, offset + incrementalRefreshBookOrderIdGroupStart, incrementalRefreshBookOrderIdGroupCount, incrementalRefreshBookOrderIdGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", incrementalRefreshBookLegacyGroupsBlockLength=").append(incrementalRefreshBookLegacyGroupsBlockLength());
        builder.append(", incrementalRefreshBookLegacyGroupsNumInGroup=").append(incrementalRefreshBookLegacyGroupsNumInGroup());
        builder.append(", incrementalRefreshBookOrderIdGroupsBlockLength=").append(incrementalRefreshBookOrderIdGroupsBlockLength());
        builder.append(", incrementalRefreshBookOrderIdGroupsNumInGroup=").append(incrementalRefreshBookOrderIdGroupsNumInGroup());
        builder.append(", incrementalRefreshBookLegacyGroup=[");
        IncrementalRefreshBookLegacyGroupList entries = incrementalRefreshBookLegacyGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", incrementalRefreshBookOrderIdGroup=[");
        IncrementalRefreshBookOrderIdGroupList entries1 = incrementalRefreshBookOrderIdGroup();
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
