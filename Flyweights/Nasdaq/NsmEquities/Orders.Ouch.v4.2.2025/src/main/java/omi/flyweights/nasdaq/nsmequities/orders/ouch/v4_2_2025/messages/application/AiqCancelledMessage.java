package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.messages.application;

import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums.CancelOrderReason;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums.LiquidityFlag;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Codec;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Message;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.TextView;

/**
 * Represents the AiqCancelledMessage message from the Orders protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AiqCancelledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Aiq Cancelled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #decrementShares()} starts, from the message's start.
     */
    public static final int DECREMENT_SHARES_OFFSET = 22;

    /**
     * Where {@link #cancelOrderReason()} starts, from the message's start.
     */
    public static final int CANCEL_ORDER_REASON_OFFSET = 26;

    /**
     * Where {@link #quantityPreventedFromTrading()} starts, from the message's start.
     */
    public static final int QUANTITY_PREVENTED_FROM_TRADING_OFFSET = 27;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 31;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 35;

    /**
     * Where {@link #aiqStrategy()} starts, from the message's start.
     */
    public static final int AIQ_STRATEGY_OFFSET = 36;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AiqCancelledMessage() {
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
     * Timestamp – reflected as the number of nanoseconds past midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * As described above in Data Types. You can put any information you like. Token must be day- unique for each OUCH account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * The number of shares just decremented from the order. This number is incremental, not cumulative.
     *
     * @return the value
     */
    public long decrementShares() {
        return Codec.getIntBE(buffer, offset + DECREMENT_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reason the order was reduced or canceled. See currently supported Cancel Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOrderReasonRaw()}
     */
    public CancelOrderReason cancelOrderReason() {
        return CancelOrderReason.get(cancelOrderReasonRaw());
    }

    /**
     * Reason the order was reduced or canceled. See currently supported Cancel Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
     *
     * @return the value as it was sent
     */
    public char cancelOrderReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_ORDER_REASON_OFFSET) & 0xFF);
    }

    /**
     * Shares that would have executed if the trade would have occurred. Depending on AIQ type and the sizes of orders in question the value for this field could either be the same or different than the Decrement Shares field. For “Decrement both” they are always the same. For “Cancel oldest” they will be different if the incoming order is smaller than the resting order.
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
     * Liquidity flag the order would have received
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityFlagRaw()}
     */
    public LiquidityFlag liquidityFlag() {
        return LiquidityFlag.get(liquidityFlagRaw());
    }

    /**
     * Liquidity flag the order would have received
     *
     * @return the value as it was sent
     */
    public char liquidityFlagRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * AIQ strategy used on the cancelled order
     *
     * @return the character
     */
    public char aiqStrategy() {
        return (char) (buffer.getByte(offset + AIQ_STRATEGY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", decrementShares=").append(decrementShares());
        CancelOrderReason cancelOrderReason = cancelOrderReason();
        if (cancelOrderReason == null) {
            builder.append(", cancelOrderReason=").append(cancelOrderReasonRaw());
        }
        else {
            builder.append(", cancelOrderReason=").append(cancelOrderReason.name());
        }
        builder.append(", quantityPreventedFromTrading=").append(quantityPreventedFromTrading());
        builder.append(", executionPrice=").append(executionPrice());
        LiquidityFlag liquidityFlag = liquidityFlag();
        if (liquidityFlag == null) {
            builder.append(", liquidityFlag=").append(liquidityFlagRaw());
        }
        else {
            builder.append(", liquidityFlag=").append(liquidityFlag.name());
        }
        builder.append(", aiqStrategy=").append(aiqStrategy());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
