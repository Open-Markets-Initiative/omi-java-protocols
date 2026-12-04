package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Defines the desired behavior in the event of a wash. The UINT8 Null (0xFF) value disables match trade prevention.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MatchTradePrevention {

    /**
     * CancelNewest
     */
    CANCEL_NEWEST((short) 0),

    /**
     * CancelOldest
     */
    CANCEL_OLDEST((short) 1),

    /**
     * CancelBoth
     */
    CANCEL_BOTH((short) 3),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * MatchTradePrevention
     */
    NO_VALUE((short) 255);

    private static final MatchTradePrevention[] BY_WIRE = new MatchTradePrevention[256];

    static {
        for (MatchTradePrevention value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MatchTradePrevention(short wire) {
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
    public static MatchTradePrevention get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
