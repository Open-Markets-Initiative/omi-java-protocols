package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.messages.application;

import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.enums.PbboCondition;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.types.Codec;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.types.Flyweight;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_1_b.types.Message;

/**
 * Represents the TopOfMarketBestBidOrOfferCompactFormatOfferMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate each side of the Pearl Top of Market for options with low premiums and small aggregate Pearl Best Bid or Offer (PBBO) size. Pearl Top of Market on Offer side.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfMarketBestBidOrOfferCompactFormatOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Market Best Bid Or Offer Compact Format Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 4;

    /**
     * Where {@link #pbboPriceShort()} starts, from the message's start.
     */
    public static final int PBBO_PRICE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #pbboPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PBBO_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #pbboSizeShort()} starts, from the message's start.
     */
    public static final int PBBO_SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #pbboPriorityCustomerSizeShort()} starts, from the message's start.
     */
    public static final int PBBO_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET = 12;

    /**
     * Where {@link #pbboCondition()} starts, from the message's start.
     */
    public static final int PBBO_CONDITION_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfMarketBestBidOrOfferCompactFormatOfferMessage() {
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
     * @return the raw integer, the value times ten to the power of PBBO_PRICE_SHORT_DECIMALS
     */
    public int pbboPriceShort() {
        return Codec.getShortLE(buffer, offset + PBBO_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size at Pearl Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public int pbboSizeShort() {
        return Codec.getShortLE(buffer, offset + PBBO_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Pearl Best Price
     *
     * @return the value
     */
    public int pbboPriorityCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + PBBO_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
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
        builder.append(", pbboPriceShort=").append(pbboPriceShort());
        builder.append(", pbboSizeShort=").append(pbboSizeShort());
        builder.append(", pbboPriorityCustomerSizeShort=").append(pbboPriorityCustomerSizeShort());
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
