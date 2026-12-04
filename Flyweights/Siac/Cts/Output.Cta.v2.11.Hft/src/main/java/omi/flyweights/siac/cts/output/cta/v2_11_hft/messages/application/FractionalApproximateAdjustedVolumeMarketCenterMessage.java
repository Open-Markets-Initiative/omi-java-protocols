package omi.flyweights.siac.cts.output.cta.v2_11_hft.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_hft.groups.ParticipantEntry;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.groups.ParticipantList;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Message;

/**
 * Represents the FractionalApproximateAdjustedVolumeMarketCenterMessage message from the Output protocol.
 *
 * <p>
 * Used to report the volume of adjusted trading activity for each Participant. Volume is represented as a fractional value
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalApproximateAdjustedVolumeMarketCenterMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Approximate Adjusted Volume Market Center Message";

    /**
     * The least length of the message in bytes, with no Participant entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * Where {@link #numberOfParticipants()} starts, from the message's start.
     */
    public static final int NUMBER_OF_PARTICIPANTS_OFFSET = 0;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 1;

    private final ParticipantList participantList = new ParticipantList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalApproximateAdjustedVolumeMarketCenterMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Participant entries as {@link #numberOfParticipants()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = PARTICIPANT_OFFSET + (long) numberOfParticipants() * ParticipantEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Active Participants
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfParticipants()} counts
     */
    public ParticipantList participant() {
        return participantList.wrap(buffer, offset + PARTICIPANT_OFFSET, (int) numberOfParticipants());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("numberOfParticipants=").append(numberOfParticipants());
        builder.append(", participant=[");
        ParticipantList entries = participant();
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
