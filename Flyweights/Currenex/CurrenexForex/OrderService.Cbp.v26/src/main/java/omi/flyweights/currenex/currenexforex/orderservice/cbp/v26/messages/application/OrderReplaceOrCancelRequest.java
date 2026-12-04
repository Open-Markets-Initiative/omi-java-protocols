package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;

/**
 * Represents the OrderReplaceOrCancelRequest message from the OrderService protocol.
 *
 * <p>
 * Replace or cancel an order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderReplaceOrCancelRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Replace Or Cancel Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #newClOrderId()} starts, from the message's start.
     */
    public static final int NEW_CL_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #origClOrderId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #orderAmt()} starts, from the message's start.
     */
    public static final int ORDER_AMT_OFFSET = 8;

    /**
     * The decimal places of {@link #orderAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_AMT_DECIMALS = 2;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderReplaceOrCancelRequest() {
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
    public int origClOrderId() {
        return Codec.getIntBE(buffer, offset + ORIG_CL_ORDER_ID_OFFSET);
    }

    /**
     * Order amount (scaled)
     *
     * @return the raw integer, the value times ten to the power of ORDER_AMT_DECIMALS
     */
    public long orderAmt() {
        return Codec.getLongBE(buffer, offset + ORDER_AMT_OFFSET);
    }

    /**
     * Limit price (scaled)
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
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
        builder.append(", origClOrderId=").append(origClOrderId());
        builder.append(", orderAmt=").append(orderAmt());
        builder.append(", price=").append(price());
        builder.append(", instrumentIndex=").append(instrumentIndex());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
