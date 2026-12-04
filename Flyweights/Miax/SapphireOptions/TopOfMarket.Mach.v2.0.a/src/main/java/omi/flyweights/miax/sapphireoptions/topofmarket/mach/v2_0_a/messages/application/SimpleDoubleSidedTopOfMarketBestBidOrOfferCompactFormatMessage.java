package omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application;

import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums.BidCondition;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums.OfferCondition;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;

/**
 * Represents the SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the Sapphire Top of Market for options with low premiums and small aggregate Sapphire Best Bid or Offer (SBBO) size.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Double Sided Top Of Market Best Bid Or Offer Compact Format Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 4;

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
    public SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage() {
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
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public int bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size at Sapphire best bid Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortLE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Bid Price
     *
     * @return the value
     */
    public int bidPriorityCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + BID_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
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
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_SHORT_DECIMALS
     */
    public int offerPriceShort() {
        return Codec.getShortLE(buffer, offset + OFFER_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size at Sapphire best offer Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public int offerSizeShort() {
        return Codec.getShortLE(buffer, offset + OFFER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Offer Price
     *
     * @return the value
     */
    public int offerPriorityCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + OFFER_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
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
