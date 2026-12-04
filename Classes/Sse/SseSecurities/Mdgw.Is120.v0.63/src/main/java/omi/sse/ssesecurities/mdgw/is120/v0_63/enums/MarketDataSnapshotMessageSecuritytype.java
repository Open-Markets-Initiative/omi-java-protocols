package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Security type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketDataSnapshotMessageSecuritytype {

    /**
     * Stocks, funds, indices and bond distribution
     */
    STOCKS_FUNDS_INDICES_AND_BOND_DISTRIBUTION((short) 1, "Stocks, funds, indices and bond distribution"),

    /**
     * Derivatives
     */
    DERIVATIVES((short) 2, "Derivatives"),

    /**
     * Comprehensive business
     */
    COMPREHENSIVE_BUSINESS((short) 3, "Comprehensive business"),

    /**
     * Bonds (matched trading)
     */
    BONDS_MATCHED_TRADING((short) 12, "Bonds (matched trading)"),

    /**
     * Bonds (non-matched trading)
     */
    BONDS_NONMATCHED_TRADING((short) 13, "Bonds (non-matched trading)"),

    /**
     * External source market data
     */
    EXTERNAL_SOURCE_MARKET_DATA((short) 14, "External source market data");

    private final short wire;

    private final String description;

    MarketDataSnapshotMessageSecuritytype(short wire, String description) {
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
    public static Optional<MarketDataSnapshotMessageSecuritytype> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(STOCKS_FUNDS_INDICES_AND_BOND_DISTRIBUTION);
            case 2 -> Optional.of(DERIVATIVES);
            case 3 -> Optional.of(COMPREHENSIVE_BUSINESS);
            case 12 -> Optional.of(BONDS_MATCHED_TRADING);
            case 13 -> Optional.of(BONDS_NONMATCHED_TRADING);
            case 14 -> Optional.of(EXTERNAL_SOURCE_MARKET_DATA);
            default -> Optional.empty();
        };
    }
}
