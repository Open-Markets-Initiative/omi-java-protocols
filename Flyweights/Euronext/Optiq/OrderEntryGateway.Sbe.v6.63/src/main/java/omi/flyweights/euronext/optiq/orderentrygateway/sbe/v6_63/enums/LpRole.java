package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_63.enums;

/**
 * lPRole
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LpRole {

    /**
     * Liquidity_Provider_or_Market_Maker
     */
    LIQUIDITY_PROVIDER_OR_MARKET_MAKER((short) 1),

    /**
     * Retail_Liquidity_Provider
     */
    RETAIL_LIQUIDITY_PROVIDER((short) 3),

    /**
     * RFQ_Liquidity_Provider
     */
    RFQ_LIQUIDITY_PROVIDER((short) 12);

    private static final LpRole[] BY_WIRE = new LpRole[256];

    static {
        for (LpRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LpRole(short wire) {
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
    public static LpRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
