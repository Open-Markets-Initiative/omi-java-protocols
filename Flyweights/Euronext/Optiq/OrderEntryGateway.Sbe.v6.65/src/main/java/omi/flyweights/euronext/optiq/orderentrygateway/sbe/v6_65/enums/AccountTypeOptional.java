package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_65.enums;

/**
 * accountType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AccountTypeOptional {

    /**
     * Client
     */
    CLIENT((short) 1),

    /**
     * House
     */
    HOUSE((short) 2),

    /**
     * RO
     */
    RO((short) 4),

    /**
     * Assigned_Broker
     */
    ASSIGNED_BROKER((short) 5),

    /**
     * Liquidity_Provider
     */
    LIQUIDITY_PROVIDER((short) 6),

    /**
     * Related_Party
     */
    RELATED_PARTY((short) 7),

    /**
     * Structured_Product_Market_Maker
     */
    STRUCTURED_PRODUCT_MARKET_MAKER((short) 8),

    /**
     * Omega_Client
     */
    OMEGA_CLIENT((short) 14),

    /**
     * Ceres_Client
     */
    CERES_CLIENT((short) 15),

    /**
     * accountType
     */
    NO_VALUE((short) 255);

    private static final AccountTypeOptional[] BY_WIRE = new AccountTypeOptional[256];

    static {
        for (AccountTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AccountTypeOptional(short wire) {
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
    public static AccountTypeOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
