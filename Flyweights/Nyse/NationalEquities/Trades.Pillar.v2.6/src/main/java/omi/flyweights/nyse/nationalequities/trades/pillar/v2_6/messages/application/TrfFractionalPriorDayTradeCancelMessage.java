package omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.messages.application;

import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.types.Codec;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.types.Flyweight;
import omi.flyweights.nyse.nationalequities.trades.pillar.v2_6.types.Message;

/**
 * Represents the TrfFractionalPriorDayTradeCancelMessage message from the Trades protocol.
 *
 * <p>
 * If a TRF participant firm discovers that it has reported a trade with an inaccurate price or volume on a previous day, the firm may correct the trade on a subsequent day by publishing a Prior Day Trade Cancel message, followed by a Prior Day Trade. New message effective 1/12/26.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TrfFractionalPriorDayTradeCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trf Fractional Prior Day Trade Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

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
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #fractionalVolume()} starts, from the message's start.
     */
    public static final int FRACTIONAL_VOLUME_OFFSET = 24;

    /**
     * Where {@link #priorDayTime()} starts, from the message's start.
     */
    public static final int PRIOR_DAY_TIME_OFFSET = 32;

    /**
     * Where {@link #priorDayTimeNs()} starts, from the message's start.
     */
    public static final int PRIOR_DAY_TIME_NS_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TrfFractionalPriorDayTradeCancelMessage() {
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
     * The date and time when this Trade occurred at the participant firm, in seconds since Jan 1, 1970 00:00:00 UTC.
     *
     * @return the value
     */
    public long priorDayTime() {
        return Codec.getIntLE(buffer, offset + PRIOR_DAY_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset from the Prior Day Time
     *
     * @return the value
     */
    public long priorDayTimeNs() {
        return Codec.getIntLE(buffer, offset + PRIOR_DAY_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", fractionalVolume=").append(Long.toUnsignedString(fractionalVolume()));
        builder.append(", priorDayTime=").append(priorDayTime());
        builder.append(", priorDayTimeNs=").append(priorDayTimeNs());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
