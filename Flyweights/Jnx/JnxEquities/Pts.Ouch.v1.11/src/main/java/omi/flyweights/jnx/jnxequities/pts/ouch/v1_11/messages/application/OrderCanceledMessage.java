package omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.messages.application;

import omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.enums.OrderCanceledReason;
import omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.types.Message;

/**
 * Represents the OrderCanceledMessage message from the Pts protocol.
 *
 * <p>
 * An Order Canceled Message denotes that an order has been canceled
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCanceledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Canceled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #decrementQuantity()} starts, from the message's start.
     */
    public static final int DECREMENT_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #orderCanceledReason()} starts, from the message's start.
     */
    public static final int ORDER_CANCELED_REASON_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCanceledMessage() {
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
     * Number of nanoseconds past midnight of the current calendar date
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Must be unique per Ouch account within a trading day and increase on each subsequent transaction
     *
     * @return the value
     */
    public long orderToken() {
        return Codec.getIntBE(buffer, offset + ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares decremented from order
     *
     * @return the value
     */
    public long decrementQuantity() {
        return Codec.getIntBE(buffer, offset + DECREMENT_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reason order was reduced or canceled
     *
     * @return the value, or null when the protocol declares none for {@link #orderCanceledReasonRaw()}
     */
    public OrderCanceledReason orderCanceledReason() {
        return OrderCanceledReason.get(orderCanceledReasonRaw());
    }

    /**
     * Reason order was reduced or canceled
     *
     * @return the value as it was sent
     */
    public char orderCanceledReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_CANCELED_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", decrementQuantity=").append(decrementQuantity());
        OrderCanceledReason orderCanceledReason = orderCanceledReason();
        if (orderCanceledReason == null) {
            builder.append(", orderCanceledReason=").append(orderCanceledReasonRaw());
        }
        else {
            builder.append(", orderCanceledReason=").append(orderCanceledReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
