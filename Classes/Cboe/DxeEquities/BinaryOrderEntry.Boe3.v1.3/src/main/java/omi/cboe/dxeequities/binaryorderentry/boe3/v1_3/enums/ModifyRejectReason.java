package omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.enums;

import java.util.Optional;

/**
 * Reason for a modify rejection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModifyRejectReason {

    /**
     * Order accepted or operation completed successfully
     */
    SUCCESS(' ', "Order accepted or operation completed successfully"),

    /**
     * Administrative rejection. Covers validation failures, configuration issues, and trading hours violations
     */
    ADMINISTRATIVE_REJECTION('A', "Administrative rejection. Covers validation failures, configuration issues, and trading hours violations"),

    /**
     * Duplicate identifier (e.g. duplicate ClOrdID)
     */
    DUPLICATE_IDENTIFIER('D', "Duplicate identifier (e.g. duplicate ClOrdID)"),

    /**
     * Symbol is halted
     */
    HALTED('H', "Symbol is halted"),

    /**
     * Data centre inactive
     */
    DATA_CENTRE_INACTIVE('I', "Data centre inactive"),

    /**
     * Order rate threshold exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K', "Order rate threshold exceeded"),

    /**
     * Order would lock or cross the market, or price exceeds the collar or crossing range
     */
    WOULD_LOCK_OR_CROSS('L', "Order would lock or cross the market, or price exceeds the collar or crossing range"),

    /**
     * Order price and size exceeds the maximum permitted value
     */
    ORDER_PRICE_AND_SIZE_EXCEEDED('M', "Order price and size exceeds the maximum permitted value"),

    /**
     * No liquidity available for execution (e.g. IOC order with unfilled remainder)
     */
    NO_LIQUIDITY_AVAILABLE('N', "No liquidity available for execution (e.g. IOC order with unfilled remainder)"),

    /**
     * Supplied order identifier does not match a known order
     */
    UNKNOWN_ORDER('O', "Supplied order identifier does not match a known order"),

    /**
     * Order would cause a trade-through violation
     */
    WOULD_TRADE_THROUGH('T', "Order would cause a trade-through violation"),

    /**
     * User-requested cancellation
     */
    USER_REQUESTED('U', "User-requested cancellation"),

    /**
     * Execution would cause a wash trade
     */
    WOULD_WASH('V', "Execution would cause a wash trade"),

    /**
     * Add-liquidity-only order would have removed liquidity
     */
    ADD_LIQUIDITY_ONLY_WOULD_REMOVE('W', "Add-liquidity-only order would have removed liquidity"),

    /**
     * Order has expired
     */
    ORDER_EXPIRED('X', "Order has expired"),

    /**
     * Symbol not supported
     */
    SYMBOL_NOT_SUPPORTED('Y', "Symbol not supported"),

    /**
     * Technical failure or other unforeseen reason
     */
    UNFORESEEN_REASON('Z', "Technical failure or other unforeseen reason"),

    /**
     * Risk management trigger at firm level (clearing firm lockout)
     */
    RISK_MANAGEMENT_FIRM_LEVEL('f', "Risk management trigger at firm level (clearing firm lockout)"),

    /**
     * Cannot cancel locked marketable order during an active periodic auction
     */
    LOCKED_IN_PERIODIC_AUCTION('k', "Cannot cancel locked marketable order during an active periodic auction"),

    /**
     * Order fails the Large In Scale (LIS) size check
     */
    LARGE_IN_SCALE_CHECK_FAILED('l', "Order fails the Large In Scale (LIS) size check"),

    /**
     * Maximum notional value, Average Daily Turnover check, pre-trade notional exposure, or an iceberg order below the minimum notional value
     */
    RISK_LIMIT_EXCEEDED('m', "Maximum notional value, Average Daily Turnover check, pre-trade notional exposure, or an iceberg order below the minimum notional value"),

    /**
     * Maximum number of open orders exceeded
     */
    MAX_OPEN_ORDERS_EXCEEDED('o', "Maximum number of open orders exceeded"),

    /**
     * Static collar breach or volatility interrupt
     */
    STATIC_COLLAR_BREACH_OR_VOLATILITY_INTERRUPT('p', "Static collar breach or volatility interrupt"),

    /**
     * Risk management trigger at symbol level (symbol lockout), or duplicative order protection
     */
    RISK_MANAGEMENT_SYMBOL_LEVEL('s', "Risk management trigger at symbol level (symbol lockout), or duplicative order protection"),

    /**
     * Order rejected due to the double volume cap mechanism
     */
    DOUBLE_VOLUME_CAP('v', "Order rejected due to the double volume cap mechanism"),

    /**
     * Order received during replay
     */
    RECEIVED_DURING_REPLAY('y', "Order received during replay"),

    /**
     * Trading session has ended
     */
    SESSION_END('z', "Trading session has ended"),

    /**
     * Risk management trigger at EFID group level
     */
    RISK_MANAGEMENT_EFID_GROUP_LEVEL('+', "Risk management trigger at EFID group level");

    private final char wire;

    private final String description;

    ModifyRejectReason(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<ModifyRejectReason> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESS);
            case 'A' -> Optional.of(ADMINISTRATIVE_REJECTION);
            case 'D' -> Optional.of(DUPLICATE_IDENTIFIER);
            case 'H' -> Optional.of(HALTED);
            case 'I' -> Optional.of(DATA_CENTRE_INACTIVE);
            case 'K' -> Optional.of(ORDER_RATE_THRESHOLD_EXCEEDED);
            case 'L' -> Optional.of(WOULD_LOCK_OR_CROSS);
            case 'M' -> Optional.of(ORDER_PRICE_AND_SIZE_EXCEEDED);
            case 'N' -> Optional.of(NO_LIQUIDITY_AVAILABLE);
            case 'O' -> Optional.of(UNKNOWN_ORDER);
            case 'T' -> Optional.of(WOULD_TRADE_THROUGH);
            case 'U' -> Optional.of(USER_REQUESTED);
            case 'V' -> Optional.of(WOULD_WASH);
            case 'W' -> Optional.of(ADD_LIQUIDITY_ONLY_WOULD_REMOVE);
            case 'X' -> Optional.of(ORDER_EXPIRED);
            case 'Y' -> Optional.of(SYMBOL_NOT_SUPPORTED);
            case 'Z' -> Optional.of(UNFORESEEN_REASON);
            case 'f' -> Optional.of(RISK_MANAGEMENT_FIRM_LEVEL);
            case 'k' -> Optional.of(LOCKED_IN_PERIODIC_AUCTION);
            case 'l' -> Optional.of(LARGE_IN_SCALE_CHECK_FAILED);
            case 'm' -> Optional.of(RISK_LIMIT_EXCEEDED);
            case 'o' -> Optional.of(MAX_OPEN_ORDERS_EXCEEDED);
            case 'p' -> Optional.of(STATIC_COLLAR_BREACH_OR_VOLATILITY_INTERRUPT);
            case 's' -> Optional.of(RISK_MANAGEMENT_SYMBOL_LEVEL);
            case 'v' -> Optional.of(DOUBLE_VOLUME_CAP);
            case 'y' -> Optional.of(RECEIVED_DURING_REPLAY);
            case 'z' -> Optional.of(SESSION_END);
            case '+' -> Optional.of(RISK_MANAGEMENT_EFID_GROUP_LEVEL);
            default -> Optional.empty();
        };
    }
}
