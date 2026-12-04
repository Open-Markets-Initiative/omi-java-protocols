package omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.messages.application;

import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Codec;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Flyweight;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Message;

/**
 * Represents the OrderReplaceMessage message from the TotalView protocol.
 *
 * <p>
 * Sent whenever an order on the Orderbook has been cancel-replaced
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderReplaceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Replace Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #originalOrderNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #newOrderNumber()} starts, from the message's start.
     */
    public static final int NEW_ORDER_NUMBER_OFFSET = 12;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 20;

    /**
     * Where {@link #orderPrice()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderReplaceMessage() {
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
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original order number of the order being replaced
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalOrderNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_ORDER_NUMBER_OFFSET);
    }

    /**
     * The new reference number for the order at the time of replacement
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newOrderNumber() {
        return Codec.getLongBE(buffer, offset + NEW_ORDER_NUMBER_OFFSET);
    }

    /**
     * The total quantity of the order being added to the book; zero indicates a reference price update
     *
     * @return the value
     */
    public long orderQuantity() {
        return Codec.getIntBE(buffer, offset + ORDER_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the new order
     *
     * @return the value
     */
    public long orderPrice() {
        return Codec.getIntBE(buffer, offset + ORDER_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", originalOrderNumber=").append(Long.toUnsignedString(originalOrderNumber()));
        builder.append(", newOrderNumber=").append(Long.toUnsignedString(newOrderNumber()));
        builder.append(", orderQuantity=").append(orderQuantity());
        builder.append(", orderPrice=").append(orderPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
