package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the SessionEligibility values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionEligibility {

    /**
     * (default) Order participates in Regular Trading Hours
     */
    DEFAULT_ORDER_PARTICIPATES_IN_REGULAR_TRADING_HOURS('R'),

    /**
     * Order participates in both Global and Regular Trading Hours. Also allows for participation in Curb Trading Session.
     */
    ORDER_PARTICIPATES_IN_BOTH_GLOBAL_AND_REGULAR_TRADING('A'),

    /**
     * Order participates in both RTH and Curb Session.
     */
    ORDER_PARTICIPATES_IN_BOTH_RTH_AND_CURB_SESSION('B');

    private static final SessionEligibility[] BY_WIRE = new SessionEligibility[256];

    static {
        for (SessionEligibility value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SessionEligibility(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SessionEligibility get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
