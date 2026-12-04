package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_25.enums;

/**
 * Identifies exposed or covered side for contra
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraCoveredOrUncovered {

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

    private static final ContraCoveredOrUncovered[] BY_WIRE = new ContraCoveredOrUncovered[256];

    static {
        for (ContraCoveredOrUncovered value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContraCoveredOrUncovered(short wire) {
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
    public static ContraCoveredOrUncovered get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
