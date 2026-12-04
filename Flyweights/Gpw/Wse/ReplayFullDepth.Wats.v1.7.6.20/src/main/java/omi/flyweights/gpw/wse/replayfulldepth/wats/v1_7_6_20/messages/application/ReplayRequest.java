package omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the ReplayRequest message from the ReplayFullDepth protocol.
 *
 * <p>
 * Message replay request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #streamId()} starts, from the message's start.
     */
    public static final int STREAM_ID_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayRequest() {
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
     * Initial sequence number for the requested range
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Final sequence number for the requested range
     *
     * @return the value
     */
    public long endSeqNum() {
        return Codec.getIntLE(buffer, offset + END_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the md stream
     *
     * @return the value
     */
    public short streamId() {
        return (short) (buffer.getByte(offset + STREAM_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        builder.append(", streamId=").append(streamId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
