package omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.messages.application;

import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.enums.MbboCondition;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.types.Codec;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.types.Flyweight;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.types.Message;

/**
 * Represents the SimpleTopOfMarketBestBidOrOfferWideOfferMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate MIAX Simple Top of Market for options with high premiums or large aggregate MIAX Best Bid or Offer (MBBO) size. "o" = Simple Top of Market on Offer side (wide).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleTopOfMarketBestBidOrOfferWideOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Top Of Market Best Bid Or Offer Wide Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 4;

    /**
     * Where {@link #mbboPriceLong()} starts, from the message's start.
     */
    public static final int MBBO_PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #mbboPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int MBBO_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #mbboSizeLong()} starts, from the message's start.
     */
    public static final int MBBO_SIZE_LONG_OFFSET = 12;

    /**
     * Where {@link #mbboPriorityCustomerSizeLong()} starts, from the message's start.
     */
    public static final int MBBO_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #mbboCondition()} starts, from the message's start.
     */
    public static final int MBBO_CONDITION_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleTopOfMarketBestBidOrOfferWideOfferMessage() {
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
     * MIAX Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX Best price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of MBBO_PRICE_LONG_DECIMALS
     */
    public long mbboPriceLong() {
        return Codec.getIntLE(buffer, offset + MBBO_PRICE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size at MIAX Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long mbboSizeLong() {
        return Codec.getIntLE(buffer, offset + MBBO_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at the MIAX Best Price
     *
     * @return the value
     */
    public long mbboPriorityCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + MBBO_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MBBO Condition Values
     *
     * @return the value, or null when the protocol declares none for {@link #mbboConditionRaw()}
     */
    public MbboCondition mbboCondition() {
        return MbboCondition.get(mbboConditionRaw());
    }

    /**
     * MBBO Condition Values
     *
     * @return the value as it was sent
     */
    public char mbboConditionRaw() {
        return (char) (buffer.getByte(offset + MBBO_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", productId=").append(productId());
        builder.append(", mbboPriceLong=").append(mbboPriceLong());
        builder.append(", mbboSizeLong=").append(mbboSizeLong());
        builder.append(", mbboPriorityCustomerSizeLong=").append(mbboPriorityCustomerSizeLong());
        MbboCondition mbboCondition = mbboCondition();
        if (mbboCondition == null) {
            builder.append(", mbboCondition=").append(mbboConditionRaw());
        }
        else {
            builder.append(", mbboCondition=").append(mbboCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
