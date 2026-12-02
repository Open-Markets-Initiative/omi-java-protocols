package omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Message;

/**
 * Represents the OrderReplaceMessage message from the TotalView protocol.
 *
 * <p>
 * Order Replace Message.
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
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 20;

    /**
     * Where {@link #replacePrice()} starts, from the message's start.
     */
    public static final int REPLACE_PRICE_OFFSET = 28;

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
     * Nanoseconds since last Time Stamp seconds message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original order number of the order being replaced.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalOrderNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_ORDER_NUMBER_OFFSET);
    }

    /**
     * The new reference number for the order at the time of replacement.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newOrderNumber() {
        return Codec.getLongBE(buffer, offset + NEW_ORDER_NUMBER_OFFSET);
    }

    /**
     * The total quantity of the order being added to the book.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The price of the new order, or reference price update.
     *
     * @return the value
     */
    public long replacePrice() {
        return Codec.getIntBE(buffer, offset + REPLACE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", originalOrderNumber=").append(Long.toUnsignedString(originalOrderNumber()));
        builder.append(", newOrderNumber=").append(Long.toUnsignedString(newOrderNumber()));
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", replacePrice=").append(replacePrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
