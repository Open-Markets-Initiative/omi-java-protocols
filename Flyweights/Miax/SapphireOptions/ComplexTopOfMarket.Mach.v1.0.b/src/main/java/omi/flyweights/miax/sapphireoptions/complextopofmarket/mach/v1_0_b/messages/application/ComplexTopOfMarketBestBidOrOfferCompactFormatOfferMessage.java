package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums.Condition;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Message;

/**
 * Represents the ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate each side of the Sapphire Complex Top of Market for strategies with low Net Price and small aggregate Sapphire Best Bid or Offer (SBBO) size. Sapphire Complex Top of Market on Offer side.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Top Of Market Best Bid Or Offer Compact Format Offer Message";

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
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #sizeShort()} starts, from the message's start.
     */
    public static final int SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #priorityCustomerSizeShort()} starts, from the message's start.
     */
    public static final int PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET = 12;

    /**
     * Where {@link #condition()} starts, from the message's start.
     */
    public static final int CONDITION_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage() {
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
     * Time at which this product is added/updated on Sapphire system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire Strategy ID is assigned per trading day and is valid only for that day.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire Best price at the time stated in Timestamp and side specified in Message Type. The net limit price for the strategy.
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public short priceShort() {
        return Codec.getShortLE(buffer, offset + PRICE_SHORT_OFFSET);
    }

    /**
     * Aggregate size at Sapphire Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public int sizeShort() {
        return Codec.getShortLE(buffer, offset + SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Priority Customer contracts at Sapphire Best Price for the Complex Strategy
     *
     * @return the value
     */
    public int priorityCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value, or null when the protocol declares none for {@link #conditionRaw()}
     */
    public Condition condition() {
        return Condition.get(conditionRaw());
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value as it was sent
     */
    public char conditionRaw() {
        return (char) (buffer.getByte(offset + CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", priceShort=").append(priceShort());
        builder.append(", sizeShort=").append(sizeShort());
        builder.append(", priorityCustomerSizeShort=").append(priorityCustomerSizeShort());
        Condition condition = condition();
        if (condition == null) {
            builder.append(", condition=").append(conditionRaw());
        }
        else {
            builder.append(", condition=").append(condition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
