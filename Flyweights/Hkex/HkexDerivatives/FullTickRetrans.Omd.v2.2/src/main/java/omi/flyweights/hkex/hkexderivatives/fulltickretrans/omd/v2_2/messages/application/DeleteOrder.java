package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_2.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_2.enums.Side;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_2.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_2.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_2.types.Message;

/**
 * Represents the DeleteOrder message from the FullTickRetrans protocol.
 *
 * <p>
 * Generated when an existing normal order identified by OrderBookID, OrderID and Side is deleted.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteOrder extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Order";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Where {@link #businessTime()} starts, from the message's start.
     */
    public static final int BUSINESS_TIME_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeleteOrder() {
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
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", businessTime=").append(businessTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
