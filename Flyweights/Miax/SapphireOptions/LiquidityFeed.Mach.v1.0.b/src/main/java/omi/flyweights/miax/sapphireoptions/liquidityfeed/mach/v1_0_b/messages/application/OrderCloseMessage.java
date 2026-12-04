package omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_b.messages.application;

import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_b.enums.SimpleOrComplexOrder;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_b.types.Message;

/**
 * Represents the OrderCloseMessage message from the LiquidityFeed protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate Order Close for Sapphire Options Simple and Complex Orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCloseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Close Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #simpleOrComplexOrder()} starts, from the message's start.
     */
    public static final int SIMPLE_OR_COMPLEX_ORDER_OFFSET = 4;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCloseMessage() {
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
     * Time at which this product is added/updated on Sapphire system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Simple or Complex Order indicator
     *
     * @return the value, or null when the protocol declares none for {@link #simpleOrComplexOrderRaw()}
     */
    public SimpleOrComplexOrder simpleOrComplexOrder() {
        return SimpleOrComplexOrder.get(simpleOrComplexOrderRaw());
    }

    /**
     * Simple or Complex Order indicator
     *
     * @return the value as it was sent
     */
    public char simpleOrComplexOrderRaw() {
        return (char) (buffer.getByte(offset + SIMPLE_OR_COMPLEX_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Sapphire assigned Order ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        SimpleOrComplexOrder simpleOrComplexOrder = simpleOrComplexOrder();
        if (simpleOrComplexOrder == null) {
            builder.append(", simpleOrComplexOrder=").append(simpleOrComplexOrderRaw());
        }
        else {
            builder.append(", simpleOrComplexOrder=").append(simpleOrComplexOrder.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
