package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums.BidCondition;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums.OfferCondition;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Message;

/**
 * Represents the ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate both sides of the Sapphire top of market for strategies (cSBBO) with net prices or aggregate sizes which cannot be specified in the compact format.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Double Sided Top Of Market Best Bid And Offer Wide Format Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 4;

    /**
     * Where {@link #bidPriceLong()} starts, from the message's start.
     */
    public static final int BID_PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #bidPriorityCustomerSizeLong()} starts, from the message's start.
     */
    public static final int BID_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET = 20;

    /**
     * Where {@link #bidCondition()} starts, from the message's start.
     */
    public static final int BID_CONDITION_OFFSET = 24;

    /**
     * Where {@link #offerPriceLong()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_LONG_OFFSET = 25;

    /**
     * The decimal places of {@link #offerPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #offerSizeLong()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_LONG_OFFSET = 33;

    /**
     * Where {@link #offerPriorityCustomerSizeLong()} starts, from the message's start.
     */
    public static final int OFFER_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET = 37;

    /**
     * Where {@link #offerCondition()} starts, from the message's start.
     */
    public static final int OFFER_CONDITION_OFFSET = 41;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage() {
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
     * Sapphire Best Bid net price.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_LONG_DECIMALS
     */
    public long bidPriceLong() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_LONG_OFFSET);
    }

    /**
     * Aggregate size at Sapphire Best Bid Net Price
     *
     * @return the value
     */
    public long bidSizeLong() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at Sapphire Best Bid Price for the Complex Strategy
     *
     * @return the value
     */
    public long bidPriorityCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + BID_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value, or null when the protocol declares none for {@link #bidConditionRaw()}
     */
    public BidCondition bidCondition() {
        return BidCondition.get(bidConditionRaw());
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value as it was sent
     */
    public char bidConditionRaw() {
        return (char) (buffer.getByte(offset + BID_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Sapphire Best Offer net price.
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_LONG_DECIMALS
     */
    public long offerPriceLong() {
        return Codec.getLongLE(buffer, offset + OFFER_PRICE_LONG_OFFSET);
    }

    /**
     * Aggregate size at Sapphire Best Bid Net Price
     *
     * @return the value
     */
    public long offerSizeLong() {
        return Codec.getIntLE(buffer, offset + OFFER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at Sapphire Best Offer Price for the Complex Strategy
     *
     * @return the value
     */
    public long offerPriorityCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + OFFER_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value, or null when the protocol declares none for {@link #offerConditionRaw()}
     */
    public OfferCondition offerCondition() {
        return OfferCondition.get(offerConditionRaw());
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value as it was sent
     */
    public char offerConditionRaw() {
        return (char) (buffer.getByte(offset + OFFER_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", bidPriceLong=").append(bidPriceLong());
        builder.append(", bidSizeLong=").append(bidSizeLong());
        builder.append(", bidPriorityCustomerSizeLong=").append(bidPriorityCustomerSizeLong());
        BidCondition bidCondition = bidCondition();
        if (bidCondition == null) {
            builder.append(", bidCondition=").append(bidConditionRaw());
        }
        else {
            builder.append(", bidCondition=").append(bidCondition.name());
        }
        builder.append(", offerPriceLong=").append(offerPriceLong());
        builder.append(", offerSizeLong=").append(offerSizeLong());
        builder.append(", offerPriorityCustomerSizeLong=").append(offerPriorityCustomerSizeLong());
        OfferCondition offerCondition = offerCondition();
        if (offerCondition == null) {
            builder.append(", offerCondition=").append(offerConditionRaw());
        }
        else {
            builder.append(", offerCondition=").append(offerCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
