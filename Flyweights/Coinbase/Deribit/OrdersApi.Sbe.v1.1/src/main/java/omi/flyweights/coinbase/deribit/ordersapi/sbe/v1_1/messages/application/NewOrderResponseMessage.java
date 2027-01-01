package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.enums.CancelReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.enums.Side;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.enums.Status;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.groups.FillsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.groups.FillsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.groups.LegsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.groups.LegsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_1.types.Message;

/**
 * Represents the NewOrderResponseMessage message from the OrdersApi protocol.
 *
 * <p>
 * NewOrderResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Response Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 102;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 24;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 32;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 40;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #quantityMantissa()} starts, from the message's start.
     */
    public static final int QUANTITY_MANTISSA_OFFSET = 56;

    /**
     * Where {@link #quantityExponent()} starts, from the message's start.
     */
    public static final int QUANTITY_EXPONENT_OFFSET = 64;

    /**
     * Where {@link #totalFilledMantissa()} starts, from the message's start.
     */
    public static final int TOTAL_FILLED_MANTISSA_OFFSET = 65;

    /**
     * Where {@link #totalFilledExponent()} starts, from the message's start.
     */
    public static final int TOTAL_FILLED_EXPONENT_OFFSET = 73;

    /**
     * Where {@link #visibleQtyMantissa()} starts, from the message's start.
     */
    public static final int VISIBLE_QTY_MANTISSA_OFFSET = 74;

    /**
     * Where {@link #visibleQtyExponent()} starts, from the message's start.
     */
    public static final int VISIBLE_QTY_EXPONENT_OFFSET = 82;

    /**
     * Where {@link #receiveTime()} starts, from the message's start.
     */
    public static final int RECEIVE_TIME_OFFSET = 83;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 91;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 92;

    /**
     * Where {@link #cancelReason()} starts, from the message's start.
     */
    public static final int CANCEL_REASON_OFFSET = 93;

    /**
     * Where {@link #fillsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_BLOCK_LENGTH_OFFSET = 94;

    /**
     * Where {@link #fillsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_NUM_IN_GROUP_OFFSET = 96;

    /**
     * Where {@link #fillsGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUP_OFFSET = 98;

    private final FillsGroupList fillsGroupList = new FillsGroupList();

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private int fillsGroupStart;

    private int fillsGroupCount;

    private int fillsGroupStride;

    private int fillsGroupEnd;

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderResponseMessage() {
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

        at = FILLS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = fillsGroupsNumInGroup();
        stride = fillsGroupsBlockLength();
        if (stride < FillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Order Response Message states its Fills Group entries are " + stride + " bytes, fewer than the " + FillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        fillsGroupStart = (int) at;
        fillsGroupCount = (int) count;
        fillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fillsGroupEnd = (int) at;

        at = fillsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroup();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Order Response Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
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
     * clientOrderId
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * orderId
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long quantityMantissa() {
        return Codec.getLongLE(buffer, offset + QUANTITY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte quantityExponent() {
        return buffer.getByte(offset + QUANTITY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long totalFilledMantissa() {
        return Codec.getLongLE(buffer, offset + TOTAL_FILLED_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte totalFilledExponent() {
        return buffer.getByte(offset + TOTAL_FILLED_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long visibleQtyMantissa() {
        return Codec.getLongLE(buffer, offset + VISIBLE_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte visibleQtyExponent() {
        return buffer.getByte(offset + VISIBLE_QTY_EXPONENT_OFFSET);
    }

    /**
     * receiveTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long receiveTime() {
        return Codec.getLongLE(buffer, offset + RECEIVE_TIME_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public byte statusRaw() {
        return buffer.getByte(offset + STATUS_OFFSET);
    }

    /**
     * cancelReason
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * cancelReason
     *
     * @return the value as it was sent
     */
    public byte cancelReasonRaw() {
        return buffer.getByte(offset + CANCEL_REASON_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int fillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + FILLS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int fillsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + FILLS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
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
        return fillsGroupEnd;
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
        return fillsGroupEnd + 2;
    }

    /**
     * fills
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #fillsGroupsNumInGroup()} counts
     */
    public FillsGroupList fillsGroup() {
        return fillsGroupList.wrap(buffer, offset + fillsGroupStart, fillsGroupCount, fillsGroupStride);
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
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", orderId=").append(orderId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", quantityMantissa=").append(quantityMantissa());
        builder.append(", quantityExponent=").append(quantityExponent());
        builder.append(", totalFilledMantissa=").append(totalFilledMantissa());
        builder.append(", totalFilledExponent=").append(totalFilledExponent());
        builder.append(", visibleQtyMantissa=").append(visibleQtyMantissa());
        builder.append(", visibleQtyExponent=").append(visibleQtyExponent());
        builder.append(", receiveTime=").append(receiveTime());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        CancelReason cancelReason = cancelReason();
        if (cancelReason == null) {
            builder.append(", cancelReason=").append(cancelReasonRaw());
        }
        else {
            builder.append(", cancelReason=").append(cancelReason.name());
        }
        builder.append(", fillsGroupsBlockLength=").append(fillsGroupsBlockLength());
        builder.append(", fillsGroupsNumInGroup=").append(fillsGroupsNumInGroup());
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroup=").append(legsGroupsNumInGroup());
        builder.append(", fillsGroup=[");
        FillsGroupList entries = fillsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", legsGroup=[");
        LegsGroupList entries1 = legsGroup();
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
