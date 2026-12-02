package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application;

import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Codec;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Flyweight;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Message;

/**
 * Represents the MessageUnavailableMessage message from the Quote protocol.
 *
 * <p>
 * Sent when the requested messages cannot be retransmitted.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MessageUnavailableMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Message Unavailable Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #beginSeqNum()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MessageUnavailableMessage() {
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
     * The first sequence number that is unavailable.
     *
     * @return the value
     */
    public long beginSeqNum() {
        return Codec.getIntBE(buffer, offset + BEGIN_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The last sequence number that is unavailable.
     *
     * @return the value
     */
    public long endSeqNum() {
        return Codec.getIntBE(buffer, offset + END_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("beginSeqNum=").append(beginSeqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
