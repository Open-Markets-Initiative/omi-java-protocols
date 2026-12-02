package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.enums.PassiveOnlyOrder;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.enums.Side;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.TextView;

/**
 * Represents the OrderCancelReplaceRequestMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the client to cancel or replace a live order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelReplaceRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Replace Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 112;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #originalClientOrderId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 40;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 52;

    /**
     * Where {@link #groupId()} starts, from the message's start.
     */
    public static final int GROUP_ID_OFFSET = 56;

    /**
     * Where {@link #expireDateTime()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_TIME_OFFSET = 58;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 62;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 66;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 70;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 78;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 89;

    /**
     * Where {@link #stopPrice()} starts, from the message's start.
     */
    public static final int STOP_PRICE_OFFSET = 90;

    /**
     * The decimal places of {@link #stopPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PRICE_DECIMALS = 8;

    /**
     * Where {@link #passiveOnlyOrder()} starts, from the message's start.
     */
    public static final int PASSIVE_ONLY_ORDER_OFFSET = 98;

    /**
     * Where {@link #offsetField()} starts, from the message's start.
     */
    public static final int OFFSET_OFFSET = 99;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 108;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView originalClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelReplaceRequestMessage() {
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
     * Client specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Client Order ID of the order being amended.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalClientOrderId() {
        return originalClientOrderIdView.wrap(buffer, offset + ORIGINAL_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order assigned by the matching system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Identifier of the instrument for which the order is submitted.
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Specified by the user as order submission.
     *
     * @return the value
     */
    public short groupId() {
        return (short) (buffer.getByte(offset + GROUP_ID_OFFSET) & 0xFF);
    }

    /**
     * This field will indicate the date or the time the order expires on.
     *
     * @return the value
     */
    public long expireDateTime() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order quantity.
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Maximum quantity that may be displayed.
     *
     * @return the value
     */
    public int displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Limit Price.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * Optional reference of the investor the order is submitted for
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Stop price.
     *
     * @return the raw integer, the value times ten to the power of STOP_PRICE_DECIMALS
     */
    public long stopPrice() {
        return Codec.getLongLE(buffer, offset + STOP_PRICE_OFFSET);
    }

    /**
     * Order level parameter to allow clients to specify that they would like their order to rest prior to execution, with flexibility for visible orders to rest at a specified price level on the book.
     *
     * @return the value, or null when the protocol declares none for {@link #passiveOnlyOrderRaw()}
     */
    public PassiveOnlyOrder passiveOnlyOrder() {
        return PassiveOnlyOrder.get(passiveOnlyOrderRaw());
    }

    /**
     * Order level parameter to allow clients to specify that they would like their order to rest prior to execution, with flexibility for visible orders to rest at a specified price level on the book.
     *
     * @return the value as it was sent
     */
    public short passiveOnlyOrderRaw() {
        return (short) (buffer.getByte(offset + PASSIVE_ONLY_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Offset to the Dynamic Reference Price (in basis points) for ATC TIF orders.
     *
     * @return the value
     */
    public int offsetField() {
        return Codec.getIntLE(buffer, offset + OFFSET_OFFSET);
    }

    /**
     * Minimum Execution Size (MES) of an order.
     *
     * @return the value
     */
    public int minimumQuantity() {
        return Codec.getIntLE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", originalClientOrderId=").append(originalClientOrderId());
        builder.append(", orderId=").append(orderId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", groupId=").append(groupId());
        builder.append(", expireDateTime=").append(expireDateTime());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", limitPrice=").append(limitPrice());
        builder.append(", account=").append(account());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", stopPrice=").append(stopPrice());
        PassiveOnlyOrder passiveOnlyOrder = passiveOnlyOrder();
        if (passiveOnlyOrder == null) {
            builder.append(", passiveOnlyOrder=").append(passiveOnlyOrderRaw());
        }
        else {
            builder.append(", passiveOnlyOrder=").append(passiveOnlyOrder.name());
        }
        builder.append(", offsetField=").append(offsetField());
        builder.append(", minimumQuantity=").append(minimumQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
