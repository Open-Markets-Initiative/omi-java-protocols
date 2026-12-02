package omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_j.messages.application;

import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_j.enums.TradeCond1;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_j.enums.TradeCond2;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_j.enums.TradeCond4;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_j.types.Codec;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_j.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_j.types.Message;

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
     * Where {@link #tradeCond1()} starts, from the message's start.
     */
    public static final int TRADE_COND_1_OFFSET = 28;

    /**
     * Where {@link #tradeCond2()} starts, from the message's start.
     */
    public static final int TRADE_COND_2_OFFSET = 29;

    /**
     * Where {@link #tradeCond4()} starts, from the message's start.
     */
    public static final int TRADE_COND_4_OFFSET = 31;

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
     * The nanosecond offset (UTC Time) from the Time Reference message.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this series within this market.
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The series sequence number.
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
     * Settlement related conditions.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond1Raw()}
     */
    public TradeCond1 tradeCond1() {
        return TradeCond1.get(tradeCond1Raw());
    }

    /**
     * Settlement related conditions.
     *
     * @return the value as it was sent
     */
    public char tradeCond1Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_1_OFFSET) & 0xFF);
    }

    /**
     * Trade through exemption conditions.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond2Raw()}
     */
    public TradeCond2 tradeCond2() {
        return TradeCond2.get(tradeCond2Raw());
    }

    /**
     * Trade through exemption conditions.
     *
     * @return the value as it was sent
     */
    public char tradeCond2Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_2_OFFSET) & 0xFF);
    }

    /**
     * Additional trade conditions.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond4Raw()}
     */
    public TradeCond4 tradeCond4() {
        return TradeCond4.get(tradeCond4Raw());
    }

    /**
     * Additional trade conditions.
     *
     * @return the value as it was sent
     */
    public char tradeCond4Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_4_OFFSET) & 0xFF);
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
        TradeCond1 tradeCond1 = tradeCond1();
        if (tradeCond1 == null) {
            builder.append(", tradeCond1=").append(tradeCond1Raw());
        }
        else {
            builder.append(", tradeCond1=").append(tradeCond1.name());
        }
        TradeCond2 tradeCond2 = tradeCond2();
        if (tradeCond2 == null) {
            builder.append(", tradeCond2=").append(tradeCond2Raw());
        }
        else {
            builder.append(", tradeCond2=").append(tradeCond2.name());
        }
        TradeCond4 tradeCond4 = tradeCond4();
        if (tradeCond4 == null) {
            builder.append(", tradeCond4=").append(tradeCond4Raw());
        }
        else {
            builder.append(", tradeCond4=").append(tradeCond4.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
