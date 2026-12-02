package omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.messages.application;

import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.enums.Status;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.Codec;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.Flyweight;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.Message;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.TextView;

/**
 * Represents the RequestResponseMessage message from the IntegratedFeedRequest protocol.
 *
 * <p>
 * This message will be sent immediately via TCP/IP in response to the client's request for retransmission, refresh or Symbol Mapping messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #requestSeqNum()} starts, from the message's start.
     */
    public static final int REQUEST_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #beginSeqNum()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #sourceId()} starts, from the message's start.
     */
    public static final int SOURCE_ID_OFFSET = 12;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 22;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 23;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 24;

    private final TextView sourceIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestResponseMessage() {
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
     * The sequence number of the request message sent by the client. This can be used by the client to couple this response with the original request message.
     *
     * @return the value
     */
    public long requestSeqNum() {
        return Codec.getIntLE(buffer, offset + REQUEST_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * The ID of the client requesting this retransmission. All trailing characters should be NULL.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sourceId() {
        return sourceIdView.wrap(buffer, offset + SOURCE_ID_OFFSET);
    }

    /**
     * The unique ID of the feed for which a retransmission is requested (listed in the feed's client specification).
     *
     * @return the value
     */
    public short productId() {
        return (short) (buffer.getByte(offset + PRODUCT_ID_OFFSET) & 0xFF);
    }

    /**
     * The ID of the multicast channel on which the gap occurred.
     *
     * @return the value
     */
    public short channelId() {
        return (short) (buffer.getByte(offset + CHANNEL_ID_OFFSET) & 0xFF);
    }

    /**
     * The reason why the request was rejected.
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * The reason why the request was rejected.
     *
     * @return the value as it was sent
     */
    public char statusRaw() {
        return (char) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestSeqNum=").append(requestSeqNum());
        builder.append(", beginSeqNum=").append(beginSeqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        builder.append(", sourceId=").append(sourceId());
        builder.append(", productId=").append(productId());
        builder.append(", channelId=").append(channelId());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
