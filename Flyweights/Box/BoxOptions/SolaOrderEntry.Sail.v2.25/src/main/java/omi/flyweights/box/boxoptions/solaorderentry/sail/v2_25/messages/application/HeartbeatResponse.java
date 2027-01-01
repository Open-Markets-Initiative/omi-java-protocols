package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the HeartbeatResponse message from the SolaOrderEntry protocol.
 *
 * <p>
 * Stated by the guide as having the same number of bytes and format as TH, whose fields are written out here.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HeartbeatResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #firstUserSequenceId()} starts, from the message's start.
     */
    public static final int FIRST_USER_SEQUENCE_ID_OFFSET = 0;

    /**
     * Where {@link #lastExchangeMessageIdSentToParticipant()} starts, from the message's start.
     */
    public static final int LAST_EXCHANGE_MESSAGE_ID_SENT_TO_PARTICIPANT_OFFSET = 8;

    /**
     * Where {@link #timeLocal()} starts, from the message's start.
     */
    public static final int TIME_LOCAL_OFFSET = 14;

    private final TextView lastExchangeMessageIdSentToParticipantView = new TextView(6, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HeartbeatResponse() {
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
    public long firstUserSequenceId() {
        return Codec.getDigits(buffer, offset + FIRST_USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a Connection message as a retransmission starting point. If equal to zeroes: start from 1st message of the session. If equal to blanks: start from next message for Participant. If valid Exchange Message ID: start at this message ID or the next message for the Participant. If it contains spaces, it means that this field is not subject to re-transmission.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastExchangeMessageIdSentToParticipant() {
        return lastExchangeMessageIdSentToParticipantView.wrap(buffer, offset + LAST_EXCHANGE_MESSAGE_ID_SENT_TO_PARTICIPANT_OFFSET);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a Connection message as a retransmission starting point. If equal to zeroes: start from 1st message of the session. If equal to blanks: start from next message for Participant. If valid Exchange Message ID: start at this message ID or the next message for the Participant. If it contains spaces, it means that this field is not subject to re-transmission.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long lastExchangeMessageIdSentToParticipantRaw() {
        return Codec.getUnsigned6BE(buffer, offset + LAST_EXCHANGE_MESSAGE_ID_SENT_TO_PARTICIPANT_OFFSET);
    }

    /**
     * HHMMSS
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long timeLocal() {
        return Codec.getDigits(buffer, offset + TIME_LOCAL_OFFSET, 6);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("firstUserSequenceId=");
        Codec.appendText(builder, buffer, offset + FIRST_USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", lastExchangeMessageIdSentToParticipant=").append(lastExchangeMessageIdSentToParticipant());
        builder.append(", timeLocal=");
        Codec.appendText(builder, buffer, offset + TIME_LOCAL_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
