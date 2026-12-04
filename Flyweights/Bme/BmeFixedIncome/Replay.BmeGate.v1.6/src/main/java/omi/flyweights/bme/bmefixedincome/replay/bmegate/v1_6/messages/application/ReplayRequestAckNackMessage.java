package omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.enums.Status;
import omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.replay.bmegate.v1_6.types.Message;

/**
 * Represents the ReplayRequestAckNackMessage message from the Replay protocol.
 *
 * <p>
 * Message sent by the Replay Server as an inmediate answer to a Replay Request (Msg Type = 0x09). In this message the sequence number will always be 0
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayRequestAckNackMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Request Ack Nack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #sequenceNumberFrom()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_FROM_OFFSET = 4;

    /**
     * Where {@link #sequenceNumberTo()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_TO_OFFSET = 8;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 12;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayRequestAckNackMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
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

    /**
     * 0x00 = Rejected/NAck
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * 0x00 = Rejected/NAck
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", sequenceNumberFrom=").append(sequenceNumberFrom());
        builder.append(", sequenceNumberTo=").append(sequenceNumberTo());
        builder.append(", requestId=").append(requestId());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
