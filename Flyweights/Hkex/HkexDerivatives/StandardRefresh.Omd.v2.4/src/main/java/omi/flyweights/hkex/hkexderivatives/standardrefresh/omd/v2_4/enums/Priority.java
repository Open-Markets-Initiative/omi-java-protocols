package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.enums;

/**
 * Priority
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Priority {

    /**
     * Critical
     */
    CRITICAL('C'),

    /**
     * Important
     */
    IMPORTANT('I'),

    /**
     * Normal
     */
    NORMAL('N');

    private static final Priority[] BY_WIRE = new Priority[256];

    static {
        for (Priority value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Priority(char wire) {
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
    public static Priority get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
