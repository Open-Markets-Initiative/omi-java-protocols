package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Message;

/**
 * Represents the ConfirmConnectionMessage message from the ClearingMember protocol.
 *
 * <p>
 * Confirm connection message, which either party sends when no new message has arrived from the other after the number of seconds set in the HeartBtInt field of L50.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConfirmConnectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Confirm Connection Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConfirmConnectionMessage() {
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
     * Status code, referring to the Error Message Tables.
     *
     * @return the value, or null when the protocol declares none for {@link #statusCodeRaw()}
     */
    public StatusCode statusCode() {
        return StatusCode.get(statusCodeRaw());
    }

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the value as it was sent
     */
    public short statusCodeRaw() {
        return (short) (buffer.getByte(offset + STATUS_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        StatusCode statusCode = statusCode();
        if (statusCode == null) {
            builder.append("statusCode=").append(statusCodeRaw());
        }
        else {
            builder.append("statusCode=").append(statusCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
