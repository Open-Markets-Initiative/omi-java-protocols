package omi.flyweights.siac.opra.input.obi.v5_0_i.messages.application;

import omi.flyweights.siac.opra.input.obi.v5_0_i.enums.SessionIndicator;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.Codec;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.Flyweight;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.Message;

/**
 * Represents the BlockSequenceNumberStatusResponseMessage message from the Input protocol.
 *
 * <p>
 * Block Sequence Number Status Response sent to the Participant by Opra in response to a Type L message contains the last Block Sequence Number received on that input line
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BlockSequenceNumberStatusResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Block Sequence Number Status Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #sessionIndicator()} starts, from the message's start.
     */
    public static final int SESSION_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #blockSequenceNumber()} starts, from the message's start.
     */
    public static final int BLOCK_SEQUENCE_NUMBER_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BlockSequenceNumberStatusResponseMessage() {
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
     * Last Block Sequence Number received on the input line.
     *
     * @return the value
     */
    public long blockSequenceNumber() {
        return Codec.getIntBE(buffer, offset + BLOCK_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", blockSequenceNumber=").append(blockSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
