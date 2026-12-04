package omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.types.Message;

/**
 * Represents the MiddlePriceExistingQuotesMessage message from the Product17 protocol.
 *
 * <p>
 * Generated when an instrument enters a posture in the hidden electronic Middle Price book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MiddlePriceExistingQuotesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Middle Price Existing Quotes Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #existingPostures()} starts, from the message's start.
     */
    public static final int EXISTING_POSTURES_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MiddlePriceExistingQuotesMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * For value equal to "1", True (there are postures), otherwise False (there are no postures).
     *
     * @return the character
     */
    public char existingPostures() {
        return (char) (buffer.getByte(offset + EXISTING_POSTURES_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", existingPostures=").append(existingPostures());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
