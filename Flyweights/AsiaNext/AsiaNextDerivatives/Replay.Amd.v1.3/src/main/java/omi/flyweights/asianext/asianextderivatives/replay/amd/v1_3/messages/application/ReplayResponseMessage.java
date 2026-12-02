package omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.messages.application;

import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.enums.ResponseCode;
import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.types.Message;

/**
 * Represents the ReplayResponseMessage message from the Replay protocol.
 *
 * <p>
 * AsiaNext will send a Replay Response message to the recipient to acknowledge a successful Login or to report problems with a Resend Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #responseCode()} starts, from the message's start.
     */
    public static final int RESPONSE_CODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayResponseMessage() {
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
     * Replay response code
     *
     * @return the value, or null when the protocol declares none for {@link #responseCodeRaw()}
     */
    public ResponseCode responseCode() {
        return ResponseCode.get(responseCodeRaw());
    }

    /**
     * Replay response code
     *
     * @return the value as it was sent
     */
    public short responseCodeRaw() {
        return (short) (buffer.getByte(offset + RESPONSE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ResponseCode responseCode = responseCode();
        if (responseCode == null) {
            builder.append("responseCode=").append(responseCodeRaw());
        }
        else {
            builder.append("responseCode=").append(responseCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
