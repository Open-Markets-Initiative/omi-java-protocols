package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.AckStatus;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;

/**
 * Represents the NewOrderAck message from the OrderService protocol.
 *
 * <p>
 * Acknowledge new order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderAck extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Ack";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #clOrderId()} starts, from the message's start.
     */
    public static final int CL_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #ackStatus()} starts, from the message's start.
     */
    public static final int ACK_STATUS_OFFSET = 12;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderAck() {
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
     * Client order ID
     *
     * @return the value
     */
    public int clOrderId() {
        return Codec.getIntBE(buffer, offset + CL_ORDER_ID_OFFSET);
    }

    /**
     * Assigned server order ID
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * New Order acknowledge type
     *
     * @return the value, or null when the protocol declares none for {@link #ackStatusRaw()}
     */
    public AckStatus ackStatus() {
        return AckStatus.get(ackStatusRaw());
    }

    /**
     * New Order acknowledge type
     *
     * @return the value as it was sent
     */
    public char ackStatusRaw() {
        return (char) (buffer.getByte(offset + ACK_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reject error code
     *
     * @return the value
     */
    public short errorCode() {
        return Codec.getShortBE(buffer, offset + ERROR_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrderId=").append(clOrderId());
        builder.append(", orderId=").append(orderId());
        AckStatus ackStatus = ackStatus();
        if (ackStatus == null) {
            builder.append(", ackStatus=").append(ackStatusRaw());
        }
        else {
            builder.append(", ackStatus=").append(ackStatus.name());
        }
        builder.append(", errorCode=").append(errorCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
