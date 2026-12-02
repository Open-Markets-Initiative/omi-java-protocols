package omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.enums.AuctionType;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.enums.ImbalanceSide;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.enums.MarketImbalanceSide;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.Message;

/**
 * Represents the RefreshOutrightImbalanceMessage message from the TopFeed protocol.
 *
 * <p>
 * The Refresh Outright Imbalance message is sent in the event no Outright Imbalance messages are published for the symbol for 2 consecutive minutes during Pre-opening or a symbol Halt.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RefreshOutrightImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Refresh Outright Imbalance Message";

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
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 16;

    /**
     * Where {@link #pairedQty()} starts, from the message's start.
     */
    public static final int PAIRED_QTY_OFFSET = 20;

    /**
     * Where {@link #totalImbalanceQty()} starts, from the message's start.
     */
    public static final int TOTAL_IMBALANCE_QTY_OFFSET = 22;

    /**
     * Where {@link #marketImbalanceQty()} starts, from the message's start.
     */
    public static final int MARKET_IMBALANCE_QTY_OFFSET = 24;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 26;

    /**
     * Where {@link #imbalanceSide()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_OFFSET = 27;

    /**
     * Where {@link #marketImbalanceSide()} starts, from the message's start.
     */
    public static final int MARKET_IMBALANCE_SIDE_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RefreshOutrightImbalanceMessage() {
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
     * Indicative opening price.
     *
     * @return the value
     */
    public int referencePrice() {
        return Codec.getIntLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Paired off quantity at the indicative opening price
     *
     * @return the value
     */
    public int pairedQty() {
        return Codec.getShortLE(buffer, offset + PAIRED_QTY_OFFSET) & 0xFFFF;
    }

    /**
     * Total imbalance quantity at the indicative opening price.
     *
     * @return the value
     */
    public int totalImbalanceQty() {
        return Codec.getShortLE(buffer, offset + TOTAL_IMBALANCE_QTY_OFFSET) & 0xFFFF;
    }

    /**
     * Total market order imbalance at the indicative opening price.
     *
     * @return the value
     */
    public int marketImbalanceQty() {
        return Codec.getShortLE(buffer, offset + MARKET_IMBALANCE_QTY_OFFSET) & 0xFFFF;
    }

    /**
     * AuctionType value
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * AuctionType value
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Side of the imbalance Buy/sell.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * Side of the imbalance Buy/sell.
     *
     * @return the value as it was sent
     */
    public char imbalanceSideRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Side of the market imbalance Buy/sell.
     *
     * @return the value, or null when the protocol declares none for {@link #marketImbalanceSideRaw()}
     */
    public MarketImbalanceSide marketImbalanceSide() {
        return MarketImbalanceSide.get(marketImbalanceSideRaw());
    }

    /**
     * Side of the market imbalance Buy/sell.
     *
     * @return the value as it was sent
     */
    public char marketImbalanceSideRaw() {
        return (char) (buffer.getByte(offset + MARKET_IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", pairedQty=").append(pairedQty());
        builder.append(", totalImbalanceQty=").append(totalImbalanceQty());
        builder.append(", marketImbalanceQty=").append(marketImbalanceQty());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        ImbalanceSide imbalanceSide = imbalanceSide();
        if (imbalanceSide == null) {
            builder.append(", imbalanceSide=").append(imbalanceSideRaw());
        }
        else {
            builder.append(", imbalanceSide=").append(imbalanceSide.name());
        }
        MarketImbalanceSide marketImbalanceSide = marketImbalanceSide();
        if (marketImbalanceSide == null) {
            builder.append(", marketImbalanceSide=").append(marketImbalanceSideRaw());
        }
        else {
            builder.append(", marketImbalanceSide=").append(marketImbalanceSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
