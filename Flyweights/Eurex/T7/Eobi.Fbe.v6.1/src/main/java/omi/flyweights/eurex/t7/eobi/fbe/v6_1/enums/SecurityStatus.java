package omi.flyweights.eurex.t7.eobi.fbe.v6_1.enums;

/**
 * Defines the SecurityStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityStatus {

    /**
     * Active
     */
    ACTIVE((short) 1),

    /**
     * Inactive
     */
    INACTIVE((short) 2),

    /**
     * Expired
     */
    EXPIRED((short) 4),

    /**
     * Suspended
     */
    SUSPENDED((short) 9),

    /**
     * Pending Deletion
     */
    PENDING_DELETION((short) 11),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SecurityStatus[] BY_WIRE = new SecurityStatus[256];

    static {
        for (SecurityStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityStatus(short wire) {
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
    public static SecurityStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
