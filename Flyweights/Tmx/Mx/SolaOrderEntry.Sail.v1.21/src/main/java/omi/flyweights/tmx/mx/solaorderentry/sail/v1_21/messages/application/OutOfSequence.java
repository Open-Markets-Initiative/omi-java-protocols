package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;

/**
 * Represents the OutOfSequence message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OutOfSequence extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Out Of Sequence";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #receivedUserSequenceId()} starts, from the message's start.
     */
    public static final int RECEIVED_USER_SEQUENCE_ID_OFFSET = 0;

    /**
     * Where {@link #expectedLastUserSequenceId()} starts, from the message's start.
     */
    public static final int EXPECTED_LAST_USER_SEQUENCE_ID_OFFSET = 8;

    /**
     * Where {@link #userMessageTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int USER_MESSAGE_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OutOfSequence() {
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
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long receivedUserSequenceId() {
        return Codec.getDigits(buffer, offset + RECEIVED_USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expectedLastUserSequenceId() {
        return Codec.getDigits(buffer, offset + EXPECTED_LAST_USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long userMessageTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + USER_MESSAGE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("receivedUserSequenceId=");
        Codec.appendText(builder, buffer, offset + RECEIVED_USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", expectedLastUserSequenceId=");
        Codec.appendText(builder, buffer, offset + EXPECTED_LAST_USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", userMessageTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + USER_MESSAGE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
