package omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application;

import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.enums.AuctionType;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.types.Codec;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.types.Flyweight;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.types.Message;

/**
 * Represents the ImbalanceMessage message from the ArcaBook protocol.
 *
 * <p>
 * ArcaBook Imbalance Message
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
     * Where {@link #indicativeMatchPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_MATCH_PRICE_OFFSET = 16;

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
     * The time when this msg was generated in the order book, in seconds since Jan 1, 1970 00:00:00 UTC.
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
     * The best price at which the maximum volume of shares is executable in the applicable auction, subject to Auction Collars.
     *
     * @return the value
     */
    public long indicativeMatchPrice() {
        return Codec.getIntLE(buffer, offset + INDICATIVE_MATCH_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of shares paired off at the Indicative Match Price.
     *
     * @return the value
     */
    public long pairedQty() {
        return Codec.getIntLE(buffer, offset + PAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total imbalance quantity at the Indicative Match Price. If the value is negative, the imbalance is on the Sell side, otherwise, the Buy side.
     *
     * @return the value
     */
    public int totalImbalanceQty() {
        return Codec.getIntLE(buffer, offset + TOTAL_IMBALANCE_QTY_OFFSET);
    }

    /**
     * The total market order imbalance at the Indicative Match Price. If the value is negative, the imbalance is on the Sell side, otherwise, the Buy side.
     *
     * @return the value
     */
    public int marketImbalanceQty() {
        return Codec.getIntLE(buffer, offset + MARKET_IMBALANCE_QTY_OFFSET);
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
     * Not supported, defaulted to 0.
     *
     * @return the character
     */
    public char imbalanceSide() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Not supported, defaulted to 0.
     *
     * @return the value
     */
    public long continuousBookClearingPrice() {
        return Codec.getIntLE(buffer, offset + CONTINUOUS_BOOK_CLEARING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Not supported, defaulted to 0.
     *
     * @return the value
     */
    public long closingOnlyClearingPrice() {
        return Codec.getIntLE(buffer, offset + CLOSING_ONLY_CLEARING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Not supported, defaulted to 0.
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
        builder.append(", indicativeMatchPrice=").append(indicativeMatchPrice());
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
        builder.append(", imbalanceSide=").append(imbalanceSide());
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
