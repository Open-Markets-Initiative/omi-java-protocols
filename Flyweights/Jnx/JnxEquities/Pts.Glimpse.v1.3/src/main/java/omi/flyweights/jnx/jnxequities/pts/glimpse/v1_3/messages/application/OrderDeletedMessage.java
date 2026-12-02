package omi.flyweights.jnx.jnxequities.pts.glimpse.v1_3.messages.application;

import omi.flyweights.jnx.jnxequities.pts.glimpse.v1_3.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v1_3.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v1_3.types.Message;

/**
 * Represents the OrderDeletedMessage message from the Pts protocol.
 *
 * <p>
 * Order Deleted Message is sent whenever an order in the book has been canceled.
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
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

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
     * Number of nanoseconds since last Timestamp Seconds Message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference number of the accepted order; zero indicates a reference price message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
