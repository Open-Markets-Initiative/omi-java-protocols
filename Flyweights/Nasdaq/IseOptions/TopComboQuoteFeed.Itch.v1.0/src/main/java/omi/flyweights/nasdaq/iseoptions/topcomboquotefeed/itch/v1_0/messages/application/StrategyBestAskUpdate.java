package omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application;

import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.enums.QuoteCondition;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Codec;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Message;

/**
 * Represents the StrategyBestAskUpdate message from the TopComboQuoteFeed protocol.
 *
 * <p>
 * The options system will continuously calculate its best offer position for active strategies on the options market during the trading day. Whenever the best ask position changes on one side but not the other side, the options system will send its best ask update via this feed for the affected security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyBestAskUpdate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Best Ask Update";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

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
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 11;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 15;

    /**
     * Where {@link #custSize()} starts, from the message's start.
     */
    public static final int CUST_SIZE_OFFSET = 19;

    /**
     * Where {@link #proCustSize()} starts, from the message's start.
     */
    public static final int PRO_CUST_SIZE_OFFSET = 23;

    /**
     * Where {@link #nttSize()} starts, from the message's start.
     */
    public static final int NTT_SIZE_OFFSET = 27;

    /**
     * Where {@link #marketSize()} starts, from the message's start.
     */
    public static final int MARKET_SIZE_OFFSET = 31;

    /**
     * Where {@link #nttMarketSize()} starts, from the message's start.
     */
    public static final int NTT_MARKET_SIZE_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyBestAskUpdate() {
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
     * Best bid or ask price in fixed point format with 6 whole number places followed by 4 decimal digits, the side determined by Message Type.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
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
     * Customer Quantity on the bid or ask side.
     *
     * @return the value
     */
    public long custSize() {
        return Codec.getIntBE(buffer, offset + CUST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer professional quantity on the bid or ask side.
     *
     * @return the value
     */
    public long proCustSize() {
        return Codec.getIntBE(buffer, offset + PRO_CUST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit size that can’t be traded through
     *
     * @return the value
     */
    public long nttSize() {
        return Codec.getIntBE(buffer, offset + NTT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregate market size.
     *
     * @return the value
     */
    public long marketSize() {
        return Codec.getIntBE(buffer, offset + MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregated NTT Market Size.
     *
     * @return the value
     */
    public long nttMarketSize() {
        return Codec.getIntBE(buffer, offset + NTT_MARKET_SIZE_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        builder.append(", custSize=").append(custSize());
        builder.append(", proCustSize=").append(proCustSize());
        builder.append(", nttSize=").append(nttSize());
        builder.append(", marketSize=").append(marketSize());
        builder.append(", nttMarketSize=").append(nttMarketSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
