package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.TextView;

/**
 * Represents the SnapshotCompletionMessage message from the GeniumInet protocol.
 *
 * <p>
 * Sent after completing the transmission of snapshot data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotCompletionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Completion Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 0;

    private final TextView sequenceView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotCompletionMessage() {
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
     * The sequence number of the multicast data to be received just after snapshot data is received
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sequence() {
        return sequenceView.wrap(buffer, offset + SEQUENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequence=").append(sequence());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
