package omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application;

import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.enums.OrderbookPriceReason;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.enums.PriceType;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Codec;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Message;

/**
 * Represents the OrderbookPriceMessage message from the Basic protocol.
 *
 * <p>
 * A reference/close/settlement price has changed for a book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 12;

    /**
     * Where {@link #orderbookPriceReason()} starts, from the message's start.
     */
    public static final int ORDERBOOK_PRICE_REASON_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookPriceMessage() {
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
     * Used to identify if the event applies to a single orderbook within the Group. Set to 0 if the event does not apply at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The specific price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Orderbook Price Types
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Orderbook Price Types
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Orderbook Price Reasons
     *
     * @return the value, or null when the protocol declares none for {@link #orderbookPriceReasonRaw()}
     */
    public OrderbookPriceReason orderbookPriceReason() {
        return OrderbookPriceReason.get(orderbookPriceReasonRaw());
    }

    /**
     * Orderbook Price Reasons
     *
     * @return the value as it was sent
     */
    public char orderbookPriceReasonRaw() {
        return (char) (buffer.getByte(offset + ORDERBOOK_PRICE_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", price=").append(price());
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        OrderbookPriceReason orderbookPriceReason = orderbookPriceReason();
        if (orderbookPriceReason == null) {
            builder.append(", orderbookPriceReason=").append(orderbookPriceReasonRaw());
        }
        else {
            builder.append(", orderbookPriceReason=").append(orderbookPriceReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
