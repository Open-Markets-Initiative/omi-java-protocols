package omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.messages.application;

import omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.enums.OrderRejectedReason;
import omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.types.Message;

/**
 * Represents the OrderRejectedMessage message from the Pts protocol.
 *
 * <p>
 * An Order Rejected Message may be sent in response to an Enter Order Message if the order cannot be accepted
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #orderRejectedReason()} starts, from the message's start.
     */
    public static final int ORDER_REJECTED_REASON_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRejectedMessage() {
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
     * Reason the order was rejected
     *
     * @return the value, or null when the protocol declares none for {@link #orderRejectedReasonRaw()}
     */
    public OrderRejectedReason orderRejectedReason() {
        return OrderRejectedReason.get(orderRejectedReasonRaw());
    }

    /**
     * Reason the order was rejected
     *
     * @return the value as it was sent
     */
    public char orderRejectedReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_REJECTED_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        OrderRejectedReason orderRejectedReason = orderRejectedReason();
        if (orderRejectedReason == null) {
            builder.append(", orderRejectedReason=").append(orderRejectedReasonRaw());
        }
        else {
            builder.append(", orderRejectedReason=").append(orderRejectedReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
