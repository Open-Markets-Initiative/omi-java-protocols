package omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.messages.application;

import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.LotType;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.OrderAttributes;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.Side;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Codec;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Flyweight;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Message;

/**
 * Represents the AddOrderMessage message from the GeniumInet protocol.
 *
 * <p>
 * An Add Order Message indicates that a new order has been accepted by the AIX Trading system and was added to the displayable book.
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
    public static final int BYTE_LENGTH = 44;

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
     * Where {@link #rankingSequenceNumber()} starts, from the message's start.
     */
    public static final int RANKING_SEQUENCE_NUMBER_OFFSET = 17;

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
     * Where {@link #rankingTime()} starts, from the message's start.
     */
    public static final int RANKING_TIME_OFFSET = 36;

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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The identifier assigned to the new order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * "B" = buy order. "S" = sell order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * "B" = buy order. "S" = sell order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Transaction-based and sequential number starting from 1.
     *
     * @return the value
     */
    public long rankingSequenceNumber() {
        return Codec.getIntBE(buffer, offset + RANKING_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The visible quantity of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The display price of the new order.
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Order attributes.
     *
     * @return the value, or null when the protocol declares none for {@link #orderAttributesRaw()}
     */
    public OrderAttributes orderAttributes() {
        return OrderAttributes.get(orderAttributesRaw());
    }

    /**
     * Order attributes.
     *
     * @return the value as it was sent
     */
    public int orderAttributesRaw() {
        return Codec.getShortBE(buffer, offset + ORDER_ATTRIBUTES_OFFSET) & 0xFFFF;
    }

    /**
     * Lot type.
     *
     * @return the value, or null when the protocol declares none for {@link #lotTypeRaw()}
     */
    public LotType lotType() {
        return LotType.get(lotTypeRaw());
    }

    /**
     * Lot type.
     *
     * @return the value as it was sent
     */
    public short lotTypeRaw() {
        return (short) (buffer.getByte(offset + LOT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Ranking timestamp - Nanosecond
     *
     * @return nanoseconds since the Unix epoch
     */
    public long rankingTime() {
        return Codec.getLongBE(buffer, offset + RANKING_TIME_OFFSET);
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
        builder.append(", rankingSequenceNumber=").append(rankingSequenceNumber());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        OrderAttributes orderAttributes = orderAttributes();
        if (orderAttributes == null) {
            builder.append(", orderAttributes=").append(orderAttributesRaw());
        }
        else {
            builder.append(", orderAttributes=").append(orderAttributes.name());
        }
        LotType lotType = lotType();
        if (lotType == null) {
            builder.append(", lotType=").append(lotTypeRaw());
        }
        else {
            builder.append(", lotType=").append(lotType.name());
        }
        builder.append(", rankingTime=").append(rankingTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
