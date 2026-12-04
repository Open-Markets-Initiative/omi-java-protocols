package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums;

/**
 * Defines the TesSecurityMassStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TesSecurityMassStatus {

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
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TesSecurityMassStatus[] BY_WIRE = new TesSecurityMassStatus[256];

    static {
        for (TesSecurityMassStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TesSecurityMassStatus(short wire) {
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
    public static TesSecurityMassStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
