package omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application;

import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums.SbboCondition;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;

/**
 * Represents the SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate each side of the Sapphire Top of Market for options with low premiums and small aggregate Sapphire Best Bid or Offer (SBBO) size. "O" = Top of Market on Offer side.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Top Of Market Best Bid Or Offer Compact Format Offer Message";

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
     * Where {@link #sbboPriceShort()} starts, from the message's start.
     */
    public static final int SBBO_PRICE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #sbboPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int SBBO_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #sbboSizeShort()} starts, from the message's start.
     */
    public static final int SBBO_SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #sbboPriorityCustomerSizeShort()} starts, from the message's start.
     */
    public static final int SBBO_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET = 12;

    /**
     * Where {@link #sbboCondition()} starts, from the message's start.
     */
    public static final int SBBO_CONDITION_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage() {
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
     * Sapphire Best price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the raw integer, the value times ten to the power of SBBO_PRICE_SHORT_DECIMALS
     */
    public int sbboPriceShort() {
        return Codec.getShortLE(buffer, offset + SBBO_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size at Sapphire Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the value
     */
    public int sbboSizeShort() {
        return Codec.getShortLE(buffer, offset + SBBO_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Price
     *
     * @return the value
     */
    public int sbboPriorityCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + SBBO_PRIORITY_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * SBBO Condition Values
     *
     * @return the value, or null when the protocol declares none for {@link #sbboConditionRaw()}
     */
    public SbboCondition sbboCondition() {
        return SbboCondition.get(sbboConditionRaw());
    }

    /**
     * SBBO Condition Values
     *
     * @return the value as it was sent
     */
    public char sbboConditionRaw() {
        return (char) (buffer.getByte(offset + SBBO_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", productId=").append(productId());
        builder.append(", sbboPriceShort=").append(sbboPriceShort());
        builder.append(", sbboSizeShort=").append(sbboSizeShort());
        builder.append(", sbboPriorityCustomerSizeShort=").append(sbboPriorityCustomerSizeShort());
        SbboCondition sbboCondition = sbboCondition();
        if (sbboCondition == null) {
            builder.append(", sbboCondition=").append(sbboConditionRaw());
        }
        else {
            builder.append(", sbboCondition=").append(sbboCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
