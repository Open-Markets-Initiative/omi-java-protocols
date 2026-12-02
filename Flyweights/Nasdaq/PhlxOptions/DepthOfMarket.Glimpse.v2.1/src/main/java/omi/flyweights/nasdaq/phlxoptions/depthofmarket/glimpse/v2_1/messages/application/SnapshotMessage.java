package omi.flyweights.nasdaq.phlxoptions.depthofmarket.glimpse.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.glimpse.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.glimpse.v2_1.types.Message;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.glimpse.v2_1.types.TextView;

/**
 * Represents the SnapshotMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * The Snapshot message reflects the Depth of Market sequence number at the time the GLIMPSE spin was requested.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Message";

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
    public SnapshotMessage() {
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
     * Depth of Market Feed sequence number when the Glimpse snapshot was taken.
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
