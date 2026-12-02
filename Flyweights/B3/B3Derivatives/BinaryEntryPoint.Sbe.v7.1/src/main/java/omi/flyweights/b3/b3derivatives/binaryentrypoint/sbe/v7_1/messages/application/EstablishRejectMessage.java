package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.EstablishmentRejectCode;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Message;

/**
 * Represents the EstablishRejectMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * EstablishRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establish Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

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
     * Where {@link #establishmentRejectCode()} starts, from the message's start.
     */
    public static final int ESTABLISHMENT_REJECT_CODE_OFFSET = 20;

    /**
     * Where {@link #lastIncomingSeqNoOptional()} starts, from the message's start.
     */
    public static final int LAST_INCOMING_SEQ_NO_OPTIONAL_OFFSET = 22;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishRejectMessage() {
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
     * establishmentRejectCode
     *
     * @return the value, or null when the protocol declares none for {@link #establishmentRejectCodeRaw()}
     */
    public EstablishmentRejectCode establishmentRejectCode() {
        return EstablishmentRejectCode.get(establishmentRejectCodeRaw());
    }

    /**
     * establishmentRejectCode
     *
     * @return the value as it was sent
     */
    public short establishmentRejectCodeRaw() {
        return (short) (buffer.getByte(offset + ESTABLISHMENT_REJECT_CODE_OFFSET) & 0xFF);
    }

    /**
     * lastIncomingSeqNo
     *
     * @return the value
     */
    public long lastIncomingSeqNoOptional() {
        return Codec.getIntLE(buffer, offset + LAST_INCOMING_SEQ_NO_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", sessionVerId=").append(Long.toUnsignedString(sessionVerId()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        EstablishmentRejectCode establishmentRejectCode = establishmentRejectCode();
        if (establishmentRejectCode == null) {
            builder.append(", establishmentRejectCode=").append(establishmentRejectCodeRaw());
        }
        else {
            builder.append(", establishmentRejectCode=").append(establishmentRejectCode.name());
        }
        builder.append(", lastIncomingSeqNoOptional=").append(lastIncomingSeqNoOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
