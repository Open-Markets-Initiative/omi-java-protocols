package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_0.types.Message;

/**
 * Represents the OrderCancelMessage message from the TotalView protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is modified as a result of a partial cancellation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #canceledShares()} starts, from the message's start.
     */
    public static final int CANCELED_SHARES_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelMessage() {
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
     * The unique reference number assigned to the new order. The order reference number is increasing, but not necessarily sequential.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderReferenceNumber() {
        return Codec.getDigits(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET, 9);
    }

    /**
     * The number of shares being removed from the display size of the order as the result of a cancellation.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long canceledShares() {
        return Codec.getDigits(buffer, offset + CANCELED_SHARES_OFFSET, 6);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReferenceNumber=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET, 9);
        builder.append(", canceledShares=");
        Codec.appendText(builder, buffer, offset + CANCELED_SHARES_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
