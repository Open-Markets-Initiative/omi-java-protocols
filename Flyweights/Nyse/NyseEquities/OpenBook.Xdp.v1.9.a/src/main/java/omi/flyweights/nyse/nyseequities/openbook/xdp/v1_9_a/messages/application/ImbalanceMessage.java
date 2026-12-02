package omi.flyweights.nyse.nyseequities.openbook.xdp.v1_9_a.messages.application;

import omi.flyweights.nyse.nyseequities.openbook.xdp.v1_9_a.enums.AuctionType;
import omi.flyweights.nyse.nyseequities.openbook.xdp.v1_9_a.enums.ImbalanceSide;
import omi.flyweights.nyse.nyseequities.openbook.xdp.v1_9_a.types.Codec;
import omi.flyweights.nyse.nyseequities.openbook.xdp.v1_9_a.types.Flyweight;
import omi.flyweights.nyse.nyseequities.openbook.xdp.v1_9_a.types.Message;

/**
 * Represents the ImbalanceMessage message from the OpenBook protocol.
 *
 * <p>
 * Imbalance message. Size of the message: 52 bytes (NYSE, NYSE MKT and NYSE Arca).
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
     * Where {@link #closingOnlyClearingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_CLEARING_PRICE_OFFSET = 40;

    /**
     * Where {@link #ssrFilingPrice()} starts, from the message's start.
     */
    public static final int SSR_FILING_PRICE_OFFSET = 44;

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
     * This field specifies the time when the msg was generated in the order book. The number represents the number of seconds in UTC time (EPOCH)
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field represents the nanosecond offset from the time reference second in UTC time (EPOCH)
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field identifies the numerical representation of the symbol.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the symbol sequence number
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Reference Price is the Last Sale if the last sale is at or between the current best quote. Otherwise the Reference Price is the Bid Price if last sale is lower than Bid price, or the Offer price if last sale is higher than Offer price.
     *
     * @return the value
     */
    public long referencePrice() {
        return Codec.getIntLE(buffer, offset + REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the paired off quantity at the reference price point
     *
     * @return the value
     */
    public long pairedQty() {
        return Codec.getIntLE(buffer, offset + PAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the total imbalance quantity at the reference price point. For NYSE Arca, positive or negative Imbalance Quantities denote a Buy or Sell imbalance, respectively.
     *
     * @return the value
     */
    public long totalImbalanceQty() {
        return Codec.getIntLE(buffer, offset + TOTAL_IMBALANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field indicates the total market order imbalance at the reference price. For NYSE Arca, positive or negative Imbalance Quantities denote a Buy or Sell imbalance, respectively.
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
     * Auction type. For the NYSE / NYSE MKT, the opening imbalance will have an "M" Auction Type.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction type. For the NYSE / NYSE MKT, the opening imbalance will have an "M" Auction Type.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * This field indicates the side of the imbalance Buy/sell. This field is a future enhancement for NYSE Arca and will have a '0' value until such time. This field is not yet implemented and is left as a future release.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * This field indicates the side of the imbalance Buy/sell. This field is a future enhancement for NYSE Arca and will have a '0' value until such time. This field is not yet implemented and is left as a future release.
     *
     * @return the value as it was sent
     */
    public char imbalanceSideRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * The Continuous Book Clearing Price is defined as the price closest to last sale where imbalance is zero. If a Book Clearing Price is not reached, a zero will be published. This field is a future enhancement for NYSE Arca and will have a '0' value until such time. This field is not yet implemented and is left as a future release.
     *
     * @return the value
     */
    public long continuousBookClearingPrice() {
        return Codec.getIntLE(buffer, offset + CONTINUOUS_BOOK_CLEARING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the indicative price against closing only order only. This field is a future enhancement for NYSE Arca and will have a '0' value until such time. This field is not yet implemented and is left as a future release.
     *
     * @return the value
     */
    public long closingOnlyClearingPrice() {
        return Codec.getIntLE(buffer, offset + CLOSING_ONLY_CLEARING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the SSR Filing Price, the price at which Sell Short interest will be filed in the matching in the event a Sell Short Restriction is in effect for the security. It is based on the National Best Bid at 9:30am and remains static after it has been determined. This field is a future enhancement for NYSE Arca and will have a '0' value until such time. This field is not yet implemented and is left as a future release.
     *
     * @return the value
     */
    public long ssrFilingPrice() {
        return Codec.getIntLE(buffer, offset + SSR_FILING_PRICE_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", closingOnlyClearingPrice=").append(closingOnlyClearingPrice());
        builder.append(", ssrFilingPrice=").append(ssrFilingPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
