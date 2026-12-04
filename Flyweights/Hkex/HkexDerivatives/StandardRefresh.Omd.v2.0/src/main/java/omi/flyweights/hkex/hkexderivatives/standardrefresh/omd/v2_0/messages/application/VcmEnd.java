package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Message;

/**
 * Represents the VcmEnd message from the StandardRefresh protocol.
 *
 * <p>
 * Generated when VCM is ended on a particular instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VcmEnd extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Vcm End";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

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
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VcmEnd() {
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", coolingOffStartTime=").append(coolingOffStartTime());
        builder.append(", coolingOffEndTime=").append(coolingOffEndTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
