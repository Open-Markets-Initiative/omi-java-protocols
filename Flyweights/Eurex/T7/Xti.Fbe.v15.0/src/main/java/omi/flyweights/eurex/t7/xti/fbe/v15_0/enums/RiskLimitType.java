package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the RiskLimitType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskLimitType {

    /**
     * Gross limit
     */
    GROSS_LIMIT((short) 1),

    /**
     * Net limit
     */
    NET_LIMIT((short) 2),

    /**
     * Long limit
     */
    LONG_LIMIT((short) 4),

    /**
     * Short limit
     */
    SHORT_LIMIT((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final RiskLimitType[] BY_WIRE = new RiskLimitType[256];

    static {
        for (RiskLimitType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskLimitType(short wire) {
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
    public static RiskLimitType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
