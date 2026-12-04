package omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.messages.application;

import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.enums.MbboCondition;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.types.Codec;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.types.Flyweight;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.types.Message;

/**
 * Represents the SimpleTopOfMarketBestBidOrOfferCompactOfferMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate each side of the MIAX Simple Top of Market for options with low premiums and small aggregate MIAX Best Bid or Offer (MBBO) size. "O" = Simple Top of Market on Offer side.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleTopOfMarketBestBidOrOfferCompactOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Top Of Market Best Bid Or Offer Compact Offer Message";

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
     * Where {@link #mbboPriceShort()} starts, from the message's start.
     */
    public static final int MBBO_PRICE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #mbboPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int MBBO_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #mbboSizeShort()} starts, from the message's start.
     */
    public static final int MBBO_SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #mbboPriorityCustomerSizeShort()} starts, from the message's start.
     */
    public static final int MBBO_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET = 12;

    /**
     * Where {@link #mbboCondition()} starts, from the message's start.
     */
    public static final int MBBO_CONDITION_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleTopOfMarketBestBidOrOfferCompactOfferMessage() {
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
     * @return the raw integer, the value times ten to the power of MBBO_PRICE_SHORT_DECIMALS
     */
    public int mbboPriceShort() {
        return Codec.getShortLE(buffer, offset + MBBO_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size at MIAX Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public int mbboSizeShort() {
        return Codec.getShortLE(buffer, offset + MBBO_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Priority Customer contracts at the MIAX Best Price
     *
     * @return the value
     */
    public int mbboPriorityCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + MBBO_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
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
        builder.append(", mbboPriceShort=").append(mbboPriceShort());
        builder.append(", mbboSizeShort=").append(mbboSizeShort());
        builder.append(", mbboPriorityCustomerSizeShort=").append(mbboPriorityCustomerSizeShort());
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
