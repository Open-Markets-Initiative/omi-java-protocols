package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.Message;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.TextView;

/**
 * Represents the EndOfReplaySequenceMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * The End of replay Sequence message reflects the sequence number at the time replay of existing messages is complete. The firms can then use this sequence number to resume on the real time Mold channel. Only for SoupBINTCP.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfReplaySequenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Replay Sequence Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #endOfReplaySequenceNumber()} starts, from the message's start.
     */
    public static final int END_OF_REPLAY_SEQUENCE_NUMBER_OFFSET = 0;

    private final TextView endOfReplaySequenceNumberView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfReplaySequenceMessage() {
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
     * Use this sequence number to resume on the real time Mold Channel. ASCII representation of the sequence number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView endOfReplaySequenceNumber() {
        return endOfReplaySequenceNumberView.wrap(buffer, offset + END_OF_REPLAY_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("endOfReplaySequenceNumber=").append(endOfReplaySequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
