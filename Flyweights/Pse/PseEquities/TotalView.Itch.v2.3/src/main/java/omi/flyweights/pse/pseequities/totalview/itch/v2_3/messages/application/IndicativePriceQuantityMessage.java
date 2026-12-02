package omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.totalview.itch.v2_3.enums.AuctionType;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Message;

/**
 * Represents the IndicativePriceQuantityMessage message from the TotalView protocol.
 *
 * <p>
 * Indicative Price/Quantity Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicativePriceQuantityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indicative Price Quantity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #theoreticalAuctionQuantity()} starts, from the message's start.
     */
    public static final int THEORETICAL_AUCTION_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 12;

    /**
     * Where {@link #bestBid()} starts, from the message's start.
     */
    public static final int BEST_BID_OFFSET = 16;

    /**
     * Where {@link #bestOffer()} starts, from the message's start.
     */
    public static final int BEST_OFFER_OFFSET = 20;

    /**
     * Where {@link #theoreticalAuctionPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_AUCTION_PRICE_OFFSET = 24;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicativePriceQuantityMessage() {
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
     * Nanoseconds since last Time Stamp seconds message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total quantity eligible to be matched at the current Theoretical Auction Price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long theoreticalAuctionQuantity() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_AUCTION_QUANTITY_OFFSET);
    }

    /**
     * Used to identify if the event applies to a single orderbook within the Group.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current best buy price.
     *
     * @return the value
     */
    public long bestBid() {
        return Codec.getIntBE(buffer, offset + BEST_BID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current best sell price.
     *
     * @return the value
     */
    public long bestOffer() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The indicative auction price for this orderbook.
     *
     * @return the value
     */
    public long theoreticalAuctionPrice() {
        return Codec.getIntBE(buffer, offset + THEORETICAL_AUCTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Auction Type code.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction Type code.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", theoreticalAuctionQuantity=").append(Long.toUnsignedString(theoreticalAuctionQuantity()));
        builder.append(", orderbook=").append(orderbook());
        builder.append(", bestBid=").append(bestBid());
        builder.append(", bestOffer=").append(bestOffer());
        builder.append(", theoreticalAuctionPrice=").append(theoreticalAuctionPrice());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
