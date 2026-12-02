package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Risk Control Activation enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlActivation {

    /**
     * Risk Control turned off
     */
    RISK_CONTROL_TURNED_OFF((short) 0),

    /**
     * Risk Control turned on
     */
    RISK_CONTROL_TURNED_ON((short) 1);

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
