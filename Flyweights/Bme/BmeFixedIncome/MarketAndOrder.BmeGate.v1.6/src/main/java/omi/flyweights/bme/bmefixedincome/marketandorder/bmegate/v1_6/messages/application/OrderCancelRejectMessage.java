package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CxlRejReason;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CxlRejResponseTo;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrdStatus;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the OrderCancelRejectMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the server to inform about the rejection of a Simple order modification (MsgType = 0x47) or an Order cancellation request (MsgType = 0x46)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 4;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 16;

    /**
     * Where {@link #cxlRejResponseTo()} starts, from the message's start.
     */
    public static final int CXL_REJ_RESPONSE_TO_OFFSET = 17;

    /**
     * Where {@link #cxlRejReason()} starts, from the message's start.
     */
    public static final int CXL_REJ_REASON_OFFSET = 18;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 19;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRejectMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * Order Status
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Type of message responded to
     *
     * @return the value, or null when the protocol declares none for {@link #cxlRejResponseToRaw()}
     */
    public CxlRejResponseTo cxlRejResponseTo() {
        return CxlRejResponseTo.get(cxlRejResponseToRaw());
    }

    /**
     * Type of message responded to
     *
     * @return the value as it was sent
     */
    public char cxlRejResponseToRaw() {
        return (char) (buffer.getByte(offset + CXL_REJ_RESPONSE_TO_OFFSET) & 0xFF);
    }

    /**
     * Rejection motive
     *
     * @return the value, or null when the protocol declares none for {@link #cxlRejReasonRaw()}
     */
    public CxlRejReason cxlRejReason() {
        return CxlRejReason.get(cxlRejReasonRaw());
    }

    /**
     * Rejection motive
     *
     * @return the value as it was sent
     */
    public char cxlRejReasonRaw() {
        return (char) (buffer.getByte(offset + CXL_REJ_REASON_OFFSET) & 0xFF);
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", orderId=").append(orderId());
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        CxlRejResponseTo cxlRejResponseTo = cxlRejResponseTo();
        if (cxlRejResponseTo == null) {
            builder.append(", cxlRejResponseTo=").append(cxlRejResponseToRaw());
        }
        else {
            builder.append(", cxlRejResponseTo=").append(cxlRejResponseTo.name());
        }
        CxlRejReason cxlRejReason = cxlRejReason();
        if (cxlRejReason == null) {
            builder.append(", cxlRejReason=").append(cxlRejReasonRaw());
        }
        else {
            builder.append(", cxlRejReason=").append(cxlRejReason.name());
        }
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
