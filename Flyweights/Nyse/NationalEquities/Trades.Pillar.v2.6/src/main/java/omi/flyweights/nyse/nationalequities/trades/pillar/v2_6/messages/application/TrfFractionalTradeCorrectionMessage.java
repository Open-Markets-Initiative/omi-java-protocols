package omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.messages.application;

import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.enums.TradeCond1;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.enums.TradeCond2;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.enums.TradeCond3;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.enums.TradeCond4;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.types.Codec;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.types.Flyweight;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.types.Message;

/**
 * Represents the TrfFractionalTradeCorrectionMessage message from the Trades protocol.
 *
 * <p>
 * TRF Fractional Trade Correction Message. New message effective 1/12/26.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TrfFractionalTradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trf Fractional Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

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
     * Where {@link #fractionalVolume()} starts, from the message's start.
     */
    public static final int FRACTIONAL_VOLUME_OFFSET = 28;

    /**
     * Where {@link #tradeCond1()} starts, from the message's start.
     */
    public static final int TRADE_COND_1_OFFSET = 36;

    /**
     * Where {@link #tradeCond2()} starts, from the message's start.
     */
    public static final int TRADE_COND_2_OFFSET = 37;

    /**
     * Where {@link #tradeCond3()} starts, from the message's start.
     */
    public static final int TRADE_COND_3_OFFSET = 38;

    /**
     * Where {@link #tradeCond4()} starts, from the message's start.
     */
    public static final int TRADE_COND_4_OFFSET = 39;

    /**
     * Where {@link #execDayTime()} starts, from the message's start.
     */
    public static final int EXEC_DAY_TIME_OFFSET = 40;

    /**
     * Where {@link #execDayTimeNs()} starts, from the message's start.
     */
    public static final int EXEC_DAY_TIME_NS_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TrfFractionalTradeCorrectionMessage() {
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
     * The nanosecond offset from the Source Time
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the symbol in the Symbol Index message
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The symbol sequence number.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original TradeID of the Trade being cancelled.
     *
     * @return the value
     */
    public long originalTradeId() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * The price of the Trade. Use the Price scale from the Symbol Index Mapping message.
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The volume of the trade in shares, inclusive of any fractional quantity. Implied scale is 6.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long fractionalVolume() {
        return Codec.getLongLE(buffer, offset + FRACTIONAL_VOLUME_OFFSET);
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
     * The reason for Trade Through Exemptions.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond2Raw()}
     */
    public TradeCond2 tradeCond2() {
        return TradeCond2.get(tradeCond2Raw());
    }

    /**
     * The reason for Trade Through Exemptions.
     *
     * @return the value as it was sent
     */
    public char tradeCond2Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_2_OFFSET) & 0xFF);
    }

    /**
     * Extended hours/sequencing related conditions.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond3Raw()}
     */
    public TradeCond3 tradeCond3() {
        return TradeCond3.get(tradeCond3Raw());
    }

    /**
     * Extended hours/sequencing related conditions.
     *
     * @return the value as it was sent
     */
    public char tradeCond3Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_3_OFFSET) & 0xFF);
    }

    /**
     * SRO Required Detail.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond4Raw()}
     */
    public TradeCond4 tradeCond4() {
        return TradeCond4.get(tradeCond4Raw());
    }

    /**
     * SRO Required Detail.
     *
     * @return the value as it was sent
     */
    public char tradeCond4Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_4_OFFSET) & 0xFF);
    }

    /**
     * The date and time when this Trade occurred at the participant firm, in seconds since Jan 1, 1970 00:00:00 UTC.
     *
     * @return the value
     */
    public long execDayTime() {
        return Codec.getIntLE(buffer, offset + EXEC_DAY_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset from the ExecutionDayTime.
     *
     * @return the value
     */
    public long execDayTimeNs() {
        return Codec.getIntLE(buffer, offset + EXEC_DAY_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", originalTradeId=").append(originalTradeId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", fractionalVolume=").append(Long.toUnsignedString(fractionalVolume()));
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
        TradeCond3 tradeCond3 = tradeCond3();
        if (tradeCond3 == null) {
            builder.append(", tradeCond3=").append(tradeCond3Raw());
        }
        else {
            builder.append(", tradeCond3=").append(tradeCond3.name());
        }
        TradeCond4 tradeCond4 = tradeCond4();
        if (tradeCond4 == null) {
            builder.append(", tradeCond4=").append(tradeCond4Raw());
        }
        else {
            builder.append(", tradeCond4=").append(tradeCond4.name());
        }
        builder.append(", execDayTime=").append(execDayTime());
        builder.append(", execDayTimeNs=").append(execDayTimeNs());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
