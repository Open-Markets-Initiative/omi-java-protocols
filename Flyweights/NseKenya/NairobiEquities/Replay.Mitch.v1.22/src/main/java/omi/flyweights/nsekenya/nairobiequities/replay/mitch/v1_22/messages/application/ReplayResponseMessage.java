package omi.flyweights.nsekenya.nairobiequities.replay.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.replay.mitch.v1_22.enums.ReplayStatus;
import omi.flyweights.nsekenya.nairobiequities.replay.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.replay.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.replay.mitch.v1_22.types.Message;

/**
 * Represents the ReplayResponseMessage message from the Replay protocol.
 *
 * <p>
 * Used by the server to respond to a retransmission request on the Replay channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #marketDataGroup()} starts, from the message's start.
     */
    public static final int MARKET_DATA_GROUP_OFFSET = 0;

    /**
     * Where {@link #firstMessage()} starts, from the message's start.
     */
    public static final int FIRST_MESSAGE_OFFSET = 1;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 5;

    /**
     * Where {@link #replayStatus()} starts, from the message's start.
     */
    public static final int REPLAY_STATUS_OFFSET = 7;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayResponseMessage() {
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
     * Identity of the market data group the replay request relates to.
     *
     * @return the character
     */
    public char marketDataGroup() {
        return (char) (buffer.getByte(offset + MARKET_DATA_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Sequence number of the first message in range to be retransmitted.
     *
     * @return the value
     */
    public long firstMessage() {
        return Codec.getIntLE(buffer, offset + FIRST_MESSAGE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of messages to be resent.
     *
     * @return the value
     */
    public int count() {
        return Codec.getShortLE(buffer, offset + COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Status of the replay request. The document names this field Status.
     *
     * @return the value, or null when the protocol declares none for {@link #replayStatusRaw()}
     */
    public ReplayStatus replayStatus() {
        return ReplayStatus.get(replayStatusRaw());
    }

    /**
     * Status of the replay request. The document names this field Status.
     *
     * @return the value as it was sent
     */
    public char replayStatusRaw() {
        return (char) (buffer.getByte(offset + REPLAY_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketDataGroup=").append(marketDataGroup());
        builder.append(", firstMessage=").append(firstMessage());
        builder.append(", count=").append(count());
        ReplayStatus replayStatus = replayStatus();
        if (replayStatus == null) {
            builder.append(", replayStatus=").append(replayStatusRaw());
        }
        else {
            builder.append(", replayStatus=").append(replayStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
