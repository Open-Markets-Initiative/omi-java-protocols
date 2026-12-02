package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Message;

/**
 * Represents the NegotiateResponseMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * NegotiateResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NegotiateResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Negotiate Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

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
     * Where {@link #enteringFirm()} starts, from the message's start.
     */
    public static final int ENTERING_FIRM_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NegotiateResponseMessage() {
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
     * enteringFirm
     *
     * @return the value
     */
    public long enteringFirm() {
        return Codec.getIntLE(buffer, offset + ENTERING_FIRM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", sessionVerId=").append(Long.toUnsignedString(sessionVerId()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        builder.append(", enteringFirm=").append(enteringFirm());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
