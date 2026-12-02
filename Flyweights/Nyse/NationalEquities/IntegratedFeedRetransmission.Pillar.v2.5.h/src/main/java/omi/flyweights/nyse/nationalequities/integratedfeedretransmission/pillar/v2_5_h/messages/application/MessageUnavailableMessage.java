package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.messages.application;

import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.types.Codec;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.types.Flyweight;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.types.Message;

/**
 * Represents the MessageUnavailableMessage message from the IntegratedFeedRetransmission protocol.
 *
 * <p>
 * This message will be sent over the Retransmission multicast channels to inform clients of unavailability of a range of messages (or part of a range) for which they may have requested a retransmission.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MessageUnavailableMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Message Unavailable Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #beginSeqNum()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 8;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MessageUnavailableMessage() {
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
     * The beginning sequence number of the unavailable range of messages.
     *
     * @return the value
     */
    public long beginSeqNum() {
        return Codec.getIntLE(buffer, offset + BEGIN_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ending sequence number of the unavailable range of messages.
     *
     * @return the value
     */
    public long endSeqNum() {
        return Codec.getIntLE(buffer, offset + END_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID for this NYSE feed listed in the feed's client specification.
     *
     * @return the value
     */
    public short productId() {
        return (short) (buffer.getByte(offset + PRODUCT_ID_OFFSET) & 0xFF);
    }

    /**
     * The ID of the multicast channel over which the packet was sent.
     *
     * @return the value
     */
    public short channelId() {
        return (short) (buffer.getByte(offset + CHANNEL_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("beginSeqNum=").append(beginSeqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        builder.append(", productId=").append(productId());
        builder.append(", channelId=").append(channelId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
