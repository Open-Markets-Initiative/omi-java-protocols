package omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_c.messages.application;

import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_c.enums.Opening;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_c.enums.Series;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_c.types.Codec;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_c.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_c.types.Message;

/**
 * Represents the OptionsTradeMessage message from the TopFeed protocol.
 *
 * <p>
 * An Options Trade message is sent when there is an execution on the order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Trade Message";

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
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 8;

    /**
     * Where {@link #seriesSeqNum()} starts, from the message's start.
     */
    public static final int SERIES_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 24;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 28;

    /**
     * Where {@link #opening()} starts, from the message's start.
     */
    public static final int OPENING_OFFSET = 29;

    /**
     * Where {@link #offical()} starts, from the message's start.
     */
    public static final int OFFICAL_OFFSET = 31;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsTradeMessage() {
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
     * The unique ID of this series for all products within this market
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this message in the sequence of messages published for this specific series
     *
     * @return the value
     */
    public long seriesSeqNum() {
        return Codec.getIntLE(buffer, offset + SERIES_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier for this trade.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the Trade. Use the Price scale from the series index mapping.
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The volume of the trade in contracts.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Settlement related conditions. Valid values:
     *
     * @return the value, or null when the protocol declares none for {@link #seriesRaw()}
     */
    public Series series() {
        return Series.get(seriesRaw());
    }

    /**
     * Settlement related conditions. Valid values:
     *
     * @return the value as it was sent
     */
    public char seriesRaw() {
        return (char) (buffer.getByte(offset + SERIES_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the value, or null when the protocol declares none for {@link #openingRaw()}
     */
    public Opening opening() {
        return Opening.get(openingRaw());
    }

    /**
     * Reserved for future use
     *
     * @return the value as it was sent
     */
    public char openingRaw() {
        return (char) (buffer.getByte(offset + OPENING_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char offical() {
        return (char) (buffer.getByte(offset + OFFICAL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        Series series = series();
        if (series == null) {
            builder.append(", series=").append(seriesRaw());
        }
        else {
            builder.append(", series=").append(series.name());
        }
        Opening opening = opening();
        if (opening == null) {
            builder.append(", opening=").append(openingRaw());
        }
        else {
            builder.append(", opening=").append(opening.name());
        }
        builder.append(", offical=").append(offical());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
