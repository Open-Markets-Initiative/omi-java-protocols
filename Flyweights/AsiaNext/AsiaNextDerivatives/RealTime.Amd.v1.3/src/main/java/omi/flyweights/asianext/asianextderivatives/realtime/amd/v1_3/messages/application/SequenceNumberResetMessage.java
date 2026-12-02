package omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application;

import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Codec;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Message;

/**
 * Represents the SequenceNumberResetMessage message from the RealTime protocol.
 *
 * <p>
 * The Sequence Number Reset is published when AsiaNext initiates a seqNo reset.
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
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 0;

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
     * Sequence number of the next message published following this message. This value will always be 1
     *
     * @return the value
     */
    public long nextSeqNo() {
        return Codec.getIntLE(buffer, offset + NEXT_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nextSeqNo=").append(nextSeqNo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
