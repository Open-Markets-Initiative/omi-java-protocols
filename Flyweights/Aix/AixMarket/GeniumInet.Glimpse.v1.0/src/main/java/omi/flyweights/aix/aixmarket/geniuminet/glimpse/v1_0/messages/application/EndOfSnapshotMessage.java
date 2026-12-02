package omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.messages.application;

import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Flyweight;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Message;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.TextView;

/**
 * Represents the EndOfSnapshotMessage message from the GeniumInet protocol.
 *
 * <p>
 * The end of snapshot message returns the current ITCH sequence number to be used when connecting to the ITCH feed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    private final TextView sequenceNumberView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfSnapshotMessage() {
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
     * AIX ITCH SoupBinTCP sequence number when the snapshot was taken.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sequenceNumber() {
        return sequenceNumberView.wrap(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
