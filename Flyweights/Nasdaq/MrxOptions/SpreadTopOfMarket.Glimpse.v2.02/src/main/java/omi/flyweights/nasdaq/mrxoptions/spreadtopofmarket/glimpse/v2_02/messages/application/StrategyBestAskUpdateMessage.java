package omi.flyweights.nasdaq.mrxoptions.spreadtopofmarket.glimpse.v2_02.messages.application;

import omi.flyweights.nasdaq.mrxoptions.spreadtopofmarket.glimpse.v2_02.enums.QuoteCondition;
import omi.flyweights.nasdaq.mrxoptions.spreadtopofmarket.glimpse.v2_02.types.Codec;
import omi.flyweights.nasdaq.mrxoptions.spreadtopofmarket.glimpse.v2_02.types.Flyweight;
import omi.flyweights.nasdaq.mrxoptions.spreadtopofmarket.glimpse.v2_02.types.Message;

/**
 * Represents the StrategyBestAskUpdateMessage message from the SpreadTopOfMarket protocol.
 *
 * <p>
 * Whenever the best ask position changes but not the other side, the options system will send its best ask update via this feed for the affected strategy.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyBestAskUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Best Ask Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 10;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 14;

    /**
     * Where {@link #marketSize()} starts, from the message's start.
     */
    public static final int MARKET_SIZE_OFFSET = 15;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 23;

    /**
     * Where {@link #custSize()} starts, from the message's start.
     */
    public static final int CUST_SIZE_OFFSET = 27;

    /**
     * Where {@link #proCustSize()} starts, from the message's start.
     */
    public static final int PRO_CUST_SIZE_OFFSET = 31;

    /**
     * Where {@link #dnttSize()} starts, from the message's start.
     */
    public static final int DNTT_SIZE_OFFSET = 35;

    /**
     * Where {@link #dnttMarketSize()} starts, from the message's start.
     */
    public static final int DNTT_MARKET_SIZE_OFFSET = 39;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyBestAskUpdateMessage() {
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
     * Internal system tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Option ID assigned daily. Valid for trading day
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote Condition
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Quote Condition
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * The aggregate market size on Bid side.
     *
     * @return the value
     */
    public long marketSize() {
        return Codec.getIntBE(buffer, offset + MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best bid price in fixed point format with 6 whole number places followed by 4 decimal digits
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Aggregated number of contracts on the bid side being displayed in the options market at the current time. Does not include the market size.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntBE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer quantity on the bid side.
     *
     * @return the value
     */
    public long custSize() {
        return Codec.getIntBE(buffer, offset + CUST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer professional quantity on the bid side.
     *
     * @return the value
     */
    public long proCustSize() {
        return Codec.getIntBE(buffer, offset + PRO_CUST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregated DNTT (Do Not Trade Through) Limit Size
     *
     * @return the value
     */
    public long dnttSize() {
        return Codec.getIntBE(buffer, offset + DNTT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregated DNTT (Do Not Trade Through) Market Size on Bid Size.
     *
     * @return the value
     */
    public long dnttMarketSize() {
        return Codec.getIntBE(buffer, offset + DNTT_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", strategyId=").append(strategyId());
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", marketSize=").append(marketSize());
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        builder.append(", custSize=").append(custSize());
        builder.append(", proCustSize=").append(proCustSize());
        builder.append(", dnttSize=").append(dnttSize());
        builder.append(", dnttMarketSize=").append(dnttMarketSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
