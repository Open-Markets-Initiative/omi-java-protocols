package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.enums.DeleteFlag;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.TextView;

/**
 * Represents the InstrumentMasterChangeMessage message from the Broadcast protocol.
 *
 * <p>
 * Broadcasts a change to the instrument master
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentMasterChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Master Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 2;

    /**
     * Where {@link #instrumentDescription()} starts, from the message's start.
     */
    public static final int INSTRUMENT_DESCRIPTION_OFFSET = 8;

    /**
     * Where {@link #instrumentUpdateDateTime()} starts, from the message's start.
     */
    public static final int INSTRUMENT_UPDATE_DATE_TIME_OFFSET = 34;

    /**
     * Where {@link #deleteFlag()} starts, from the message's start.
     */
    public static final int DELETE_FLAG_OFFSET = 38;

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView instrumentDescriptionView = new TextView(26, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentMasterChangeMessage() {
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
     * Id of the instrument
     *
     * @return the value
     */
    public short instrumentId() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Type of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Type of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Full name of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentDescription() {
        return instrumentDescriptionView.wrap(buffer, offset + INSTRUMENT_DESCRIPTION_OFFSET);
    }

    /**
     * Time the record was modified
     *
     * @return the value
     */
    public int instrumentUpdateDateTime() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_UPDATE_DATE_TIME_OFFSET);
    }

    /**
     * Whether the security is deleted
     *
     * @return the value, or null when the protocol declares none for {@link #deleteFlagRaw()}
     */
    public DeleteFlag deleteFlag() {
        return DeleteFlag.get(deleteFlagRaw());
    }

    /**
     * Whether the security is deleted
     *
     * @return the value as it was sent
     */
    public char deleteFlagRaw() {
        return (char) (buffer.getByte(offset + DELETE_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", instrumentDescription=").append(instrumentDescription());
        builder.append(", instrumentUpdateDateTime=").append(instrumentUpdateDateTime());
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
