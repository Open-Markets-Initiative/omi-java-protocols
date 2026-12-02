package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Message;

/**
 * Represents the OrderExecutedMessage message from the Level2Replay protocol.
 *
 * <p>
 * Indicates that the displayed portion of an order is fully or partially filled at its displayed price.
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
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #tradeMatchId()} starts, from the message's start.
     */
    public static final int TRADE_MATCH_ID_OFFSET = 16;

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
     * Nanoseconds since last message, accurate to the nearest microsecond.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Quantity executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeMatchId() {
        return Codec.getLongLE(buffer, offset + TRADE_MATCH_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", tradeMatchId=").append(Long.toUnsignedString(tradeMatchId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
