package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Security type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketDataSnapshotMessageSecuritytype {

    /**
     * Stocks, funds, indices and bond distribution
     */
    STOCKS_FUNDS_INDICES_AND_BOND_DISTRIBUTION((short) 1),

    /**
     * Derivatives
     */
    DERIVATIVES((short) 2),

    /**
     * Comprehensive business
     */
    COMPREHENSIVE_BUSINESS((short) 3),

    /**
     * Bonds (matched trading)
     */
    BONDS_MATCHED_TRADING((short) 12),

    /**
     * Bonds (non-matched trading)
     */
    BONDS_NONMATCHED_TRADING((short) 13),

    /**
     * External source market data
     */
    EXTERNAL_SOURCE_MARKET_DATA((short) 14);

    private static final MarketDataSnapshotMessageSecuritytype[] BY_WIRE = new MarketDataSnapshotMessageSecuritytype[256];

    static {
        for (MarketDataSnapshotMessageSecuritytype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketDataSnapshotMessageSecuritytype(short wire) {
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
    public static MarketDataSnapshotMessageSecuritytype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
