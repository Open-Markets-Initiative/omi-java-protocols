package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Message;

/**
 * Represents the BboQuotationMessage message from the BasicWithLastSale protocol.
 *
 * <p>
 * BBO Quotation Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BboQuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bbo Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 8;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 12;

    /**
     * Where {@link #bestOfferPrice()} starts, from the message's start.
     */
    public static final int BEST_OFFER_PRICE_OFFSET = 20;

    /**
     * Where {@link #bestOfferSize()} starts, from the message's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BboQuotationMessage() {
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
     * Used to identify if the event applies to a single orderbook within the Group.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best Bid price for the orderbook, or reference price update.
     *
     * @return the value
     */
    public long bestBidPrice() {
        return Codec.getIntBE(buffer, offset + BEST_BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregated number of visible shares at the best bid price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestBidSize() {
        return Codec.getLongBE(buffer, offset + BEST_BID_SIZE_OFFSET);
    }

    /**
     * Best Offer price for the orderbook.
     *
     * @return the value
     */
    public long bestOfferPrice() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregated number of visible shares at the best offer price.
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
        builder.append(", orderbook=").append(orderbook());
        builder.append(", bestBidPrice=").append(bestBidPrice());
        builder.append(", bestBidSize=").append(Long.toUnsignedString(bestBidSize()));
        builder.append(", bestOfferPrice=").append(bestOfferPrice());
        builder.append(", bestOfferSize=").append(Long.toUnsignedString(bestOfferSize()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
