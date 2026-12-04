package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.Locked;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.Suspended;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Message;

/**
 * Represents the CommodityStatusMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * The Commodity Status message is generated whenever a commodity status changes
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CommodityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Commodity Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 0;

    /**
     * Where {@link #suspended()} starts, from the message's start.
     */
    public static final int SUSPENDED_OFFSET = 2;

    /**
     * Where {@link #locked()} starts, from the message's start.
     */
    public static final int LOCKED_OFFSET = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CommodityStatusMessage() {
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
     * Numerical identifier of the Underlying This
     *
     * @return the value
     */
    public int commodityCode() {
        return Codec.getShortLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Defines if the commodity is
     *
     * @return the value, or null when the protocol declares none for {@link #suspendedRaw()}
     */
    public Suspended suspended() {
        return Suspended.get(suspendedRaw());
    }

    /**
     * Defines if the commodity is
     *
     * @return the value as it was sent
     */
    public char suspendedRaw() {
        return (char) (buffer.getByte(offset + SUSPENDED_OFFSET) & 0xFF);
    }

    /**
     * Specifics if the underlying is locked
     *
     * @return the value, or null when the protocol declares none for {@link #lockedRaw()}
     */
    public Locked locked() {
        return Locked.get(lockedRaw());
    }

    /**
     * Specifics if the underlying is locked
     *
     * @return the value as it was sent
     */
    public short lockedRaw() {
        return (short) (buffer.getByte(offset + LOCKED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("commodityCode=").append(commodityCode());
        Suspended suspended = suspended();
        if (suspended == null) {
            builder.append(", suspended=").append(suspendedRaw());
        }
        else {
            builder.append(", suspended=").append(suspended.name());
        }
        Locked locked = locked();
        if (locked == null) {
            builder.append(", locked=").append(lockedRaw());
        }
        else {
            builder.append(", locked=").append(locked.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
