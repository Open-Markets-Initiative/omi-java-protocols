package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Message;

/**
 * Represents the OrderExecutionMessage message from the MarketData protocol.
 *
 * <p>
 * OrderExecutionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 20;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #executedContracts()} starts, from the message's start.
     */
    public static final int EXECUTED_CONTRACTS_OFFSET = 36;

    /**
     * Where {@link #remainingContracts()} starts, from the message's start.
     */
    public static final int REMAINING_CONTRACTS_OFFSET = 40;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * orderId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * tradeId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * executedContracts
     *
     * @return the value
     */
    public long executedContracts() {
        return Codec.getIntLE(buffer, offset + EXECUTED_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * remainingContracts
     *
     * @return the value
     */
    public long remainingContracts() {
        return Codec.getIntLE(buffer, offset + REMAINING_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradeCondition
     *
     * @return the character
     */
    public char tradeCondition() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", price=").append(price());
        builder.append(", executedContracts=").append(executedContracts());
        builder.append(", remainingContracts=").append(remainingContracts());
        builder.append(", tradeCondition=").append(tradeCondition());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
