package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Message;

/**
 * Represents the SingleSideDeleteMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * The message is sent when an order or a side of a quote is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideDeleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Delete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #referenceNumberDelta()} starts, from the message's start.
     */
    public static final int REFERENCE_NUMBER_DELTA_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideDeleteMessage() {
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
     * The order/quote reference number delta associated with the executed order.
     *
     * @return the value
     */
    public long referenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", referenceNumberDelta=").append(referenceNumberDelta());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
