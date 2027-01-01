package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.enums;

/**
 * Reason for a cancel rejection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelRejectReason {

    /**
     * Order accepted or operation completed successfully
     */
    SUCCESS(' '),

    /**
     * Administrative rejection. Covers validation failures, configuration issues, and trading hours violations
     */
    ADMINISTRATIVE_REJECTION('A'),

    /**
     * Duplicate identifier (e.g. duplicate ClOrdID)
     */
    DUPLICATE_IDENTIFIER('D'),

    /**
     * Symbol is halted
     */
    HALTED('H'),

    /**
     * Data centre inactive
     */
    DATA_CENTRE_INACTIVE('I'),

    /**
     * Order rate threshold exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K'),

    /**
     * Order would lock or cross the market, or price exceeds the collar or crossing range
     */
    WOULD_LOCK_OR_CROSS('L'),

    /**
     * Order price and size exceeds the maximum permitted value
     */
    ORDER_PRICE_AND_SIZE_EXCEEDED('M'),

    /**
     * No liquidity available for execution (e.g. IOC order with unfilled remainder)
     */
    NO_LIQUIDITY_AVAILABLE('N'),

    /**
     * Supplied order identifier does not match a known order
     */
    UNKNOWN_ORDER('O'),

    /**
     * Order would cause a trade-through violation
     */
    WOULD_TRADE_THROUGH('T'),

    /**
     * User-requested cancellation
     */
    USER_REQUESTED('U'),

    /**
     * Execution would cause a wash trade
     */
    WOULD_WASH('V'),

    /**
     * Add-liquidity-only order would have removed liquidity
     */
    ADD_LIQUIDITY_ONLY_WOULD_REMOVE('W'),

    /**
     * Order has expired
     */
    ORDER_EXPIRED('X'),

    /**
     * Symbol not supported
     */
    SYMBOL_NOT_SUPPORTED('Y'),

    /**
     * Technical failure or other unforeseen reason
     */
    UNFORESEEN_REASON('Z'),

    /**
     * Risk management trigger at firm level (clearing firm lockout)
     */
    RISK_MANAGEMENT_FIRM_LEVEL('f'),

    /**
     * Cannot cancel locked marketable order during an active periodic auction
     */
    LOCKED_IN_PERIODIC_AUCTION('k'),

    /**
     * Order fails the Large In Scale (LIS) size check
     */
    LARGE_IN_SCALE_CHECK_FAILED('l'),

    /**
     * Maximum notional value, Average Daily Turnover check, pre-trade notional exposure, or an iceberg order below the minimum notional value
     */
    RISK_LIMIT_EXCEEDED('m'),

    /**
     * Maximum number of open orders exceeded
     */
    MAX_OPEN_ORDERS_EXCEEDED('o'),

    /**
     * Static collar breach or volatility interrupt
     */
    STATIC_COLLAR_BREACH_OR_VOLATILITY_INTERRUPT('p'),

    /**
     * Risk management trigger at symbol level (symbol lockout), or duplicative order protection
     */
    RISK_MANAGEMENT_SYMBOL_LEVEL('s'),

    /**
     * Order rejected due to the double volume cap mechanism
     */
    DOUBLE_VOLUME_CAP('v'),

    /**
     * Order received during replay
     */
    RECEIVED_DURING_REPLAY('y'),

    /**
     * Trading session has ended
     */
    SESSION_END('z'),

    /**
     * Risk management trigger at EFID group level
     */
    RISK_MANAGEMENT_EFID_GROUP_LEVEL('+');

    private static final CancelRejectReason[] BY_WIRE = new CancelRejectReason[256];

    static {
        for (CancelRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelRejectReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CancelRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
