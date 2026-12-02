package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application;

import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.enums.TopOfMarketQuoteCondition;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Codec;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Flyweight;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Message;

/**
 * Represents the CompactComplexTopOfMarketBidMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate each side of the MIAX Complex Top of Market for options with low Net Price and small aggregate MIAX Best Bid or Offer (MBBO) size
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CompactComplexTopOfMarketBidMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Compact Complex Top Of Market Bid Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 4;

    /**
     * Where {@link #compactPrice()} starts, from the message's start.
     */
    public static final int COMPACT_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #compactPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COMPACT_PRICE_DECIMALS = 2;

    /**
     * Where {@link #compactSize()} starts, from the message's start.
     */
    public static final int COMPACT_SIZE_OFFSET = 10;

    /**
     * Where {@link #topOfMarketQuoteCondition()} starts, from the message's start.
     */
    public static final int TOP_OF_MARKET_QUOTE_CONDITION_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CompactComplexTopOfMarketBidMessage() {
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
     * @return the raw integer, the value times ten to the power of COMPACT_PRICE_DECIMALS
     */
    public short compactPrice() {
        return Codec.getShortLE(buffer, offset + COMPACT_PRICE_OFFSET);
    }

    /**
     * Aggregate size at MIAX Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public int compactSize() {
        return Codec.getShortLE(buffer, offset + COMPACT_SIZE_OFFSET) & 0xFFFF;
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
        builder.append(", compactPrice=").append(compactPrice());
        builder.append(", compactSize=").append(compactSize());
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
