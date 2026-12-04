package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Identifies exposed or covered side of this order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CoveredOrUncovered {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Exposed
     */
    EXPOSED((short) 1),

    /**
     * Covered
     */
    COVERED((short) 2);

    private static final CoveredOrUncovered[] BY_WIRE = new CoveredOrUncovered[256];

    static {
        for (CoveredOrUncovered value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CoveredOrUncovered(short wire) {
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
    public static CoveredOrUncovered get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
