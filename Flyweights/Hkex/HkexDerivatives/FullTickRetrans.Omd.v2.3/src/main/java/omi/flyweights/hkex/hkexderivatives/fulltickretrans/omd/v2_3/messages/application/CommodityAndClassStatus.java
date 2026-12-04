package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.enums.Suspended;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Message;

/**
 * Represents the CommodityAndClassStatus message from the FullTickRetrans protocol.
 *
 * <p>
 * Generated whenever a commodity and / or instrument class status changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CommodityAndClassStatus extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Commodity And Class Status";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 0;

    /**
     * Where {@link #instrumentClassKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_KEY_OFFSET = 4;

    /**
     * Where {@link #suspended()} starts, from the message's start.
     */
    public static final int SUSPENDED_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CommodityAndClassStatus() {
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
     * Numerical identifier of the Underlying
     *
     * @return the value
     */
    public long commodityCode() {
        return Codec.getIntLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A short-cut key of the Instrument Class
     *
     * @return the value
     */
    public long instrumentClassKey() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_CLASS_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines if the commodity or instrument class is suspended or not
     *
     * @return the value, or null when the protocol declares none for {@link #suspendedRaw()}
     */
    public Suspended suspended() {
        return Suspended.get(suspendedRaw());
    }

    /**
     * Defines if the commodity or instrument class is suspended or not
     *
     * @return the value as it was sent
     */
    public char suspendedRaw() {
        return (char) (buffer.getByte(offset + SUSPENDED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("commodityCode=").append(commodityCode());
        builder.append(", instrumentClassKey=").append(instrumentClassKey());
        Suspended suspended = suspended();
        if (suspended == null) {
            builder.append(", suspended=").append(suspendedRaw());
        }
        else {
            builder.append(", suspended=").append(suspended.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
