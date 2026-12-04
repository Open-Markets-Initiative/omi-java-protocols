package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Message;

/**
 * Represents the Heartbeat message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Heartbeat extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #lastMsgSeqNumProcessed()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_PROCESSED_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Heartbeat() {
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
     * Last message sequence number that was processed, regardless of message type
     *
     * @return the value
     */
    public long lastMsgSeqNumProcessed() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_PROCESSED_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastMsgSeqNumProcessed=").append(lastMsgSeqNumProcessed());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
