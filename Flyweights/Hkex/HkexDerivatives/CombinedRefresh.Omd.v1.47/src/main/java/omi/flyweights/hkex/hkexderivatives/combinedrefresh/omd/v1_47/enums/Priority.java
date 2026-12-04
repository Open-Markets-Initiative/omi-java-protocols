package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums;

/**
 * Priority
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Priority {

    /**
     * Not Specified
     */
    NOT_SPECIFIED((short) 0),

    /**
     * Low
     */
    LOW((short) 1),

    /**
     * Medium
     */
    MEDIUM((short) 2),

    /**
     * High
     */
    HIGH((short) 3),

    /**
     * Critical
     */
    CRITICAL((short) 4);

    private static final Priority[] BY_WIRE = new Priority[256];

    static {
        for (Priority value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Priority(short wire) {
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
    public static Priority get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
