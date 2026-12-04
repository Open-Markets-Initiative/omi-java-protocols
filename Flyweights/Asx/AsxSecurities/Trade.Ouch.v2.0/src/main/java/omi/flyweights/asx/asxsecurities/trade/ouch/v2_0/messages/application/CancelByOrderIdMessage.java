package omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.messages.application;

import omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.enums.Side;
import omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.types.Codec;
import omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.types.Message;

/**
 * Represents the CancelByOrderIdMessage message from the Trade protocol.
 *
 * <p>
 * The Cancel By Order ID message is used to cancel an existing own customer order that was entered with ASX Trade OUCH or another protocol (for example the OMNet API), using the order ID to identify the order being cancelled. The response to a successful Cancel By Order ID message is an Order Cancelled message. If the cancellation is rejected, the Order Rejected message will be returned.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelByOrderIdMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel By Order Id Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelByOrderIdMessage() {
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
     * Order book identifier (i.e. the instrument identifier).
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of order being entered.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The type of order being entered.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The order identifier assigned to the order by ASX Trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
