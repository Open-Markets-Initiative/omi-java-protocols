package omi.flyweights.siac.cqs.input.cta.v2_10_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Codec;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Message;

/**
 * Represents the RejectionMessage message from the Input protocol.
 *
 * <p>
 * Used for all errors to notify a Participant that CQS has found an error in the Block Header, Message Header or Message body of a Participant Input message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rejection Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 0;

    /**
     * Where {@link #blockSequenceNumber()} starts, from the message's start.
     */
    public static final int BLOCK_SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 5;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectionMessage() {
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
     * Error code indicating the first error encountered while validating the rejected Participant input message
     *
     * @return the value
     */
    public short errorCode() {
        return (short) (buffer.getByte(offset + ERROR_CODE_OFFSET) & 0xFF);
    }

    /**
     * Sequential block sequence number; rolls over after 4,294,967,295
     *
     * @return the value
     */
    public long blockSequenceNumber() {
        return Codec.getIntBE(buffer, offset + BLOCK_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique reference number per Participant ID, Trade Reporting Facility, and Security Symbol; encodes a 6-byte ASCII Regional Reference Number in the low 6 bytes with the upper 2 bytes set to binary zero
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Identifies the individual message within the block, beginning with one (1) and incremented for subsequent messages within a block
     *
     * @return the value
     */
    public short messageId() {
        return (short) (buffer.getByte(offset + MESSAGE_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("errorCode=").append(errorCode());
        builder.append(", blockSequenceNumber=").append(blockSequenceNumber());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", messageId=").append(messageId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
