package omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.messages.application;

import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums.AuctionStatus;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums.AuctionType;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums.FreezeStatus;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums.ImbalanceSide;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums.SignificantImbalance;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums.UnpairedSide;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.types.Codec;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.types.Flyweight;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.types.Message;

/**
 * Represents the ImbalanceMessage message from the IntegratedFeed protocol.
 *
 * <p>
 * Imbalance messages are sent periodically during auctions to update price and volume information. If there is no change to the calculated fields, no message will be generated.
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
    public static final int BYTE_LENGTH = 66;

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
    public static final int UNPAIRED_SIDE_OFFSET = 64;

    /**
     * Where {@link #significantImbalance()} starts, from the message's start.
     */
    public static final int SIGNIFICANT_IMBALANCE_OFFSET = 65;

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
     * Reserved for future use. Ignore any content. This usage will become standard across all products in future releases.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Pillar-powered markets, the Reference Price is used to calculate the Indicative Match Price. For NYSE Tape A symbols, the Reference Price is the Last Sale if the last sale is at or between the current best quote.
     *
     * @return the value
     */
    public long referencePrice() {
        return Codec.getIntLE(buffer, offset + REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Pillar-powered markets, the number of shares paired off at the Indicative Match Price. For NYSE, the number of shares paired off at the Reference Price, truncated to the nearest round lot quantity.
     *
     * @return the value
     */
    public long pairedQty() {
        return Codec.getIntLE(buffer, offset + PAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Pillar-powered markets, the total imbalance quantity at the Indicative Match Price. For NYSE, the total imbalance quantity at the Reference Price, truncated to the round lot.
     *
     * @return the value
     */
    public long totalImbalanceQty() {
        return Codec.getIntLE(buffer, offset + TOTAL_IMBALANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Pillar-powered markets, the total market order imbalance quantity at the Indicative Match Price.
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
     * Type of auction
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Type of auction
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
     * For Pillar-powered markets, the price at which all interest on the book can trade, including auction and imbalance offset interest, and disregarding auction collars. For NYSE, the indicative matching price, i.e. the price closest to the reference price where the imbalance is 0. If a continuous book clearing price is not reached, it is defaulted to 0.
     *
     * @return the value
     */
    public long continuousBookClearingPrice() {
        return Codec.getIntLE(buffer, offset + CONTINUOUS_BOOK_CLEARING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Pillar-powered markets, the price at which all eligible auction-only interest would trade, subject to auction collars For NYSE, the price closest to the reference price where the imbalance of closing-only interest is 0. If a closing-only clearing price is not reached, it is defaulted to 0.
     *
     * @return the value
     */
    public long auctionInterestClearingPrice() {
        return Codec.getIntLE(buffer, offset + AUCTION_INTEREST_CLEARING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Pillar-powered markets, not supported and defaulted to 0. For NYSE, the price at which Sell Short interest in the opening auction will be filed if a Sell Short Restriction is in effect for the security.
     *
     * @return the value
     */
    public long ssrFilingPrice() {
        return Codec.getIntLE(buffer, offset + SSR_FILING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Pillar-powered markets, the price that has the highest executable volume of auction-eligible shares, subject to auction collars. It includes the non-displayed quantity of Reserve Orders.
     *
     * @return the value
     */
    public long indicativeMatchPrice() {
        return Codec.getIntLE(buffer, offset + INDICATIVE_MATCH_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * If the IndicativeMatchPrice is not strictly between the UpperCollar and the LowerCollar, special auction rules apply. See Rule 7.35P for details.
     *
     * @return the value
     */
    public long upperCollar() {
        return Codec.getIntLE(buffer, offset + UPPER_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * If the IndicativeMatchPrice is not strictly between the UpperCollar and the LowerCollar, special auction rules apply. See Rule 7.35P for details.
     *
     * @return the value
     */
    public long lowerCollar() {
        return Codec.getIntLE(buffer, offset + LOWER_COLLAR_OFFSET) & 0xFFFFFFFFL;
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
     * Freeze status code
     *
     * @return the value, or null when the protocol declares none for {@link #freezeStatusRaw()}
     */
    public FreezeStatus freezeStatus() {
        return FreezeStatus.get(freezeStatusRaw());
    }

    /**
     * Freeze status code
     *
     * @return the value as it was sent
     */
    public short freezeStatusRaw() {
        return (short) (buffer.getByte(offset + FREEZE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Number of times the halt period has been extended
     *
     * @return the value
     */
    public short numExtensions() {
        return (short) (buffer.getByte(offset + NUM_EXTENSIONS_OFFSET) & 0xFF);
    }

    /**
     * During the Closing Auction, the number of unpaired shares priced at or better than the Reference Price
     *
     * @return the value
     */
    public short unpairedQty() {
        return (short) (buffer.getByte(offset + UNPAIRED_QTY_OFFSET) & 0xFF);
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
     * Significant Imbalance Values
     *
     * @return the value, or null when the protocol declares none for {@link #significantImbalanceRaw()}
     */
    public SignificantImbalance significantImbalance() {
        return SignificantImbalance.get(significantImbalanceRaw());
    }

    /**
     * Significant Imbalance Values
     *
     * @return the value as it was sent
     */
    public char significantImbalanceRaw() {
        return (char) (buffer.getByte(offset + SIGNIFICANT_IMBALANCE_OFFSET) & 0xFF);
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
        SignificantImbalance significantImbalance = significantImbalance();
        if (significantImbalance == null) {
            builder.append(", significantImbalance=").append(significantImbalanceRaw());
        }
        else {
            builder.append(", significantImbalance=").append(significantImbalance.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
