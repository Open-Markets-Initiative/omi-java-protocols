package omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.messages.application;

import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.LiquidityIndicator;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.OrderCanceledReason;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Message;

/**
 * Represents the OrderAiqCanceledMessage message from the Pts protocol.
 *
 * <p>
 * An Order AIQ Canceled Message denotes that an order has been canceled by Japannext PTS to prevent a self-trade
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAiqCanceledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Aiq Canceled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #decrementQuantity()} starts, from the message's start.
     */
    public static final int DECREMENT_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #orderCanceledReason()} starts, from the message's start.
     */
    public static final int ORDER_CANCELED_REASON_OFFSET = 16;

    /**
     * Where {@link #quantityPreventedFromTrading()} starts, from the message's start.
     */
    public static final int QUANTITY_PREVENTED_FROM_TRADING_OFFSET = 17;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 1;

    /**
     * Where {@link #liquidityIndicator()} starts, from the message's start.
     */
    public static final int LIQUIDITY_INDICATOR_OFFSET = 25;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAiqCanceledMessage() {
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
     * Number of nanoseconds past midnight of the current calendar date
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Must be unique per Ouch account within a trading day and increase on each subsequent transaction
     *
     * @return the value
     */
    public long orderToken() {
        return Codec.getIntBE(buffer, offset + ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares decremented from order
     *
     * @return the value
     */
    public long decrementQuantity() {
        return Codec.getIntBE(buffer, offset + DECREMENT_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reason order was reduced or canceled
     *
     * @return the value, or null when the protocol declares none for {@link #orderCanceledReasonRaw()}
     */
    public OrderCanceledReason orderCanceledReason() {
        return OrderCanceledReason.get(orderCanceledReasonRaw());
    }

    /**
     * Reason order was reduced or canceled
     *
     * @return the value as it was sent
     */
    public char orderCanceledReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_CANCELED_REASON_OFFSET) & 0xFF);
    }

    /**
     * Number of shares that would have executed if the trade had occurred
     *
     * @return the value
     */
    public long quantityPreventedFromTrading() {
        return Codec.getIntBE(buffer, offset + QUANTITY_PREVENTED_FROM_TRADING_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which the trade would have occurred
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies whether this would-be trade was a result of a liquidity provider providing or liquidity taker taking the liquidity
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityIndicatorRaw()}
     */
    public LiquidityIndicator liquidityIndicator() {
        return LiquidityIndicator.get(liquidityIndicatorRaw());
    }

    /**
     * Identifies whether this would-be trade was a result of a liquidity provider providing or liquidity taker taking the liquidity
     *
     * @return the value as it was sent
     */
    public char liquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", decrementQuantity=").append(decrementQuantity());
        OrderCanceledReason orderCanceledReason = orderCanceledReason();
        if (orderCanceledReason == null) {
            builder.append(", orderCanceledReason=").append(orderCanceledReasonRaw());
        }
        else {
            builder.append(", orderCanceledReason=").append(orderCanceledReason.name());
        }
        builder.append(", quantityPreventedFromTrading=").append(quantityPreventedFromTrading());
        builder.append(", executionPrice=").append(executionPrice());
        LiquidityIndicator liquidityIndicator = liquidityIndicator();
        if (liquidityIndicator == null) {
            builder.append(", liquidityIndicator=").append(liquidityIndicatorRaw());
        }
        else {
            builder.append(", liquidityIndicator=").append(liquidityIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
