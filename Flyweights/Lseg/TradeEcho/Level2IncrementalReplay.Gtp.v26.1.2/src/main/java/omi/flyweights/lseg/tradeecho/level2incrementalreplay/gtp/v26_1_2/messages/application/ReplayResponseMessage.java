package omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.messages.application;

import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.enums.ReplayStatus;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.types.Codec;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.types.Flyweight;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.types.Message;

/**
 * Represents the ReplayResponseMessage message from the Level2IncrementalReplay protocol.
 *
 * <p>
 * Used by the server to respond to a retransmission request on the replay channel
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
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #firstMessage()} starts, from the message's start.
     */
    public static final int FIRST_MESSAGE_OFFSET = 0;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 4;

    /**
     * Where {@link #replayStatus()} starts, from the message's start.
     */
    public static final int REPLAY_STATUS_OFFSET = 8;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 9;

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
    public long count() {
        return Codec.getIntLE(buffer, offset + COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Status of the replay request.
     *
     * @return the value, or null when the protocol declares none for {@link #replayStatusRaw()}
     */
    public ReplayStatus replayStatus() {
        return ReplayStatus.get(replayStatusRaw());
    }

    /**
     * Status of the replay request.
     *
     * @return the value as it was sent
     */
    public char replayStatusRaw() {
        return (char) (buffer.getByte(offset + REPLAY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The value set in this will be echoed back in the corresponding Replay Response. The system will not validate uniqueness of the set value.
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("firstMessage=").append(firstMessage());
        builder.append(", count=").append(count());
        ReplayStatus replayStatus = replayStatus();
        if (replayStatus == null) {
            builder.append(", replayStatus=").append(replayStatusRaw());
        }
        else {
            builder.append(", replayStatus=").append(replayStatus.name());
        }
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
