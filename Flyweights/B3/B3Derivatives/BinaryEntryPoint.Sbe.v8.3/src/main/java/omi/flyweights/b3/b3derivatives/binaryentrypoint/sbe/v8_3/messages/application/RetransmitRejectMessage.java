package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums.RetransmitRejectCode;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Message;

/**
 * Represents the RetransmitRejectMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * RetransmitRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmitRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmit Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #retransmitRejectCode()} starts, from the message's start.
     */
    public static final int RETRANSMIT_REJECT_CODE_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmitRejectMessage() {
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
     * requestTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * retransmitRejectCode
     *
     * @return the value, or null when the protocol declares none for {@link #retransmitRejectCodeRaw()}
     */
    public RetransmitRejectCode retransmitRejectCode() {
        return RetransmitRejectCode.get(retransmitRejectCodeRaw());
    }

    /**
     * retransmitRejectCode
     *
     * @return the value as it was sent
     */
    public short retransmitRejectCodeRaw() {
        return (short) (buffer.getByte(offset + RETRANSMIT_REJECT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", requestTimestamp=").append(requestTimestamp());
        RetransmitRejectCode retransmitRejectCode = retransmitRejectCode();
        if (retransmitRejectCode == null) {
            builder.append(", retransmitRejectCode=").append(retransmitRejectCodeRaw());
        }
        else {
            builder.append(", retransmitRejectCode=").append(retransmitRejectCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
