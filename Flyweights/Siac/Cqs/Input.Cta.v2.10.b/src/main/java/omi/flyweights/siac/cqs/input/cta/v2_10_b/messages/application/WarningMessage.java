package omi.flyweights.siac.cqs.input.cta.v2_10_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Codec;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Message;

/**
 * Represents the WarningMessage message from the Input protocol.
 *
 * <p>
 * Sent from CQS to a Participant in response to a Block Sequence Number Gap. The block will still be processed by CQS.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WarningMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Warning Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #previousBlockSequenceNumber()} starts, from the message's start.
     */
    public static final int PREVIOUS_BLOCK_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #previousParticipantReferenceNumber()} starts, from the message's start.
     */
    public static final int PREVIOUS_PARTICIPANT_REFERENCE_NUMBER_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WarningMessage() {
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
     * Block Sequence Number prior to the gap that triggered the Warning
     *
     * @return the value
     */
    public long previousBlockSequenceNumber() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_BLOCK_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant Reference Number prior to the gap that triggered the Warning
     *
     * @return the value
     */
    public long previousParticipantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PREVIOUS_PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("previousBlockSequenceNumber=").append(previousBlockSequenceNumber());
        builder.append(", previousParticipantReferenceNumber=").append(previousParticipantReferenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
