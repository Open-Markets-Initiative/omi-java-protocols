package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Message;

/**
 * Represents the LongFormOrderCancelMessage message from the Chixmmd protocol.
 *
 * <p>
 * An Order Cancel Message is sent whenever an order on the book is fully canceled, its quantity revised down or when a pegged order is re-priced. Not applicable to CXD. Long form messages are used when either the price or size is larger than the standard messages can permit.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongFormOrderCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Form Order Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #orderReference()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_OFFSET = 0;

    /**
     * Where {@link #longCanceledShares()} starts, from the message's start.
     */
    public static final int LONG_CANCELED_SHARES_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongFormOrderCancelMessage() {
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
    public long longCanceledShares() {
        return Codec.getDigits(buffer, offset + LONG_CANCELED_SHARES_OFFSET, 10);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReference=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_OFFSET, 9);
        builder.append(", longCanceledShares=");
        Codec.appendText(builder, buffer, offset + LONG_CANCELED_SHARES_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
