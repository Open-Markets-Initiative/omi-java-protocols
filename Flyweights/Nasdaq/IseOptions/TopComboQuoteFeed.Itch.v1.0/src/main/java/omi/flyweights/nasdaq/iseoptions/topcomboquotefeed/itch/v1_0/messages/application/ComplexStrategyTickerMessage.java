package omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application;

import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Codec;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Message;

/**
 * Represents the ComplexStrategyTickerMessage message from the TopComboQuoteFeed protocol.
 *
 * <p>
 * The ticker message is used to send real time trade information
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexStrategyTickerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Strategy Ticker Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 6;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 8;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 18;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 22;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 26;

    /**
     * The decimal places of {@link #high()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_DECIMALS = 8;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 34;

    /**
     * The decimal places of {@link #low()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_DECIMALS = 8;

    /**
     * Where {@link #first()} starts, from the message's start.
     */
    public static final int FIRST_OFFSET = 42;

    /**
     * The decimal places of {@link #first()}: its raw integer is the value times ten to this power.
     */
    public static final int FIRST_DECIMALS = 8;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 50;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexStrategyTickerMessage() {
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
     * The time, expressed as the number of nanoseconds after midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsignedBE(buffer, offset + TIMESTAMP_OFFSET, 6);
    }

    /**
     * ISE’s Strategy ID assigned daily, valid while there are any open complex orders for the day
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Most recent price.
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Aggregated number of contracts on the bid or ask side being displayed in the options market at the current time.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntBE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total traded quantity.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * High price for the day.
     *
     * @return the raw integer, the value times ten to the power of HIGH_DECIMALS
     */
    public long high() {
        return Codec.getLongBE(buffer, offset + HIGH_OFFSET);
    }

    /**
     * Low price for the day.
     *
     * @return the raw integer, the value times ten to the power of LOW_DECIMALS
     */
    public long low() {
        return Codec.getLongBE(buffer, offset + LOW_OFFSET);
    }

    /**
     * Opening price for the day
     *
     * @return the raw integer, the value times ten to the power of FIRST_DECIMALS
     */
    public long first() {
        return Codec.getLongBE(buffer, offset + FIRST_OFFSET);
    }

    /**
     * Same value as the Trade Condition sent to OPRA for this trade. To obtain a list of Trade Conditions, refer to the NOTES below.
     *
     * @return the character
     */
    public char tradeCondition() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", size=").append(size());
        builder.append(", volume=").append(volume());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", first=").append(first());
        builder.append(", tradeCondition=").append(tradeCondition());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
