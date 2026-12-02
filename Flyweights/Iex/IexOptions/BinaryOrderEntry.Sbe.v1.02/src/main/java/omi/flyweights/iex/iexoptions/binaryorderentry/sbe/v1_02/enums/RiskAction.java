package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * riskAction
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RiskAction {

    /**
     * QueryRiskControl
     */
    QUERY_RISK_CONTROL((byte) 1),

    /**
     * Unblock
     */
    UNBLOCK((byte) 2);

    private static final RiskAction[] BY_WIRE = new RiskAction[256];

    static {
        for (RiskAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RiskAction(byte wire) {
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
    public static RiskAction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
