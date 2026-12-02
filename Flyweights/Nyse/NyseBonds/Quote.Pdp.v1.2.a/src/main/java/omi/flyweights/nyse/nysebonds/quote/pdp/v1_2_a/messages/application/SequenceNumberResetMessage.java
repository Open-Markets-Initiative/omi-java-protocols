package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application;

import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Codec;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Flyweight;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Message;

/**
 * Represents the SequenceNumberResetMessage message from the Quote protocol.
 *
 * <p>
 * Sent to reset the sequence number at start of day and in response to failures. The message carries its own valid sequence number in the header.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SequenceNumberResetMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sequence Number Reset Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #nextSeqNumber()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SequenceNumberResetMessage() {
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
     * The sequence number the recipient should expect in the immediately succeeding data packet.
     *
     * @return the value
     */
    public long nextSeqNumber() {
        return Codec.getIntBE(buffer, offset + NEXT_SEQ_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nextSeqNumber=").append(nextSeqNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
