package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums;

/**
 * lPRole
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LpRoleOptional {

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
    RFQ_LIQUIDITY_PROVIDER((short) 12),

    /**
     * lPRole
     */
    NO_VALUE((short) 255);

    private static final LpRoleOptional[] BY_WIRE = new LpRoleOptional[256];

    static {
        for (LpRoleOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LpRoleOptional(short wire) {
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
    public static LpRoleOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
