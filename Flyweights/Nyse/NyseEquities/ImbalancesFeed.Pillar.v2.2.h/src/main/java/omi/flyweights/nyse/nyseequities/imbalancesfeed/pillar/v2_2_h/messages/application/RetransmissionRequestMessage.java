package omi.flyweights.nyse.nyseequities.imbalancesfeed.pillar.v2_2_h.messages.application;

import omi.flyweights.nyse.nyseequities.imbalancesfeed.pillar.v2_2_h.types.Codec;
import omi.flyweights.nyse.nyseequities.imbalancesfeed.pillar.v2_2_h.types.Flyweight;
import omi.flyweights.nyse.nyseequities.imbalancesfeed.pillar.v2_2_h.types.Message;
import omi.flyweights.nyse.nyseequities.imbalancesfeed.pillar.v2_2_h.types.TextView;

/**
 * Represents the RetransmissionRequestMessage message from the ImbalancesFeed protocol.
 *
 * <p>
 * Clients who have experienced a sequence number gap and need a retransmission of the missed messages should send a Retransmission Request message via TCP to the Request Controller. A Request Response message will be sent over the TCP connection back to the client, and if the request was valid, the requested message(s) will be re-published over the relevant Retransmission multicast channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #beginSeqNum()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sourceId()} starts, from the message's start.
     */
    public static final int SOURCE_ID_OFFSET = 8;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 18;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 19;

    private final TextView sourceIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionRequestMessage() {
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
     * The beginning sequence number of the range of messages to be retransmitted.
     *
     * @return the value
     */
    public long beginSeqNum() {
        return Codec.getIntLE(buffer, offset + BEGIN_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The end sequence number of the range of messages to be retransmitted.
     *
     * @return the value
     */
    public long endSeqNum() {
        return Codec.getIntLE(buffer, offset + END_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the client requesting this retransmission . This field is up to 9 characters, null terminated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sourceId() {
        return sourceIdView.wrap(buffer, offset + SOURCE_ID_OFFSET);
    }

    /**
     * The unique ID for this NYSE feed listed in the feed’s client specification.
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
        builder.append(", sourceId=").append(sourceId());
        builder.append(", productId=").append(productId());
        builder.append(", channelId=").append(channelId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
