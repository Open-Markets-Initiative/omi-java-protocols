package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;

/**
 * Represents the OrderCancelReject message from the OrderService protocol.
 *
 * <p>
 * Rejection of Order Cancel Request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelReject extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Reject";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #newClOrderId()} starts, from the message's start.
     */
    public static final int NEW_CL_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #prevClOrderId()} starts, from the message's start.
     */
    public static final int PREV_CL_ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelReject() {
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
     * Cancel request client order ID
     *
     * @return the value
     */
    public int newClOrderId() {
        return Codec.getIntBE(buffer, offset + NEW_CL_ORDER_ID_OFFSET);
    }

    /**
     * Original client order ID
     *
     * @return the value
     */
    public int prevClOrderId() {
        return Codec.getIntBE(buffer, offset + PREV_CL_ORDER_ID_OFFSET);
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
        builder.append("newClOrderId=").append(newClOrderId());
        builder.append(", prevClOrderId=").append(prevClOrderId());
        builder.append(", errorCode=").append(errorCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
