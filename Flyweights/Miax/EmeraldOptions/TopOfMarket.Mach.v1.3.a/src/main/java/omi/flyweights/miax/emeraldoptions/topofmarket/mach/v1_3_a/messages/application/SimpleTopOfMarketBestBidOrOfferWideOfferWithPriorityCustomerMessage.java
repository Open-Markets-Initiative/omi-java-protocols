package omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_3_a.messages.application;

import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_3_a.enums.EbboCondition;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_3_a.types.Codec;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_3_a.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_3_a.types.Message;

/**
 * Represents the SimpleTopOfMarketBestBidOrOfferWideOfferWithPriorityCustomerMessage message from the TopOfMarket protocol.
 *
 * <p>
 * Simple Top of Market on Offer side with Priority Customer establishing new aggressive price. Wide format for options with high premiums or large aggregate Emerald Best Bid or Offer (EBBO) size.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleTopOfMarketBestBidOrOfferWideOfferWithPriorityCustomerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Top Of Market Best Bid Or Offer Wide Offer With Priority Customer Message";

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
     * Where {@link #ebboPriceLong()} starts, from the message's start.
     */
    public static final int EBBO_PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #ebboPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int EBBO_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #ebboSizeLong()} starts, from the message's start.
     */
    public static final int EBBO_SIZE_LONG_OFFSET = 12;

    /**
     * Where {@link #ebboPriorityCustomerSizeLong()} starts, from the message's start.
     */
    public static final int EBBO_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #ebboCondition()} starts, from the message's start.
     */
    public static final int EBBO_CONDITION_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleTopOfMarketBestBidOrOfferWideOfferWithPriorityCustomerMessage() {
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
     * Time at which this product is added/updated on Emerald system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald Best price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of EBBO_PRICE_LONG_DECIMALS
     */
    public long ebboPriceLong() {
        return Codec.getIntLE(buffer, offset + EBBO_PRICE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size at Emerald Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long ebboSizeLong() {
        return Codec.getIntLE(buffer, offset + EBBO_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Emerald Best Price
     *
     * @return the value
     */
    public long ebboPriorityCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + EBBO_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * EBBO Condition Values
     *
     * @return the value, or null when the protocol declares none for {@link #ebboConditionRaw()}
     */
    public EbboCondition ebboCondition() {
        return EbboCondition.get(ebboConditionRaw());
    }

    /**
     * EBBO Condition Values
     *
     * @return the value as it was sent
     */
    public char ebboConditionRaw() {
        return (char) (buffer.getByte(offset + EBBO_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", productId=").append(productId());
        builder.append(", ebboPriceLong=").append(ebboPriceLong());
        builder.append(", ebboSizeLong=").append(ebboSizeLong());
        builder.append(", ebboPriorityCustomerSizeLong=").append(ebboPriorityCustomerSizeLong());
        EbboCondition ebboCondition = ebboCondition();
        if (ebboCondition == null) {
            builder.append(", ebboCondition=").append(ebboConditionRaw());
        }
        else {
            builder.append(", ebboCondition=").append(ebboCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
