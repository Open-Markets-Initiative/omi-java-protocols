package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.ErrorCode;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.TextView;

/**
 * Represents the ErrorMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * This message will be sent to indicate an error.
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
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #messageTypeInError()} starts, from the message's start.
     */
    public static final int MESSAGE_TYPE_IN_ERROR_OFFSET = 0;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 1;

    /**
     * Where {@link #errorText()} starts, from the message's start.
     */
    public static final int ERROR_TEXT_OFFSET = 8;

    private final TextView errorTextView = new TextView(80, (byte) '0', true, false);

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
     * Message Type which caused the Error
     *
     * @return the value
     */
    public short messageTypeInError() {
        return (short) (buffer.getByte(offset + MESSAGE_TYPE_IN_ERROR_OFFSET) & 0xFF);
    }

    /**
     * Error code
     *
     * @return the value, or null when the protocol declares none for {@link #errorCodeRaw()}
     */
    public ErrorCode errorCode() {
        return ErrorCode.get(errorCodeRaw());
    }

    /**
     * Error code
     *
     * @return the value as it was sent
     */
    public short errorCodeRaw() {
        return (short) (buffer.getByte(offset + ERROR_CODE_OFFSET) & 0xFF);
    }

    /**
     * Error Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView errorText() {
        return errorTextView.wrap(buffer, offset + ERROR_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageTypeInError=").append(messageTypeInError());
        ErrorCode errorCode = errorCode();
        if (errorCode == null) {
            builder.append(", errorCode=").append(errorCodeRaw());
        }
        else {
            builder.append(", errorCode=").append(errorCode.name());
        }
        builder.append(", errorText=").append(errorText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
