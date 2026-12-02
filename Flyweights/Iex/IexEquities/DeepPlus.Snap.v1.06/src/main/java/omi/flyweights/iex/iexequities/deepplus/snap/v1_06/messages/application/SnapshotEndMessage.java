package omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application;

import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Codec;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Flyweight;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Message;

/**
 * Represents the SnapshotEndMessage message from the DeepPlus protocol.
 *
 * <p>
 * Final message of a Snapshot Response, carries the sequence number at which the snapshot was created
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotEndMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot End Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #snapshotSequenceNumber()} starts, from the message's start.
     */
    public static final int SNAPSHOT_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotEndMessage() {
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
     * Sequence at which the snapshot was created
     *
     * @return the value
     */
    public long snapshotSequenceNumber() {
        return Codec.getLongLE(buffer, offset + SNAPSHOT_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snapshotSequenceNumber=").append(snapshotSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
