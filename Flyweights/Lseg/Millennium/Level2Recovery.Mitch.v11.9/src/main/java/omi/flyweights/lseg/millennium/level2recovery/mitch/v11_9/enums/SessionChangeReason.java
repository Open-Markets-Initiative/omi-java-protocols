package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums;

/**
 * Session Change Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionChangeReason {

    /**
     * Scheduled Transition
     */
    SCHEDULED_TRANSITION((short) 0),

    /**
     * Extended By Market Ops
     */
    EXTENDED_BY_MARKET_OPS((short) 1),

    /**
     * Shortened By Market Ops
     */
    SHORTENED_BY_MARKET_OPS((short) 2),

    /**
     * Market Order Imbalance
     */
    MARKET_ORDER_IMBALANCE((short) 3),

    /**
     * Price Outside Range
     */
    PRICE_OUTSIDE_RANGE((short) 4),

    /**
     * Unavailable Recovery Service Only
     */
    UNAVAILABLE_RECOVERY_SERVICE_ONLY((short) 9);

    private static final SessionChangeReason[] BY_WIRE = new SessionChangeReason[256];

    static {
        for (SessionChangeReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionChangeReason(short wire) {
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
    public static SessionChangeReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
