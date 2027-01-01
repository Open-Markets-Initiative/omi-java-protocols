package omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.messages.application;

import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.MarketId;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.TradeCondition1;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.TradeCondition2;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.TradeCondition3;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.TradeCondition4;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.TradeThroughExempt;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.types.Codec;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.types.Flyweight;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.types.Message;

/**
 * Represents the ConsolidatedTradeMessage message from the Bqt protocol.
 *
 * <p>
 * The Trade messages provided on the Trades feed are the same Trade messages provided to the Cta. All Trades are passed through and marked with the originating Market ID.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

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
     * Where {@link #tradeCondition1()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_1_OFFSET = 28;

    /**
     * Where {@link #tradeCondition2()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_2_OFFSET = 29;

    /**
     * Where {@link #tradeCondition3()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_3_OFFSET = 30;

    /**
     * Where {@link #tradeCondition4()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_4_OFFSET = 31;

    /**
     * Where {@link #tradeThroughExempt()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_OFFSET = 32;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 33;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 34;

    /**
     * Where {@link #askVolume()} starts, from the message's start.
     */
    public static final int ASK_VOLUME_OFFSET = 38;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 42;

    /**
     * Where {@link #bidVolume()} starts, from the message's start.
     */
    public static final int BID_VOLUME_OFFSET = 46;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 50;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedTradeMessage() {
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
     * The unique Trade ID assigned by the source system
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price. Use the PriceScaleCode in the Symbol Mapping msg). See the XDP Common Client Specification.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The order quantity in shares.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Settlement related conditions
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCondition1Raw()}
     */
    public TradeCondition1 tradeCondition1() {
        return TradeCondition1.get(tradeCondition1Raw());
    }

    /**
     * Settlement related conditions
     *
     * @return the value as it was sent
     */
    public char tradeCondition1Raw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_1_OFFSET) & 0xFF);
    }

    /**
     * The reason for Trade Through Exemptions
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCondition2Raw()}
     */
    public TradeCondition2 tradeCondition2() {
        return TradeCondition2.get(tradeCondition2Raw());
    }

    /**
     * The reason for Trade Through Exemptions
     *
     * @return the value as it was sent
     */
    public char tradeCondition2Raw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_2_OFFSET) & 0xFF);
    }

    /**
     * Extended hours/sequencing related conditions
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCondition3Raw()}
     */
    public TradeCondition3 tradeCondition3() {
        return TradeCondition3.get(tradeCondition3Raw());
    }

    /**
     * Extended hours/sequencing related conditions
     *
     * @return the value as it was sent
     */
    public char tradeCondition3Raw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_3_OFFSET) & 0xFF);
    }

    /**
     * SRO Required Detail
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCondition4Raw()}
     */
    public TradeCondition4 tradeCondition4() {
        return TradeCondition4.get(tradeCondition4Raw());
    }

    /**
     * SRO Required Detail
     *
     * @return the value as it was sent
     */
    public char tradeCondition4Raw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_4_OFFSET) & 0xFF);
    }

    /**
     * Trade Through Exempt
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughExemptRaw()}
     */
    public TradeThroughExempt tradeThroughExempt() {
        return TradeThroughExempt.get(tradeThroughExemptRaw());
    }

    /**
     * Trade Through Exempt
     *
     * @return the value as it was sent
     */
    public char tradeThroughExemptRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_EXEMPT_OFFSET) & 0xFF);
    }

    /**
     * This field indicates which side added liquidity to the trade. Bit Shift values: 0x01 Buy Side, 0x02 Sell Side, 0x04 No Liquidity added. A value of 32 or ' ' denotes information not available from source system.
     *
     * @return the value
     */
    public short liquidityFlag() {
        return (short) (buffer.getByte(offset + LIQUIDITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * The Ask price. Use the Price scale from the symbol mapping index.
     *
     * @return the value
     */
    public long askPrice() {
        return Codec.getIntLE(buffer, offset + ASK_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Ask size
     *
     * @return the value
     */
    public long askVolume() {
        return Codec.getIntLE(buffer, offset + ASK_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Bid price. Use the Price scale from the symbol mapping index.
     *
     * @return the value
     */
    public long bidPrice() {
        return Codec.getIntLE(buffer, offset + BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Bid size
     *
     * @return the value
     */
    public long bidVolume() {
        return Codec.getIntLE(buffer, offset + BID_VOLUME_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        TradeCondition1 tradeCondition1 = tradeCondition1();
        if (tradeCondition1 == null) {
            builder.append(", tradeCondition1=").append(tradeCondition1Raw());
        }
        else {
            builder.append(", tradeCondition1=").append(tradeCondition1.name());
        }
        TradeCondition2 tradeCondition2 = tradeCondition2();
        if (tradeCondition2 == null) {
            builder.append(", tradeCondition2=").append(tradeCondition2Raw());
        }
        else {
            builder.append(", tradeCondition2=").append(tradeCondition2.name());
        }
        TradeCondition3 tradeCondition3 = tradeCondition3();
        if (tradeCondition3 == null) {
            builder.append(", tradeCondition3=").append(tradeCondition3Raw());
        }
        else {
            builder.append(", tradeCondition3=").append(tradeCondition3.name());
        }
        TradeCondition4 tradeCondition4 = tradeCondition4();
        if (tradeCondition4 == null) {
            builder.append(", tradeCondition4=").append(tradeCondition4Raw());
        }
        else {
            builder.append(", tradeCondition4=").append(tradeCondition4.name());
        }
        TradeThroughExempt tradeThroughExempt = tradeThroughExempt();
        if (tradeThroughExempt == null) {
            builder.append(", tradeThroughExempt=").append(tradeThroughExemptRaw());
        }
        else {
            builder.append(", tradeThroughExempt=").append(tradeThroughExempt.name());
        }
        builder.append(", liquidityFlag=").append(liquidityFlag());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askVolume=").append(askVolume());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidVolume=").append(bidVolume());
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
