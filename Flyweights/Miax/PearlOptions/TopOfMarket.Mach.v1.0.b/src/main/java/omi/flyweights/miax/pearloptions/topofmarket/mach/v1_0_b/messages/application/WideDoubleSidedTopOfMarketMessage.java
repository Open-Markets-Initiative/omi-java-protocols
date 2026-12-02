package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application;

import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.enums.BidCondition;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.enums.OfferCondition;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.types.Message;

/**
 * Represents the WideDoubleSidedTopOfMarketMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the PEARL Top of Market for options with high premiums or large aggregate PEARL Best Bid or Offer (PBBO) sizes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WideDoubleSidedTopOfMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Wide Double Sided Top Of Market Message";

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
     * Where {@link #wideBidPrice()} starts, from the message's start.
     */
    public static final int WIDE_BID_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #wideBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WIDE_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #wideBidSize()} starts, from the message's start.
     */
    public static final int WIDE_BID_SIZE_OFFSET = 12;

    /**
     * Where {@link #wideBidPriorityCustomerSize()} starts, from the message's start.
     */
    public static final int WIDE_BID_PRIORITY_CUSTOMER_SIZE_OFFSET = 16;

    /**
     * Where {@link #bidCondition()} starts, from the message's start.
     */
    public static final int BID_CONDITION_OFFSET = 20;

    /**
     * Where {@link #wideOfferPrice()} starts, from the message's start.
     */
    public static final int WIDE_OFFER_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #wideOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WIDE_OFFER_PRICE_DECIMALS = 4;

    /**
     * Where {@link #wideOfferSize()} starts, from the message's start.
     */
    public static final int WIDE_OFFER_SIZE_OFFSET = 25;

    /**
     * Where {@link #wideOfferPriorityCustomerSize()} starts, from the message's start.
     */
    public static final int WIDE_OFFER_PRIORITY_CUSTOMER_SIZE_OFFSET = 29;

    /**
     * Where {@link #offerCondition()} starts, from the message's start.
     */
    public static final int OFFER_CONDITION_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WideDoubleSidedTopOfMarketMessage() {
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
     * Time at which this product is added/updated on PEARL system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PEARL Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PEARL best bid price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of WIDE_BID_PRICE_DECIMALS
     */
    public long wideBidPrice() {
        return Codec.getIntLE(buffer, offset + WIDE_BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size at PEARL best bid Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long wideBidSize() {
        return Codec.getIntLE(buffer, offset + WIDE_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at the PEARL Best Bid Price
     *
     * @return the value
     */
    public long wideBidPriorityCustomerSize() {
        return Codec.getIntLE(buffer, offset + WIDE_BID_PRIORITY_CUSTOMER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Valid Values:
     *
     * @return the value, or null when the protocol declares none for {@link #bidConditionRaw()}
     */
    public BidCondition bidCondition() {
        return BidCondition.get(bidConditionRaw());
    }

    /**
     * Valid Values:
     *
     * @return the value as it was sent
     */
    public char bidConditionRaw() {
        return (char) (buffer.getByte(offset + BID_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * PEARL best offer price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of WIDE_OFFER_PRICE_DECIMALS
     */
    public long wideOfferPrice() {
        return Codec.getIntLE(buffer, offset + WIDE_OFFER_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size at PEARL best offer Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long wideOfferSize() {
        return Codec.getIntLE(buffer, offset + WIDE_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at the PEARL Best Offer Price
     *
     * @return the value
     */
    public long wideOfferPriorityCustomerSize() {
        return Codec.getIntLE(buffer, offset + WIDE_OFFER_PRIORITY_CUSTOMER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Valid Values:
     *
     * @return the value, or null when the protocol declares none for {@link #offerConditionRaw()}
     */
    public OfferCondition offerCondition() {
        return OfferCondition.get(offerConditionRaw());
    }

    /**
     * Valid Values:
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
        builder.append(", wideBidPrice=").append(wideBidPrice());
        builder.append(", wideBidSize=").append(wideBidSize());
        builder.append(", wideBidPriorityCustomerSize=").append(wideBidPriorityCustomerSize());
        BidCondition bidCondition = bidCondition();
        if (bidCondition == null) {
            builder.append(", bidCondition=").append(bidConditionRaw());
        }
        else {
            builder.append(", bidCondition=").append(bidCondition.name());
        }
        builder.append(", wideOfferPrice=").append(wideOfferPrice());
        builder.append(", wideOfferSize=").append(wideOfferSize());
        builder.append(", wideOfferPriorityCustomerSize=").append(wideOfferPriorityCustomerSize());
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
