package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application;

import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Message;

/**
 * Represents the OrderCancelMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is modified as a result of a partial cancellation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_DELTA_OFFSET = 4;

    /**
     * Where {@link #cancelledContracts()} starts, from the message's start.
     */
    public static final int CANCELLED_CONTRACTS_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelMessage() {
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
     * Nanoseconds portion of timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique reference number delta assigned to the new order. The order reference number is Increasing, but not necessarily sequential.
     *
     * @return the value
     */
    public long orderReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + ORDER_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of contracts to be removed from the display size of the order as the result of a cancellation.
     *
     * @return the value
     */
    public long cancelledContracts() {
        return Codec.getIntBE(buffer, offset + CANCELLED_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderReferenceNumberDelta=").append(orderReferenceNumberDelta());
        builder.append(", cancelledContracts=").append(cancelledContracts());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
