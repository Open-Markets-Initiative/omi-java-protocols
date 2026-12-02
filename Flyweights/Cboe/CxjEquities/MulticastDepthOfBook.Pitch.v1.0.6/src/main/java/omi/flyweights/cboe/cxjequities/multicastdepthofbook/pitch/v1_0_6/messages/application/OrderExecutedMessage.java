package omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.messages.application;

import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.enums.TickDirection;
import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.types.Codec;
import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.types.Flyweight;
import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.types.Message;

/**
 * Represents the OrderExecutedMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Sent when a visible order on the Cboe Japan book is executed in whole or in part. The execution price equals the order price found in the original Add Order message or the order price in the latest Modify Order message referencing the Order Id.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 16;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 20;

    /**
     * Where {@link #contraOrderId()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #tickDirection()} starts, from the message's start.
     */
    public static final int TICK_DIRECTION_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * Nanoseconds since epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Day-specific identifier assigned to this order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cboe Japan generated day-unique execution identifier of this execution.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Order Id of the contra order to this execution. The contra order id may not have been previously sent in an Add Order message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long contraOrderId() {
        return Codec.getLongLE(buffer, offset + CONTRA_ORDER_ID_OFFSET);
    }

    /**
     * The tick direction of this trade.
     *
     * @return the value, or null when the protocol declares none for {@link #tickDirectionRaw()}
     */
    public TickDirection tickDirection() {
        return TickDirection.get(tickDirectionRaw());
    }

    /**
     * The tick direction of this trade.
     *
     * @return the value as it was sent
     */
    public char tickDirectionRaw() {
        return (char) (buffer.getByte(offset + TICK_DIRECTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", contraOrderId=").append(Long.toUnsignedString(contraOrderId()));
        TickDirection tickDirection = tickDirection();
        if (tickDirection == null) {
            builder.append(", tickDirection=").append(tickDirectionRaw());
        }
        else {
            builder.append(", tickDirection=").append(tickDirection.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
