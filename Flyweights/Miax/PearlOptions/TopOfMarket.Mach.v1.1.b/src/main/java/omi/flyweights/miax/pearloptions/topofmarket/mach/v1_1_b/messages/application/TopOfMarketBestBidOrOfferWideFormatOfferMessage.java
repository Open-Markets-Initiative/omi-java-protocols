package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.messages.application;

import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.enums.PbboCondition;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.types.Codec;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.types.Flyweight;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.types.Message;

/**
 * Represents the TopOfMarketBestBidOrOfferWideFormatOfferMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate Pearl Top of Market for options with high premiums or large aggregate Pearl Best Bid or Offer (PBBO) size. Pearl Top of Market on Offer side.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfMarketBestBidOrOfferWideFormatOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Market Best Bid Or Offer Wide Format Offer Message";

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
     * Where {@link #pbboPriceLong()} starts, from the message's start.
     */
    public static final int PBBO_PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #pbboPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PBBO_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #pbboSizeLong()} starts, from the message's start.
     */
    public static final int PBBO_SIZE_LONG_OFFSET = 12;

    /**
     * Where {@link #pbboPriorityCustomerSizeLong()} starts, from the message's start.
     */
    public static final int PBBO_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #pbboCondition()} starts, from the message's start.
     */
    public static final int PBBO_CONDITION_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfMarketBestBidOrOfferWideFormatOfferMessage() {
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
     * Time at which this product is added/updated on Pearl system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pearl Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pearl Best price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of PBBO_PRICE_LONG_DECIMALS
     */
    public long pbboPriceLong() {
        return Codec.getIntLE(buffer, offset + PBBO_PRICE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size at Pearl Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long pbboSizeLong() {
        return Codec.getIntLE(buffer, offset + PBBO_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Pearl Best Price
     *
     * @return the value
     */
    public long pbboPriorityCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + PBBO_PRIORITY_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PBBO Condition Value
     *
     * @return the value, or null when the protocol declares none for {@link #pbboConditionRaw()}
     */
    public PbboCondition pbboCondition() {
        return PbboCondition.get(pbboConditionRaw());
    }

    /**
     * PBBO Condition Value
     *
     * @return the value as it was sent
     */
    public char pbboConditionRaw() {
        return (char) (buffer.getByte(offset + PBBO_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", productId=").append(productId());
        builder.append(", pbboPriceLong=").append(pbboPriceLong());
        builder.append(", pbboSizeLong=").append(pbboSizeLong());
        builder.append(", pbboPriorityCustomerSizeLong=").append(pbboPriorityCustomerSizeLong());
        PbboCondition pbboCondition = pbboCondition();
        if (pbboCondition == null) {
            builder.append(", pbboCondition=").append(pbboConditionRaw());
        }
        else {
            builder.append(", pbboCondition=").append(pbboCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
