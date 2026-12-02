package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums.Side;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Message;

/**
 * Represents the NewOrderMessage message from the GeniumInet protocol.
 *
 * <p>
 * Provides quote data related to a new order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #orderBookPosition()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_POSITION_OFFSET = 17;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 29;

    /**
     * Where {@link #orderAttributes()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTES_OFFSET = 33;

    /**
     * Where {@link #lotType()} starts, from the message's start.
     */
    public static final int LOT_TYPE_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderMessage() {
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
     * A timestamp is set in nanoseconds
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * An order number is set, unique for each order book and sell/buy side
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * A series ID is set
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell or Buy is set
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Sell or Buy is set
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order priority is set
     *
     * @return the value
     */
    public long orderBookPosition() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A new order quantity is set
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * A new order price is set
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Item not used
     *
     * @return the value
     */
    public int orderAttributes() {
        return Codec.getShortBE(buffer, offset + ORDER_ATTRIBUTES_OFFSET) & 0xFFFF;
    }

    /**
     * Fixed at 2
     *
     * @return the value
     */
    public short lotType() {
        return (short) (buffer.getByte(offset + LOT_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderBookPosition=").append(orderBookPosition());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        builder.append(", orderAttributes=").append(orderAttributes());
        builder.append(", lotType=").append(lotType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
