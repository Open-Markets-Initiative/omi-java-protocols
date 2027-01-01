package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the DisconnectionAcknowledgement message from the SolaOrderEntry protocol.
 *
 * <p>
 * Stated by the guide as having the same number of bytes and format as TM, whose fields are written out here.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DisconnectionAcknowledgement extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Disconnection Acknowledgement";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #currentSessionId()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #lastUserSequenceIdReceived()} starts, from the message's start.
     */
    public static final int LAST_USER_SEQUENCE_ID_RECEIVED_OFFSET = 4;

    private final TextView currentSessionIdView = new TextView(4, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DisconnectionAcknowledgement() {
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
    public TextView currentSessionId() {
        return currentSessionIdView.wrap(buffer, offset + CURRENT_SESSION_ID_OFFSET);
    }

    /**
     * Identifies current session ID If set to blank spaces, this means the Participant wants to connect to the current session ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currentSessionIdRaw() {
        return (Codec.getIntBE(buffer, offset + CURRENT_SESSION_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence. When the maximum User Sequence ID of 99999999 is reached, the Participant is required to reset back to 0 (zero), and then increment by 1 for each new business message sent to the Exchange. The same reset is required when the Participant reaches the next maximum User Sequence ID of 99999999 and so on.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastUserSequenceIdReceived() {
        return Codec.getDigits(buffer, offset + LAST_USER_SEQUENCE_ID_RECEIVED_OFFSET, 8);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("currentSessionId=").append(currentSessionId());
        builder.append(", lastUserSequenceIdReceived=");
        Codec.appendText(builder, buffer, offset + LAST_USER_SEQUENCE_ID_RECEIVED_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
