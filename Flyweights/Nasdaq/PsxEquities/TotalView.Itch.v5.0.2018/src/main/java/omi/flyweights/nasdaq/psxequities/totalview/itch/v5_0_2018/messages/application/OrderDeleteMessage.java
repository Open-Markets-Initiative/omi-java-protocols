package omi.flyweights.nasdaq.psxequities.totalview.itch.v5_0_2018.messages.application;

import omi.flyweights.nasdaq.psxequities.totalview.itch.v5_0_2018.types.Codec;
import omi.flyweights.nasdaq.psxequities.totalview.itch.v5_0_2018.types.Flyweight;
import omi.flyweights.nasdaq.psxequities.totalview.itch.v5_0_2018.types.Message;

/**
 * Represents the OrderDeleteMessage message from the TotalView protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is being cancelled. All remaining shares are no longer accessible so the order must be removed from the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderDeleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Delete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderDeleteMessage() {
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
     * Always 0
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * NASDAQ PSX internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsignedBE(buffer, offset + TIMESTAMP_OFFSET, 6);
    }

    /**
     * The unique reference number assigned to the new order at the time of receipt.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
