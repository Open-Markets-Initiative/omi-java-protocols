package omi.flyweights.siac.opra.input.obi.v5_0_i.messages.application;

import omi.flyweights.siac.opra.input.obi.v5_0_i.enums.SessionIndicator;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.Codec;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.DecodeException;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.Flyweight;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.Message;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.TextView;

/**
 * Represents the AdministrativeMessage message from the Input protocol.
 *
 * <p>
 * Administrative unformatted message carrying free form printable Ascii text up to 200 characters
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
    public static final int MINIMUM_BYTE_LENGTH = 7;

    /**
     * Where {@link #sessionIndicator()} starts, from the message's start.
     */
    public static final int SESSION_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #messageDataLength()} starts, from the message's start.
     */
    public static final int MESSAGE_DATA_LENGTH_OFFSET = 5;

    /**
     * Where {@link #messageData()} starts, from the message's start.
     */
    public static final int MESSAGE_DATA_OFFSET = 7;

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
     * Session Indicator value on messages from Participant to OPRA. 0x00 for regular trading session, 0x01 to 0x05 for Pre-Market trading session (Global Trading Hours).
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIndicatorRaw()}
     */
    public SessionIndicator sessionIndicator() {
        return SessionIndicator.get(sessionIndicatorRaw());
    }

    /**
     * Session Indicator value on messages from Participant to OPRA. 0x00 for regular trading session, 0x01 to 0x05 for Pre-Market trading session (Global Trading Hours).
     *
     * @return the value as it was sent
     */
    public short sessionIndicatorRaw() {
        return (short) (buffer.getByte(offset + SESSION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Optional reference number for use by the Participant. Does not need to be unique on a per security basis.
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Length of the Message Data field, can be zero.
     *
     * @return the value
     */
    public int messageDataLength() {
        return Codec.getShortBE(buffer, offset + MESSAGE_DATA_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Variable length printable Ascii text up to 200 characters.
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
        SessionIndicator sessionIndicator = sessionIndicator();
        if (sessionIndicator == null) {
            builder.append("sessionIndicator=").append(sessionIndicatorRaw());
        }
        else {
            builder.append("sessionIndicator=").append(sessionIndicator.name());
        }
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
