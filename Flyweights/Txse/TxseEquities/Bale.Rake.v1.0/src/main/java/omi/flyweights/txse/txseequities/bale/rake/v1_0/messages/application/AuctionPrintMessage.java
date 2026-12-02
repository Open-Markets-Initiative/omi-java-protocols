package omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.bale.rake.v1_0.enums.AuctionType;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Message;

/**
 * Represents the AuctionPrintMessage message from the Bale protocol.
 *
 * <p>
 * Summary of an auction cross. Emitted before any per-order auction execution messages for the same cross. Universal lifecycle terminator — emitted for every auction. Encoding: (a) matchedShares &gt; 0 with a valid auctionPrice indicates a normal cross; (b) matchedShares = 0 with a valid auctionPrice indicates a zero-share completion (e.g., halt-into-close default or demand failure); (c) matchedShares = 0 with auctionPrice = CANCELED_SENTINEL indicates a canceled auction. Where the feed publishes per-order auction executions, those executions share this message's execId.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionPrintMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Print Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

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
     * Where {@link #auctionPrice()} starts, from the message's start.
     */
    public static final int AUCTION_PRICE_OFFSET = 11;

    /**
     * The decimal places of {@link #auctionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_PRICE_DECIMALS = 8;

    /**
     * Where {@link #matchedShares()} starts, from the message's start.
     */
    public static final int MATCHED_SHARES_OFFSET = 19;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 23;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionPrintMessage() {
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
     * Auction clearing price.
     *
     * @return the raw integer, the value times ten to the power of AUCTION_PRICE_DECIMALS
     */
    public long auctionPrice() {
        return Codec.getLongLE(buffer, offset + AUCTION_PRICE_OFFSET);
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
     * Cross execution identifier. Where the feed publishes per-order auction executions, those executions carry this same execId for the cross. Unique per symbol per trading day; not guaranteed unique across symbols or across trading days.
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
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
        builder.append(", auctionPrice=").append(auctionPrice());
        builder.append(", matchedShares=").append(matchedShares());
        builder.append(", execId=").append(execId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
