package omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.messages.application;

import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.enums.TradeCondition;
import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.types.Codec;
import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.types.Flyweight;
import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.types.Message;
import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.types.TextView;

/**
 * Represents the TradeMessage message from the MulticastTrades protocol.
 *
 * <p>
 * Sends the trade price, trade quantity, execution id, and trade condition of a trade as well as the cumulative volume for the trading session. A Trade message will be sent for each execution, but not every Trade message indicates a trade. Trade Condition = X (Trade Break) is sent whenever an execution is broken.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 22;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 34;

    /**
     * Where {@link #buyBrokerNumber()} starts, from the message's start.
     */
    public static final int BUY_BROKER_NUMBER_OFFSET = 42;

    /**
     * Where {@link #sellBrokerNumber()} starts, from the message's start.
     */
    public static final int SELL_BROKER_NUMBER_OFFSET = 44;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 46;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 50;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 51;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Incremental number of shares executed or reported (see Trade Condition).
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the trade.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * MATCHNow generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break message (Trade Condition 'X').
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Broker number of the buyer of the trade (or 1 for anonymous).
     *
     * @return the value
     */
    public int buyBrokerNumber() {
        return Codec.getShortLE(buffer, offset + BUY_BROKER_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Broker number of the seller of the trade (or 1 for anonymous).
     *
     * @return the value
     */
    public int sellBrokerNumber() {
        return Codec.getShortLE(buffer, offset + SELL_BROKER_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Total number of shares traded in this symbol during the current trading session (may decrease if the Trade Condition field indicates a trade break).
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getIntLE(buffer, offset + TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade condition code.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * Trade condition code.
     *
     * @return the value as it was sent
     */
    public char tradeConditionRaw() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Trade flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * 0 = Regular Trade, 1 = Conditional Trade.
     *
     * @return bit 0 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsConditional() {
        return (tradeFlags() & 1L) != 0L;
    }

    /**
     * 0 = Regular Trade, 1 = Odd Lot Trade.
     *
     * @return bit 1 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsOddLot() {
        return ((tradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved.
     *
     * @return bits 2 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsUnused() {
        return (int) ((tradeFlags() >>> 2) & 0x3FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", buyBrokerNumber=").append(buyBrokerNumber());
        builder.append(", sellBrokerNumber=").append(sellBrokerNumber());
        builder.append(", totalVolume=").append(totalVolume());
        TradeCondition tradeCondition = tradeCondition();
        if (tradeCondition == null) {
            builder.append(", tradeCondition=").append(tradeConditionRaw());
        }
        else {
            builder.append(", tradeCondition=").append(tradeCondition.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
