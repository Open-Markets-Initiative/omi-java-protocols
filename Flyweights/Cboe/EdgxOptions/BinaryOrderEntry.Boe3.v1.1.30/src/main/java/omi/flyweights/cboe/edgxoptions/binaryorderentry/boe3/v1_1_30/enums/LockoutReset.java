package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * One lockout to reset; codes may be combined, in any order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LockoutReset {

    /**
     * Risk Root level risk/lockout reset, with counter reset
     */
    RISK_ROOT('S'),

    /**
     * EFID level risk/lockout reset, with counter reset
     */
    EFID('F'),

    /**
     * CustomGroupID lockout reset, with counter reset
     */
    CUSTOM_GROUP_ID('C'),

    /**
     * EFID Group level risk/lockout reset, with counter reset
     */
    EFID_GROUP('G'),

    /**
     * Risk Root-level self-imposed lockout reset, without counter reset
     */
    RISK_ROOT_SELF_IMPOSED('T'),

    /**
     * EFID self-imposed lockout reset, without counter reset
     */
    EFID_SELF_IMPOSED('E');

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
