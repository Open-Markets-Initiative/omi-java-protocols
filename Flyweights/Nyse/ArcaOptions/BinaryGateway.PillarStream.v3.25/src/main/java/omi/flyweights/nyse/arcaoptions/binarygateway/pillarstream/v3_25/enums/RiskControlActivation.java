package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_25.enums;

/**
 * Indicates whether the risk control is enabled or disabled
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlActivation {

    /**
     * Risk control turned off
     */
    OFF((short) 0),

    /**
     * Risk control turned on
     */
    ON((short) 1);

    private static final RiskControlActivation[] BY_WIRE = new RiskControlActivation[256];

    static {
        for (RiskControlActivation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskControlActivation(short wire) {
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
    public static RiskControlActivation get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
