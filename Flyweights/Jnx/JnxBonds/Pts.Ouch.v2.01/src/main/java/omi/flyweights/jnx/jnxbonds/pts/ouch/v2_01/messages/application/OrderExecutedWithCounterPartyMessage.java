package omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.messages.application;

import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.enums.LiquidityIndicator;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.types.Codec;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.types.Flyweight;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.types.Message;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.types.TextView;

/**
 * Represents the OrderExecutedWithCounterPartyMessage message from the Pts protocol.
 *
 * <p>
 * An Order Executed with Counter Party Message denotes that all or part of an order has been executed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedWithCounterPartyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed With Counter Party Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 3;

    /**
     * Where {@link #liquidityIndicator()} starts, from the message's start.
     */
    public static final int LIQUIDITY_INDICATOR_OFFSET = 20;

    /**
     * Where {@link #counterParty()} starts, from the message's start.
     */
    public static final int COUNTER_PARTY_OFFSET = 21;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 33;

    private final TextView counterPartyView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedWithCounterPartyMessage() {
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
     * Incremental number of bonds executed
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yield at which the trade would have occurred
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public int executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET);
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

    /**
     * Trade counterparty identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterParty() {
        return counterPartyView.wrap(buffer, offset + COUNTER_PARTY_OFFSET);
    }

    /**
     * Reference number of the match unique within trading day
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", executionPrice=").append(executionPrice());
        LiquidityIndicator liquidityIndicator = liquidityIndicator();
        if (liquidityIndicator == null) {
            builder.append(", liquidityIndicator=").append(liquidityIndicatorRaw());
        }
        else {
            builder.append(", liquidityIndicator=").append(liquidityIndicator.name());
        }
        builder.append(", counterParty=").append(counterParty());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
