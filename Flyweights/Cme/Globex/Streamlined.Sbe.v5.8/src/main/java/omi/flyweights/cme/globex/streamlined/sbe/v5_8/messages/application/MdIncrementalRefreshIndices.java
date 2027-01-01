package omi.flyweights.cme.globex.streamlined.sbe.v5_8.messages.application;

import omi.flyweights.cme.globex.streamlined.sbe.v5_8.groups.IncrementalRefreshIndicesGroupEntry;
import omi.flyweights.cme.globex.streamlined.sbe.v5_8.groups.IncrementalRefreshIndicesGroupList;
import omi.flyweights.cme.globex.streamlined.sbe.v5_8.types.Codec;
import omi.flyweights.cme.globex.streamlined.sbe.v5_8.types.DecodeException;
import omi.flyweights.cme.globex.streamlined.sbe.v5_8.types.Flyweight;
import omi.flyweights.cme.globex.streamlined.sbe.v5_8.types.Message;
import omi.flyweights.cme.globex.streamlined.sbe.v5_8.types.TextView;

/**
 * Represents the MdIncrementalRefreshIndices message from the Streamlined protocol.
 *
 * <p>
 * MDIncrementalRefreshIndices
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefreshIndices extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh Indices";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #mdFeedType()} starts, from the message's start.
     */
    public static final int MD_FEED_TYPE_OFFSET = 8;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 10;

    /**
     * Where {@link #batchTotalMessagesOptional()} starts, from the message's start.
     */
    public static final int BATCH_TOTAL_MESSAGES_OPTIONAL_OFFSET = 11;

    /**
     * Where {@link #incrementalRefreshIndicesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_INDICES_GROUPS_BLOCK_LENGTH_OFFSET = 13;

    /**
     * Where {@link #incrementalRefreshIndicesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_INDICES_GROUPS_NUM_IN_GROUP_OFFSET = 15;

    /**
     * Where {@link #incrementalRefreshIndicesGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_INDICES_GROUP_OFFSET = 16;

    private final TextView mdFeedTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final IncrementalRefreshIndicesGroupList incrementalRefreshIndicesGroupList = new IncrementalRefreshIndicesGroupList();

    private int incrementalRefreshIndicesGroupStart;

    private int incrementalRefreshIndicesGroupCount;

    private int incrementalRefreshIndicesGroupStride;

    private int incrementalRefreshIndicesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefreshIndices() {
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

        at = INCREMENTAL_REFRESH_INDICES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshIndicesGroupsNumInGroup();
        stride = incrementalRefreshIndicesGroupsBlockLength();
        if (stride < IncrementalRefreshIndicesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Indices states its Incremental Refresh Indices Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshIndicesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshIndicesGroupStart = (int) at;
        incrementalRefreshIndicesGroupCount = (int) count;
        incrementalRefreshIndicesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshIndicesGroupEnd = (int) at;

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
     * Describes a class of service for a given data feed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdFeedType() {
        return mdFeedTypeView.wrap(buffer, offset + MD_FEED_TYPE_OFFSET);
    }

    /**
     * Describes a class of service for a given data feed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mdFeedTypeRaw() {
        return (Codec.getShortBE(buffer, offset + MD_FEED_TYPE_OFFSET) & 0xFFFFL);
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
     * Total number of messages contained within batch which is defined by match event indicator (5799)
     *
     * @return the value
     */
    public int batchTotalMessagesOptional() {
        return Codec.getShortLE(buffer, offset + BATCH_TOTAL_MESSAGES_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int incrementalRefreshIndicesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_INDICES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short incrementalRefreshIndicesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INCREMENTAL_REFRESH_INDICES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshIndicesGroupsNumInGroup()} counts
     */
    public IncrementalRefreshIndicesGroupList incrementalRefreshIndicesGroup() {
        return incrementalRefreshIndicesGroupList.wrap(buffer, offset + incrementalRefreshIndicesGroupStart, incrementalRefreshIndicesGroupCount, incrementalRefreshIndicesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", mdFeedType=").append(mdFeedType());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", batchTotalMessagesOptional=").append(batchTotalMessagesOptional());
        builder.append(", incrementalRefreshIndicesGroupsBlockLength=").append(incrementalRefreshIndicesGroupsBlockLength());
        builder.append(", incrementalRefreshIndicesGroupsNumInGroup=").append(incrementalRefreshIndicesGroupsNumInGroup());
        builder.append(", incrementalRefreshIndicesGroup=[");
        IncrementalRefreshIndicesGroupList entries = incrementalRefreshIndicesGroup();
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
