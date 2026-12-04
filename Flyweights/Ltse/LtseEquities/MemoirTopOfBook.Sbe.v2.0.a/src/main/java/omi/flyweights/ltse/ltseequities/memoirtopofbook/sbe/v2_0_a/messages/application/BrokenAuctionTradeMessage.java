package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Message;

/**
 * Represents the BrokenAuctionTradeMessage message from the MemoirTopOfBook protocol.
 *
 * <p>
 * BrokenAuctionTradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BrokenAuctionTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Broken Auction Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 10;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 18;

    /**
     * Where {@link #originalAuctionQuantity()} starts, from the message's start.
     */
    public static final int ORIGINAL_AUCTION_QUANTITY_OFFSET = 26;

    /**
     * Where {@link #originalAuctionPrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_AUCTION_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #originalAuctionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_AUCTION_PRICE_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BrokenAuctionTradeMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * AuctionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongBE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * TradeID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * OriginalAuctionQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalAuctionQuantity() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_AUCTION_QUANTITY_OFFSET);
    }

    /**
     * OriginalAuctionPrice
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_AUCTION_PRICE_DECIMALS
     */
    public long originalAuctionPrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_AUCTION_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", originalAuctionQuantity=").append(Long.toUnsignedString(originalAuctionQuantity()));
        builder.append(", originalAuctionPrice=").append(originalAuctionPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
