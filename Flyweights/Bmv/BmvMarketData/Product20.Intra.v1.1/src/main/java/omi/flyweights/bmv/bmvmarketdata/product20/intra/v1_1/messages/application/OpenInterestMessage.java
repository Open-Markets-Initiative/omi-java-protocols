package omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.types.Message;

/**
 * Represents the OpenInterestMessage message from the Product20 protocol.
 *
 * <p>
 * Open Interest
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 4;

    /**
     * The decimal places of {@link #openInterest()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_INTEREST_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenInterestMessage() {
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
     * Open interest
     *
     * @return the raw integer, the value times ten to the power of OPEN_INTEREST_DECIMALS
     */
    public int openInterest() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", openInterest=").append(openInterest());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
