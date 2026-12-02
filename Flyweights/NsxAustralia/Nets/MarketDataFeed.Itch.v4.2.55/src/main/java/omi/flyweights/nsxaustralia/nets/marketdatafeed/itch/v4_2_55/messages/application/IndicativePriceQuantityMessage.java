package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.CrossType;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;

/**
 * Represents the IndicativePriceQuantityMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message provides auction information including the theoretical opening price and quantity.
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
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #theoreticalOpeningQuantity()} starts, from the message's start.
     */
    public static final int THEORETICAL_OPENING_QUANTITY_OFFSET = 4;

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
    public static final int BEST_OFFER_OFFSET = 24;

    /**
     * Where {@link #theoreticalOpeningPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_OPENING_PRICE_OFFSET = 32;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 40;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 41;

    /**
     * Where {@link #bestOfferSize()} starts, from the message's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 49;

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
     * Nanoseconds since last ITCH Timestamp "T" message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity eligible for matching at current theoretical opening price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long theoreticalOpeningQuantity() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_OPENING_QUANTITY_OFFSET);
    }

    /**
     * Identifies the Orderbook for which this event applies. Set to 0 if not at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current best buy price.
     *
     * @return the value
     */
    public long bestBid() {
        return Codec.getLongBE(buffer, offset + BEST_BID_OFFSET);
    }

    /**
     * Current best sell price.
     *
     * @return the value
     */
    public long bestOffer() {
        return Codec.getLongBE(buffer, offset + BEST_OFFER_OFFSET);
    }

    /**
     * Theoretical price eligible for matching upon auction uncross.
     *
     * @return the value
     */
    public long theoreticalOpeningPrice() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_OPENING_PRICE_OFFSET);
    }

    /**
     * Auction type identifier. Blank if not applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Auction type identifier. Blank if not applicable.
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Aggregated quantity at best bid price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestBidSize() {
        return Codec.getLongBE(buffer, offset + BEST_BID_SIZE_OFFSET);
    }

    /**
     * Aggregated quantity available at best offer price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestOfferSize() {
        return Codec.getLongBE(buffer, offset + BEST_OFFER_SIZE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", theoreticalOpeningQuantity=").append(Long.toUnsignedString(theoreticalOpeningQuantity()));
        builder.append(", orderbook=").append(orderbook());
        builder.append(", bestBid=").append(bestBid());
        builder.append(", bestOffer=").append(bestOffer());
        builder.append(", theoreticalOpeningPrice=").append(theoreticalOpeningPrice());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", bestBidSize=").append(Long.toUnsignedString(bestBidSize()));
        builder.append(", bestOfferSize=").append(Long.toUnsignedString(bestOfferSize()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
