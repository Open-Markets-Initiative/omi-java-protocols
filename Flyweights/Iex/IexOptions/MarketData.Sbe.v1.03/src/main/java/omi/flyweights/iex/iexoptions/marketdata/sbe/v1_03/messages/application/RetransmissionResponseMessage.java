package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.Feed;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.StatusRetransmissionStatusType;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.TextView;

/**
 * Represents the RetransmissionResponseMessage message from the MarketData protocol.
 *
 * <p>
 * RetransmissionResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #logonId()} starts, from the message's start.
     */
    public static final int LOGON_ID_OFFSET = 0;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 16;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 20;

    /**
     * Where {@link #feed()} starts, from the message's start.
     */
    public static final int FEED_OFFSET = 24;

    /**
     * Where {@link #statusRetransmissionStatusType()} starts, from the message's start.
     */
    public static final int STATUS_RETRANSMISSION_STATUS_TYPE_OFFSET = 25;

    private final TextView logonIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionResponseMessage() {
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
     * logonId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView logonId() {
        return logonIdView.wrap(buffer, offset + LOGON_ID_OFFSET);
    }

    /**
     * requestId
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * channelId
     *
     * @return the value
     */
    public long channelId() {
        return Codec.getIntLE(buffer, offset + CHANNEL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * feed
     *
     * @return the value, or null when the protocol declares none for {@link #feedRaw()}
     */
    public Feed feed() {
        return Feed.get(feedRaw());
    }

    /**
     * feed
     *
     * @return the value as it was sent
     */
    public byte feedRaw() {
        return buffer.getByte(offset + FEED_OFFSET);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRetransmissionStatusTypeRaw()}
     */
    public StatusRetransmissionStatusType statusRetransmissionStatusType() {
        return StatusRetransmissionStatusType.get(statusRetransmissionStatusTypeRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public short statusRetransmissionStatusTypeRaw() {
        return (short) (buffer.getByte(offset + STATUS_RETRANSMISSION_STATUS_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("logonId=").append(logonId());
        builder.append(", requestId=").append(requestId());
        builder.append(", channelId=").append(channelId());
        Feed feed = feed();
        if (feed == null) {
            builder.append(", feed=").append(feedRaw());
        }
        else {
            builder.append(", feed=").append(feed.name());
        }
        StatusRetransmissionStatusType statusRetransmissionStatusType = statusRetransmissionStatusType();
        if (statusRetransmissionStatusType == null) {
            builder.append(", statusRetransmissionStatusType=").append(statusRetransmissionStatusTypeRaw());
        }
        else {
            builder.append(", statusRetransmissionStatusType=").append(statusRetransmissionStatusType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
