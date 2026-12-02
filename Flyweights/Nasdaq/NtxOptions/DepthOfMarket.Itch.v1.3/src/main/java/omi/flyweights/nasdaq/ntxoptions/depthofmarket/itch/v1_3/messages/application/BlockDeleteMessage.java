package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application;

import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Message;

/**
 * Represents the BlockDeleteMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message contains a block of Single Side Deletes. Each reference number inside the block represents an order or a side of a quote that is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BlockDeleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Block Delete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #totalNumberOfReferenceNumberDeltas()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_REFERENCE_NUMBER_DELTAS_OFFSET = 4;

    /**
     * Where {@link #referenceNumberDeltan()} starts, from the message's start.
     */
    public static final int REFERENCE_NUMBER_DELTAN_OFFSET = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BlockDeleteMessage() {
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
     * Nanoseconds portion of timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of single side deletes in this block. Max possible value = 360
     *
     * @return the value
     */
    public int totalNumberOfReferenceNumberDeltas() {
        return Codec.getShortBE(buffer, offset + TOTAL_NUMBER_OF_REFERENCE_NUMBER_DELTAS_OFFSET) & 0xFFFF;
    }

    /**
     * The order/quote side reference number delta associated with the cancelled order/quote. n = 0 to (Total Number – 1)
     *
     * @return the value
     */
    public long referenceNumberDeltan() {
        return Codec.getIntBE(buffer, offset + REFERENCE_NUMBER_DELTAN_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", totalNumberOfReferenceNumberDeltas=").append(totalNumberOfReferenceNumberDeltas());
        builder.append(", referenceNumberDeltan=").append(referenceNumberDeltan());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
