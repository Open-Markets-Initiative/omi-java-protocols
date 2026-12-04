package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;

/**
 * Represents the ReplayResponseMessage message from the MarketData protocol.
 *
 * <p>
 * Sent by the server in response to a Replay Request.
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
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 7;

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
     * Sequence number of the first message in the range to be retransmitted.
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
     * Status of the login request.
     *
     * @return the character
     */
    public char status() {
        return (char) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketDataGroup=").append(marketDataGroup());
        builder.append(", firstMessage=").append(firstMessage());
        builder.append(", count=").append(count());
        builder.append(", status=").append(status());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
