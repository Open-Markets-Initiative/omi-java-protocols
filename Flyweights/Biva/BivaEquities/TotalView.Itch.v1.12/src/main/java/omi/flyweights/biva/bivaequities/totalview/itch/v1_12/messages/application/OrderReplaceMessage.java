package omi.flyweights.biva.bivaequities.totalview.itch.v1_12.messages.application;

import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.types.Codec;
import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.types.Flyweight;
import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.types.Message;

/**
 * Represents the OrderReplaceMessage message from the TotalView protocol.
 *
 * <p>
 * Updated order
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
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #originalOrderNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #newOrderNumber()} starts, from the message's start.
     */
    public static final int NEW_ORDER_NUMBER_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 20;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 28;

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
     * Nanoseconds since last Time Stamp seconds message
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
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
     * Total quantity of the order being added to the book
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The price of the new order, 0x7FFFFFFF for a market order
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", originalOrderNumber=").append(Long.toUnsignedString(originalOrderNumber()));
        builder.append(", newOrderNumber=").append(Long.toUnsignedString(newOrderNumber()));
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
