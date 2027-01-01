package omi.flyweights.cme.globex.settlements.sbe.v7_0.messages.application;

import omi.flyweights.cme.globex.settlements.sbe.v7_0.groups.IncrementalRefreshSettleGroupEntry;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.groups.IncrementalRefreshSettleGroupList;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Codec;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.DecodeException;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Flyweight;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Message;

/**
 * Represents the MdIncrementalRefreshSettle message from the Settlements protocol.
 *
 * <p>
 * MDIncrementalRefreshSettle
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefreshSettle extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh Settle";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 11;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #incrementalRefreshSettleGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_SETTLE_GROUPS_BLOCK_LENGTH_OFFSET = 8;

    /**
     * Where {@link #incrementalRefreshSettleGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_SETTLE_GROUPS_NUM_IN_GROUP_OFFSET = 10;

    /**
     * Where {@link #incrementalRefreshSettleGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_SETTLE_GROUP_OFFSET = 11;

    private final IncrementalRefreshSettleGroupList incrementalRefreshSettleGroupList = new IncrementalRefreshSettleGroupList();

    private int incrementalRefreshSettleGroupStart;

    private int incrementalRefreshSettleGroupCount;

    private int incrementalRefreshSettleGroupStride;

    private int incrementalRefreshSettleGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefreshSettle() {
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

        at = INCREMENTAL_REFRESH_SETTLE_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshSettleGroupsNumInGroup();
        stride = incrementalRefreshSettleGroupsBlockLength();
        if (stride < IncrementalRefreshSettleGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Settle states its Incremental Refresh Settle Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshSettleGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshSettleGroupStart = (int) at;
        incrementalRefreshSettleGroupCount = (int) count;
        incrementalRefreshSettleGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshSettleGroupEnd = (int) at;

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
    public int incrementalRefreshSettleGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_SETTLE_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short incrementalRefreshSettleGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INCREMENTAL_REFRESH_SETTLE_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of data blocks
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshSettleGroupsNumInGroup()} counts
     */
    public IncrementalRefreshSettleGroupList incrementalRefreshSettleGroup() {
        return incrementalRefreshSettleGroupList.wrap(buffer, offset + incrementalRefreshSettleGroupStart, incrementalRefreshSettleGroupCount, incrementalRefreshSettleGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", incrementalRefreshSettleGroupsBlockLength=").append(incrementalRefreshSettleGroupsBlockLength());
        builder.append(", incrementalRefreshSettleGroupsNumInGroup=").append(incrementalRefreshSettleGroupsNumInGroup());
        builder.append(", incrementalRefreshSettleGroup=[");
        IncrementalRefreshSettleGroupList entries = incrementalRefreshSettleGroup();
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
