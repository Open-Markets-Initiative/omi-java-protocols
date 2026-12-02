package omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application;

import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.enums.QuoteCondition;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Codec;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Message;

/**
 * Represents the StrategyBestBidAndAskUpdate message from the TopComboQuoteFeed protocol.
 *
 * <p>
 * The options system uses this administrative message to indicate when an strategy has completed the opening process and is now available for auto execution or when the option has closed and is no longer available for auto execution.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyBestBidAndAskUpdate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Best Bid And Ask Update";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 6;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 10;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 11;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 15;

    /**
     * Where {@link #bidCustSize()} starts, from the message's start.
     */
    public static final int BID_CUST_SIZE_OFFSET = 19;

    /**
     * Where {@link #bidProCustSize()} starts, from the message's start.
     */
    public static final int BID_PRO_CUST_SIZE_OFFSET = 23;

    /**
     * Where {@link #bidNttSize()} starts, from the message's start.
     */
    public static final int BID_NTT_SIZE_OFFSET = 27;

    /**
     * Where {@link #bidMarketSize()} starts, from the message's start.
     */
    public static final int BID_MARKET_SIZE_OFFSET = 31;

    /**
     * Where {@link #bidNttMarketSize()} starts, from the message's start.
     */
    public static final int BID_NTT_MARKET_SIZE_OFFSET = 35;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 39;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 43;

    /**
     * Where {@link #askCustSize()} starts, from the message's start.
     */
    public static final int ASK_CUST_SIZE_OFFSET = 47;

    /**
     * Where {@link #askProCustSize()} starts, from the message's start.
     */
    public static final int ASK_PRO_CUST_SIZE_OFFSET = 51;

    /**
     * Where {@link #askNttSize()} starts, from the message's start.
     */
    public static final int ASK_NTT_SIZE_OFFSET = 55;

    /**
     * Where {@link #askMarketSize()} starts, from the message's start.
     */
    public static final int ASK_MARKET_SIZE_OFFSET = 59;

    /**
     * Where {@link #askNttMarketSize()} starts, from the message's start.
     */
    public static final int ASK_NTT_MARKET_SIZE_OFFSET = 63;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyBestBidAndAskUpdate() {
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
     * &lt;space&gt; = regular quote/autox eligible “X” = Pre-Open/Halted
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * &lt;space&gt; = regular quote/autox eligible “X” = Pre-Open/Halted
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Best bid price in fixed point format with 6 whole number places followed by 4 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public int bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Aggregated number of contracts on the bid side being displayed in the options market at the current time.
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
     * Limit Bid size that can’t be traded through.
     *
     * @return the value
     */
    public long bidNttSize() {
        return Codec.getIntBE(buffer, offset + BID_NTT_SIZE_OFFSET) & 0xFFFFFFFFL;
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
     * The aggregated NTT Market Size on Bid Size.
     *
     * @return the value
     */
    public long bidNttMarketSize() {
        return Codec.getIntBE(buffer, offset + BID_NTT_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best ask price in fixed point format with 6 whole number places followed by 4 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public int askPrice() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Aggregated number of contracts on the ask side being displayed in the options market at the current time.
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
     * Limit Ask size that can’t be traded through.
     *
     * @return the value
     */
    public long askNttSize() {
        return Codec.getIntBE(buffer, offset + ASK_NTT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate market quantity on Ask side.
     *
     * @return the value
     */
    public long askMarketSize() {
        return Codec.getIntBE(buffer, offset + ASK_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregated NTT Market Size on Ask Size.
     *
     * @return the value
     */
    public long askNttMarketSize() {
        return Codec.getIntBE(buffer, offset + ASK_NTT_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", strategyId=").append(strategyId());
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", bidCustSize=").append(bidCustSize());
        builder.append(", bidProCustSize=").append(bidProCustSize());
        builder.append(", bidNttSize=").append(bidNttSize());
        builder.append(", bidMarketSize=").append(bidMarketSize());
        builder.append(", bidNttMarketSize=").append(bidNttMarketSize());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askSize=").append(askSize());
        builder.append(", askCustSize=").append(askCustSize());
        builder.append(", askProCustSize=").append(askProCustSize());
        builder.append(", askNttSize=").append(askNttSize());
        builder.append(", askMarketSize=").append(askMarketSize());
        builder.append(", askNttMarketSize=").append(askNttMarketSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
