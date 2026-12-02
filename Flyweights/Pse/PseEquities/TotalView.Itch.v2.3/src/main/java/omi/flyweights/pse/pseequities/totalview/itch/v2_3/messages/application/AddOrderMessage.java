package omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.totalview.itch.v2_3.enums.OrderVerb;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Message;

/**
 * Represents the AddOrderMessage message from the TotalView protocol.
 *
 * <p>
 * Add Order Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #orderVerb()} starts, from the message's start.
     */
    public static final int ORDER_VERB_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 13;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 25;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderMessage() {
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
     * The day unique reference number assigned to the new order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * Order Verb.
     *
     * @return the value, or null when the protocol declares none for {@link #orderVerbRaw()}
     */
    public OrderVerb orderVerb() {
        return OrderVerb.get(orderVerbRaw());
    }

    /**
     * Order Verb.
     *
     * @return the value as it was sent
     */
    public char orderVerbRaw() {
        return (char) (buffer.getByte(offset + ORDER_VERB_OFFSET) & 0xFF);
    }

    /**
     * The total quantity of the order being added to the book.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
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
     * The price of the new order, or reference price update.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        OrderVerb orderVerb = orderVerb();
        if (orderVerb == null) {
            builder.append(", orderVerb=").append(orderVerbRaw());
        }
        else {
            builder.append(", orderVerb=").append(orderVerb.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", orderbook=").append(orderbook());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
