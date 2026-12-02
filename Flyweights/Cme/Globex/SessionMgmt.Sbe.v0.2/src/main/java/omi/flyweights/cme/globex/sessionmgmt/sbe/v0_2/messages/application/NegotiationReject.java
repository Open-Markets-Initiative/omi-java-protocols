package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application;

import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums.ErrorCodes;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Codec;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Flyweight;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Message;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.TextView;

/**
 * Represents the NegotiationReject message from the SessionMgmt protocol.
 *
 * <p>
 * NegotiationReject
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NegotiationReject extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Negotiation Reject";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 70;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 48;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 56;

    /**
     * Where {@link #errorCodes()} starts, from the message's start.
     */
    public static final int ERROR_CODES_OFFSET = 64;

    private final TextView reasonView = new TextView(48, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NegotiationReject() {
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
     * Reject reason details
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reason() {
        return reasonView.wrap(buffer, offset + REASON_OFFSET);
    }

    /**
     * Session Identifier defined as type long uInt64, recommended to use timestamp as number of microseconds since Unix epoch
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Time of request, recommended to use timestamp as number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * Error code for reject reason
     *
     * @return the value, or null when the protocol declares none for {@link #errorCodesRaw()}
     */
    public ErrorCodes errorCodes() {
        return ErrorCodes.get(errorCodesRaw());
    }

    /**
     * Error code for reject reason
     *
     * @return the value as it was sent
     */
    public short errorCodesRaw() {
        return (short) (buffer.getByte(offset + ERROR_CODES_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reason=").append(reason());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        ErrorCodes errorCodes = errorCodes();
        if (errorCodes == null) {
            builder.append(", errorCodes=").append(errorCodesRaw());
        }
        else {
            builder.append(", errorCodes=").append(errorCodes.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
