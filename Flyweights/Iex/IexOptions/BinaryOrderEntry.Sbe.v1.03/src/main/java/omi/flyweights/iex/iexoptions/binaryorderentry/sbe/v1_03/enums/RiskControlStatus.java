package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * riskControlStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlStatus {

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

    private static final RiskControlStatus[] BY_WIRE = new RiskControlStatus[256];

    static {
        for (RiskControlStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RiskControlStatus(byte wire) {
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
    public static RiskControlStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
