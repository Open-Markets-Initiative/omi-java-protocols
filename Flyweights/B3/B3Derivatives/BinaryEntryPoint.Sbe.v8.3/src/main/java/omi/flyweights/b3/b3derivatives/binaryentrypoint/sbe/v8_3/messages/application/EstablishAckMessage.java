package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Message;

/**
 * Represents the EstablishAckMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * EstablishAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establish Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #sessionVerId()} starts, from the message's start.
     */
    public static final int SESSION_VER_ID_OFFSET = 4;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 12;

    /**
     * Where {@link #keepAliveInterval()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_INTERVAL_OFFSET = 20;

    /**
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 28;

    /**
     * Where {@link #lastIncomingSeqNo()} starts, from the message's start.
     */
    public static final int LAST_INCOMING_SEQ_NO_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishAckMessage() {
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
     * sessionVerID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sessionVerId() {
        return Codec.getLongLE(buffer, offset + SESSION_VER_ID_OFFSET);
    }

    /**
     * requestTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * keepAliveInterval
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long keepAliveInterval() {
        return Codec.getLongLE(buffer, offset + KEEP_ALIVE_INTERVAL_OFFSET);
    }

    /**
     * nextSeqNo
     *
     * @return the value
     */
    public long nextSeqNo() {
        return Codec.getIntLE(buffer, offset + NEXT_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * lastIncomingSeqNo
     *
     * @return the value
     */
    public long lastIncomingSeqNo() {
        return Codec.getIntLE(buffer, offset + LAST_INCOMING_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", sessionVerId=").append(Long.toUnsignedString(sessionVerId()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        builder.append(", keepAliveInterval=").append(Long.toUnsignedString(keepAliveInterval()));
        builder.append(", nextSeqNo=").append(nextSeqNo());
        builder.append(", lastIncomingSeqNo=").append(lastIncomingSeqNo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
