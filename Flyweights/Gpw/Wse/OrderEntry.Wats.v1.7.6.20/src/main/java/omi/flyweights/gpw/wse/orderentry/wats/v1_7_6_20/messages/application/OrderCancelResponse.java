package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.ExecTypeReason;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.OrderRejectionReason;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.OrderStatus;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the OrderCancelResponse message from the OrderEntry protocol.
 *
 * <p>
 * The message is a response to an order cancel request and contains information about its execution, in particular whether the order to cancel was found or not
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 8;

    /**
     * Where {@link #orderRejectionReason()} starts, from the message's start.
     */
    public static final int ORDER_REJECTION_REASON_OFFSET = 9;

    /**
     * Where {@link #execTypeReason()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_REASON_OFFSET = 11;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 12;

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * A sequence number of the OrderAdd message
     *
     * @return bits 0 through 27 of {@link #orderId()}
     */
    public int orderIdSeqNum() {
        return (int) (orderId() & 0xFFFFFFFL);
    }

    /**
     * Zero for single orders, for example Market and Limit, and the value of subsequent orders for messages carrying several orders or quotes, for example MassQuote
     *
     * @return bits 28 through 35 of {@link #orderId()}
     */
    public int orderIdBulkSeqNum() {
        return (int) ((orderId() >>> 28) & 0xFFL);
    }

    /**
     * A session number received during the login process
     *
     * @return bits 36 through 49 of {@link #orderId()}
     */
    public int orderIdSessionIdOrderId() {
        return (int) ((orderId() >>> 36) & 0x3FFFL);
    }

    /**
     * A connection number, a connectivity parameter provided by GPW
     *
     * @return bits 50 through 63 of {@link #orderId()}
     */
    public int orderIdConnectionIdOrderId() {
        return (int) ((orderId() >>> 50) & 0x3FFFL);
    }

    /**
     * Status of the given order
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * Status of the given order
     *
     * @return the value as it was sent
     */
    public short orderStatusRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reason for rejecting the given order
     *
     * @return the value, or null when the protocol declares none for {@link #orderRejectionReasonRaw()}
     */
    public OrderRejectionReason orderRejectionReason() {
        return OrderRejectionReason.get(orderRejectionReasonRaw());
    }

    /**
     * Reason for rejecting the given order
     *
     * @return the value as it was sent
     */
    public int orderRejectionReasonRaw() {
        return Codec.getShortLE(buffer, offset + ORDER_REJECTION_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Describes why an order was executed and the events related to its lifecycle
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeReasonRaw()}
     */
    public ExecTypeReason execTypeReason() {
        return ExecTypeReason.get(execTypeReasonRaw());
    }

    /**
     * Describes why an order was executed and the events related to its lifecycle
     *
     * @return the value as it was sent
     */
    public short execTypeReasonRaw() {
        return (short) (buffer.getByte(offset + EXEC_TYPE_REASON_OFFSET) & 0xFF);
    }

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        OrderRejectionReason orderRejectionReason = orderRejectionReason();
        if (orderRejectionReason == null) {
            builder.append(", orderRejectionReason=").append(orderRejectionReasonRaw());
        }
        else {
            builder.append(", orderRejectionReason=").append(orderRejectionReason.name());
        }
        ExecTypeReason execTypeReason = execTypeReason();
        if (execTypeReason == null) {
            builder.append(", execTypeReason=").append(execTypeReasonRaw());
        }
        else {
            builder.append(", execTypeReason=").append(execTypeReason.name());
        }
        builder.append(", clientOrderId=").append(clientOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
