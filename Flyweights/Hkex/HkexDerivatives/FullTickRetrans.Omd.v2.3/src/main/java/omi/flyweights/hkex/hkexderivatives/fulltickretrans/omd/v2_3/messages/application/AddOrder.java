package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.enums.LotType;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.enums.OrderType;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.enums.Side;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Message;

/**
 * Represents the AddOrder message from the FullTickRetrans protocol.
 *
 * <p>
 * Generated when a new normal order is inserted into the order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrder extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 20;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 24;

    /**
     * Where {@link #lotType()} starts, from the message's start.
     */
    public static final int LOT_TYPE_OFFSET = 25;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 26;

    /**
     * Where {@link #orderBookPosition()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_POSITION_OFFSET = 27;

    /**
     * Where {@link #businessTime()} starts, from the message's start.
     */
    public static final int BUSINESS_TIME_OFFSET = 31;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrder() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier per instrument and side for each order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Price. Decimal places determined from Class Definition field DecimalInPrice. Null means N/A.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Lot Type
     *
     * @return the value, or null when the protocol declares none for {@link #lotTypeRaw()}
     */
    public LotType lotType() {
        return LotType.get(lotTypeRaw());
    }

    /**
     * Lot Type
     *
     * @return the value as it was sent
     */
    public short lotTypeRaw() {
        return (short) (buffer.getByte(offset + LOT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Additional order attributes
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Additional order attributes
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Order rank information for the order position within the order book
     *
     * @return the value
     */
    public long orderBookPosition() {
        return Codec.getIntLE(buffer, offset + ORDER_BOOK_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction time. UTC nanoseconds since 1970-01-01 00:00:00 GMT, precision to nearest microsecond. Null means N/A.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long businessTime() {
        return Codec.getLongLE(buffer, offset + BUSINESS_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        LotType lotType = lotType();
        if (lotType == null) {
            builder.append(", lotType=").append(lotTypeRaw());
        }
        else {
            builder.append(", lotType=").append(lotType.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", orderBookPosition=").append(orderBookPosition());
        builder.append(", businessTime=").append(businessTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
