package omi.flyweights.memx.memxequities.memo.sbe.v1_11.enums;

/**
 * Defines the desired behavior in the event of a wash. The UINT8 Null (0xFF) value disables self trade prevention.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SelfTradePrevention {

    /**
     * CancelNewest
     */
    CANCEL_NEWEST((short) 0),

    /**
     * CancelOldest
     */
    CANCEL_OLDEST((short) 1),

    /**
     * DecrementAndCancel
     */
    DECREMENT_AND_CANCEL((short) 2),

    /**
     * CancelBoth
     */
    CANCEL_BOTH((short) 3),

    /**
     * CancelSmallest
     */
    CANCEL_SMALLEST((short) 4),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * SelfTradePrevention
     */
    NO_VALUE((short) 255);

    private static final SelfTradePrevention[] BY_WIRE = new SelfTradePrevention[256];

    static {
        for (SelfTradePrevention value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SelfTradePrevention(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SelfTradePrevention get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
