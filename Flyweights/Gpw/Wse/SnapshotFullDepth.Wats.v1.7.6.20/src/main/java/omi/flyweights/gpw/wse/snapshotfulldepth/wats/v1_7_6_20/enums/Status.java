package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Instrument status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Financial instrument is active
     */
    ACTIVE((short) 1),

    /**
     * Financial instrument is inactive and is not trading
     */
    INACTIVE((short) 2),

    /**
     * Manual suspension by Market Operations
     */
    MARKET_OPERATIONS_SUSPENSION((short) 3),

    /**
     * Outside static trade price collars
     */
    OUTSIDE_COLLARS_STATIC((short) 4),

    /**
     * Outside dynamic trade price collars
     */
    OUTSIDE_COLLARS_DYNAMIC((short) 5),

    /**
     * Regulatory suspension
     */
    REGULATORY_SUSPENSION((short) 6),

    /**
     * Hybrid no valid quotes
     */
    HYBRID_NO_QUOTES((short) 8),

    /**
     * Hybrid knockout
     */
    HYBRID_KNOCKOUT((short) 9),

    /**
     * Hybrid knockout by issuer
     */
    HYBRID_KNOCKOUT_BY_ISSUER((short) 10);

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Status(short wire) {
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
    public static Status get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
