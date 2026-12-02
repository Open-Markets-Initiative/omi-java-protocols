package omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.messages.application;

import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Codec;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Flyweight;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Message;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.TextView;

/**
 * Represents the ParticipantDirectoryMessage message from the TotalView protocol.
 *
 * <p>
 * Participant directory
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ParticipantDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Participant Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 4;

    /**
     * Where {@link #participantCode()} starts, from the message's start.
     */
    public static final int PARTICIPANT_CODE_OFFSET = 8;

    private final TextView participantCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ParticipantDirectoryMessage() {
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
     * Nanoseconds since last Time Stamp seconds message
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier for the market participant
     *
     * @return the value
     */
    public long participantId() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Company participant code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantCode() {
        return participantCodeView.wrap(buffer, offset + PARTICIPANT_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", participantId=").append(participantId());
        builder.append(", participantCode=").append(participantCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
