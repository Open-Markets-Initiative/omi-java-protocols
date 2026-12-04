package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.enums;

/**
 * RiskType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskType {

    /**
     * ContractVolume
     */
    CONTRACT_VOLUME((short) 1),

    /**
     * NotionalExecuted
     */
    NOTIONAL_EXECUTED((short) 2),

    /**
     * TotalTradesExecuted
     */
    TOTAL_TRADES_EXECUTED((short) 3),

    /**
     * PercentExecuted
     */
    PERCENT_EXECUTED((short) 4),

    /**
     * NumberOfBreaches
     */
    NUMBER_OF_BREACHES((short) 5),

    /**
     * AllowISOOrders
     */
    ALLOW_ISO_ORDERS((short) 6),

    /**
     * AllowOrdersInCrossedMarket
     */
    ALLOW_ORDERS_IN_CROSSED_MARKET((short) 7),

    /**
     * MaxNotional
     */
    MAX_NOTIONAL((short) 8),

    /**
     * MaxContracts
     */
    MAX_CONTRACTS((short) 9),

    /**
     * GrossNotional
     */
    GROSS_NOTIONAL((short) 10),

    /**
     * MarketOrderGrossNotional
     */
    MARKET_ORDER_GROSS_NOTIONAL((short) 11),

    /**
     * NetNotional
     */
    NET_NOTIONAL((short) 12),

    /**
     * MarketOrderNetNotional
     */
    MARKET_ORDER_NET_NOTIONAL((short) 13),

    /**
     * DuplicateOrder
     */
    DUPLICATE_ORDER((short) 14),

    /**
     * OrderRate
     */
    ORDER_RATE((short) 15),

    /**
     * AllowMarketOrders
     */
    ALLOW_MARKET_ORDERS((short) 16),

    /**
     * RestrictedUnderlier
     */
    RESTRICTED_UNDERLIER((short) 17),

    /**
     * TriggeredBreach
     */
    TRIGGERED_BREACH((short) 254);

    private static final RiskType[] BY_WIRE = new RiskType[256];

    static {
        for (RiskType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskType(short wire) {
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
    public static RiskType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
