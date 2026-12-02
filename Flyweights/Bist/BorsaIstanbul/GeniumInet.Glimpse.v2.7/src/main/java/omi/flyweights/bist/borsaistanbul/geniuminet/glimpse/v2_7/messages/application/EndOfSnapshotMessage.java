package omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.types.Message;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.types.TextView;

/**
 * Represents the EndOfSnapshotMessage message from the GeniumInet protocol.
 *
 * <p>
 * Returns the current ITCH sequence number to be used when connecting to the ITCH feed. To maintain a real-time order display, firms should begin to process real-time Genium INET ITCH messages beginning with the sequence number stated in this snapshot message. After transmission, the user will be logged out immediately by the system.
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
     * Genium INET ITCH SoupBinTCP sequence number when the snapshot was taken. To be used when logging in to the SoupBinTCP ITCH feed. While GLIMPSE is a binary feed, the SoupBinTCP sequence number is represented using ASCII characters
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
