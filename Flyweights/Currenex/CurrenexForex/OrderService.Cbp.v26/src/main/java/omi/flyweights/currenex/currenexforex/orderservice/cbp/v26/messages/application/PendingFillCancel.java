package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;

/**
 * Represents the PendingFillCancel message from the OrderService protocol.
 *
 * <p>
 * Notification of pending fill cancellation
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PendingFillCancel extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pending Fill Cancel";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #clOrderId()} starts, from the message's start.
     */
    public static final int CL_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #tradeLinkId()} starts, from the message's start.
     */
    public static final int TRADE_LINK_ID_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PendingFillCancel() {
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
     * Link between pending fill and trade
     *
     * @return the value
     */
    public int tradeLinkId() {
        return Codec.getIntBE(buffer, offset + TRADE_LINK_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrderId=").append(clOrderId());
        builder.append(", orderId=").append(orderId());
        builder.append(", tradeLinkId=").append(tradeLinkId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
