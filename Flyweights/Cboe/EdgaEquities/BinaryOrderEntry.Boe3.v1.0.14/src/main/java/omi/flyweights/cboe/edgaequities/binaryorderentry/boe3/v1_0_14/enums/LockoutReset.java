package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums;

/**
 * One lockout to reset; codes may be combined, in any order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LockoutReset {

    /**
     * Symbol level lockout reset
     */
    SYMBOL('S'),

    /**
     * MPID level lockout reset
     */
    MPID('F'),

    /**
     * RiskGroupID lockout reset
     */
    RISK_GROUP_ID('C');

    private static final LockoutReset[] BY_WIRE = new LockoutReset[256];

    static {
        for (LockoutReset value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LockoutReset(char wire) {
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
    public static LockoutReset get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
