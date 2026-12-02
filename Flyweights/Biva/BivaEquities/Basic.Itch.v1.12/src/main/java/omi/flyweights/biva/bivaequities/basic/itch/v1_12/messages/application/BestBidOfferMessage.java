package omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application;

import omi.flyweights.biva.bivaequities.basic.itch.v1_12.types.Codec;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.types.Flyweight;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.types.Message;

/**
 * Represents the BestBidOfferMessage message from the Basic protocol.
 *
 * <p>
 * Best bid offer quotation message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #bestBid()} starts, from the message's start.
     */
    public static final int BEST_BID_OFFSET = 8;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 12;

    /**
     * Where {@link #bestOffer()} starts, from the message's start.
     */
    public static final int BEST_OFFER_OFFSET = 20;

    /**
     * Where {@link #bestOfferSize()} starts, from the message's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidOfferMessage() {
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
     * Nanoseconds since last Time Stamp seconds message
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used to identify if the event applies to a single orderbook within the Group
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The best buy price
     *
     * @return the value
     */
    public long bestBid() {
        return Codec.getIntBE(buffer, offset + BEST_BID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity at the best buy price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestBidSize() {
        return Codec.getLongBE(buffer, offset + BEST_BID_SIZE_OFFSET);
    }

    /**
     * The best sell price
     *
     * @return the value
     */
    public long bestOffer() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity at the best sell price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestOfferSize() {
        return Codec.getLongBE(buffer, offset + BEST_OFFER_SIZE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", bestBid=").append(bestBid());
        builder.append(", bestBidSize=").append(Long.toUnsignedString(bestBidSize()));
        builder.append(", bestOffer=").append(bestOffer());
        builder.append(", bestOfferSize=").append(Long.toUnsignedString(bestOfferSize()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
