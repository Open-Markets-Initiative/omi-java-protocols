package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.AppointmentStatus;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.AppointmentType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.TextView;

/**
 * Represents the MarketMakerSymbolAppointmentMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * MarketMakerSymbolAppointmentMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketMakerSymbolAppointmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Maker Symbol Appointment Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #underlyingId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OFFSET = 8;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 12;

    /**
     * Where {@link #appointmentType()} starts, from the message's start.
     */
    public static final int APPOINTMENT_TYPE_OFFSET = 16;

    /**
     * Where {@link #appointmentStatus()} starts, from the message's start.
     */
    public static final int APPOINTMENT_STATUS_OFFSET = 17;

    /**
     * Where {@link #maxAllowableWidth()} starts, from the message's start.
     */
    public static final int MAX_ALLOWABLE_WIDTH_OFFSET = 18;

    /**
     * Where {@link #quoteReliefMult()} starts, from the message's start.
     */
    public static final int QUOTE_RELIEF_MULT_OFFSET = 22;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketMakerSymbolAppointmentMessage() {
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * underlyingId
     *
     * @return the value
     */
    public long underlyingId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantId() {
        return marketParticipantIdView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * appointmentType
     *
     * @return the value, or null when the protocol declares none for {@link #appointmentTypeRaw()}
     */
    public AppointmentType appointmentType() {
        return AppointmentType.get(appointmentTypeRaw());
    }

    /**
     * appointmentType
     *
     * @return the value as it was sent
     */
    public byte appointmentTypeRaw() {
        return buffer.getByte(offset + APPOINTMENT_TYPE_OFFSET);
    }

    /**
     * appointmentStatus
     *
     * @return the value, or null when the protocol declares none for {@link #appointmentStatusRaw()}
     */
    public AppointmentStatus appointmentStatus() {
        return AppointmentStatus.get(appointmentStatusRaw());
    }

    /**
     * appointmentStatus
     *
     * @return the value as it was sent
     */
    public byte appointmentStatusRaw() {
        return buffer.getByte(offset + APPOINTMENT_STATUS_OFFSET);
    }

    /**
     * maxAllowableWidth
     *
     * @return the value
     */
    public long maxAllowableWidth() {
        return Codec.getIntLE(buffer, offset + MAX_ALLOWABLE_WIDTH_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * quoteReliefMult
     *
     * @return the value
     */
    public long quoteReliefMult() {
        return Codec.getIntLE(buffer, offset + QUOTE_RELIEF_MULT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", underlyingId=").append(underlyingId());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        AppointmentType appointmentType = appointmentType();
        if (appointmentType == null) {
            builder.append(", appointmentType=").append(appointmentTypeRaw());
        }
        else {
            builder.append(", appointmentType=").append(appointmentType.name());
        }
        AppointmentStatus appointmentStatus = appointmentStatus();
        if (appointmentStatus == null) {
            builder.append(", appointmentStatus=").append(appointmentStatusRaw());
        }
        else {
            builder.append(", appointmentStatus=").append(appointmentStatus.name());
        }
        builder.append(", maxAllowableWidth=").append(maxAllowableWidth());
        builder.append(", quoteReliefMult=").append(quoteReliefMult());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
