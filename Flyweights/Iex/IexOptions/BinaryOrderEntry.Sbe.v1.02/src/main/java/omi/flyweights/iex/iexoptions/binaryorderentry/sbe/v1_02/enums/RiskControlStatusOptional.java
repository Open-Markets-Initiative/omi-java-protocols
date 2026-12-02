package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * riskControlStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlStatusOptional {

    /**
     * Disabled
     */
    DISABLED((byte) 0),

    /**
     * Enabled
     */
    ENABLED((byte) 1),

    /**
     * riskControlStatus
     */
    NO_VALUE((byte) -128);

    private static final RiskControlStatusOptional[] BY_WIRE = new RiskControlStatusOptional[256];

    static {
        for (RiskControlStatusOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RiskControlStatusOptional(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RiskControlStatusOptional get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
