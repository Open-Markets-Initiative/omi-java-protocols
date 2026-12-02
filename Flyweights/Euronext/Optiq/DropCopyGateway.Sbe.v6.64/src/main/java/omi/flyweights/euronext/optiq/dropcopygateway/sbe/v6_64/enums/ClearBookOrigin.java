package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums;

/**
 * clearBookOrigin
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClearBookOrigin {

    /**
     * Failover
     */
    FAILOVER((short) 0),

    /**
     * Cold_Restart
     */
    COLD_RESTART((short) 1),

    /**
     * clearBookOrigin
     */
    NO_VALUE((short) 255);

    private static final ClearBookOrigin[] BY_WIRE = new ClearBookOrigin[256];

    static {
        for (ClearBookOrigin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClearBookOrigin(short wire) {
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
    public static ClearBookOrigin get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
