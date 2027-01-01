package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the EndOfTransmission message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfTransmission extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Transmission";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #endedSessionId()} starts, from the message's start.
     */
    public static final int ENDED_SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #lastUserSequenceIdReceived()} starts, from the message's start.
     */
    public static final int LAST_USER_SEQUENCE_ID_RECEIVED_OFFSET = 4;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 12;

    private final TextView endedSessionIdView = new TextView(4, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfTransmission() {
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
     * Identifies current session ID If set to blank spaces, this means the Participant wants to connect to the current session ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView endedSessionId() {
        return endedSessionIdView.wrap(buffer, offset + ENDED_SESSION_ID_OFFSET);
    }

    /**
     * Identifies current session ID If set to blank spaces, this means the Participant wants to connect to the current session ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long endedSessionIdRaw() {
        return (Codec.getIntBE(buffer, offset + ENDED_SESSION_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence. When the maximum User Sequence ID of 99999999 is reached, the Participant is required to reset back to 0 (zero), and then increment by 1 for each new business message sent to the Exchange. The same reset is required when the Participant reaches the next maximum User Sequence ID of 99999999 and so on.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastUserSequenceIdReceived() {
        return Codec.getDigits(buffer, offset + LAST_USER_SEQUENCE_ID_RECEIVED_OFFSET, 8);
    }

    /**
     * HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("endedSessionId=").append(endedSessionId());
        builder.append(", lastUserSequenceIdReceived=");
        Codec.appendText(builder, buffer, offset + LAST_USER_SEQUENCE_ID_RECEIVED_OFFSET, 8);
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
