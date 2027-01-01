package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups.ContinuedAskFillsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups.ContinuedAskFillsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups.ContinuedBidFillsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups.ContinuedBidFillsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups.LegsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups.LegsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;

/**
 * Represents the MassQuoteFillsContinuedMessage message from the OrdersApi protocol.
 *
 * <p>
 * MassQuoteFillsContinuedMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteFillsContinuedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Fills Continued Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 45;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #correlationIdOptional()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #mmpGroupId()} starts, from the message's start.
     */
    public static final int MMP_GROUP_ID_OFFSET = 24;

    /**
     * Where {@link #messageFlags()} starts, from the message's start.
     */
    public static final int MESSAGE_FLAGS_OFFSET = 32;

    /**
     * Where {@link #continuedBidFillsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int CONTINUED_BID_FILLS_GROUPS_BLOCK_LENGTH_OFFSET = 33;

    /**
     * Where {@link #continuedBidFillsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int CONTINUED_BID_FILLS_GROUPS_NUM_IN_GROUP_OFFSET = 35;

    /**
     * Where {@link #continuedBidFillsGroup()} starts, from the message's start.
     */
    public static final int CONTINUED_BID_FILLS_GROUP_OFFSET = 37;

    private final ContinuedBidFillsGroupList continuedBidFillsGroupList = new ContinuedBidFillsGroupList();

    private final ContinuedAskFillsGroupList continuedAskFillsGroupList = new ContinuedAskFillsGroupList();

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private int continuedBidFillsGroupStart;

    private int continuedBidFillsGroupCount;

    private int continuedBidFillsGroupStride;

    private int continuedBidFillsGroupEnd;

    private int continuedAskFillsGroupStart;

    private int continuedAskFillsGroupCount;

    private int continuedAskFillsGroupStride;

    private int continuedAskFillsGroupEnd;

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteFillsContinuedMessage() {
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

        at = CONTINUED_BID_FILLS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = continuedBidFillsGroupsNumInGroup();
        stride = continuedBidFillsGroupsBlockLength();
        if (stride < ContinuedBidFillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Fills Continued Message states its Continued Bid Fills Group entries are " + stride + " bytes, fewer than the " + ContinuedBidFillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        continuedBidFillsGroupStart = (int) at;
        continuedBidFillsGroupCount = (int) count;
        continuedBidFillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        continuedBidFillsGroupEnd = (int) at;

        at = continuedBidFillsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = continuedAskFillsGroupsNumInGroup();
        stride = continuedAskFillsGroupsBlockLength();
        if (stride < ContinuedAskFillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Fills Continued Message states its Continued Ask Fills Group entries are " + stride + " bytes, fewer than the " + ContinuedAskFillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        continuedAskFillsGroupStart = (int) at;
        continuedAskFillsGroupCount = (int) count;
        continuedAskFillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        continuedAskFillsGroupEnd = (int) at;

        at = continuedAskFillsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroup();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Fills Continued Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        legsGroupStart = (int) at;
        legsGroupCount = (int) count;
        legsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * execId
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationIdOptional() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OPTIONAL_OFFSET);
    }

    /**
     * mmpGroupId
     *
     * @return the value
     */
    public long mmpGroupId() {
        return Codec.getLongLE(buffer, offset + MMP_GROUP_ID_OFFSET);
    }

    /**
     * MultiPartEventFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte messageFlags() {
        return buffer.getByte(offset + MESSAGE_FLAGS_OFFSET);
    }

    /**
     * isLastMessage
     *
     * @return bit 0 of {@link #messageFlags()}
     */
    public boolean messageFlagsIsLastMessage() {
        return (messageFlags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #messageFlags()}
     */
    public int messageFlagsReserved2To() {
        return (int) ((messageFlags() >>> 1) & 0x7FL);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int continuedBidFillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + CONTINUED_BID_FILLS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int continuedBidFillsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + CONTINUED_BID_FILLS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int continuedAskFillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfContinuedAskFillsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfContinuedAskFillsGroupsBlockLength() {
        return continuedBidFillsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int continuedAskFillsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfContinuedAskFillsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfContinuedAskFillsGroupsNumInGroup() {
        return continuedBidFillsGroupEnd + 2;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int legsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsBlockLength() {
        return continuedAskFillsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int legsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfLegsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsNumInGroup() {
        return continuedAskFillsGroupEnd + 2;
    }

    /**
     * bidFills
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #continuedBidFillsGroupsNumInGroup()} counts
     */
    public ContinuedBidFillsGroupList continuedBidFillsGroup() {
        return continuedBidFillsGroupList.wrap(buffer, offset + continuedBidFillsGroupStart, continuedBidFillsGroupCount, continuedBidFillsGroupStride);
    }

    /**
     * askFills
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #continuedAskFillsGroupsNumInGroup()} counts
     */
    public ContinuedAskFillsGroupList continuedAskFillsGroup() {
        return continuedAskFillsGroupList.wrap(buffer, offset + continuedAskFillsGroupStart, continuedAskFillsGroupCount, continuedAskFillsGroupStride);
    }

    /**
     * legs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legsGroupsNumInGroup()} counts
     */
    public LegsGroupList legsGroup() {
        return legsGroupList.wrap(buffer, offset + legsGroupStart, legsGroupCount, legsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", correlationIdOptional=").append(correlationIdOptional());
        builder.append(", mmpGroupId=").append(mmpGroupId());
        builder.append(", messageFlags=").append(messageFlags());
        builder.append(", continuedBidFillsGroupsBlockLength=").append(continuedBidFillsGroupsBlockLength());
        builder.append(", continuedBidFillsGroupsNumInGroup=").append(continuedBidFillsGroupsNumInGroup());
        builder.append(", continuedAskFillsGroupsBlockLength=").append(continuedAskFillsGroupsBlockLength());
        builder.append(", continuedAskFillsGroupsNumInGroup=").append(continuedAskFillsGroupsNumInGroup());
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroup=").append(legsGroupsNumInGroup());
        builder.append(", continuedBidFillsGroup=[");
        ContinuedBidFillsGroupList entries = continuedBidFillsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", continuedAskFillsGroup=[");
        ContinuedAskFillsGroupList entries1 = continuedAskFillsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", legsGroup=[");
        LegsGroupList entries2 = legsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
