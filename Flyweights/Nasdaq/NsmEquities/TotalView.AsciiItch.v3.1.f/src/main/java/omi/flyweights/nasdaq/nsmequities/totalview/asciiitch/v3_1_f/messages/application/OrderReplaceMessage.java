package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums.Display;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Message;

/**
 * Represents the OrderReplaceMessage message from the TotalView protocol.
 *
 * <p>
 * This message is sent whenever an order on the book has been cancel and replaced. All remaining shares from the original order are no longer accessible, and must be removed. The new order details are provided for the replacement, along with a new order reference number which will be used henceforth. The side, stock, and attribution (if any) remain the same as the original order, so they are not given in this message.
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
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #originalOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #newOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int NEW_ORDER_REFERENCE_NUMBER_OFFSET = 12;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 24;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #display()} starts, from the message's start.
     */
    public static final int DISPLAY_OFFSET = 40;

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
     * The original reference number of the order being replaced.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originalOrderReferenceNumber() {
        return Codec.getDigits(buffer, offset + ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET, 12);
    }

    /**
     * The new reference number for this order. Note that new reference numbers mean new time priority, so this order belongs below other orders at the same price in priority.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long newOrderReferenceNumber() {
        return Codec.getDigits(buffer, offset + NEW_ORDER_REFERENCE_NUMBER_OFFSET, 12);
    }

    /**
     * The total number of shares associated with the order being added to the book.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shares() {
        return Codec.getDigits(buffer, offset + SHARES_OFFSET, 6);
    }

    /**
     * The display price of the new order. Refer to Data Types for field processing notes.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 10, 4, false);
    }

    /**
     * Indicates the Display code for the order.
     *
     * @return the value, or null when the protocol declares none for {@link #displayRaw()}
     */
    public Display display() {
        return Display.get(displayRaw());
    }

    /**
     * Indicates the Display code for the order.
     *
     * @return the value as it was sent
     */
    public char displayRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originalOrderReferenceNumber=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET, 12);
        builder.append(", newOrderReferenceNumber=");
        Codec.appendText(builder, buffer, offset + NEW_ORDER_REFERENCE_NUMBER_OFFSET, 12);
        builder.append(", shares=");
        Codec.appendText(builder, buffer, offset + SHARES_OFFSET, 6);
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 10);
        Display display = display();
        if (display == null) {
            builder.append(", display=").append(displayRaw());
        }
        else {
            builder.append(", display=").append(display.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
