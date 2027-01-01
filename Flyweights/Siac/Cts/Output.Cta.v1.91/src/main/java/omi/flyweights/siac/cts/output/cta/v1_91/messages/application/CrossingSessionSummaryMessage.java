package omi.flyweights.siac.cts.output.cta.v1_91.messages.application;

import omi.flyweights.siac.cts.output.cta.v1_91.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Codec;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Message;

/**
 * Represents the CrossingSessionSummaryMessage message from the Output protocol.
 *
 * <p>
 * The Crossing Session message is used to report the total volume and dollar value of trades transacted after the close of a Participant’s regular session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossingSessionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Crossing Session Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 1;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 5;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 9;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 10;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #crossingSessionITotalTradesVolume()} starts, from the message's start.
     */
    public static final int CROSSING_SESSION_I_TOTAL_TRADES_VOLUME_OFFSET = 22;

    /**
     * Where {@link #crossingSessionIiDollarValue()} starts, from the message's start.
     */
    public static final int CROSSING_SESSION_II_DOLLAR_VALUE_OFFSET = 30;

    /**
     * The decimal places of {@link #crossingSessionIiDollarValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSSING_SESSION_II_DOLLAR_VALUE_DECIMALS = 6;

    /**
     * Where {@link #crossingSessionIiTotalTradesVolume()} starts, from the message's start.
     */
    public static final int CROSSING_SESSION_II_TOTAL_TRADES_VOLUME_OFFSET = 38;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossingSessionSummaryMessage() {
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
     * Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * contains the number of seconds from Epoch 1/1/1970, 00:00:00 UTC
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the time
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     *
     * @return the value
     */
    public short messageId() {
        return (short) (buffer.getByte(offset + MESSAGE_ID_OFFSET) & 0xFF);
    }

    /**
     * The Transaction Id will be populated by CQS and is Reserved for Internal Use only
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant Reference Number is a pass-thru of the inbound Participant Reference number assigned to a transaction
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Contains the number of shares traded at the Participant’s close price and taking place after the close of a Participant’s regular session.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossingSessionITotalTradesVolume() {
        return Codec.getLongBE(buffer, offset + CROSSING_SESSION_I_TOTAL_TRADES_VOLUME_OFFSET);
    }

    /**
     * Contains the Dollar Value traded after the close of a Participant’s regular session.
     *
     * @return the raw integer, the value times ten to the power of CROSSING_SESSION_II_DOLLAR_VALUE_DECIMALS
     */
    public long crossingSessionIiDollarValue() {
        return Codec.getLongBE(buffer, offset + CROSSING_SESSION_II_DOLLAR_VALUE_OFFSET);
    }

    /**
     * Contains the number of shares traded after the close of a Participant’s regular session.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossingSessionIiTotalTradesVolume() {
        return Codec.getLongBE(buffer, offset + CROSSING_SESSION_II_TOTAL_TRADES_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", messageId=").append(messageId());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", crossingSessionITotalTradesVolume=").append(Long.toUnsignedString(crossingSessionITotalTradesVolume()));
        builder.append(", crossingSessionIiDollarValue=").append(Long.toUnsignedString(crossingSessionIiDollarValue()));
        builder.append(", crossingSessionIiTotalTradesVolume=").append(Long.toUnsignedString(crossingSessionIiTotalTradesVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
