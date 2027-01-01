package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.DeleteFlag;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.ParticipantStatus;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.TextView;

/**
 * Represents the ParticipantMasterChangeMessage message from the OrderEntry protocol.
 *
 * <p>
 * Broadcasts a change to the participant master
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ParticipantMasterChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Participant Master Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #participantName()} starts, from the message's start.
     */
    public static final int PARTICIPANT_NAME_OFFSET = 12;

    /**
     * Where {@link #participantStatus()} starts, from the message's start.
     */
    public static final int PARTICIPANT_STATUS_OFFSET = 37;

    /**
     * Where {@link #participantUpdateDateTime()} starts, from the message's start.
     */
    public static final int PARTICIPANT_UPDATE_DATE_TIME_OFFSET = 38;

    /**
     * Where {@link #deleteFlag()} starts, from the message's start.
     */
    public static final int DELETE_FLAG_OFFSET = 42;

    private final TextView participantIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView participantNameView = new TextView(25, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ParticipantMasterChangeMessage() {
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
     * Identifier of the participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Name of the participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantName() {
        return participantNameView.wrap(buffer, offset + PARTICIPANT_NAME_OFFSET);
    }

    /**
     * Status of the participant
     *
     * @return the value, or null when the protocol declares none for {@link #participantStatusRaw()}
     */
    public ParticipantStatus participantStatus() {
        return ParticipantStatus.get(participantStatusRaw());
    }

    /**
     * Status of the participant
     *
     * @return the value as it was sent
     */
    public char participantStatusRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Time the record was last updated
     *
     * @return the value
     */
    public int participantUpdateDateTime() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_UPDATE_DATE_TIME_OFFSET);
    }

    /**
     * Y if the portfolio is deleted, N if not
     *
     * @return the value, or null when the protocol declares none for {@link #deleteFlagRaw()}
     */
    public DeleteFlag deleteFlag() {
        return DeleteFlag.get(deleteFlagRaw());
    }

    /**
     * Y if the portfolio is deleted, N if not
     *
     * @return the value as it was sent
     */
    public char deleteFlagRaw() {
        return (char) (buffer.getByte(offset + DELETE_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("participantId=").append(participantId());
        builder.append(", participantName=").append(participantName());
        ParticipantStatus participantStatus = participantStatus();
        if (participantStatus == null) {
            builder.append(", participantStatus=").append(participantStatusRaw());
        }
        else {
            builder.append(", participantStatus=").append(participantStatus.name());
        }
        builder.append(", participantUpdateDateTime=").append(participantUpdateDateTime());
        DeleteFlag deleteFlag = deleteFlag();
        if (deleteFlag == null) {
            builder.append(", deleteFlag=").append(deleteFlagRaw());
        }
        else {
            builder.append(", deleteFlag=").append(deleteFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
