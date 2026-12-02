package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_1.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_1.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_1.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_1.types.Message;

/**
 * Represents the RetransmitRequestMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * RetransmitRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmitRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmit Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #fromSeqNo()} starts, from the message's start.
     */
    public static final int FROM_SEQ_NO_OFFSET = 12;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmitRequestMessage() {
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
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * fromSeqNo
     *
     * @return the value
     */
    public long fromSeqNo() {
        return Codec.getIntLE(buffer, offset + FROM_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * count
     *
     * @return the value
     */
    public long count() {
        return Codec.getIntLE(buffer, offset + COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", fromSeqNo=").append(fromSeqNo());
        builder.append(", count=").append(count());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
