package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;

/**
 * Represents the RetransmissionRequestMessage message from the Retransmission protocol.
 *
 * <p>
 * Asks the exchange to replay a range of sequenced messages the client missed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #startSequence()} starts, from the message's start.
     */
    public static final int START_SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #numberOfMessages()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MESSAGES_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionRequestMessage() {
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
     * Start sequence number.
     *
     * @return the value
     */
    public long startSequence() {
        return Codec.getIntBE(buffer, offset + START_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of messages requested. -1 to indicate all messages are up to date.
     *
     * @return the value
     */
    public long numberOfMessages() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_MESSAGES_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("startSequence=").append(startSequence());
        builder.append(", numberOfMessages=").append(numberOfMessages());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
