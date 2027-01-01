package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.LegsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.LegsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrdersPlacedFillsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrdersPlacedFillsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrdersPlacedGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrdersPlacedGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;

/**
 * Represents the MassQuoteOrdersPlacedMessage message from the OrdersApi protocol.
 *
 * <p>
 * MassQuoteOrdersPlacedMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteOrdersPlacedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Orders Placed Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 36;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #mmpGroupId()} starts, from the message's start.
     */
    public static final int MMP_GROUP_ID_OFFSET = 16;

    /**
     * Where {@link #ordersPlacedGroupsBlockLength()} starts, from the message's start.
     */
    public static final int ORDERS_PLACED_GROUPS_BLOCK_LENGTH_OFFSET = 24;

    /**
     * Where {@link #ordersPlacedGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int ORDERS_PLACED_GROUPS_NUM_IN_GROUP_OFFSET = 26;

    /**
     * Where {@link #ordersPlacedGroup()} starts, from the message's start.
     */
    public static final int ORDERS_PLACED_GROUP_OFFSET = 28;

    private final OrdersPlacedGroupList ordersPlacedGroupList = new OrdersPlacedGroupList();

    private final OrdersPlacedFillsGroupList ordersPlacedFillsGroupList = new OrdersPlacedFillsGroupList();

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private int ordersPlacedGroupStart;

    private int ordersPlacedGroupCount;

    private int ordersPlacedGroupStride;

    private int ordersPlacedGroupEnd;

    private int ordersPlacedFillsGroupStart;

    private int ordersPlacedFillsGroupCount;

    private int ordersPlacedFillsGroupStride;

    private int ordersPlacedFillsGroupEnd;

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteOrdersPlacedMessage() {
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

        at = ORDERS_PLACED_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = ordersPlacedGroupsNumInGroup();
        stride = ordersPlacedGroupsBlockLength();
        if (stride < OrdersPlacedGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Orders Placed Message states its Orders Placed Group entries are " + stride + " bytes, fewer than the " + OrdersPlacedGroupEntry.BYTE_LENGTH + " this library reads");
        }
        ordersPlacedGroupStart = (int) at;
        ordersPlacedGroupCount = (int) count;
        ordersPlacedGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        ordersPlacedGroupEnd = (int) at;

        at = ordersPlacedGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = ordersPlacedFillsGroupsNumInGroup();
        stride = ordersPlacedFillsGroupsBlockLength();
        if (stride < OrdersPlacedFillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Orders Placed Message states its Orders Placed Fills Group entries are " + stride + " bytes, fewer than the " + OrdersPlacedFillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        ordersPlacedFillsGroupStart = (int) at;
        ordersPlacedFillsGroupCount = (int) count;
        ordersPlacedFillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        ordersPlacedFillsGroupEnd = (int) at;

        at = ordersPlacedFillsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroup();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Orders Placed Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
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
     * mmpGroupId
     *
     * @return the value
     */
    public long mmpGroupId() {
        return Codec.getLongLE(buffer, offset + MMP_GROUP_ID_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int ordersPlacedGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + ORDERS_PLACED_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int ordersPlacedGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + ORDERS_PLACED_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int ordersPlacedFillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfOrdersPlacedFillsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfOrdersPlacedFillsGroupsBlockLength() {
        return ordersPlacedGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int ordersPlacedFillsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfOrdersPlacedFillsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfOrdersPlacedFillsGroupsNumInGroup() {
        return ordersPlacedGroupEnd + 2;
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
        return ordersPlacedFillsGroupEnd;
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
        return ordersPlacedFillsGroupEnd + 2;
    }

    /**
     * orders
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #ordersPlacedGroupsNumInGroup()} counts
     */
    public OrdersPlacedGroupList ordersPlacedGroup() {
        return ordersPlacedGroupList.wrap(buffer, offset + ordersPlacedGroupStart, ordersPlacedGroupCount, ordersPlacedGroupStride);
    }

    /**
     * fills
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #ordersPlacedFillsGroupsNumInGroup()} counts
     */
    public OrdersPlacedFillsGroupList ordersPlacedFillsGroup() {
        return ordersPlacedFillsGroupList.wrap(buffer, offset + ordersPlacedFillsGroupStart, ordersPlacedFillsGroupCount, ordersPlacedFillsGroupStride);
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
        builder.append(", mmpGroupId=").append(mmpGroupId());
        builder.append(", ordersPlacedGroupsBlockLength=").append(ordersPlacedGroupsBlockLength());
        builder.append(", ordersPlacedGroupsNumInGroup=").append(ordersPlacedGroupsNumInGroup());
        builder.append(", ordersPlacedFillsGroupsBlockLength=").append(ordersPlacedFillsGroupsBlockLength());
        builder.append(", ordersPlacedFillsGroupsNumInGroup=").append(ordersPlacedFillsGroupsNumInGroup());
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroup=").append(legsGroupsNumInGroup());
        builder.append(", ordersPlacedGroup=[");
        OrdersPlacedGroupList entries = ordersPlacedGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", ordersPlacedFillsGroup=[");
        OrdersPlacedFillsGroupList entries1 = ordersPlacedFillsGroup();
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
