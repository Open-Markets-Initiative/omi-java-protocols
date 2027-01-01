package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the ScopeIdentifier values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ScopeIdentifier {

    /**
     * MEMBER SUSPENSION
     */
    MEMBER_SUSPENSION((short) 1),

    /**
     * POSITION LIMIT SUSPENSION
     */
    POSITION_LIMIT_SUSPENSION((short) 2),

    /**
     * COLLATERAL_SUSPENSION
     */
    COLLATERAL_SUSPENSION((short) 3),

    /**
     * COOLINGOFF_SUSPENSION
     */
    COOLING_OFF_SUSPENSION((short) 4),

    /**
     * POSITION LIMIT RRM
     */
    POSITION_LIMIT_RRM((short) 5),

    /**
     * MARKET
     */
    MARKET((short) 6),

    /**
     * COOLINGOFF RRM
     */
    COOLING_OFF_RRM((short) 7),

    /**
     * COLLATERAL RRM
     */
    COLLATERAL_RRM((short) 8),

    /**
     * POSITION LIMIT RRM(NEAR MONTH CONTRACT)
     */
    POSITION_LIMIT_RRM_NEAR((short) 9),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ScopeIdentifier[] BY_WIRE = new ScopeIdentifier[256];

    static {
        for (ScopeIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ScopeIdentifier(short wire) {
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
    public static ScopeIdentifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
