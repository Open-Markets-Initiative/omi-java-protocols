package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums;

/**
 * Reason for the order cancellation. See Reason Codes for a list of possible reasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelRejectReason {

    /**
     * Admin
     */
    ADMIN('A'),

    /**
     * Capacity undefined
     */
    CAPACITY_UNDEFINED('C'),

    /**
     * Duplicate identifier (e.g., ClOrdID)
     */
    DUPLICATE_IDENTIFIER('D'),

    /**
     * Size reduction due to SWP restatement
     */
    SIZE_REDUCTION_DUE_TO_SWP_RESTATEMENT('E'),

    /**
     * Failed to quote
     */
    FAILED_TO_QUOTE('F'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Incorrect data center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Too late to cancel
     */
    TOO_LATE_TO_CANCEL('J'),

    /**
     * Order rate threshold exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K'),

    /**
     * Order would lock or cross NBBO
     */
    ORDER_WOULD_LOCK_OR_CROSS_NBBO('L'),

    /**
     * Order size exceeded
     */
    ORDER_SIZE_EXCEEDED('M'),

    /**
     * Ran out of liquidity to execute against
     */
    RAN_OUT_OF_LIQUIDITY_TO_EXECUTE_AGAINST('N'),

    /**
     * ClOrdID doesn't match a known order
     */
    CL_ORD_ID_DOESNT_MATCH_A_KNOWN_ORDER('O'),

    /**
     * Can't modify an order that is pending fill
     */
    CANT_MODIFY_AN_ORDER_THAT_IS_PENDING_FILL('P'),

    /**
     * Waiting for first trade
     */
    WAITING_FOR_FIRST_TRADE('Q'),

    /**
     * Routing Unavailable
     */
    ROUTING_UNAVAILABLE('R'),

    /**
     * Short sale price violation
     */
    SHORT_SALE_PRICE_VIOLATION('S'),

    /**
     * Fill would trade through the NBBO
     */
    FILL_WOULD_TRADE_THROUGH_THE_NBBO('T'),

    /**
     * User requested
     */
    USER_REQUESTED('U'),

    /**
     * Would wash
     */
    WOULD_WASH('V'),

    /**
     * Add liquidity only order would remove
     */
    ADD_LIQUIDITY_ONLY_ORDER_WOULD_REMOVE('W'),

    /**
     * Order expired
     */
    ORDER_EXPIRED('X'),

    /**
     * Symbol not supported
     */
    SYMBOL_NOT_SUPPORTED('Y'),

    /**
     * Unforeseen reason
     */
    UNFORESEEN_REASON('Z'),

    /**
     * Risk management MPID or RiskGroupID level
     */
    RISK_MANAGEMENT_MPID_OR_RISK_GROUP_ID_LEVEL('f'),

    /**
     * Market access risk limit exceeded
     */
    MARKET_ACCESS_RISK_LIMIT_EXCEEDED('m'),

    /**
     * Max open orders count exceeded
     */
    MAX_OPEN_ORDERS_COUNT_EXCEEDED('o'),

    /**
     * Reserve reload
     */
    RESERVE_RELOAD('r'),

    /**
     * Risk management symbol level
     */
    RISK_MANAGEMENT_SYMBOL_LEVEL('s'),

    /**
     * Limit Up Limit Down (LULD)
     */
    LIMIT_UP_LIMIT_DOWN('u'),

    /**
     * Would remove on unslide
     */
    WOULD_REMOVE_ON_UNSLIDE('w'),

    /**
     * Crossed market
     */
    CROSSED_MARKET('x'),

    /**
     * Order received by Cboe during replay
     */
    ORDER_RECEIVED_BY_CBOE_DURING_REPLAY('y');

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
