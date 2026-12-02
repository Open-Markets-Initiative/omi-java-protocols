package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.OrderPlacement;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.Side;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.TimeInForce;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the SimpleNewOrderMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the client to enter a new order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleNewOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple New Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #clientDataId()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 14;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 15;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 23;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 27;

    /**
     * Where {@link #orderPlacement()} starts, from the message's start.
     */
    public static final int ORDER_PLACEMENT_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleNewOrderMessage() {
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
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the value
     */
    public int clientDataId() {
        return Codec.getShortLE(buffer, offset + CLIENT_DATA_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Total order volume
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * GTD orders are not supported
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * GTD orders are not supported
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Routing Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #orderPlacementRaw()}
     */
    public OrderPlacement orderPlacement() {
        return OrderPlacement.get(orderPlacementRaw());
    }

    /**
     * Routing Instruction
     *
     * @return the value as it was sent
     */
    public short orderPlacementRaw() {
        return (short) (buffer.getByte(offset + ORDER_PLACEMENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestId=").append(requestId());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", clientDataId=").append(clientDataId());
        builder.append(", orderId=").append(orderId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OrderPlacement orderPlacement = orderPlacement();
        if (orderPlacement == null) {
            builder.append(", orderPlacement=").append(orderPlacementRaw());
        }
        else {
            builder.append(", orderPlacement=").append(orderPlacement.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
