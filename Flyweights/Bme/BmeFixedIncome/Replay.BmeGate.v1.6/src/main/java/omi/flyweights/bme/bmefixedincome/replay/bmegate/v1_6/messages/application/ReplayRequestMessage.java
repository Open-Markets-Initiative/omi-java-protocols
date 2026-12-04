package omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.types.Message;

/**
 * Represents the ReplayRequestMessage message from the Replay protocol.
 *
 * <p>
 * Message sent by the client application to request the replay of some specific UDP messages through the TCP Replay channel
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #sequenceNumberFrom()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_FROM_OFFSET = 0;

    /**
     * Where {@link #sequenceNumberTo()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_TO_OFFSET = 4;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayRequestMessage() {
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
     * Sequence number of first message to be replayed
     *
     * @return the value
     */
    public long sequenceNumberFrom() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_FROM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Actual sequence number corresponding to the Snapshot
     *
     * @return the value
     */
    public long sequenceNumberTo() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_TO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumberFrom=").append(sequenceNumberFrom());
        builder.append(", sequenceNumberTo=").append(sequenceNumberTo());
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
