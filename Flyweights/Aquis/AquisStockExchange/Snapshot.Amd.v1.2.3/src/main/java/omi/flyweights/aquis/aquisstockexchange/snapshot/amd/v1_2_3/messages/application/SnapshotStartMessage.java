package omi.flyweights.aquis.aquisstockexchange.snapshot.amd.v1_2_3.messages.application;

import omi.flyweights.aquis.aquisstockexchange.snapshot.amd.v1_2_3.types.Codec;
import omi.flyweights.aquis.aquisstockexchange.snapshot.amd.v1_2_3.types.Flyweight;
import omi.flyweights.aquis.aquisstockexchange.snapshot.amd.v1_2_3.types.Message;

/**
 * Represents the SnapshotStartMessage message from the Snapshot protocol.
 *
 * <p>
 * A Snapshot Start message is published as the first message in a snapshot to identify the sequence number in the continuous stream that this snapshot relates to. It also states the number of securities being reported in this snapshot. This message is only applicable to continuous trading.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotStartMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Start Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #streamSeqNo()} starts, from the message's start.
     */
    public static final int STREAM_SEQ_NO_OFFSET = 0;

    /**
     * Where {@link #securityCount()} starts, from the message's start.
     */
    public static final int SECURITY_COUNT_OFFSET = 4;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotStartMessage() {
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
     * The sequence number of the last message in the continuous stream which relates to this snapshot
     *
     * @return the value
     */
    public long streamSeqNo() {
        return Codec.getIntLE(buffer, offset + STREAM_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of securities reported in this snapshot
     *
     * @return the value
     */
    public int securityCount() {
        return Codec.getShortLE(buffer, offset + SECURITY_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Timestamp of this snapshot
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("streamSeqNo=").append(streamSeqNo());
        builder.append(", securityCount=").append(securityCount());
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
