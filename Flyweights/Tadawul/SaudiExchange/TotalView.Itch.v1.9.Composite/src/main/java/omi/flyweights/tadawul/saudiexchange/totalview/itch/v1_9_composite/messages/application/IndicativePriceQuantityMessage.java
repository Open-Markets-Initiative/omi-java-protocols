package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.messages.application;

import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums.CrossType;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Codec;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Message;

/**
 * Represents the IndicativePriceQuantityMessage message from the TotalView protocol.
 *
 * <p>
 * Theoretical Opening Price has changed for a book.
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
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #theoreticalOpeningQuantity()} starts, from the message's start.
     */
    public static final int THEORETICAL_OPENING_QUANTITY_OFFSET = 4;

    /**
     * The decimal places of {@link #theoreticalOpeningQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_OPENING_QUANTITY_DECIMALS = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 12;

    /**
     * Where {@link #bestBid()} starts, from the message's start.
     */
    public static final int BEST_BID_OFFSET = 16;

    /**
     * The decimal places of {@link #bestBid()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_DECIMALS = 2;

    /**
     * Where {@link #bestOffer()} starts, from the message's start.
     */
    public static final int BEST_OFFER_OFFSET = 20;

    /**
     * The decimal places of {@link #bestOffer()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_DECIMALS = 2;

    /**
     * Where {@link #theoreticalOpeningPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_OPENING_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #theoreticalOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_OPENING_PRICE_DECIMALS = 2;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 28;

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
     * Nanoseconds since last Time Stamp seconds message (see section 5.1).
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total quantity eligible to be matched at the current Theoretical Opening Price.
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_OPENING_QUANTITY_DECIMALS
     */
    public long theoreticalOpeningQuantity() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_OPENING_QUANTITY_OFFSET);
    }

    /**
     * Unique orderbook identifier.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current best buy price.
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_DECIMALS
     */
    public long bestBid() {
        return Codec.getIntBE(buffer, offset + BEST_BID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current best sell price.
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_DECIMALS
     */
    public long bestOffer() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current opening price for this orderbook.
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_OPENING_PRICE_DECIMALS
     */
    public long theoreticalOpeningPrice() {
        return Codec.getIntBE(buffer, offset + THEORETICAL_OPENING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cross Types
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Cross Types
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
