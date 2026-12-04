package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application;

import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums.CrossType;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Codec;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Flyweight;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Message;

/**
 * Represents the IndicativePriceQuantityMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent during non-automatic matching periods telling the users what would happen if the book was uncrossed now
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
    public static final int BEST_OFFER_OFFSET = 20;

    /**
     * Where {@link #theoreticalOpeningPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_OPENING_PRICE_OFFSET = 24;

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
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total quantity eligible to be matched at the current Theoretical Opening Price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long theoreticalOpeningQuantity() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_OPENING_QUANTITY_OFFSET);
    }

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current best buy price
     *
     * @return the value
     */
    public long bestBid() {
        return Codec.getIntBE(buffer, offset + BEST_BID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current best sell price
     *
     * @return the value
     */
    public long bestOffer() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current theoretical opening price for this Orderbook
     *
     * @return the value
     */
    public long theoreticalOpeningPrice() {
        return Codec.getIntBE(buffer, offset + THEORETICAL_OPENING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cross type code
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Cross type code
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
