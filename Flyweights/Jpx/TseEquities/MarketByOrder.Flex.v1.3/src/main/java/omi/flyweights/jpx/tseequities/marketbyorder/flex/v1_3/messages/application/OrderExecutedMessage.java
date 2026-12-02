package omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.enums.Side;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.types.Codec;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.types.Message;

/**
 * Represents the OrderExecutedMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Provides information about registered orders in case of Zaraba execution. Delivered when an execution occurs in Zaraba.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #timeMicroseconds()} starts, from the message's start.
     */
    public static final int TIME_MICROSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 8;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 9;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 15;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * Time to the nearest microsecond
     *
     * @return the value
     */
    public long timeMicroseconds() {
        return Codec.getIntBE(buffer, offset + TIME_MICROSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier assigned per issue on an order basis, unique and sequential each business day
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntBE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates buy or sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates buy or sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Executed volume in number of shares
     *
     * @return the value
     */
    public long volume() {
        return Codec.getUnsignedBE(buffer, offset + VOLUME_OFFSET, 6);
    }

    /**
     * Identifier assigned per issue on an execution basis, unique and sequential each business day
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getIntBE(buffer, offset + MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeMicroseconds=").append(timeMicroseconds());
        builder.append(", orderId=").append(orderId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", matchId=").append(matchId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
