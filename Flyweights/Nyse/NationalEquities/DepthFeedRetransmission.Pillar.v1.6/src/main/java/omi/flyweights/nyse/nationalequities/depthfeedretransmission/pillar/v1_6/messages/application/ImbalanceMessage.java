package omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.messages.application;

import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.enums.AuctionStatus;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.enums.AuctionType;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.enums.FreezeStatus;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.enums.ImbalanceSide;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.enums.MarketId;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.enums.UnpairedSide;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.types.Codec;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.types.Flyweight;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_6.types.Message;

/**
 * Represents the ImbalanceMessage message from the DepthFeedRetransmission protocol.
 *
 * <p>
 * Imbalance messages are published once a second during auctions to update price and volume information.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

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
    public static final int TOTAL_IMBALANCE_QTY_OFFSET = 24;

    /**
     * Where {@link #marketImbalanceQty()} starts, from the message's start.
     */
    public static final int MARKET_IMBALANCE_QTY_OFFSET = 28;

    /**
     * Where {@link #auctionTime()} starts, from the message's start.
     */
    public static final int AUCTION_TIME_OFFSET = 32;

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
     * Where {@link #ssrFilingPrice()} starts, from the message's start.
     */
    public static final int SSR_FILING_PRICE_OFFSET = 44;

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
     * Where {@link #freezeStatus()} starts, from the message's start.
     */
    public static final int FREEZE_STATUS_OFFSET = 61;

    /**
     * Where {@link #numExtensions()} starts, from the message's start.
     */
    public static final int NUM_EXTENSIONS_OFFSET = 62;

    /**
     * Where {@link #unpairedQty()} starts, from the message's start.
     */
    public static final int UNPAIRED_QTY_OFFSET = 63;

    /**
     * Where {@link #unpairedSide()} starts, from the message's start.
     */
    public static final int UNPAIRED_SIDE_OFFSET = 67;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 69;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ImbalanceMessage() {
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
     * The time when this msg was generated in the order book, in secs since 1/1/1970 00:00:00 UTC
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
     * The ID of the symbol in the Symbol Index msg
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The sequence number of this message in the set of all messages for this symbol
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price at which imbalances are calculated.
     *
     * @return the value
     */
    public int referencePrice() {
        return Codec.getIntLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Number of shares paired at the Reference Price.
     *
     * @return the value
     */
    public long pairedQty() {
        return Codec.getIntLE(buffer, offset + PAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total imbalance quantity at the Reference Price.
     *
     * @return the value
     */
    public long totalImbalanceQty() {
        return Codec.getIntLE(buffer, offset + TOTAL_IMBALANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total market order imbalance quantity at the Reference Price.
     *
     * @return the value
     */
    public long marketImbalanceQty() {
        return Codec.getIntLE(buffer, offset + MARKET_IMBALANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Projected Auction Time (hhmm)
     *
     * @return the value
     */
    public int auctionTime() {
        return Codec.getShortLE(buffer, offset + AUCTION_TIME_OFFSET) & 0xFFFF;
    }

    /**
     * Auction type indicator
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction type indicator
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
     * The price closest to the reference price where the imbalance is 0.
     *
     * @return the value
     */
    public int continuousBookClearingPrice() {
        return Codec.getIntLE(buffer, offset + CONTINUOUS_BOOK_CLEARING_PRICE_OFFSET);
    }

    /**
     * The price at which auction only interest would trade.
     *
     * @return the value
     */
    public int auctionInterestClearingPrice() {
        return Codec.getIntLE(buffer, offset + AUCTION_INTEREST_CLEARING_PRICE_OFFSET);
    }

    /**
     * For NYSE non-Significant imbalances, if a Sell Short Restriction is in effect, the price at which Sell Short interest will be filed.
     *
     * @return the value
     */
    public int ssrFilingPrice() {
        return Codec.getIntLE(buffer, offset + SSR_FILING_PRICE_OFFSET);
    }

    /**
     * The best price at which the maximum volume of shares is executable in the applicable auction, subject to Auction Collars.
     *
     * @return the value
     */
    public int indicativeMatchPrice() {
        return Codec.getIntLE(buffer, offset + INDICATIVE_MATCH_PRICE_OFFSET);
    }

    /**
     * Upper boundary for the Indicative Match Price.
     *
     * @return the value
     */
    public int upperCollar() {
        return Codec.getIntLE(buffer, offset + UPPER_COLLAR_OFFSET);
    }

    /**
     * Lower boundary for the Indicative Match Price.
     *
     * @return the value
     */
    public int lowerCollar() {
        return Codec.getIntLE(buffer, offset + LOWER_COLLAR_OFFSET);
    }

    /**
     * Indicates whether the auction will run
     *
     * @return the value, or null when the protocol declares none for {@link #auctionStatusRaw()}
     */
    public AuctionStatus auctionStatus() {
        return AuctionStatus.get(auctionStatusRaw());
    }

    /**
     * Indicates whether the auction will run
     *
     * @return the value as it was sent
     */
    public short auctionStatusRaw() {
        return (short) (buffer.getByte(offset + AUCTION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Indicates an Imbalance Freeze for the auction.
     *
     * @return the value, or null when the protocol declares none for {@link #freezeStatusRaw()}
     */
    public FreezeStatus freezeStatus() {
        return FreezeStatus.get(freezeStatusRaw());
    }

    /**
     * Indicates an Imbalance Freeze for the auction.
     *
     * @return the value as it was sent
     */
    public short freezeStatusRaw() {
        return (short) (buffer.getByte(offset + FREEZE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The number of times a halt period has been extended
     *
     * @return the value
     */
    public short numExtensions() {
        return (short) (buffer.getByte(offset + NUM_EXTENSIONS_OFFSET) & 0xFF);
    }

    /**
     * The number of unpaired shares priced at or better than the Reference Price.
     *
     * @return the value
     */
    public long unpairedQty() {
        return Codec.getIntLE(buffer, offset + UNPAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The side of the Unpaired Qty
     *
     * @return the value, or null when the protocol declares none for {@link #unpairedSideRaw()}
     */
    public UnpairedSide unpairedSide() {
        return UnpairedSide.get(unpairedSideRaw());
    }

    /**
     * The side of the Unpaired Qty
     *
     * @return the value as it was sent
     */
    public char unpairedSideRaw() {
        return (char) (buffer.getByte(offset + UNPAIRED_SIDE_OFFSET) & 0xFF);
    }

    /**
     * The ID of the Originating Market.
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * The ID of the Originating Market.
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
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", pairedQty=").append(pairedQty());
        builder.append(", totalImbalanceQty=").append(totalImbalanceQty());
        builder.append(", marketImbalanceQty=").append(marketImbalanceQty());
        builder.append(", auctionTime=").append(auctionTime());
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
        builder.append(", ssrFilingPrice=").append(ssrFilingPrice());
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
        FreezeStatus freezeStatus = freezeStatus();
        if (freezeStatus == null) {
            builder.append(", freezeStatus=").append(freezeStatusRaw());
        }
        else {
            builder.append(", freezeStatus=").append(freezeStatus.name());
        }
        builder.append(", numExtensions=").append(numExtensions());
        builder.append(", unpairedQty=").append(unpairedQty());
        UnpairedSide unpairedSide = unpairedSide();
        if (unpairedSide == null) {
            builder.append(", unpairedSide=").append(unpairedSideRaw());
        }
        else {
            builder.append(", unpairedSide=").append(unpairedSide.name());
        }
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
