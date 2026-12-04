package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.messages.application;

import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.enums.TopOfMarketQuoteCondition;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.types.Codec;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.types.Flyweight;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.types.Message;

/**
 * Represents the ComplexTopOfMarketOfferWideMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate MIAX Complex Top of Market for strategies with high net price or large aggregate MIAX Best Bid or Offer (MBBO) size.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexTopOfMarketOfferWideMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Top Of Market Offer Wide Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 16;

    /**
     * Where {@link #priorityCustomerSize()} starts, from the message's start.
     */
    public static final int PRIORITY_CUSTOMER_SIZE_OFFSET = 20;

    /**
     * Where {@link #topOfMarketQuoteCondition()} starts, from the message's start.
     */
    public static final int TOP_OF_MARKET_QUOTE_CONDITION_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexTopOfMarketOfferWideMessage() {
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
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX Strategy ID is assigned per trading day and is valid only for that day.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX Best price at the time stated in Timestamp and side specified in Message Type.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Aggregate size at MIAX Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at MIAX Best Price for the Complex Strategy
     *
     * @return the value
     */
    public long priorityCustomerSize() {
        return Codec.getIntLE(buffer, offset + PRIORITY_CUSTOMER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value, or null when the protocol declares none for {@link #topOfMarketQuoteConditionRaw()}
     */
    public TopOfMarketQuoteCondition topOfMarketQuoteCondition() {
        return TopOfMarketQuoteCondition.get(topOfMarketQuoteConditionRaw());
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value as it was sent
     */
    public char topOfMarketQuoteConditionRaw() {
        return (char) (buffer.getByte(offset + TOP_OF_MARKET_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        builder.append(", priorityCustomerSize=").append(priorityCustomerSize());
        TopOfMarketQuoteCondition topOfMarketQuoteCondition = topOfMarketQuoteCondition();
        if (topOfMarketQuoteCondition == null) {
            builder.append(", topOfMarketQuoteCondition=").append(topOfMarketQuoteConditionRaw());
        }
        else {
            builder.append(", topOfMarketQuoteCondition=").append(topOfMarketQuoteCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
