package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;

/**
 * Represents the OrderCancelRequest message from the OrderService protocol.
 *
 * <p>
 * Request cancellation of an order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Request";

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
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRequest() {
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
     * Numeric instrument identifier
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("newClOrderId=").append(newClOrderId());
        builder.append(", prevClOrderId=").append(prevClOrderId());
        builder.append(", instrumentIndex=").append(instrumentIndex());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
