package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the TechnicalErrorNotice message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TechnicalErrorNotice extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Technical Error Notice";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 218;

    /**
     * Where {@link #receivedMessageType()} starts, from the message's start.
     */
    public static final int RECEIVED_MESSAGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #precedingUserSequenceIdReceivedZeroesIfNone()} starts, from the message's start.
     */
    public static final int PRECEDING_USER_SEQUENCE_ID_RECEIVED_ZEROES_IF_NONE_OFFSET = 2;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 10;

    /**
     * Where {@link #errorPosition()} starts, from the message's start.
     */
    public static final int ERROR_POSITION_OFFSET = 14;

    /**
     * Where {@link #errorMessage()} starts, from the message's start.
     */
    public static final int ERROR_MESSAGE_OFFSET = 18;

    /**
     * Where {@link #startOfMessageInError()} starts, from the message's start.
     */
    public static final int START_OF_MESSAGE_IN_ERROR_OFFSET = 118;

    private final TextView receivedMessageTypeView = new TextView(2, (byte) '0', true, false);

    private final TextView errorMessageView = new TextView(100, (byte) ' ', false, true);

    private final TextView startOfMessageInErrorView = new TextView(100, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TechnicalErrorNotice() {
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
     * Type of message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView receivedMessageType() {
        return receivedMessageTypeView.wrap(buffer, offset + RECEIVED_MESSAGE_TYPE_OFFSET);
    }

    /**
     * Type of message
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long receivedMessageTypeRaw() {
        return (Codec.getShortBE(buffer, offset + RECEIVED_MESSAGE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long precedingUserSequenceIdReceivedZeroesIfNone() {
        return Codec.getDigits(buffer, offset + PRECEDING_USER_SEQUENCE_ID_RECEIVED_ZEROES_IF_NONE_OFFSET, 8);
    }

    /**
     * Numeric identifier of the error
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long errorCode() {
        return Codec.getDigits(buffer, offset + ERROR_CODE_OFFSET, 4);
    }

    /**
     * Determines the bytes at which an error has been detected
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long errorPosition() {
        return Codec.getDigits(buffer, offset + ERROR_POSITION_OFFSET, 4);
    }

    /**
     * First 100 characters of an erroneous message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView errorMessage() {
        return errorMessageView.wrap(buffer, offset + ERROR_MESSAGE_OFFSET);
    }

    /**
     * Stated inline as String (100)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView startOfMessageInError() {
        return startOfMessageInErrorView.wrap(buffer, offset + START_OF_MESSAGE_IN_ERROR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("receivedMessageType=").append(receivedMessageType());
        builder.append(", precedingUserSequenceIdReceivedZeroesIfNone=");
        Codec.appendText(builder, buffer, offset + PRECEDING_USER_SEQUENCE_ID_RECEIVED_ZEROES_IF_NONE_OFFSET, 8);
        builder.append(", errorCode=");
        Codec.appendText(builder, buffer, offset + ERROR_CODE_OFFSET, 4);
        builder.append(", errorPosition=");
        Codec.appendText(builder, buffer, offset + ERROR_POSITION_OFFSET, 4);
        builder.append(", errorMessage=").append(errorMessage());
        builder.append(", startOfMessageInError=").append(startOfMessageInError());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
