package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.groups.NewStatsGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.groups.NewStatsGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.types.Message;

/**
 * Represents the StatisticsMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * StatisticsMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 15;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #newStatsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int NEW_STATS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 13;

    /**
     * Where {@link #newStatsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int NEW_STATS_GROUPS_NUM_IN_GROUP_OFFSET = 14;

    /**
     * Where {@link #newStatsGroup()} starts, from the message's start.
     */
    public static final int NEW_STATS_GROUP_OFFSET = 15;

    private final NewStatsGroupList newStatsGroupList = new NewStatsGroupList();

    private int newStatsGroupStart;

    private int newStatsGroupCount;

    private int newStatsGroupStride;

    private int newStatsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsMessage() {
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

        at = NEW_STATS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = newStatsGroupsNumInGroup();
        stride = newStatsGroupsBlockLengthShort();
        if (stride < NewStatsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Statistics Message states its New Stats Group entries are " + stride + " bytes, fewer than the " + NewStatsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        newStatsGroupStart = (int) at;
        newStatsGroupCount = (int) count;
        newStatsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        newStatsGroupEnd = (int) at;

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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short newStatsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + NEW_STATS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short newStatsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + NEW_STATS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * NewStats
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #newStatsGroupsNumInGroup()} counts
     */
    public NewStatsGroupList newStatsGroup() {
        return newStatsGroupList.wrap(buffer, offset + newStatsGroupStart, newStatsGroupCount, newStatsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", newStatsGroupsBlockLengthShort=").append(newStatsGroupsBlockLengthShort());
        builder.append(", newStatsGroupsNumInGroup=").append(newStatsGroupsNumInGroup());
        builder.append(", newStatsGroup=[");
        NewStatsGroupList entries = newStatsGroup();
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
