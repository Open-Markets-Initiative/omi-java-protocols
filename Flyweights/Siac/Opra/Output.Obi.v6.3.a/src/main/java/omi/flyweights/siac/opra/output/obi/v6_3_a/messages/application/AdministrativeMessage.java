package omi.flyweights.siac.opra.output.obi.v6_3_a.messages.application;

import omi.flyweights.siac.opra.output.obi.v6_3_a.types.Codec;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.DecodeException;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.Flyweight;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.Message;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.TextView;

/**
 * Represents the AdministrativeMessage message from the Output protocol.
 *
 * <p>
 * Administrative Message. Dispatches on Category Message Type 'C ' (C + space).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AdministrativeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Administrative Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 11;

    /**
     * Where {@link #messageIndicator()} starts, from the message's start.
     */
    public static final int MESSAGE_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 1;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 5;

    /**
     * Where {@link #messageDataLength()} starts, from the message's start.
     */
    public static final int MESSAGE_DATA_LENGTH_OFFSET = 9;

    /**
     * Where {@link #messageData()} starts, from the message's start.
     */
    public static final int MESSAGE_DATA_OFFSET = 11;

    private final TextView messageDataView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AdministrativeMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #messageData()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #messageDataLength()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = messageDataLength();
        if (stated < 0 || stated + 0 < 0) {
            throw new DecodeException("Administrative Message states a Message Data of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Message identifier
     *
     * @return the character
     */
    public char messageIndicator() {
        return (char) (buffer.getByte(offset + MESSAGE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reserved for Internal Use only
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The PRN is for optional use by the Participant
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Represents the length of the Message Data field
     *
     * @return the value
     */
    public int messageDataLength() {
        return Codec.getShortBE(buffer, offset + MESSAGE_DATA_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Represents the Message Data field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView messageData() {
        return messageDataView.wrap(buffer, offset + MESSAGE_DATA_OFFSET, byteLength() - MESSAGE_DATA_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageIndicator=").append(messageIndicator());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", messageDataLength=").append(messageDataLength());
        builder.append(", messageData=").append(messageData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
