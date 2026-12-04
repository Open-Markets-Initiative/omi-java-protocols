package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Message;

/**
 * Represents the VcmTrigger message from the StandardRetrans protocol.
 *
 * <p>
 * Generated when VCM is triggered on a particular instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VcmTrigger extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Vcm Trigger";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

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
     * Where {@link #vcmLowerPrice()} starts, from the message's start.
     */
    public static final int VCM_LOWER_PRICE_OFFSET = 28;

    /**
     * Where {@link #vcmUpperPrice()} starts, from the message's start.
     */
    public static final int VCM_UPPER_PRICE_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VcmTrigger() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time when the cooling off period starts (UTC timestamp)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long coolingOffStartTime() {
        return Codec.getLongLE(buffer, offset + COOLING_OFF_START_TIME_OFFSET);
    }

    /**
     * Time when the cooling off period ends (UTC timestamp)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long coolingOffEndTime() {
        return Codec.getLongLE(buffer, offset + COOLING_OFF_END_TIME_OFFSET);
    }

    /**
     * Reference Price
     *
     * @return the value
     */
    public long vcmReferencePrice() {
        return Codec.getLongLE(buffer, offset + VCM_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Lower price in the price band allowed during the cooling off period
     *
     * @return the value
     */
    public long vcmLowerPrice() {
        return Codec.getLongLE(buffer, offset + VCM_LOWER_PRICE_OFFSET);
    }

    /**
     * Upper price in the price band allowed during the cooling off period
     *
     * @return the value
     */
    public long vcmUpperPrice() {
        return Codec.getLongLE(buffer, offset + VCM_UPPER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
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
