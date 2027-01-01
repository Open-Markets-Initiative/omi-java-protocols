package omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.messages.application;

import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.groups.IncrementalRefreshBtecGroupEntry;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.groups.IncrementalRefreshBtecGroupList;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.Codec;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.DecodeException;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.Flyweight;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.Message;

/**
 * Represents the MdIncrementalRefreshBtec message from the UsTreasury protocol.
 *
 * <p>
 * MDIncrementalRefreshBtec
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefreshBtec extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh Btec";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 13;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 2;

    /**
     * Where {@link #incrementalRefreshBtecGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_BTEC_GROUPS_BLOCK_LENGTH_OFFSET = 10;

    /**
     * Where {@link #incrementalRefreshBtecGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_BTEC_GROUPS_NUM_IN_GROUP_OFFSET = 12;

    /**
     * Where {@link #incrementalRefreshBtecGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_BTEC_GROUP_OFFSET = 13;

    private final IncrementalRefreshBtecGroupList incrementalRefreshBtecGroupList = new IncrementalRefreshBtecGroupList();

    private int incrementalRefreshBtecGroupStart;

    private int incrementalRefreshBtecGroupCount;

    private int incrementalRefreshBtecGroupStride;

    private int incrementalRefreshBtecGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefreshBtec() {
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

        at = INCREMENTAL_REFRESH_BTEC_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshBtecGroupsNumInGroup();
        stride = incrementalRefreshBtecGroupsBlockLength();
        if (stride < IncrementalRefreshBtecGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Btec states its Incremental Refresh Btec Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshBtecGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshBtecGroupStart = (int) at;
        incrementalRefreshBtecGroupCount = (int) count;
        incrementalRefreshBtecGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshBtecGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Trade Date
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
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
    public int incrementalRefreshBtecGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_BTEC_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short incrementalRefreshBtecGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INCREMENTAL_REFRESH_BTEC_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of data blocks
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshBtecGroupsNumInGroup()} counts
     */
    public IncrementalRefreshBtecGroupList incrementalRefreshBtecGroup() {
        return incrementalRefreshBtecGroupList.wrap(buffer, offset + incrementalRefreshBtecGroupStart, incrementalRefreshBtecGroupCount, incrementalRefreshBtecGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeDate=").append(tradeDate());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", incrementalRefreshBtecGroupsBlockLength=").append(incrementalRefreshBtecGroupsBlockLength());
        builder.append(", incrementalRefreshBtecGroupsNumInGroup=").append(incrementalRefreshBtecGroupsNumInGroup());
        builder.append(", incrementalRefreshBtecGroup=[");
        IncrementalRefreshBtecGroupList entries = incrementalRefreshBtecGroup();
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
