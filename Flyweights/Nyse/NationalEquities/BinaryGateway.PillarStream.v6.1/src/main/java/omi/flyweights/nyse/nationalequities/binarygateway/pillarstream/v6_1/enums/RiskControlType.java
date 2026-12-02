package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v6_1.enums;

/**
 * Risk Control Type enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlType {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Single Order Max Qty
     */
    SINGLE_ORDER_MAX_QTY((short) 1),

    /**
     * Single Order Max Notional Value
     */
    SINGLE_ORDER_MAX_NOTIONAL_VALUE((short) 2),

    /**
     * Gross Credit – Executed
     */
    GROSS_CREDIT_EXECUTED((short) 3),

    /**
     * Gross Credit – Open
     */
    GROSS_CREDIT_OPEN((short) 4),

    /**
     * Gross Credit – Open + Executed
     */
    GROSS_CREDIT_OPEN_PLUS_EXECUTED((short) 5),

    /**
     * Maximum Duplicative Orders
     */
    MAXIMUM_DUPLICATIVE_ORDERS((short) 6),

    /**
     * Reserved for future use
     */
    RESERVED_FOR_FUTURE_USE_7((short) 7),

    /**
     * Activity-based – Rolling Transaction
     */
    ACTIVITY_ROLLING_TRANSACTION((short) 8),

    /**
     * Activity-based – Rolling Volume
     */
    ACTIVITY_ROLLING_VOLUME((short) 9),

    /**
     * Activity-based – Rolling Percentage
     */
    ACTIVITY_ROLLING_PERCENTAGE((short) 10),

    /**
     * Activity-based – Global Risk Mitigation Protection for Transaction/Volume/Percentage
     */
    ACTIVITY_GLOBAL_RISK_MITIGATION((short) 11),

    /**
     * Reserved for future use
     */
    RESERVED_FOR_FUTURE_USE_12((short) 12),

    /**
     * Reject Market Orders (except MOO &amp; MOC)
     */
    REJECT_MARKET_ORDERS((short) 13),

    /**
     * Reject MOO &amp; MOC
     */
    REJECT_MOO_AND_MOC((short) 14),

    /**
     * Not available
     */
    NOT_AVAILABLE_15((short) 15),

    /**
     * Not available
     */
    NOT_AVAILABLE_16((short) 16),

    /**
     * Reject Early Trading Session designation
     */
    REJECT_EARLY_TRADING_SESSION((short) 17),

    /**
     * Reject Late Trading Session designation
     */
    REJECT_LATE_TRADING_SESSION((short) 18),

    /**
     * Reject Restricted Symbol
     */
    REJECT_RESTRICTED_SYMBOL((short) 19),

    /**
     * Reject Sell Short for Symbol
     */
    REJECT_SELL_SHORT_FOR_SYMBOL((short) 20),

    /**
     * Reject Sell Short Exempt for Symbol
     */
    REJECT_SELL_SHORT_EXEMPT_FOR_SYMBOL((short) 21),

    /**
     * Single Order Maximum Quantity as Percentage of Symbol ADV
     */
    SINGLE_ORDER_MAX_QTY_PCT_ADV((short) 22),

    /**
     * Limit Order Price Protection Equities - Custom Limits
     */
    LOPP_EQUITIES_CUSTOM_LIMITS((short) 23),

    /**
     * Limit Order Price Protection Equities - Early/Late Trading Multiplier
     */
    LOPP_EQUITIES_EARLY_LATE_MULTIPLIER((short) 24),

    /**
     * Limit Order Price Protection Equities - Closing Only Multiplier
     */
    LOPP_EQUITIES_CLOSING_ONLY_MULTIPLIER((short) 25),

    /**
     * Limit Order Price Protection Options - Single Leg Custom Limits
     */
    LOPP_OPTIONS_SINGLE_LEG_CUSTOM_LIMITS((short) 26),

    /**
     * Limit Order Price Protection Options - Complex Custom Limits
     */
    LOPP_OPTIONS_COMPLEX_CUSTOM_LIMITS((short) 27),

    /**
     * Require LocateBroker on Sell Short and Sell Short Exempt orders
     */
    REQUIRE_LOCATE_BROKER((short) 28),

    /**
     * Order Rate Threshold – Max Orders across All Symbols
     */
    ORDER_RATE_THRESHOLD((short) 29),

    /**
     * Reject ISO IOC
     */
    REJECT_ISO_IOC((short) 30),

    /**
     * Reject ISO Day
     */
    REJECT_ISO_DAY((short) 31),

    /**
     * Reject Overnight Trading Session designation
     */
    REJECT_OVERNIGHT_TRADING_SESSION((short) 32);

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
