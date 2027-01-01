package omi.flyweights.cme.globex.settlements.sbe.v7_0.messages.application;

import omi.flyweights.cme.globex.settlements.sbe.v7_0.groups.IncrementalRefreshHighLowGroupEntry;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.groups.IncrementalRefreshHighLowGroupList;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Codec;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.DecodeException;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Flyweight;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Message;

/**
 * Represents the MdIncrementalRefreshHighLow message from the Settlements protocol.
 *
 * <p>
 * MDIncrementalRefreshHighLow
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefreshHighLow extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh High Low";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 11;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #incrementalRefreshHighLowGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_HIGH_LOW_GROUPS_BLOCK_LENGTH_OFFSET = 8;

    /**
     * Where {@link #incrementalRefreshHighLowGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_HIGH_LOW_GROUPS_NUM_IN_GROUP_OFFSET = 10;

    /**
     * Where {@link #incrementalRefreshHighLowGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_HIGH_LOW_GROUP_OFFSET = 11;

    private final IncrementalRefreshHighLowGroupList incrementalRefreshHighLowGroupList = new IncrementalRefreshHighLowGroupList();

    private int incrementalRefreshHighLowGroupStart;

    private int incrementalRefreshHighLowGroupCount;

    private int incrementalRefreshHighLowGroupStride;

    private int incrementalRefreshHighLowGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefreshHighLow() {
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

        at = INCREMENTAL_REFRESH_HIGH_LOW_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshHighLowGroupsNumInGroup();
        stride = incrementalRefreshHighLowGroupsBlockLength();
        if (stride < IncrementalRefreshHighLowGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh High Low states its Incremental Refresh High Low Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshHighLowGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshHighLowGroupStart = (int) at;
        incrementalRefreshHighLowGroupCount = (int) count;
        incrementalRefreshHighLowGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshHighLowGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Event processing time (UTC), sent in number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int incrementalRefreshHighLowGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_HIGH_LOW_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short incrementalRefreshHighLowGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INCREMENTAL_REFRESH_HIGH_LOW_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of data blocks
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshHighLowGroupsNumInGroup()} counts
     */
    public IncrementalRefreshHighLowGroupList incrementalRefreshHighLowGroup() {
        return incrementalRefreshHighLowGroupList.wrap(buffer, offset + incrementalRefreshHighLowGroupStart, incrementalRefreshHighLowGroupCount, incrementalRefreshHighLowGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", incrementalRefreshHighLowGroupsBlockLength=").append(incrementalRefreshHighLowGroupsBlockLength());
        builder.append(", incrementalRefreshHighLowGroupsNumInGroup=").append(incrementalRefreshHighLowGroupsNumInGroup());
        builder.append(", incrementalRefreshHighLowGroup=[");
        IncrementalRefreshHighLowGroupList entries = incrementalRefreshHighLowGroup();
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
