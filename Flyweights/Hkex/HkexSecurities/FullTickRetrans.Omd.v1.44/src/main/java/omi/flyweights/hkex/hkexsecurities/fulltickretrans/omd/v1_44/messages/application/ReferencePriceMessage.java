package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application;

import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.types.Codec;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.types.Message;

/**
 * Represents the ReferencePriceMessage message from the FullTickRetrans protocol.
 *
 * <p>
 * Reference price, lower and upper price limits for order input during an applicable auction session (POS or CAS). Sent again when there is any change.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferencePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reference Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 3;

    /**
     * Where {@link #lowerPrice()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #lowerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PRICE_DECIMALS = 3;

    /**
     * Where {@link #upperPrice()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #upperPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_PRICE_DECIMALS = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferencePriceMessage() {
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
     * Uniquely identifies a security available for trading. 5 digit security codes with possible values 1 to 99999.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference price of the security for order input in POS and CAS. 3 implied decimal places. 0 if the reference price is not available.
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public int referencePrice() {
        return Codec.getIntLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Lower price limit of at-auction Limit sell order in POS No Cancellation and Random Matching periods, or lower price of the allowed price band in CAS. 3 implied decimal places. 0 means Not available.
     *
     * @return the raw integer, the value times ten to the power of LOWER_PRICE_DECIMALS
     */
    public int lowerPrice() {
        return Codec.getIntLE(buffer, offset + LOWER_PRICE_OFFSET);
    }

    /**
     * Upper price limit of at-auction Limit buy order in POS No Cancellation and Random Matching periods, or upper price of the allowed price band in CAS. 3 implied decimal places. 0 means Not available.
     *
     * @return the raw integer, the value times ten to the power of UPPER_PRICE_DECIMALS
     */
    public int upperPrice() {
        return Codec.getIntLE(buffer, offset + UPPER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", lowerPrice=").append(lowerPrice());
        builder.append(", upperPrice=").append(upperPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
