package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.types.Message;

/**
 * Represents the GapFillMessage message from the OrdersApi protocol.
 *
 * <p>
 * GapFillMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GapFillMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gap Fill Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #newSequenceNumber()} starts, from the message's start.
     */
    public static final int NEW_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #gapFillPadding()} starts, from the message's start.
     */
    public static final int GAP_FILL_PADDING_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GapFillMessage() {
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
     * newSequenceNumber
     *
     * @return the value
     */
    public long newSequenceNumber() {
        return Codec.getIntLE(buffer, offset + NEW_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * padding
     *
     * @return the value
     */
    public long gapFillPadding() {
        return Codec.getIntLE(buffer, offset + GAP_FILL_PADDING_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("newSequenceNumber=").append(newSequenceNumber());
        builder.append(", gapFillPadding=").append(gapFillPadding());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
