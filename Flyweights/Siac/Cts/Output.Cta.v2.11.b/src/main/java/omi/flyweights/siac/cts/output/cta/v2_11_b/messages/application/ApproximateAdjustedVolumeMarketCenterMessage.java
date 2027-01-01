package omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_b.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_11_b.groups.ApproximateVolumeParticipantEntry;
import omi.flyweights.siac.cts.output.cta.v2_11_b.groups.ApproximateVolumeParticipantList;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Message;

/**
 * Represents the ApproximateAdjustedVolumeMarketCenterMessage message from the Output protocol.
 *
 * <p>
 * Used to report the volume of adjusted trading activity for each Participant. To be descoped when Fractional Trade Volume publication is activated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApproximateAdjustedVolumeMarketCenterMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Approximate Adjusted Volume Market Center Message";

    /**
     * The least length of the message in bytes, with no Approximate Volume Participant entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 23;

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
     * Where {@link #numberOfParticipants()} starts, from the message's start.
     */
    public static final int NUMBER_OF_PARTICIPANTS_OFFSET = 22;

    /**
     * Where {@link #approximateVolumeParticipant()} starts, from the message's start.
     */
    public static final int APPROXIMATE_VOLUME_PARTICIPANT_OFFSET = 23;

    private final ApproximateVolumeParticipantList approximateVolumeParticipantList = new ApproximateVolumeParticipantList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApproximateAdjustedVolumeMarketCenterMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Approximate Volume Participant entries as {@link #numberOfParticipants()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = APPROXIMATE_VOLUME_PARTICIPANT_OFFSET + (long) numberOfParticipants() * ApproximateVolumeParticipantEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Identifies the Participant or Processor that initiated the message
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
     * Identifies the transaction
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the Participant Reference Number
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Represents the actual number of Participants for which an issue will be reported
     *
     * @return the value
     */
    public short numberOfParticipants() {
        return (short) (buffer.getByte(offset + NUMBER_OF_PARTICIPANTS_OFFSET) & 0xFF);
    }

    /**
     * Active Participants for Approximate Adjusted Volume Market Center
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfParticipants()} counts
     */
    public ApproximateVolumeParticipantList approximateVolumeParticipant() {
        return approximateVolumeParticipantList.wrap(buffer, offset + APPROXIMATE_VOLUME_PARTICIPANT_OFFSET, (int) numberOfParticipants());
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
        builder.append(", numberOfParticipants=").append(numberOfParticipants());
        builder.append(", approximateVolumeParticipant=[");
        ApproximateVolumeParticipantList entries = approximateVolumeParticipant();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
