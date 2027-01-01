package omi.flyweights.miax.emeraldoptions.complextopofmarket.mach.v1_0_a.messages.application;

import omi.flyweights.miax.emeraldoptions.complextopofmarket.mach.v1_0_a.enums.TradeCondition;
import omi.flyweights.miax.emeraldoptions.complextopofmarket.mach.v1_0_a.types.Codec;
import omi.flyweights.miax.emeraldoptions.complextopofmarket.mach.v1_0_a.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.complextopofmarket.mach.v1_0_a.types.Message;

/**
 * Represents the StrategyLastSaleMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate Trades that are resulting from executions on Emerald during the current trading session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyLastSaleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Last Sale Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 4;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 8;

    /**
     * Where {@link #netPrice()} starts, from the message's start.
     */
    public static final int NET_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #netPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_PRICE_DECIMALS = 4;

    /**
     * Where {@link #sizeLong()} starts, from the message's start.
     */
    public static final int SIZE_LONG_OFFSET = 20;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyLastSaleMessage() {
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
     * Time at which this product is added/updated on Emerald system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald Strategy ID is assigned per trading day and is valid only for that day.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique Complex Trade ID assigned to every trade.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The net transaction price of the complex package.
     *
     * @return the raw integer, the value times ten to the power of NET_PRICE_DECIMALS
     */
    public long netPrice() {
        return Codec.getLongLE(buffer, offset + NET_PRICE_OFFSET);
    }

    /**
     * Aggregate size at Emerald Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long sizeLong() {
        return Codec.getIntLE(buffer, offset + SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Condition Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * Trade Condition Type
     *
     * @return the value as it was sent
     */
    public char tradeConditionRaw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", netPrice=").append(netPrice());
        builder.append(", sizeLong=").append(sizeLong());
        TradeCondition tradeCondition = tradeCondition();
        if (tradeCondition == null) {
            builder.append(", tradeCondition=").append(tradeConditionRaw());
        }
        else {
            builder.append(", tradeCondition=").append(tradeCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
