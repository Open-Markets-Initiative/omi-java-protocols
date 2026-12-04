package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Specifies the type of risk control being configured
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 0, "Not applicable"),

    /**
     * Single order maximum quantity
     */
    SINGLE_ORDER_MAX_QTY((short) 1, "Single order maximum quantity"),

    /**
     * Single order maximum notional value
     */
    SINGLE_ORDER_MAX_NOTIONAL((short) 2, "Single order maximum notional value"),

    /**
     * Gross credit executed
     */
    GROSS_CREDIT_EXECUTED((short) 3, "Gross credit executed"),

    /**
     * Gross credit open
     */
    GROSS_CREDIT_OPEN((short) 4, "Gross credit open"),

    /**
     * Gross credit open plus executed
     */
    GROSS_CREDIT_OPEN_AND_EXECUTED((short) 5, "Gross credit open plus executed"),

    /**
     * Maximum duplicative orders
     */
    MAXIMUM_DUPLICATIVE_ORDERS((short) 6, "Maximum duplicative orders"),

    /**
     * Activity-based rolling transaction limit
     */
    ACTIVITY_ROLLING_TRANSACTION((short) 8, "Activity-based rolling transaction limit"),

    /**
     * Activity-based rolling volume limit
     */
    ACTIVITY_ROLLING_VOLUME((short) 9, "Activity-based rolling volume limit"),

    /**
     * Activity-based rolling percentage limit
     */
    ACTIVITY_ROLLING_PERCENTAGE((short) 10, "Activity-based rolling percentage limit"),

    /**
     * Global risk mitigation protection
     */
    GLOBAL_RISK_MITIGATION_PROTECTION((short) 11, "Global risk mitigation protection"),

    /**
     * Reject market orders except MOO and MOC
     */
    REJECT_MARKET_ORDERS((short) 13, "Reject market orders except MOO and MOC"),

    /**
     * Reject MOO and MOC orders
     */
    REJECT_MOO_AND_MOC((short) 14, "Reject MOO and MOC orders"),

    /**
     * Reject orders for restricted symbol
     */
    REJECT_RESTRICTED_SYMBOL((short) 19, "Reject orders for restricted symbol"),

    /**
     * Limit order price protection options single-leg custom limits
     */
    LIMIT_ORDER_PRICE_PROTECTION_OPTIONS_SINGLE_LEG((short) 26, "Limit order price protection options single-leg custom limits"),

    /**
     * Limit order price protection options complex custom limits
     */
    LIMIT_ORDER_PRICE_PROTECTION_OPTIONS_COMPLEX((short) 27, "Limit order price protection options complex custom limits"),

    /**
     * Order rate threshold across all symbols
     */
    ORDER_RATE_THRESHOLD((short) 29, "Order rate threshold across all symbols"),

    /**
     * Reject ISO IOC orders
     */
    REJECT_ISOIOC((short) 30, "Reject ISO IOC orders"),

    /**
     * Reject ISO Day orders
     */
    REJECT_ISO_DAY((short) 31, "Reject ISO Day orders");

    private final short wire;

    private final String description;

    RiskControlType(short wire, String description) {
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
    public static Optional<RiskControlType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(SINGLE_ORDER_MAX_QTY);
            case 2 -> Optional.of(SINGLE_ORDER_MAX_NOTIONAL);
            case 3 -> Optional.of(GROSS_CREDIT_EXECUTED);
            case 4 -> Optional.of(GROSS_CREDIT_OPEN);
            case 5 -> Optional.of(GROSS_CREDIT_OPEN_AND_EXECUTED);
            case 6 -> Optional.of(MAXIMUM_DUPLICATIVE_ORDERS);
            case 8 -> Optional.of(ACTIVITY_ROLLING_TRANSACTION);
            case 9 -> Optional.of(ACTIVITY_ROLLING_VOLUME);
            case 10 -> Optional.of(ACTIVITY_ROLLING_PERCENTAGE);
            case 11 -> Optional.of(GLOBAL_RISK_MITIGATION_PROTECTION);
            case 13 -> Optional.of(REJECT_MARKET_ORDERS);
            case 14 -> Optional.of(REJECT_MOO_AND_MOC);
            case 19 -> Optional.of(REJECT_RESTRICTED_SYMBOL);
            case 26 -> Optional.of(LIMIT_ORDER_PRICE_PROTECTION_OPTIONS_SINGLE_LEG);
            case 27 -> Optional.of(LIMIT_ORDER_PRICE_PROTECTION_OPTIONS_COMPLEX);
            case 29 -> Optional.of(ORDER_RATE_THRESHOLD);
            case 30 -> Optional.of(REJECT_ISOIOC);
            case 31 -> Optional.of(REJECT_ISO_DAY);
            default -> Optional.empty();
        };
    }
}
