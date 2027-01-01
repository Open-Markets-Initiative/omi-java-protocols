package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.messages.application;

import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Codec;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Message;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.TextView;

/**
 * Represents the ErrorMessage message from the SolaTradeReporting protocol.
 *
 * <p>
 * The guide heads this message up to 112 bytes, while the fields it states measure 114 including the 28 byte header.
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
    public static final int BYTE_LENGTH = 86;

    /**
     * Where {@link #referenceMessageType()} starts, from the message's start.
     */
    public static final int REFERENCE_MESSAGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 2;

    /**
     * Where {@link #errorText()} starts, from the message's start.
     */
    public static final int ERROR_TEXT_OFFSET = 6;

    private final TextView errorTextView = new TextView(80, (byte) ' ', false, true);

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
     * Message Type of the message which caused the error.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long referenceMessageType() {
        return Codec.getDigits(buffer, offset + REFERENCE_MESSAGE_TYPE_OFFSET, 2);
    }

    /**
     * Refer to Error Codes below.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long errorCode() {
        return Codec.getDigits(buffer, offset + ERROR_CODE_OFFSET, 4);
    }

    /**
     * Contains the error description.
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
        builder.append("referenceMessageType=");
        Codec.appendText(builder, buffer, offset + REFERENCE_MESSAGE_TYPE_OFFSET, 2);
        builder.append(", errorCode=");
        Codec.appendText(builder, buffer, offset + ERROR_CODE_OFFSET, 4);
        builder.append(", errorText=").append(errorText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
