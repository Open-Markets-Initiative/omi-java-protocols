package omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_10_4.messages.application;

import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_10_4.types.Codec;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_10_4.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_10_4.types.Message;

/**
 * Represents the MarketOpenMessage message from the QuoteInsideGlobalOtc protocol.
 *
 * <p>
 * This message is sent out at 6 AM on all channels. The message can also be sent mid-day if a technical outage caused a temporary closure of the market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketOpenMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Open Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #channelSeqNum()} starts, from the message's start.
     */
    public static final int CHANNEL_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #marketOpen()} starts, from the message's start.
     */
    public static final int MARKET_OPEN_OFFSET = 4;

    /**
     * Where {@link #marketClose()} starts, from the message's start.
     */
    public static final int MARKET_CLOSE_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketOpenMessage() {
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
     * Monotonically increasing message sequence number at the channel level.
     *
     * @return the value
     */
    public long channelSeqNum() {
        return Codec.getIntBE(buffer, offset + CHANNEL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market open time in milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long marketOpen() {
        return Codec.getLongBE(buffer, offset + MARKET_OPEN_OFFSET);
    }

    /**
     * Anticipated market close time in milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long marketClose() {
        return Codec.getLongBE(buffer, offset + MARKET_CLOSE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelSeqNum=").append(channelSeqNum());
        builder.append(", marketOpen=").append(Long.toUnsignedString(marketOpen()));
        builder.append(", marketClose=").append(Long.toUnsignedString(marketClose()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
