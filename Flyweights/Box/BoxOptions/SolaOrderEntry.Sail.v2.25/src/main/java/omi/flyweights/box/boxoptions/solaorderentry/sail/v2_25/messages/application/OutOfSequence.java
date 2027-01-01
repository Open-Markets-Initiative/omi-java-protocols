package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;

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
     * Where {@link #messageTimeLocal()} starts, from the message's start.
     */
    public static final int MESSAGE_TIME_LOCAL_OFFSET = 16;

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
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence. When the maximum User Sequence ID of 99999999 is reached, the Participant is required to reset back to 0 (zero), and then increment by 1 for each new business message sent to the Exchange. The same reset is required when the Participant reaches the next maximum User Sequence ID of 99999999 and so on.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long receivedUserSequenceId() {
        return Codec.getDigits(buffer, offset + RECEIVED_USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence. When the maximum User Sequence ID of 99999999 is reached, the Participant is required to reset back to 0 (zero), and then increment by 1 for each new business message sent to the Exchange. The same reset is required when the Participant reaches the next maximum User Sequence ID of 99999999 and so on.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expectedLastUserSequenceId() {
        return Codec.getDigits(buffer, offset + EXPECTED_LAST_USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * HHMMSS
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageTimeLocal() {
        return Codec.getDigits(buffer, offset + MESSAGE_TIME_LOCAL_OFFSET, 6);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("receivedUserSequenceId=");
        Codec.appendText(builder, buffer, offset + RECEIVED_USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", expectedLastUserSequenceId=");
        Codec.appendText(builder, buffer, offset + EXPECTED_LAST_USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", messageTimeLocal=");
        Codec.appendText(builder, buffer, offset + MESSAGE_TIME_LOCAL_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
