package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.OrderRejectionReason;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.OrderStatus;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.PriorityFlag;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the OrderModifyResponse message from the OrderEntry protocol.
 *
 * <p>
 * The response message for an OrderModify
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifyResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #filled()} starts, from the message's start.
     */
    public static final int FILLED_OFFSET = 8;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 16;

    /**
     * Where {@link #priorityFlag()} starts, from the message's start.
     */
    public static final int PRIORITY_FLAG_OFFSET = 17;

    /**
     * Where {@link #orderRejectionReason()} starts, from the message's start.
     */
    public static final int ORDER_REJECTION_REASON_OFFSET = 18;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 20;

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifyResponse() {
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
     * Indicates the quantity of the order which has already been filled
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long filled() {
        return Codec.getLongLE(buffer, offset + FILLED_OFFSET);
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
     * Indicates whether the priority flag is lost or retained after modification
     *
     * @return the value, or null when the protocol declares none for {@link #priorityFlagRaw()}
     */
    public PriorityFlag priorityFlag() {
        return PriorityFlag.get(priorityFlagRaw());
    }

    /**
     * Indicates whether the priority flag is lost or retained after modification
     *
     * @return the value as it was sent
     */
    public short priorityFlagRaw() {
        return (short) (buffer.getByte(offset + PRIORITY_FLAG_OFFSET) & 0xFF);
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
        builder.append(", filled=").append(Long.toUnsignedString(filled()));
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        PriorityFlag priorityFlag = priorityFlag();
        if (priorityFlag == null) {
            builder.append(", priorityFlag=").append(priorityFlagRaw());
        }
        else {
            builder.append(", priorityFlag=").append(priorityFlag.name());
        }
        OrderRejectionReason orderRejectionReason = orderRejectionReason();
        if (orderRejectionReason == null) {
            builder.append(", orderRejectionReason=").append(orderRejectionReasonRaw());
        }
        else {
            builder.append(", orderRejectionReason=").append(orderRejectionReason.name());
        }
        builder.append(", clientOrderId=").append(clientOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
