package omi.flyweights.nyse.nationalequities.integratedfeedstocksummary.pillar.v2_5_g.messages.application;

import omi.flyweights.nyse.nationalequities.integratedfeedstocksummary.pillar.v2_5_g.types.Codec;
import omi.flyweights.nyse.nationalequities.integratedfeedstocksummary.pillar.v2_5_g.types.Flyweight;
import omi.flyweights.nyse.nationalequities.integratedfeedstocksummary.pillar.v2_5_g.types.Message;

/**
 * Represents the StockSummaryMessage message from the IntegratedFeedStockSummary protocol.
 *
 * <p>
 * A Stock Summary message per symbol is sent every 60 seconds, on a separate Stock Summary channel from the main feed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 8;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 12;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 16;

    /**
     * Where {@link #open()} starts, from the message's start.
     */
    public static final int OPEN_OFFSET = 20;

    /**
     * Where {@link #close()} starts, from the message's start.
     */
    public static final int CLOSE_OFFSET = 24;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockSummaryMessage() {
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
     * The time when this msg was generated in the order book, in seconds since Jan 1, 1970 00:00:00 UTC.
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset from the SourceTime
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the symbol in the Symbol Index msg
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The exchange high price of this stock for the day. Use the Price Scale in the symbol index msg.
     *
     * @return the value
     */
    public int highPrice() {
        return Codec.getIntLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * The exchange Low price of this stock for the day. Use the Price Scale in the symbol index msg.
     *
     * @return the value
     */
    public int lowPrice() {
        return Codec.getIntLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * The exchange Opening price of this stock for the day. Use the Price Scale in the symbol index msg.
     *
     * @return the value
     */
    public int open() {
        return Codec.getIntLE(buffer, offset + OPEN_OFFSET);
    }

    /**
     * The exchange Closing price of this stock for the day. Use the Price Scale in the symbol index msg.
     *
     * @return the value
     */
    public int close() {
        return Codec.getIntLE(buffer, offset + CLOSE_OFFSET);
    }

    /**
     * The exchange cumulative volume for the stock throughout the day.
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getIntLE(buffer, offset + TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", open=").append(open());
        builder.append(", close=").append(close());
        builder.append(", totalVolume=").append(totalVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
