package omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.enums.TradeCond1;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.enums.TradeCond2;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.Message;

/**
 * Represents the OutrightTradeCorrectionMessage message from the TopFeed protocol.
 *
 * <p>
 * The Trade Correction message is used to correct a trade.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OutrightTradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Outright Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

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
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #originalTradeId()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 20;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 28;

    /**
     * Where {@link #tradeCond1()} starts, from the message's start.
     */
    public static final int TRADE_COND_1_OFFSET = 32;

    /**
     * Where {@link #tradeCond2()} starts, from the message's start.
     */
    public static final int TRADE_COND_2_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OutrightTradeCorrectionMessage() {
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
     * The nanosecond offset from the SourceTime.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of the symbol in the Series Index message
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number of messages for the outright options symbol.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Original TradeID of the trade.
     *
     * @return the value
     */
    public long originalTradeId() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique Trade execution ID.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the trade. Use the Price Scale Code from the symbol index mapping message.symbol index mapping message
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Volume of the trade in number of contracts
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * TradeCond1 value
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond1Raw()}
     */
    public TradeCond1 tradeCond1() {
        return TradeCond1.get(tradeCond1Raw());
    }

    /**
     * TradeCond1 value
     *
     * @return the value as it was sent
     */
    public char tradeCond1Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_1_OFFSET) & 0xFF);
    }

    /**
     * Complex indicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond2Raw()}
     */
    public TradeCond2 tradeCond2() {
        return TradeCond2.get(tradeCond2Raw());
    }

    /**
     * Complex indicator
     *
     * @return the value as it was sent
     */
    public char tradeCond2Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_2_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", originalTradeId=").append(originalTradeId());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
