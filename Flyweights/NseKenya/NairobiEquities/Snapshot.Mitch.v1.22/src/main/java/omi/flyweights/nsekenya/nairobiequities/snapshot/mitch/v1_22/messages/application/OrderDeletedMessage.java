package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Message;

/**
 * Represents the OrderDeletedMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent to indicate that the remainder of a displayed order is cancelled.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderDeletedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Deleted Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderDeletedMessage() {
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
     * Nanoseconds offset from the last Time message.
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
