package omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application;

import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Codec;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Flyweight;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Message;

/**
 * Represents the SnapshotStartMessage message from the DeepPlus protocol.
 *
 * <p>
 * First message of a Snapshot Response sent from the Deep Plus Snap server when a Snapshot Request is successful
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
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #snapshotLength()} starts, from the message's start.
     */
    public static final int SNAPSHOT_LENGTH_OFFSET = 0;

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
     * Length in bytes of the complete Snapshot Response including the Snapshot Start message, all Snapshot Data messages, and the Snapshot End message
     *
     * @return the value
     */
    public long snapshotLength() {
        return Codec.getLongLE(buffer, offset + SNAPSHOT_LENGTH_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snapshotLength=").append(snapshotLength());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
