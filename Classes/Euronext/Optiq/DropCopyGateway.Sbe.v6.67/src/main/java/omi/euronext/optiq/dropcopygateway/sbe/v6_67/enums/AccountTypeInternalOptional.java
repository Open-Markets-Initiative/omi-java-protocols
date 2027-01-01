package omi.euronext.optiq.dropcopygateway.sbe.v6_67.enums;

import java.util.Optional;

/**
 * accountTypeInternal
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AccountTypeInternalOptional {

    /**
     * Client
     */
    CLIENT((short) 1, "Client"),

    /**
     * House
     */
    HOUSE((short) 2, "House"),

    /**
     * Retail_Liquidity_Provider
     */
    RETAIL_LIQUIDITY_PROVIDER((short) 3, "Retail_Liquidity_Provider"),

    /**
     * RO
     */
    RO((short) 4, "RO"),

    /**
     * Assigned_Broker
     */
    ASSIGNED_BROKER((short) 5, "Assigned_Broker"),

    /**
     * Liquidity_Provider
     */
    LIQUIDITY_PROVIDER((short) 6, "Liquidity_Provider"),

    /**
     * Related_Party
     */
    RELATED_PARTY((short) 7, "Related_Party"),

    /**
     * Structured_Product_Market_Maker
     */
    STRUCTURED_PRODUCT_MARKET_MAKER((short) 8, "Structured_Product_Market_Maker"),

    /**
     * Managed_Client
     */
    MANAGED_CLIENT((short) 9, "Managed_Client"),

    /**
     * Foreign
     */
    FOREIGN((short) 10, "Foreign"),

    /**
     * Managed_Foreign
     */
    MANAGED_FOREIGN((short) 11, "Managed_Foreign"),

    /**
     * Liquidity_Contract
     */
    LIQUIDITY_CONTRACT((short) 12, "Liquidity_Contract"),

    /**
     * Undertaking_for_Collective_Investment
     */
    UNDERTAKING_FOR_COLLECTIVE_INVESTMENT((short) 13, "Undertaking_for_Collective_Investment"),

    /**
     * Omega_Client
     */
    OMEGA_CLIENT((short) 14, "Omega_Client"),

    /**
     * Ceres_Client
     */
    CERES_CLIENT((short) 15, "Ceres_Client"),

    /**
     * accountTypeInternal
     */
    NO_VALUE((short) 255, "accountTypeInternal");

    private final short wire;

    private final String description;

    AccountTypeInternalOptional(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<AccountTypeInternalOptional> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CLIENT);
            case 2 -> Optional.of(HOUSE);
            case 3 -> Optional.of(RETAIL_LIQUIDITY_PROVIDER);
            case 4 -> Optional.of(RO);
            case 5 -> Optional.of(ASSIGNED_BROKER);
            case 6 -> Optional.of(LIQUIDITY_PROVIDER);
            case 7 -> Optional.of(RELATED_PARTY);
            case 8 -> Optional.of(STRUCTURED_PRODUCT_MARKET_MAKER);
            case 9 -> Optional.of(MANAGED_CLIENT);
            case 10 -> Optional.of(FOREIGN);
            case 11 -> Optional.of(MANAGED_FOREIGN);
            case 12 -> Optional.of(LIQUIDITY_CONTRACT);
            case 13 -> Optional.of(UNDERTAKING_FOR_COLLECTIVE_INVESTMENT);
            case 14 -> Optional.of(OMEGA_CLIENT);
            case 15 -> Optional.of(CERES_CLIENT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
