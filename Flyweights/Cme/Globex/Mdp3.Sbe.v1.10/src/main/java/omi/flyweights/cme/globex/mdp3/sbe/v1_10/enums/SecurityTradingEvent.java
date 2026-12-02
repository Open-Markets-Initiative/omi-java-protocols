package omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums;

/**
 * Identifies an additional event or a rule related to the status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingEvent {

    /**
     * No Event
     */
    NO_EVENT((short) 0),

    /**
     * No Cancel
     */
    NO_CANCEL((short) 1),

    /**
     * Reset Statistics
     */
    RESET_STATISTICS((short) 4),

    /**
     * Implied Matching ON
     */
    IMPLIED_MATCHING_ON((short) 5),

    /**
     * Implied Matching OFF
     */
    IMPLIED_MATCHING_OFF((short) 6),

    /**
     * End Of Workup
     */
    END_OF_WORKUP((short) 7);

    private static final SecurityTradingEvent[] BY_WIRE = new SecurityTradingEvent[256];

    static {
        for (SecurityTradingEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingEvent(short wire) {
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
    public static SecurityTradingEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
