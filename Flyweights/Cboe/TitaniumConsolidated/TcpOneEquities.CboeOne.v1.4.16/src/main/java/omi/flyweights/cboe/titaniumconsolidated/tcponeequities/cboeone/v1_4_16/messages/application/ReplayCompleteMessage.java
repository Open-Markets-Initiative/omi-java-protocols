package omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_16.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_16.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_16.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_16.types.Message;

/**
 * Represents the ReplayCompleteMessage message from the TcpOneEquities protocol.
 *
 * <p>
 * The Replay Complete message is sent to indicate that messages related to refreshing the state of the Cboe books have been delivered.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayCompleteMessage() {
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
     * Sequence number that reflects that last update on the feed.
     *
     * @return the value
     */
    public long sequence() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_OFFSET) & 0xFFFFFFFFL;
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
