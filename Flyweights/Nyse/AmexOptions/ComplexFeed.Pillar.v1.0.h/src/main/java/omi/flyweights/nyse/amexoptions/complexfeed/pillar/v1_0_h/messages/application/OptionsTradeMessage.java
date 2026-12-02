package omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.messages.application;

import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums.TradeCond;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Codec;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Flyweight;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Message;

/**
 * Represents the OptionsTradeMessage message from the ComplexFeed protocol.
 *
 * <p>
 * Used to publish the complex Last Sales.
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
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 20;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 24;

    /**
     * Where {@link #tradeCond()} starts, from the message's start.
     */
    public static final int TRADE_COND_OFFSET = 28;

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
     * Trade price. A positive value is implicit (no sign), a negative value is indicated by a negative sign. Use the Price scale from the series index mapping.
     *
     * @return the value
     */
    public int tradePrice() {
        return Codec.getIntLE(buffer, offset + TRADE_PRICE_OFFSET);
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
     * @return the value, or null when the protocol declares none for {@link #tradeCondRaw()}
     */
    public TradeCond tradeCond() {
        return TradeCond.get(tradeCondRaw());
    }

    /**
     * Settlement related conditions.
     *
     * @return the value as it was sent
     */
    public char tradeCondRaw() {
        return (char) (buffer.getByte(offset + TRADE_COND_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", volume=").append(volume());
        TradeCond tradeCond = tradeCond();
        if (tradeCond == null) {
            builder.append(", tradeCond=").append(tradeCondRaw());
        }
        else {
            builder.append(", tradeCond=").append(tradeCond.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
