package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Specifies the type of risk control being configured
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Single order maximum quantity
     */
    SINGLE_ORDER_MAX_QTY((short) 1),

    /**
     * Single order maximum notional value
     */
    SINGLE_ORDER_MAX_NOTIONAL((short) 2),

    /**
     * Gross credit executed
     */
    GROSS_CREDIT_EXECUTED((short) 3),

    /**
     * Gross credit open
     */
    GROSS_CREDIT_OPEN((short) 4),

    /**
     * Gross credit open plus executed
     */
    GROSS_CREDIT_OPEN_AND_EXECUTED((short) 5),

    /**
     * Maximum duplicative orders
     */
    MAXIMUM_DUPLICATIVE_ORDERS((short) 6),

    /**
     * Activity-based rolling transaction limit
     */
    ACTIVITY_ROLLING_TRANSACTION((short) 8),

    /**
     * Activity-based rolling volume limit
     */
    ACTIVITY_ROLLING_VOLUME((short) 9),

    /**
     * Activity-based rolling percentage limit
     */
    ACTIVITY_ROLLING_PERCENTAGE((short) 10),

    /**
     * Global risk mitigation protection
     */
    GLOBAL_RISK_MITIGATION_PROTECTION((short) 11),

    /**
     * Reject market orders except MOO and MOC
     */
    REJECT_MARKET_ORDERS((short) 13),

    /**
     * Reject MOO and MOC orders
     */
    REJECT_MOO_AND_MOC((short) 14),

    /**
     * Reject orders for restricted symbol
     */
    REJECT_RESTRICTED_SYMBOL((short) 19),

    /**
     * Limit order price protection options single-leg custom limits
     */
    LIMIT_ORDER_PRICE_PROTECTION_OPTIONS_SINGLE_LEG((short) 26),

    /**
     * Limit order price protection options complex custom limits
     */
    LIMIT_ORDER_PRICE_PROTECTION_OPTIONS_COMPLEX((short) 27),

    /**
     * Order rate threshold across all symbols
     */
    ORDER_RATE_THRESHOLD((short) 29),

    /**
     * Reject ISO IOC orders
     */
    REJECT_ISOIOC((short) 30),

    /**
     * Reject ISO Day orders
     */
    REJECT_ISO_DAY((short) 31);

    private static final RiskControlType[] BY_WIRE = new RiskControlType[256];

    static {
        for (RiskControlType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskControlType(short wire) {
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
    public static RiskControlType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
