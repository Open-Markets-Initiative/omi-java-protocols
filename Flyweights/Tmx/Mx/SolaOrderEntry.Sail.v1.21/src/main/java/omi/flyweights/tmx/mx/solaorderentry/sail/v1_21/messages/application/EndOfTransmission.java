package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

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
     * Where {@link #lastUserSequenceIdReceivedIfNoBusinessMessageHasBeenReceivedOnThisConnectionThisFieldIsEqualToZeroes()} starts, from the message's start.
     */
    public static final int LAST_USER_SEQUENCE_ID_RECEIVED_IF_NO_BUSINESS_MESSAGE_HAS_BEEN_RECEIVED_ON_THIS_CONNECTION_THIS_FIELD_IS_EQUAL_TO_ZEROES_OFFSET = 4;

    /**
     * Where {@link #tradingEngineTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 12;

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
     * Identifies the current Session ID. If set to blank spaces, means that the Participant wants to connect to the current Session ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView endedSessionId() {
        return endedSessionIdView.wrap(buffer, offset + ENDED_SESSION_ID_OFFSET);
    }

    /**
     * Identifies the current Session ID. If set to blank spaces, means that the Participant wants to connect to the current Session ID.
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
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastUserSequenceIdReceivedIfNoBusinessMessageHasBeenReceivedOnThisConnectionThisFieldIsEqualToZeroes() {
        return Codec.getDigits(buffer, offset + LAST_USER_SEQUENCE_ID_RECEIVED_IF_NO_BUSINESS_MESSAGE_HAS_BEEN_RECEIVED_ON_THIS_CONNECTION_THIS_FIELD_IS_EQUAL_TO_ZEROES_OFFSET, 8);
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
        builder.append("endedSessionId=").append(endedSessionId());
        builder.append(", lastUserSequenceIdReceivedIfNoBusinessMessageHasBeenReceivedOnThisConnectionThisFieldIsEqualToZeroes=");
        Codec.appendText(builder, buffer, offset + LAST_USER_SEQUENCE_ID_RECEIVED_IF_NO_BUSINESS_MESSAGE_HAS_BEEN_RECEIVED_ON_THIS_CONNECTION_THIS_FIELD_IS_EQUAL_TO_ZEROES_OFFSET, 8);
        builder.append(", tradingEngineTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
