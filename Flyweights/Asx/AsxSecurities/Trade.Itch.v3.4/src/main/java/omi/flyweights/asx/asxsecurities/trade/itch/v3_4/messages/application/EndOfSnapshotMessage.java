package omi.flyweights.asx.asxsecurities.trade.itch.v3_4.messages.application;

import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.types.Flyweight;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.types.Message;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_4.types.TextView;

/**
 * Represents the EndOfSnapshotMessage message from the Trade protocol.
 *
 * <p>
 * The end of snapshot message is sent at the end of a Glimpse snapshot and returns the current ASX ITCH sequence number to be used when connecting to the ASX ITCH feed.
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
     * Where {@link #snapshotSequenceNumber()} starts, from the message's start.
     */
    public static final int SNAPSHOT_SEQUENCE_NUMBER_OFFSET = 0;

    private final TextView snapshotSequenceNumberView = new TextView(20, (byte) ' ', false, true);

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
     * ASX ITCH sequence number when the snapshot was taken, in ASCII.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView snapshotSequenceNumber() {
        return snapshotSequenceNumberView.wrap(buffer, offset + SNAPSHOT_SEQUENCE_NUMBER_OFFSET);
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
