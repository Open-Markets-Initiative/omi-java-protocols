package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrdersCanceledGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.OrdersCanceledGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;

/**
 * Represents the OrdersCanceledMessage message from the OrdersApi protocol.
 *
 * <p>
 * OrdersCanceledMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrdersCanceledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orders Canceled Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 21;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #flagsMultiPartEventFlags()} starts, from the message's start.
     */
    public static final int FLAGS_MULTI_PART_EVENT_FLAGS_OFFSET = 16;

    /**
     * Where {@link #ordersCanceledGroupsBlockLength()} starts, from the message's start.
     */
    public static final int ORDERS_CANCELED_GROUPS_BLOCK_LENGTH_OFFSET = 17;

    /**
     * Where {@link #ordersCanceledGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int ORDERS_CANCELED_GROUPS_NUM_IN_GROUP_OFFSET = 19;

    /**
     * Where {@link #ordersCanceledGroup()} starts, from the message's start.
     */
    public static final int ORDERS_CANCELED_GROUP_OFFSET = 21;

    private final OrdersCanceledGroupList ordersCanceledGroupList = new OrdersCanceledGroupList();

    private int ordersCanceledGroupStart;

    private int ordersCanceledGroupCount;

    private int ordersCanceledGroupStride;

    private int ordersCanceledGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrdersCanceledMessage() {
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

        at = ORDERS_CANCELED_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = ordersCanceledGroupsNumInGroup();
        stride = ordersCanceledGroupsBlockLength();
        if (stride < OrdersCanceledGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Orders Canceled Message states its Orders Canceled Group entries are " + stride + " bytes, fewer than the " + OrdersCanceledGroupEntry.BYTE_LENGTH + " this library reads");
        }
        ordersCanceledGroupStart = (int) at;
        ordersCanceledGroupCount = (int) count;
        ordersCanceledGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        ordersCanceledGroupEnd = (int) at;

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
     * MultiPartEventFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flagsMultiPartEventFlags() {
        return buffer.getByte(offset + FLAGS_MULTI_PART_EVENT_FLAGS_OFFSET);
    }

    /**
     * isLastMessage
     *
     * @return bit 0 of {@link #flagsMultiPartEventFlags()}
     */
    public boolean flagsMultiPartEventFlagsIsLastMessage() {
        return (flagsMultiPartEventFlags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #flagsMultiPartEventFlags()}
     */
    public int flagsMultiPartEventFlagsReserved2To() {
        return (int) ((flagsMultiPartEventFlags() >>> 1) & 0x7FL);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int ordersCanceledGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + ORDERS_CANCELED_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int ordersCanceledGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + ORDERS_CANCELED_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * orders
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #ordersCanceledGroupsNumInGroup()} counts
     */
    public OrdersCanceledGroupList ordersCanceledGroup() {
        return ordersCanceledGroupList.wrap(buffer, offset + ordersCanceledGroupStart, ordersCanceledGroupCount, ordersCanceledGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", flagsMultiPartEventFlags=").append(flagsMultiPartEventFlags());
        builder.append(", ordersCanceledGroupsBlockLength=").append(ordersCanceledGroupsBlockLength());
        builder.append(", ordersCanceledGroupsNumInGroup=").append(ordersCanceledGroupsNumInGroup());
        builder.append(", ordersCanceledGroup=[");
        OrdersCanceledGroupList entries = ordersCanceledGroup();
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
