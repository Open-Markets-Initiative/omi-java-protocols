package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums;

/**
 * ‘Y’ – IPL Upper bound violation (Bidding too high), ‘N’ – IPL Lower bound violation (Asking too low), N/A when IPLHoldType = ‘E’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsUp {

    /**
     * Ipl Upper Bound Violation Bidding Too High
     */
    IPL_UPPER_BOUND_VIOLATION('Y'),

    /**
     * Ipl Lower Bound Violation Asking Too Low
     */
    IPL_LOWER_BOUND_VIOLATION('N');

    private static final IsUp[] BY_WIRE = new IsUp[256];

    static {
        for (IsUp value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsUp(char wire) {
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
    public static IsUp get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
