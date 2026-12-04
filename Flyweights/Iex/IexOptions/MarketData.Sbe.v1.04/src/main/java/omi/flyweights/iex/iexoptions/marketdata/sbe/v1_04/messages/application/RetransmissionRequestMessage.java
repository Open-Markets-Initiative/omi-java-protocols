package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums.Feed;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Message;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.TextView;

/**
 * Represents the RetransmissionRequestMessage message from the MarketData protocol.
 *
 * <p>
 * RetransmissionRequestMessage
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
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #beginSequence()} starts, from the message's start.
     */
    public static final int BEGIN_SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #endSequence()} starts, from the message's start.
     */
    public static final int END_SEQUENCE_OFFSET = 8;

    /**
     * Where {@link #logonId()} starts, from the message's start.
     */
    public static final int LOGON_ID_OFFSET = 16;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 32;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 36;

    /**
     * Where {@link #feed()} starts, from the message's start.
     */
    public static final int FEED_OFFSET = 40;

    private final TextView logonIdView = new TextView(16, (byte) '\u0000', false, true);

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
     * beginSequence
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long beginSequence() {
        return Codec.getLongLE(buffer, offset + BEGIN_SEQUENCE_OFFSET);
    }

    /**
     * endSequence
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long endSequence() {
        return Codec.getLongLE(buffer, offset + END_SEQUENCE_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("beginSequence=").append(Long.toUnsignedString(beginSequence()));
        builder.append(", endSequence=").append(Long.toUnsignedString(endSequence()));
        builder.append(", logonId=").append(logonId());
        builder.append(", requestId=").append(requestId());
        builder.append(", channelId=").append(channelId());
        Feed feed = feed();
        if (feed == null) {
            builder.append(", feed=").append(feedRaw());
        }
        else {
            builder.append(", feed=").append(feed.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
