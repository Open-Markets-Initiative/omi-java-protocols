package omi.flyweights.siac.opra.output.obi.v6_3_hft.messages.application;

import omi.flyweights.siac.opra.output.obi.v6_3_hft.types.Codec;
import omi.flyweights.siac.opra.output.obi.v6_3_hft.types.Flyweight;
import omi.flyweights.siac.opra.output.obi.v6_3_hft.types.Message;

/**
 * Represents the ControlMessage message from the Output protocol.
 *
 * <p>
 * Control Message. Dispatches by Category Message Type prefix 'H' (high byte).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ControlMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Control Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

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
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ControlMessage() {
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageIndicator=").append(messageIndicator());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
