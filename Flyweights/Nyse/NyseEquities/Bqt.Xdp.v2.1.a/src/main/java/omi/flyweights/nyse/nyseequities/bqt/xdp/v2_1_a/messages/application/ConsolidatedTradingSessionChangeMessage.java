package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application;

import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums.MarketId;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Codec;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Flyweight;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Message;

/**
 * Represents the ConsolidatedTradingSessionChangeMessage message from the Bqt protocol.
 *
 * <p>
 * This message is sent on both the BBO feed and the Trades feed from the Arca market only.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedTradingSessionChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Trading Session Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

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
     * Where {@link #symbolSeqNumber()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #tradeSession()} starts, from the message's start.
     */
    public static final int TRADE_SESSION_OFFSET = 16;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 17;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedTradingSessionChangeMessage() {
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
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this message in the sequence of messages published for this specific symbol.
     *
     * @return the value
     */
    public long symbolSeqNumber() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A Trading Session can be a combination of the three-bit values
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeSession() {
        return buffer.getByte(offset + TRADE_SESSION_OFFSET);
    }

    /**
     * Ok for morning hours
     *
     * @return bit 0 of {@link #tradeSession()}
     */
    public boolean tradeSessionOkForMorningHours() {
        return (tradeSession() & 1L) != 0L;
    }

    /**
     * Ok for national hours (core)
     *
     * @return bit 1 of {@link #tradeSession()}
     */
    public boolean tradeSessionOkForNationalHoursCore() {
        return ((tradeSession() >>> 1) & 1L) != 0L;
    }

    /**
     * Ok for late hours
     *
     * @return bit 2 of {@link #tradeSession()}
     */
    public boolean tradeSessionOkForLateHours() {
        return ((tradeSession() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 7 of {@link #tradeSession()}
     */
    public int tradeSessionReserved() {
        return (int) ((tradeSession() >>> 3) & 0x1FL);
    }

    /**
     * ID of the Originating Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * ID of the Originating Market
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNumber=").append(symbolSeqNumber());
        builder.append(", tradeSession=").append(tradeSession());
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
