package omi.flyweights.nyse.nyseequities.openbook.ultra.v2_1_b.messages.application;

import omi.flyweights.nyse.nyseequities.openbook.ultra.v2_1_b.types.Codec;
import omi.flyweights.nyse.nyseequities.openbook.ultra.v2_1_b.types.Flyweight;
import omi.flyweights.nyse.nyseequities.openbook.ultra.v2_1_b.types.Message;

/**
 * Represents the SequenceNumberResetMessage message from the OpenBook protocol.
 *
 * <p>
 * This message is sent to reset the Packet Sequence Number.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SequenceNumberResetMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sequence Number Reset Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #nextSequenceNumber()} starts, from the message's start.
     */
    public static final int NEXT_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SequenceNumberResetMessage() {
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
     * The sequence number that will follow in the next packet. Always = 2.
     *
     * @return the value
     */
    public int nextSequenceNumber() {
        return Codec.getIntBE(buffer, offset + NEXT_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nextSequenceNumber=").append(nextSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
