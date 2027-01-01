package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application;

import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums.BulkOrderStatus;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.groups.OrderResponseEntry;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.groups.OrderResponseList;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Message;

/**
 * Represents the SimpleBulkLiquidityMessageResponse message from the ExpressOrders protocol.
 *
 * <p>
 * This message format will be used to inform the firm of the status of Orders sent in the Bulk Liquidity Message request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleBulkLiquidityMessageResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Bulk Liquidity Message Response";

    /**
     * The least length of the message in bytes, with no Order Response entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 15;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #bulkOrderStatus()} starts, from the message's start.
     */
    public static final int BULK_ORDER_STATUS_OFFSET = 4;

    /**
     * Where {@link #orderCount()} starts, from the message's start.
     */
    public static final int ORDER_COUNT_OFFSET = 5;

    /**
     * Where {@link #invalidOrderCount()} starts, from the message's start.
     */
    public static final int INVALID_ORDER_COUNT_OFFSET = 6;

    /**
     * Where {@link #orderAckTime()} starts, from the message's start.
     */
    public static final int ORDER_ACK_TIME_OFFSET = 7;

    /**
     * Where {@link #orderResponse()} starts, from the message's start.
     */
    public static final int ORDER_RESPONSE_OFFSET = 15;

    private final OrderResponseList orderResponseList = new OrderResponseList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleBulkLiquidityMessageResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Order Response entries as {@link #orderCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ORDER_RESPONSE_OFFSET + (long) orderCount() * OrderResponseEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bulk order status
     *
     * @return the value, or null when the protocol declares none for {@link #bulkOrderStatusRaw()}
     */
    public BulkOrderStatus bulkOrderStatus() {
        return BulkOrderStatus.get(bulkOrderStatusRaw());
    }

    /**
     * Bulk order status
     *
     * @return the value as it was sent
     */
    public char bulkOrderStatusRaw() {
        return (char) (buffer.getByte(offset + BULK_ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Number of orders that were submitted in the Bulk liquidity block
     *
     * @return the value
     */
    public short orderCount() {
        return (short) (buffer.getByte(offset + ORDER_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Number of orders that were rejected (orders with status other than space)
     *
     * @return the value
     */
    public short invalidOrderCount() {
        return (short) (buffer.getByte(offset + INVALID_ORDER_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Time at which Sapphire engine generated this response
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderAckTime() {
        return Codec.getLongLE(buffer, offset + ORDER_ACK_TIME_OFFSET);
    }

    /**
     * 1 to N single-side order responses
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #orderCount()} counts
     */
    public OrderResponseList orderResponse() {
        return orderResponseList.wrap(buffer, offset + ORDER_RESPONSE_OFFSET, (int) orderCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        BulkOrderStatus bulkOrderStatus = bulkOrderStatus();
        if (bulkOrderStatus == null) {
            builder.append(", bulkOrderStatus=").append(bulkOrderStatusRaw());
        }
        else {
            builder.append(", bulkOrderStatus=").append(bulkOrderStatus.name());
        }
        builder.append(", orderCount=").append(orderCount());
        builder.append(", invalidOrderCount=").append(invalidOrderCount());
        builder.append(", orderAckTime=").append(Long.toUnsignedString(orderAckTime()));
        builder.append(", orderResponse=[");
        OrderResponseList entries = orderResponse();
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
