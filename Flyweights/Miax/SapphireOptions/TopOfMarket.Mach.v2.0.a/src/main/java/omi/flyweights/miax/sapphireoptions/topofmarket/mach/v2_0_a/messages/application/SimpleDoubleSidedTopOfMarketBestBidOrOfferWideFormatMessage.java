package omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application;

import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums.BidCondition;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums.OfferCondition;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;

/**
 * Represents the SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the Sapphire Top of Market for options with high premiums or large aggregate Sapphire Best Bid or Offer (SBBO) sizes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Double Sided Top Of Market Best Bid Or Offer Wide Format Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 4;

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
    public static final int BID_SIZE_LONG_OFFSET = 12;

    /**
     * Where {@link #bidPriorityCustomerSizeLong()} starts, from the message's start.
     */
    public static final int BID_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #bidCondition()} starts, from the message's start.
     */
    public static final int BID_CONDITION_OFFSET = 20;

    /**
     * Where {@link #offerPriceLong()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_LONG_OFFSET = 21;

    /**
     * The decimal places of {@link #offerPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #offerSizeLong()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_LONG_OFFSET = 25;

    /**
     * Where {@link #offerPriorityCustomerSizeLong()} starts, from the message's start.
     */
    public static final int OFFER_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET = 29;

    /**
     * Where {@link #offerCondition()} starts, from the message's start.
     */
    public static final int OFFER_CONDITION_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage() {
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
     * Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire best bid price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_LONG_DECIMALS
     */
    public long bidPriceLong() {
        return Codec.getIntLE(buffer, offset + BID_PRICE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size at Sapphire best bid Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long bidSizeLong() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Bid Price
     *
     * @return the value
     */
    public long bidPriorityCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + BID_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid Condition Values
     *
     * @return the value, or null when the protocol declares none for {@link #bidConditionRaw()}
     */
    public BidCondition bidCondition() {
        return BidCondition.get(bidConditionRaw());
    }

    /**
     * Bid Condition Values
     *
     * @return the value as it was sent
     */
    public char bidConditionRaw() {
        return (char) (buffer.getByte(offset + BID_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Sapphire best offer price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_LONG_DECIMALS
     */
    public long offerPriceLong() {
        return Codec.getIntLE(buffer, offset + OFFER_PRICE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size at Sapphire best offer Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long offerSizeLong() {
        return Codec.getIntLE(buffer, offset + OFFER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Offer Price
     *
     * @return the value
     */
    public long offerPriorityCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + OFFER_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Offer Condition Values
     *
     * @return the value, or null when the protocol declares none for {@link #offerConditionRaw()}
     */
    public OfferCondition offerCondition() {
        return OfferCondition.get(offerConditionRaw());
    }

    /**
     * Offer Condition Values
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
        builder.append(", productId=").append(productId());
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
