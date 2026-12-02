package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application;

import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.enums.PbboCondition;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.types.Message;

/**
 * Represents the WideTopOfMarketBestOfferMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the PEARL Top of Market for options with low premiums and small aggregate PEARL Best Bid or Offer (PBBO) size.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WideTopOfMarketBestOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Wide Top Of Market Best Offer Message";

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
     * Where {@link #widePbboPrice()} starts, from the message's start.
     */
    public static final int WIDE_PBBO_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #widePbboPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WIDE_PBBO_PRICE_DECIMALS = 4;

    /**
     * Where {@link #widePbboSize()} starts, from the message's start.
     */
    public static final int WIDE_PBBO_SIZE_OFFSET = 12;

    /**
     * Where {@link #widePbboPriorityCustomerSize()} starts, from the message's start.
     */
    public static final int WIDE_PBBO_PRIORITY_CUSTOMER_SIZE_OFFSET = 16;

    /**
     * Where {@link #pbboCondition()} starts, from the message's start.
     */
    public static final int PBBO_CONDITION_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WideTopOfMarketBestOfferMessage() {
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
     * PEARL Best price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of WIDE_PBBO_PRICE_DECIMALS
     */
    public long widePbboPrice() {
        return Codec.getIntLE(buffer, offset + WIDE_PBBO_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size at PEARL Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public long widePbboSize() {
        return Codec.getIntLE(buffer, offset + WIDE_PBBO_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregate size of Priority Customer contracts at the PEARL Best Price
     *
     * @return the value
     */
    public long widePbboPriorityCustomerSize() {
        return Codec.getIntLE(buffer, offset + WIDE_PBBO_PRIORITY_CUSTOMER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Valid Values:
     *
     * @return the value, or null when the protocol declares none for {@link #pbboConditionRaw()}
     */
    public PbboCondition pbboCondition() {
        return PbboCondition.get(pbboConditionRaw());
    }

    /**
     * Valid Values:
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
        builder.append(", widePbboPrice=").append(widePbboPrice());
        builder.append(", widePbboSize=").append(widePbboSize());
        builder.append(", widePbboPriorityCustomerSize=").append(widePbboPriorityCustomerSize());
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
