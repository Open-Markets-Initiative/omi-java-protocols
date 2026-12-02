package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.messages.application;

import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.enums.AuctionStatus;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.enums.AuctionType;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.enums.ImbalanceSide;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Codec;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Message;

/**
 * Represents the OptionsImbalanceMessage message from the DeepFeed protocol.
 *
 * <p>
 * Options Imbalance messages are published once a second during opening and re-opening auctions to update price and volume information.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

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
     * Where {@link #pairedQty()} starts, from the message's start.
     */
    public static final int PAIRED_QTY_OFFSET = 20;

    /**
     * Where {@link #totalImbalanceQty()} starts, from the message's start.
     */
    public static final int TOTAL_IMBALANCE_QTY_OFFSET = 24;

    /**
     * Where {@link #marketImbalanceQty()} starts, from the message's start.
     */
    public static final int MARKET_IMBALANCE_QTY_OFFSET = 28;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 34;

    /**
     * Where {@link #imbalanceSide()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_OFFSET = 35;

    /**
     * Where {@link #continuousBookClearingPrice()} starts, from the message's start.
     */
    public static final int CONTINUOUS_BOOK_CLEARING_PRICE_OFFSET = 36;

    /**
     * Where {@link #auctionInterestClearingPrice()} starts, from the message's start.
     */
    public static final int AUCTION_INTEREST_CLEARING_PRICE_OFFSET = 40;

    /**
     * Where {@link #indicativeMatchPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_MATCH_PRICE_OFFSET = 48;

    /**
     * Where {@link #upperCollar()} starts, from the message's start.
     */
    public static final int UPPER_COLLAR_OFFSET = 52;

    /**
     * Where {@link #lowerCollar()} starts, from the message's start.
     */
    public static final int LOWER_COLLAR_OFFSET = 56;

    /**
     * Where {@link #auctionStatus()} starts, from the message's start.
     */
    public static final int AUCTION_STATUS_OFFSET = 60;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsImbalanceMessage() {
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
     * The number of contracts paired off at the Indicative Match Price.
     *
     * @return the value
     */
    public long pairedQty() {
        return Codec.getIntLE(buffer, offset + PAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total imbalance quantity at the Indicative Match Price.
     *
     * @return the value
     */
    public long totalImbalanceQty() {
        return Codec.getIntLE(buffer, offset + TOTAL_IMBALANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total market order imbalance quantity at the Indicative Match Price.
     *
     * @return the value
     */
    public long marketImbalanceQty() {
        return Codec.getIntLE(buffer, offset + MARKET_IMBALANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of Auction.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Type of Auction.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The side of the TotalImbalanceQty
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * The side of the TotalImbalanceQty
     *
     * @return the value as it was sent
     */
    public char imbalanceSideRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * The price at which all interest on the book can trade, including auction and imbalance offset interest, and disregarding auction collars.
     *
     * @return the value
     */
    public int continuousBookClearingPrice() {
        return Codec.getIntLE(buffer, offset + CONTINUOUS_BOOK_CLEARING_PRICE_OFFSET);
    }

    /**
     * The price at which all eligible auction-only interest would trade, subject to auction collars.
     *
     * @return the value
     */
    public int auctionInterestClearingPrice() {
        return Codec.getIntLE(buffer, offset + AUCTION_INTEREST_CLEARING_PRICE_OFFSET);
    }

    /**
     * The price at which the highest number of contracts would trade, subject to auction collars. It includes the non-displayed quantity of Reserve Orders. See Information on Auctions for details.
     *
     * @return the value
     */
    public int indicativeMatchPrice() {
        return Codec.getIntLE(buffer, offset + INDICATIVE_MATCH_PRICE_OFFSET);
    }

    /**
     * Legal width bid for option
     *
     * @return the value
     */
    public int upperCollar() {
        return Codec.getIntLE(buffer, offset + UPPER_COLLAR_OFFSET);
    }

    /**
     * Legal width offer for option
     *
     * @return the value
     */
    public int lowerCollar() {
        return Codec.getIntLE(buffer, offset + LOWER_COLLAR_OFFSET);
    }

    /**
     * Indicates the Auction Status:
     *
     * @return the value, or null when the protocol declares none for {@link #auctionStatusRaw()}
     */
    public AuctionStatus auctionStatus() {
        return AuctionStatus.get(auctionStatusRaw());
    }

    /**
     * Indicates the Auction Status:
     *
     * @return the value as it was sent
     */
    public short auctionStatusRaw() {
        return (short) (buffer.getByte(offset + AUCTION_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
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
        builder.append(", continuousBookClearingPrice=").append(continuousBookClearingPrice());
        builder.append(", auctionInterestClearingPrice=").append(auctionInterestClearingPrice());
        builder.append(", indicativeMatchPrice=").append(indicativeMatchPrice());
        builder.append(", upperCollar=").append(upperCollar());
        builder.append(", lowerCollar=").append(lowerCollar());
        AuctionStatus auctionStatus = auctionStatus();
        if (auctionStatus == null) {
            builder.append(", auctionStatus=").append(auctionStatusRaw());
        }
        else {
            builder.append(", auctionStatus=").append(auctionStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
