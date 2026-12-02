package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.groups.PriceLevelGroupEntry;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.groups.PriceLevelGroupList;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Message;

/**
 * Represents the AuctionLiquidityMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * An Auction Liquidity Message is sent out for all AIM Auctions to give an indication of the level of response to a given Auction
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionLiquidityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Liquidity Message";

    /**
     * The least length of the message in bytes, with no Price Level Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 13;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 4;

    /**
     * Where {@link #priceLevelCount()} starts, from the message's start.
     */
    public static final int PRICE_LEVEL_COUNT_OFFSET = 12;

    /**
     * Where {@link #priceLevelGroup()} starts, from the message's start.
     */
    public static final int PRICE_LEVEL_GROUP_OFFSET = 13;

    private final PriceLevelGroupList priceLevelGroupList = new PriceLevelGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionLiquidityMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Price Level Group entries as {@link #priceLevelCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = PRICE_LEVEL_GROUP_OFFSET + (long) priceLevelCount() * PriceLevelGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day specific identifier assigned to this auction
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * Number of price levels present in this auction
     *
     * @return the value
     */
    public short priceLevelCount() {
        return (short) (buffer.getByte(offset + PRICE_LEVEL_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Price Level
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #priceLevelCount()} counts
     */
    public PriceLevelGroupList priceLevelGroup() {
        return priceLevelGroupList.wrap(buffer, offset + PRICE_LEVEL_GROUP_OFFSET, (int) priceLevelCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        builder.append(", priceLevelCount=").append(priceLevelCount());
        builder.append(", priceLevelGroup=[");
        PriceLevelGroupList entries = priceLevelGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
