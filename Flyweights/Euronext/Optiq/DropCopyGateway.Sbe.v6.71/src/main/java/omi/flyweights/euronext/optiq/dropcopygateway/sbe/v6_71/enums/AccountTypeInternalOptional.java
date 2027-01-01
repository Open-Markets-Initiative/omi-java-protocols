package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums;

/**
 * accountTypeInternal
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AccountTypeInternalOptional {

    /**
     * Client
     */
    CLIENT((short) 1),

    /**
     * House
     */
    HOUSE((short) 2),

    /**
     * Retail_Liquidity_Provider
     */
    RETAIL_LIQUIDITY_PROVIDER((short) 3),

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
     * Managed_Client
     */
    MANAGED_CLIENT((short) 9),

    /**
     * Foreign
     */
    FOREIGN((short) 10),

    /**
     * Managed_Foreign
     */
    MANAGED_FOREIGN((short) 11),

    /**
     * Liquidity_Contract
     */
    LIQUIDITY_CONTRACT((short) 12),

    /**
     * Undertaking_for_Collective_Investment
     */
    UNDERTAKING_FOR_COLLECTIVE_INVESTMENT((short) 13),

    /**
     * Omega_Client
     */
    OMEGA_CLIENT((short) 14),

    /**
     * Ceres_Client
     */
    CERES_CLIENT((short) 15),

    /**
     * accountTypeInternal
     */
    NO_VALUE((short) 255);

    private static final AccountTypeInternalOptional[] BY_WIRE = new AccountTypeInternalOptional[256];

    static {
        for (AccountTypeInternalOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AccountTypeInternalOptional(short wire) {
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
    public static AccountTypeInternalOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
