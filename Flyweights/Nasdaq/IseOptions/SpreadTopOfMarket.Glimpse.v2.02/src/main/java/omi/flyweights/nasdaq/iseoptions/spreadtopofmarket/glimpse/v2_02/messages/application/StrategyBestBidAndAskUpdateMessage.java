package omi.flyweights.nasdaq.iseoptions.spreadtopofmarket.glimpse.v2_02.messages.application;

import omi.flyweights.nasdaq.iseoptions.spreadtopofmarket.glimpse.v2_02.enums.QuoteCondition;
import omi.flyweights.nasdaq.iseoptions.spreadtopofmarket.glimpse.v2_02.types.Codec;
import omi.flyweights.nasdaq.iseoptions.spreadtopofmarket.glimpse.v2_02.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.spreadtopofmarket.glimpse.v2_02.types.Message;

/**
 * Represents the StrategyBestBidAndAskUpdateMessage message from the SpreadTopOfMarket protocol.
 *
 * <p>
 * Whenever the best bid and ask position changes on both sides, the options system will send its best bid and ask update via the data feed for the affected strategy.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyBestBidAndAskUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Best Bid And Ask Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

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
     * Where {@link #bidMarketSize()} starts, from the message's start.
     */
    public static final int BID_MARKET_SIZE_OFFSET = 15;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 23;

    /**
     * Where {@link #bidCustSize()} starts, from the message's start.
     */
    public static final int BID_CUST_SIZE_OFFSET = 27;

    /**
     * Where {@link #bidProCustSize()} starts, from the message's start.
     */
    public static final int BID_PRO_CUST_SIZE_OFFSET = 31;

    /**
     * Where {@link #bidDnttSize()} starts, from the message's start.
     */
    public static final int BID_DNTT_SIZE_OFFSET = 35;

    /**
     * Where {@link #bidDnttMarketSize()} starts, from the message's start.
     */
    public static final int BID_DNTT_MARKET_SIZE_OFFSET = 39;

    /**
     * Where {@link #askMarketSize()} starts, from the message's start.
     */
    public static final int ASK_MARKET_SIZE_OFFSET = 43;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 47;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 51;

    /**
     * Where {@link #askCustSize()} starts, from the message's start.
     */
    public static final int ASK_CUST_SIZE_OFFSET = 55;

    /**
     * Where {@link #askProCustSize()} starts, from the message's start.
     */
    public static final int ASK_PRO_CUST_SIZE_OFFSET = 59;

    /**
     * Where {@link #askDnttSize()} starts, from the message's start.
     */
    public static final int ASK_DNTT_SIZE_OFFSET = 63;

    /**
     * Where {@link #askDnttMarketSize()} starts, from the message's start.
     */
    public static final int ASK_DNTT_MARKET_SIZE_OFFSET = 67;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyBestBidAndAskUpdateMessage() {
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
    public long bidMarketSize() {
        return Codec.getIntBE(buffer, offset + BID_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best bid price in fixed point format with 6 whole number places followed by 4 decimal digits
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public int bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Aggregated number of contracts on the bid side being displayed in the options market at the current time. Does not include the market size.
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer quantity on the bid side.
     *
     * @return the value
     */
    public long bidCustSize() {
        return Codec.getIntBE(buffer, offset + BID_CUST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer professional quantity on the bid side.
     *
     * @return the value
     */
    public long bidProCustSize() {
        return Codec.getIntBE(buffer, offset + BID_PRO_CUST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregated Bid DNTT (Do not Trade Through) Limit Size
     *
     * @return the value
     */
    public long bidDnttSize() {
        return Codec.getIntBE(buffer, offset + BID_DNTT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregated DNTT (Do Not Trade Through) Market Size on Bid Size.
     *
     * @return the value
     */
    public long bidDnttMarketSize() {
        return Codec.getIntBE(buffer, offset + BID_DNTT_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregate market size on Ask side.
     *
     * @return the value
     */
    public long askMarketSize() {
        return Codec.getIntBE(buffer, offset + ASK_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best ask price in fixed point format with 6 whole number places followed by 4 decimal digits
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public int askPrice() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Aggregated number of contracts on the ask side being displayed in the options market at the current time. Does not include the market size.
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer quantity on the ask side.
     *
     * @return the value
     */
    public long askCustSize() {
        return Codec.getIntBE(buffer, offset + ASK_CUST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer professional quantity on the ask side.
     *
     * @return the value
     */
    public long askProCustSize() {
        return Codec.getIntBE(buffer, offset + ASK_PRO_CUST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregated Ask DNTT (Do not Trade Through) Limit Size
     *
     * @return the value
     */
    public long askDnttSize() {
        return Codec.getIntBE(buffer, offset + ASK_DNTT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregated DNTT (Do Not Trade Through) Market Size on Ask Size.
     *
     * @return the value
     */
    public long askDnttMarketSize() {
        return Codec.getIntBE(buffer, offset + ASK_DNTT_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", bidMarketSize=").append(bidMarketSize());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", bidCustSize=").append(bidCustSize());
        builder.append(", bidProCustSize=").append(bidProCustSize());
        builder.append(", bidDnttSize=").append(bidDnttSize());
        builder.append(", bidDnttMarketSize=").append(bidDnttMarketSize());
        builder.append(", askMarketSize=").append(askMarketSize());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askSize=").append(askSize());
        builder.append(", askCustSize=").append(askCustSize());
        builder.append(", askProCustSize=").append(askProCustSize());
        builder.append(", askDnttSize=").append(askDnttSize());
        builder.append(", askDnttMarketSize=").append(askDnttMarketSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
