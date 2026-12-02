package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums.NegotiationRejectCode;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Message;

/**
 * Represents the NegotiateRejectMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * NegotiateRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NegotiateRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Negotiate Reject Message";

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
     * Where {@link #enteringFirmOptional()} starts, from the message's start.
     */
    public static final int ENTERING_FIRM_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #negotiationRejectCode()} starts, from the message's start.
     */
    public static final int NEGOTIATION_REJECT_CODE_OFFSET = 24;

    /**
     * Where {@link #currentSessionVerId()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_VER_ID_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NegotiateRejectMessage() {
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
    public long enteringFirmOptional() {
        return Codec.getIntLE(buffer, offset + ENTERING_FIRM_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * negotiationRejectCode
     *
     * @return the value, or null when the protocol declares none for {@link #negotiationRejectCodeRaw()}
     */
    public NegotiationRejectCode negotiationRejectCode() {
        return NegotiationRejectCode.get(negotiationRejectCodeRaw());
    }

    /**
     * negotiationRejectCode
     *
     * @return the value as it was sent
     */
    public short negotiationRejectCodeRaw() {
        return (short) (buffer.getByte(offset + NEGOTIATION_REJECT_CODE_OFFSET) & 0xFF);
    }

    /**
     * currentSessionVerID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long currentSessionVerId() {
        return Codec.getLongLE(buffer, offset + CURRENT_SESSION_VER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", sessionVerId=").append(Long.toUnsignedString(sessionVerId()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        builder.append(", enteringFirmOptional=").append(enteringFirmOptional());
        NegotiationRejectCode negotiationRejectCode = negotiationRejectCode();
        if (negotiationRejectCode == null) {
            builder.append(", negotiationRejectCode=").append(negotiationRejectCodeRaw());
        }
        else {
            builder.append(", negotiationRejectCode=").append(negotiationRejectCode.name());
        }
        builder.append(", currentSessionVerId=").append(Long.toUnsignedString(currentSessionVerId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
