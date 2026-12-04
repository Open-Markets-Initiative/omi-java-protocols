package omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums;

/**
 * HaltReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum HaltReason {

    /**
     * Unknown
     */
    UNKNOWN((short) 0),

    /**
     * Admin
     */
    ADMIN((short) 1),

    /**
     * AdditionalInfoRequested
     */
    ADDITIONAL_INFO_REQUESTED((short) 2),

    /**
     * RegulatoryConcern
     */
    REGULATORY_CONCERN((short) 3),

    /**
     * NewsReleased
     */
    NEWS_RELEASED((short) 4),

    /**
     * MergerEffective
     */
    MERGER_EFFECTIVE((short) 5),

    /**
     * ETFComponentPricesNotAvailable
     */
    ETF_COMPONENT_PRICES_NOT_AVAILABLE((short) 6),

    /**
     * OrderImbalance
     */
    ORDER_IMBALANCE((short) 7),

    /**
     * LULDTradingPause
     */
    LULD_TRADING_PAUSE((short) 8),

    /**
     * CorporateAction
     */
    CORPORATE_ACTION((short) 9),

    /**
     * NewSecurityOffering
     */
    NEW_SECURITY_OFFERING((short) 10),

    /**
     * NewsPending
     */
    NEWS_PENDING((short) 11),

    /**
     * IntradayIndicativeValueNotAvailable
     */
    INTRADAY_INDICATIVE_VALUE_NOT_AVAILABLE((short) 12),

    /**
     * Operational
     */
    OPERATIONAL((short) 13),

    /**
     * SubPennyTrading
     */
    SUB_PENNY_TRADING((short) 14),

    /**
     * MarketWideCircuitBreakerLevel1
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_1((short) 15),

    /**
     * MarketWideCircuitBreakerLevel2
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_2((short) 16),

    /**
     * MarketWideCircuitBreakerLevel3
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_3((short) 17);

    private static final HaltReason[] BY_WIRE = new HaltReason[256];

    static {
        for (HaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    HaltReason(short wire) {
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
    public static HaltReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
