package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the RiskLimitLevel values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskLimitLevel {

    /**
     * Level 1
     */
    LEVEL_1((short) 1),

    /**
     * Level 2
     */
    LEVEL_2((short) 2),

    /**
     * Level 3
     */
    LEVEL_3((short) 3),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final RiskLimitLevel[] BY_WIRE = new RiskLimitLevel[256];

    static {
        for (RiskLimitLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskLimitLevel(short wire) {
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
    public static RiskLimitLevel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
