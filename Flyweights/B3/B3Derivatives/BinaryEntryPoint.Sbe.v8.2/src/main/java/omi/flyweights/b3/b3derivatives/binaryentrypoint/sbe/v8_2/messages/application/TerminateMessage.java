package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.enums.TerminationCode;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.types.Message;

/**
 * Represents the TerminateMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * TerminateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TerminateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Terminate Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #sessionVerId()} starts, from the message's start.
     */
    public static final int SESSION_VER_ID_OFFSET = 4;

    /**
     * Where {@link #terminationCode()} starts, from the message's start.
     */
    public static final int TERMINATION_CODE_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TerminateMessage() {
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
     * terminationCode
     *
     * @return the value, or null when the protocol declares none for {@link #terminationCodeRaw()}
     */
    public TerminationCode terminationCode() {
        return TerminationCode.get(terminationCodeRaw());
    }

    /**
     * terminationCode
     *
     * @return the value as it was sent
     */
    public short terminationCodeRaw() {
        return (short) (buffer.getByte(offset + TERMINATION_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", sessionVerId=").append(Long.toUnsignedString(sessionVerId()));
        TerminationCode terminationCode = terminationCode();
        if (terminationCode == null) {
            builder.append(", terminationCode=").append(terminationCodeRaw());
        }
        else {
            builder.append(", terminationCode=").append(terminationCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
