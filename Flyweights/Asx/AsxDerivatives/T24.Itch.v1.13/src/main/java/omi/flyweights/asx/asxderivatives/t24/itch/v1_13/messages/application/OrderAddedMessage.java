package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums.Side;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;

/**
 * Represents the OrderAddedMessage message from the T24 protocol.
 *
 * <p>
 * An Order Added message indicates a new order has been accepted by the ASX Trade24 system and was added to the order book. All orders in ASX Trade24 are anonymous and one “Add” type is supported for “real” orders that are not custom market orders. The message is referenced by an Order Number assigned by ASX Trade24 and is unique for the life of the order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAddedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Added Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #contractNumber()} starts, from the message's start.
     */
    public static final int CONTRACT_NUMBER_OFFSET = 6;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 10;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 11;

    /**
     * Where {@link #orderBookPriority()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_PRIORITY_OFFSET = 19;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 23;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAddedMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date of event as applicable, if Event Code is “P” or “R”, applies to all active trade dates.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Contract Number Field Element Identifier
     *
     * @return the value
     */
    public long contractNumber() {
        return Codec.getIntBE(buffer, offset + CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of order: “B” – Buy Order, “S” – Sell Order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Type of order: “B” – Buy Order, “S” – Sell Order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order number assigned by Matching Engine.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * Time priority within the order book.
     *
     * @return the value
     */
    public long orderBookPriority() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_PRIORITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of lots added to the book (all volume is visible).
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        builder.append(", orderBookPriority=").append(orderBookPriority());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
