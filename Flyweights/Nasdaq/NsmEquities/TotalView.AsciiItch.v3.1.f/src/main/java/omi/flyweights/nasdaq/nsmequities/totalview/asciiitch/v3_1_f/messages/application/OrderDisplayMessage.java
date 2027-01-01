package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Message;

/**
 * Represents the OrderDisplayMessage message from the TotalView protocol.
 *
 * <p>
 * This message is disseminated to alert the TotalView-ITCH users that a Flash order has been added to the continuous order book for display on all NASDAQ data feeds.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderDisplayMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Display Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderDisplayMessage() {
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
     * The unique reference number assigned to the new order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderReferenceNumber() {
        return Codec.getDigits(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET, 12);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReferenceNumber=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET, 12);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
