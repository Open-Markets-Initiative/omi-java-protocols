package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrderFilledFillsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrderFilledFillsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrderFilledLegsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrderFilledLegsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;

/**
 * Represents the OrderFilledMessage message from the OrdersApi protocol.
 *
 * <p>
 * OrderFilledMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderFilledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Filled Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #orderFilledFillsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int ORDER_FILLED_FILLS_GROUPS_BLOCK_LENGTH_OFFSET = 16;

    /**
     * Where {@link #orderFilledFillsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int ORDER_FILLED_FILLS_GROUPS_NUM_IN_GROUP_OFFSET = 18;

    /**
     * Where {@link #orderFilledFillsGroup()} starts, from the message's start.
     */
    public static final int ORDER_FILLED_FILLS_GROUP_OFFSET = 20;

    private final OrderFilledFillsGroupList orderFilledFillsGroupList = new OrderFilledFillsGroupList();

    private final OrderFilledLegsGroupList orderFilledLegsGroupList = new OrderFilledLegsGroupList();

    private int orderFilledFillsGroupStart;

    private int orderFilledFillsGroupCount;

    private int orderFilledFillsGroupStride;

    private int orderFilledFillsGroupEnd;

    private int orderFilledLegsGroupStart;

    private int orderFilledLegsGroupCount;

    private int orderFilledLegsGroupStride;

    private int orderFilledLegsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderFilledMessage() {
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

        at = ORDER_FILLED_FILLS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = orderFilledFillsGroupsNumInGroup();
        stride = orderFilledFillsGroupsBlockLength();
        if (stride < OrderFilledFillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Order Filled Message states its Order Filled Fills Group entries are " + stride + " bytes, fewer than the " + OrderFilledFillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        orderFilledFillsGroupStart = (int) at;
        orderFilledFillsGroupCount = (int) count;
        orderFilledFillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        orderFilledFillsGroupEnd = (int) at;

        at = orderFilledFillsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = orderFilledLegsGroupsNumInGroup();
        stride = orderFilledLegsGroupsBlockLength();
        if (stride < OrderFilledLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Order Filled Message states its Order Filled Legs Group entries are " + stride + " bytes, fewer than the " + OrderFilledLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        orderFilledLegsGroupStart = (int) at;
        orderFilledLegsGroupCount = (int) count;
        orderFilledLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        orderFilledLegsGroupEnd = (int) at;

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
     * blockLength
     *
     * @return the value
     */
    public int orderFilledFillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + ORDER_FILLED_FILLS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int orderFilledFillsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + ORDER_FILLED_FILLS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int orderFilledLegsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfOrderFilledLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfOrderFilledLegsGroupsBlockLength() {
        return orderFilledFillsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int orderFilledLegsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfOrderFilledLegsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfOrderFilledLegsGroupsNumInGroup() {
        return orderFilledFillsGroupEnd + 2;
    }

    /**
     * fills
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #orderFilledFillsGroupsNumInGroup()} counts
     */
    public OrderFilledFillsGroupList orderFilledFillsGroup() {
        return orderFilledFillsGroupList.wrap(buffer, offset + orderFilledFillsGroupStart, orderFilledFillsGroupCount, orderFilledFillsGroupStride);
    }

    /**
     * legs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #orderFilledLegsGroupsNumInGroup()} counts
     */
    public OrderFilledLegsGroupList orderFilledLegsGroup() {
        return orderFilledLegsGroupList.wrap(buffer, offset + orderFilledLegsGroupStart, orderFilledLegsGroupCount, orderFilledLegsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", orderFilledFillsGroupsBlockLength=").append(orderFilledFillsGroupsBlockLength());
        builder.append(", orderFilledFillsGroupsNumInGroup=").append(orderFilledFillsGroupsNumInGroup());
        builder.append(", orderFilledLegsGroupsBlockLength=").append(orderFilledLegsGroupsBlockLength());
        builder.append(", orderFilledLegsGroupsNumInGroup=").append(orderFilledLegsGroupsNumInGroup());
        builder.append(", orderFilledFillsGroup=[");
        OrderFilledFillsGroupList entries = orderFilledFillsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", orderFilledLegsGroup=[");
        OrderFilledLegsGroupList entries1 = orderFilledLegsGroup();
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
