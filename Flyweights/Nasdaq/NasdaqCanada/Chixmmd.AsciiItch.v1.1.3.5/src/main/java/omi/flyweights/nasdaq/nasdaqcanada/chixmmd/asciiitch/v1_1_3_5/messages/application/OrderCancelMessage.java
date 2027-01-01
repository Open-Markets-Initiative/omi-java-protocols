package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Message;

/**
 * Represents the OrderCancelMessage message from the Chixmmd protocol.
 *
 * <p>
 * An Order Cancel Message is sent whenever an order on the book is fully canceled, its quantity revised down or when a pegged order is re-priced. Not applicable to CXD.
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
     * Where {@link #orderReference()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_OFFSET = 0;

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
     * Day unique order reference number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderReference() {
        return Codec.getDigits(buffer, offset + ORDER_REFERENCE_OFFSET, 9);
    }

    /**
     * Number of shares cancelled
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long canceledShares() {
        return Codec.getDigits(buffer, offset + CANCELED_SHARES_OFFSET, 6);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReference=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_OFFSET, 9);
        builder.append(", canceledShares=");
        Codec.appendText(builder, buffer, offset + CANCELED_SHARES_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
