package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.types.Message;

/**
 * Represents the BaseReferenceMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message indicates the base reference number to which all the order/quote/trade reference number deltas must be added to obtain the absolute order/quote PHLX reference number.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BaseReferenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Base Reference Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #baseReferenceNumber()} starts, from the message's start.
     */
    public static final int BASE_REFERENCE_NUMBER_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BaseReferenceMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The base reference number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long baseReferenceNumber() {
        return Codec.getLongBE(buffer, offset + BASE_REFERENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", baseReferenceNumber=").append(Long.toUnsignedString(baseReferenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
