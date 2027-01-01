package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the HeartbeatQuestion message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HeartbeatQuestion extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat Question";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #userSequenceIdFirstUserSequenceIdForNextcurrentHeartbeatPeriod()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_FIRST_USER_SEQUENCE_ID_FOR_NEXTCURRENT_HEARTBEAT_PERIOD_OFFSET = 0;

    /**
     * Where {@link #lastExchangeMessageIdSentToParticipant()} starts, from the message's start.
     */
    public static final int LAST_EXCHANGE_MESSAGE_ID_SENT_TO_PARTICIPANT_OFFSET = 8;

    /**
     * Where {@link #tradingEngineTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 14;

    private final TextView lastExchangeMessageIdSentToParticipantView = new TextView(6, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HeartbeatQuestion() {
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
    public long userSequenceIdFirstUserSequenceIdForNextcurrentHeartbeatPeriod() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_FIRST_USER_SEQUENCE_ID_FOR_NEXTCURRENT_HEARTBEAT_PERIOD_OFFSET, 8);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a connection message as a retransmission starting point. • Zeroes = start from 1st message of the session • Blanks = start from next message for Participant • Valid Exchange Message ID = start at this message ID or the next message for the Participant • Contains spaces = it means that this field is not subject to re-transmission
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastExchangeMessageIdSentToParticipant() {
        return lastExchangeMessageIdSentToParticipantView.wrap(buffer, offset + LAST_EXCHANGE_MESSAGE_ID_SENT_TO_PARTICIPANT_OFFSET);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a connection message as a retransmission starting point. • Zeroes = start from 1st message of the session • Blanks = start from next message for Participant • Valid Exchange Message ID = start at this message ID or the next message for the Participant • Contains spaces = it means that this field is not subject to re-transmission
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
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradingEngineTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userSequenceIdFirstUserSequenceIdForNextcurrentHeartbeatPeriod=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_FIRST_USER_SEQUENCE_ID_FOR_NEXTCURRENT_HEARTBEAT_PERIOD_OFFSET, 8);
        builder.append(", lastExchangeMessageIdSentToParticipant=").append(lastExchangeMessageIdSentToParticipant());
        builder.append(", tradingEngineTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
