package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.messages.application;

import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Codec;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Flyweight;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Message;

/**
 * Represents the OrderReplacedMessage message from the Pts protocol.
 *
 * <p>
 * An Order Replaced Message is sent whenever an order on the book is replaced.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderReplacedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Replaced Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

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
    public static final int PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderReplacedMessage() {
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
     * Reference number of the original order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalOrderNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_ORDER_NUMBER_OFFSET);
    }

    /**
     * Reference number of the replaced order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newOrderNumber() {
        return Codec.getLongBE(buffer, offset + NEW_ORDER_NUMBER_OFFSET);
    }

    /**
     * Total number of shares added to the book. Ignore if reference price message.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the order. 7FFFFFFF hex = market order. Reference Price if zero in Order Number.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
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
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
