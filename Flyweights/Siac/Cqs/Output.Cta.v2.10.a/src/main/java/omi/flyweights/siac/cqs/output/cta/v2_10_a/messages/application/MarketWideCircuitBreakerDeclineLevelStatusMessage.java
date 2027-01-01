package omi.flyweights.siac.cqs.output.cta.v2_10_a.messages.application;

import omi.flyweights.siac.cqs.output.cta.v2_10_a.enums.ParticipantId;
import omi.flyweights.siac.cqs.output.cta.v2_10_a.types.Codec;
import omi.flyweights.siac.cqs.output.cta.v2_10_a.types.Flyweight;
import omi.flyweights.siac.cqs.output.cta.v2_10_a.types.Message;

/**
 * Represents the MarketWideCircuitBreakerDeclineLevelStatusMessage message from the Output protocol.
 *
 * <p>
 * Reports the calculated Level 1, Level 2 and Level 3 threshold values for the current trading day necessary to trigger a circuit breaker
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketWideCircuitBreakerDeclineLevelStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Wide Circuit Breaker Decline Level Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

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
     * Where {@link #mwcbLevel1()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_1_OFFSET = 22;

    /**
     * The decimal places of {@link #mwcbLevel1()}: its raw integer is the value times ten to this power.
     */
    public static final int MWCB_LEVEL_1_DECIMALS = 6;

    /**
     * Where {@link #mwcbLevel2()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_2_OFFSET = 30;

    /**
     * The decimal places of {@link #mwcbLevel2()}: its raw integer is the value times ten to this power.
     */
    public static final int MWCB_LEVEL_2_DECIMALS = 6;

    /**
     * Where {@link #mwcbLevel3()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_3_OFFSET = 38;

    /**
     * The decimal places of {@link #mwcbLevel3()}: its raw integer is the value times ten to this power.
     */
    public static final int MWCB_LEVEL_3_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketWideCircuitBreakerDeclineLevelStatusMessage() {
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
     * Identifies the Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Identifies the Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains The Number Seconds From Epoch 111970000000 Utc
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nanosecond Portion Of The Time Currently Rounded To The Nearest Microsecond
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
     * The Transaction ID will be populated by CQS and is Reserved for Internal Use only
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
     * Identifies the daily established drop level value associated with Level 1 = 7% of Previous Close S&amp;P 500 Value. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of MWCB_LEVEL_1_DECIMALS
     */
    public long mwcbLevel1() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_1_OFFSET);
    }

    /**
     * Identifies the daily established drop level value associated with Level 2 = 13% of Previous Close S&amp;P 500 Value. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of MWCB_LEVEL_2_DECIMALS
     */
    public long mwcbLevel2() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_2_OFFSET);
    }

    /**
     * Identifies the daily established drop level value associated with Level 3 = 20% of Previous Close S&amp;P 500 Value. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of MWCB_LEVEL_3_DECIMALS
     */
    public long mwcbLevel3() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_3_OFFSET);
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
        builder.append(", mwcbLevel1=").append(mwcbLevel1());
        builder.append(", mwcbLevel2=").append(mwcbLevel2());
        builder.append(", mwcbLevel3=").append(mwcbLevel3());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
