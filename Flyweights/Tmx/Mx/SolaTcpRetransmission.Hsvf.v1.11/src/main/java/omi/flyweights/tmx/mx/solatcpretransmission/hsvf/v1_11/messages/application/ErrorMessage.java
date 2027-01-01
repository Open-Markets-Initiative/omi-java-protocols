package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.TextView;

/**
 * Represents the ErrorMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * Error Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ErrorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Error Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 84;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 0;

    /**
     * Where {@link #errorMsg()} starts, from the message's start.
     */
    public static final int ERROR_MSG_OFFSET = 4;

    private final TextView errorMsgView = new TextView(80, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ErrorMessage() {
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
     * Error Code; Refer to Error Definitions
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long errorCode() {
        return Codec.getDigits(buffer, offset + ERROR_CODE_OFFSET, 4);
    }

    /**
     * Error Message; Refer to Error Definitions
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView errorMsg() {
        return errorMsgView.wrap(buffer, offset + ERROR_MSG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("errorCode=");
        Codec.appendText(builder, buffer, offset + ERROR_CODE_OFFSET, 4);
        builder.append(", errorMsg=").append(errorMsg());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
