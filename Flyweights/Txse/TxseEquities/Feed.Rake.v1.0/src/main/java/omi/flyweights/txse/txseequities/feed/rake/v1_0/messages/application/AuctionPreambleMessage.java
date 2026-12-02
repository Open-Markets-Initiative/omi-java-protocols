package omi.flyweights.txse.txseequities.feed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.feed.rake.v1_0.enums.AuctionType;
import omi.flyweights.txse.txseequities.feed.rake.v1_0.enums.ExcessAuctionSide;
import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Message;

/**
 * Represents the AuctionPreambleMessage message from the Feed protocol.
 *
 * <p>
 * Published every 5 seconds during the Accumulation Period to indicate projected auction size. Reports the matched volume and excess side that would result if the auction crossed at that moment, considering only Auction-Only orders; the Continuous Book is excluded. Emitted for OPENING and CLOSING auction types only. Not emitted for HALT or IPO auctions, which proceed directly to the Band Window phase at onset (see AuctionBandWindow).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionPreambleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Preamble Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 10;

    /**
     * Where {@link #auctionStart()} starts, from the message's start.
     */
    public static final int AUCTION_START_OFFSET = 11;

    /**
     * Where {@link #matchedShares()} starts, from the message's start.
     */
    public static final int MATCHED_SHARES_OFFSET = 19;

    /**
     * Where {@link #excessAuctionSide()} starts, from the message's start.
     */
    public static final int EXCESS_AUCTION_SIDE_OFFSET = 23;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionPreambleMessage() {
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
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Enum AuctionType. Type of auction event.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Enum AuctionType. Type of auction event.
     *
     * @return the value as it was sent
     */
    public byte auctionTypeRaw() {
        return buffer.getByte(offset + AUCTION_TYPE_OFFSET);
    }

    /**
     * Scheduled cross time for this auction, expressed as nanoseconds since the Unix epoch (UTC). For Opening and Closing auctions, reflects the Exchange's published session schedule. For Halt and IPO auctions, reflects the cross time announced for this specific event.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long auctionStart() {
        return Codec.getLongLE(buffer, offset + AUCTION_START_OFFSET);
    }

    /**
     * Projected matched volume among Auction-Only orders.
     *
     * @return the value
     */
    public int matchedShares() {
        return Codec.getIntLE(buffer, offset + MATCHED_SHARES_OFFSET);
    }

    /**
     * Enum ExcessAuctionSide. Side with surplus Auction-Only volume.
     *
     * @return the value, or null when the protocol declares none for {@link #excessAuctionSideRaw()}
     */
    public ExcessAuctionSide excessAuctionSide() {
        return ExcessAuctionSide.get(excessAuctionSideRaw());
    }

    /**
     * Enum ExcessAuctionSide. Side with surplus Auction-Only volume.
     *
     * @return the value as it was sent
     */
    public byte excessAuctionSideRaw() {
        return buffer.getByte(offset + EXCESS_AUCTION_SIDE_OFFSET);
    }

    /**
     * Reserved for future use. Set to 0 by the Exchange; receivers must ignore.
     *
     * @return the value
     */
    public long reserved() {
        return Codec.getLongLE(buffer, offset + RESERVED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", auctionStart=").append(auctionStart());
        builder.append(", matchedShares=").append(matchedShares());
        ExcessAuctionSide excessAuctionSide = excessAuctionSide();
        if (excessAuctionSide == null) {
            builder.append(", excessAuctionSide=").append(excessAuctionSideRaw());
        }
        else {
            builder.append(", excessAuctionSide=").append(excessAuctionSide.name());
        }
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
