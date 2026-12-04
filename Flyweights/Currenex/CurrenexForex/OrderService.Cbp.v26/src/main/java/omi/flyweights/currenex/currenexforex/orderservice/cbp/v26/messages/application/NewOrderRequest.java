package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.ExpireType;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.OrderType;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.Side;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;

/**
 * Represents the NewOrderRequest message from the OrderService protocol.
 *
 * <p>
 * Submit a new order request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #clOrderId()} starts, from the message's start.
     */
    public static final int CL_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 4;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 5;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 7;

    /**
     * Where {@link #orderAmt()} starts, from the message's start.
     */
    public static final int ORDER_AMT_OFFSET = 8;

    /**
     * The decimal places of {@link #orderAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_AMT_DECIMALS = 2;

    /**
     * Where {@link #minAmt()} starts, from the message's start.
     */
    public static final int MIN_AMT_OFFSET = 16;

    /**
     * The decimal places of {@link #minAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_AMT_DECIMALS = 2;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #showAmt()} starts, from the message's start.
     */
    public static final int SHOW_AMT_OFFSET = 28;

    /**
     * The decimal places of {@link #showAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int SHOW_AMT_DECIMALS = 2;

    /**
     * Where {@link #expireType()} starts, from the message's start.
     */
    public static final int EXPIRE_TYPE_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderRequest() {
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
     * Client order ID
     *
     * @return the value
     */
    public int clOrderId() {
        return Codec.getIntBE(buffer, offset + CL_ORDER_ID_OFFSET);
    }

    /**
     * Order Type
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Order Type
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Numeric instrument identifier
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * B=Buy,S=Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B=Buy,S=Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order amount (scaled)
     *
     * @return the raw integer, the value times ten to the power of ORDER_AMT_DECIMALS
     */
    public long orderAmt() {
        return Codec.getLongBE(buffer, offset + ORDER_AMT_OFFSET);
    }

    /**
     * Minimum fill amount
     *
     * @return the raw integer, the value times ten to the power of MIN_AMT_DECIMALS
     */
    public long minAmt() {
        return Codec.getLongBE(buffer, offset + MIN_AMT_OFFSET);
    }

    /**
     * Limit price (scaled)
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Displayed iceberg amount
     *
     * @return the raw integer, the value times ten to the power of SHOW_AMT_DECIMALS
     */
    public long showAmt() {
        return Codec.getLongBE(buffer, offset + SHOW_AMT_OFFSET);
    }

    /**
     * Expire Type
     *
     * @return the value, or null when the protocol declares none for {@link #expireTypeRaw()}
     */
    public ExpireType expireType() {
        return ExpireType.get(expireTypeRaw());
    }

    /**
     * Expire Type
     *
     * @return the value as it was sent
     */
    public char expireTypeRaw() {
        return (char) (buffer.getByte(offset + EXPIRE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrderId=").append(clOrderId());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", instrumentIndex=").append(instrumentIndex());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderAmt=").append(orderAmt());
        builder.append(", minAmt=").append(minAmt());
        builder.append(", price=").append(price());
        builder.append(", showAmt=").append(showAmt());
        ExpireType expireType = expireType();
        if (expireType == null) {
            builder.append(", expireType=").append(expireTypeRaw());
        }
        else {
            builder.append(", expireType=").append(expireType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
