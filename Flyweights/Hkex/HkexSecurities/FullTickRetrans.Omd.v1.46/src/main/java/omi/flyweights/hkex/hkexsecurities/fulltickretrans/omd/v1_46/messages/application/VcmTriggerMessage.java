package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_46.messages.application;

import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_46.types.Codec;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_46.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_46.types.Message;

/**
 * Represents the VcmTriggerMessage message from the FullTickRetrans protocol.
 *
 * <p>
 * The VCM Trigger message is generated whenever a cooling off period is triggered by Volatility Control Mechanism (VCM).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VcmTriggerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Vcm Trigger Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #coolingOffStartTime()} starts, from the message's start.
     */
    public static final int COOLING_OFF_START_TIME_OFFSET = 4;

    /**
     * Where {@link #coolingOffEndTime()} starts, from the message's start.
     */
    public static final int COOLING_OFF_END_TIME_OFFSET = 12;

    /**
     * Where {@link #vcmReferencePrice()} starts, from the message's start.
     */
    public static final int VCM_REFERENCE_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #vcmReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int VCM_REFERENCE_PRICE_DECIMALS = 3;

    /**
     * Where {@link #vcmLowerPrice()} starts, from the message's start.
     */
    public static final int VCM_LOWER_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #vcmLowerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int VCM_LOWER_PRICE_DECIMALS = 3;

    /**
     * Where {@link #vcmUpperPrice()} starts, from the message's start.
     */
    public static final int VCM_UPPER_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #vcmUpperPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int VCM_UPPER_PRICE_DECIMALS = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VcmTriggerMessage() {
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
     * Time when the cooling off period starts. Nanoseconds since Unix epoch UTC, precision to the nearest second.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long coolingOffStartTime() {
        return Codec.getLongLE(buffer, offset + COOLING_OFF_START_TIME_OFFSET);
    }

    /**
     * Time when the cooling off period ends. Nanoseconds since Unix epoch UTC, precision to the nearest second.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long coolingOffEndTime() {
        return Codec.getLongLE(buffer, offset + COOLING_OFF_END_TIME_OFFSET);
    }

    /**
     * Reference Price for the cooling off period. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of VCM_REFERENCE_PRICE_DECIMALS
     */
    public int vcmReferencePrice() {
        return Codec.getIntLE(buffer, offset + VCM_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Lower price in the price band allowed during the cooling off period. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of VCM_LOWER_PRICE_DECIMALS
     */
    public int vcmLowerPrice() {
        return Codec.getIntLE(buffer, offset + VCM_LOWER_PRICE_OFFSET);
    }

    /**
     * Upper price in the price band allowed during the cooling off period. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of VCM_UPPER_PRICE_DECIMALS
     */
    public int vcmUpperPrice() {
        return Codec.getIntLE(buffer, offset + VCM_UPPER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", coolingOffStartTime=").append(coolingOffStartTime());
        builder.append(", coolingOffEndTime=").append(coolingOffEndTime());
        builder.append(", vcmReferencePrice=").append(vcmReferencePrice());
        builder.append(", vcmLowerPrice=").append(vcmLowerPrice());
        builder.append(", vcmUpperPrice=").append(vcmUpperPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
