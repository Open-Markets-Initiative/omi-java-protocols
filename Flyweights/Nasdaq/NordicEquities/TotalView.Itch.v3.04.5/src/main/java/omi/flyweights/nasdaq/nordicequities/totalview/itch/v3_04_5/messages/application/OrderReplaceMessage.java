package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.types.Message;

/**
 * Represents the OrderReplaceMessage message from the TotalView protocol.
 *
 * <p>
 * An order on the book has been cancel replaced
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
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #originalOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET = 10;

    /**
     * Where {@link #newOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int NEW_ORDER_REFERENCE_NUMBER_OFFSET = 18;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 26;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Reference number of the order being replaced
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalOrderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * New reference number for this order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newOrderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + NEW_ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Total number of shares in the order
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Display price of the new order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", originalOrderReferenceNumber=").append(Long.toUnsignedString(originalOrderReferenceNumber()));
        builder.append(", newOrderReferenceNumber=").append(Long.toUnsignedString(newOrderReferenceNumber()));
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
