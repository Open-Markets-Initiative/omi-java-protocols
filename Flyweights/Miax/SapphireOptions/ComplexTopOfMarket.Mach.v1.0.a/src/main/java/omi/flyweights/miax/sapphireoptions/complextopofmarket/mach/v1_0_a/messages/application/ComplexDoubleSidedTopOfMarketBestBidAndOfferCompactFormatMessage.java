package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.application;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums.BidCondition;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums.OfferCondition;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Message;

/**
 * Represents the ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate both sides of the Sapphire top of market for strategies (cSBBO) with low net price and small aggregate size.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Double Sided Top Of Market Best Bid And Offer Compact Format Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 4;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidSizeShort()} starts, from the message's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #bidPriorityCustomerSizeShort()} starts, from the message's start.
     */
    public static final int BID_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET = 12;

    /**
     * Where {@link #bidCondition()} starts, from the message's start.
     */
    public static final int BID_CONDITION_OFFSET = 14;

    /**
     * Where {@link #offerPriceShort()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_SHORT_OFFSET = 15;

    /**
     * The decimal places of {@link #offerPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #offerSizeShort()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_SHORT_OFFSET = 17;

    /**
     * Where {@link #offerPriorityCustomerSizeShort()} starts, from the message's start.
     */
    public static final int OFFER_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET = 19;

    /**
     * Where {@link #offerCondition()} starts, from the message's start.
     */
    public static final int OFFER_CONDITION_OFFSET = 21;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage() {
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
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public short bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET);
    }

    /**
     * Aggregate size at Sapphire Best Bid Net Price
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortLE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Priority Customer contracts at Sapphire Best Bid Price for the Complex Strategy
     *
     * @return the value
     */
    public int bidPriorityCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + BID_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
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
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_SHORT_DECIMALS
     */
    public short offerPriceShort() {
        return Codec.getShortLE(buffer, offset + OFFER_PRICE_SHORT_OFFSET);
    }

    /**
     * Aggregate size at Sapphire Best Bid Net Price
     *
     * @return the value
     */
    public int offerSizeShort() {
        return Codec.getShortLE(buffer, offset + OFFER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Priority Customer contracts at Sapphire Best Offer Price for the Complex Strategy
     *
     * @return the value
     */
    public int offerPriorityCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + OFFER_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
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
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", bidPriorityCustomerSizeShort=").append(bidPriorityCustomerSizeShort());
        BidCondition bidCondition = bidCondition();
        if (bidCondition == null) {
            builder.append(", bidCondition=").append(bidConditionRaw());
        }
        else {
            builder.append(", bidCondition=").append(bidCondition.name());
        }
        builder.append(", offerPriceShort=").append(offerPriceShort());
        builder.append(", offerSizeShort=").append(offerSizeShort());
        builder.append(", offerPriorityCustomerSizeShort=").append(offerPriorityCustomerSizeShort());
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
