package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Message;

/**
 * Represents the ResendRequestMessage message from the OrdersApi protocol.
 *
 * <p>
 * ResendRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResendRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Resend Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #fromSequenceNumber()} starts, from the message's start.
     */
    public static final int FROM_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #toSequenceNumber()} starts, from the message's start.
     */
    public static final int TO_SEQUENCE_NUMBER_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResendRequestMessage() {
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
     * fromSequenceNumber
     *
     * @return the value
     */
    public long fromSequenceNumber() {
        return Codec.getIntLE(buffer, offset + FROM_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * toSequenceNumber
     *
     * @return the value
     */
    public long toSequenceNumber() {
        return Codec.getIntLE(buffer, offset + TO_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("fromSequenceNumber=").append(fromSequenceNumber());
        builder.append(", toSequenceNumber=").append(toSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
