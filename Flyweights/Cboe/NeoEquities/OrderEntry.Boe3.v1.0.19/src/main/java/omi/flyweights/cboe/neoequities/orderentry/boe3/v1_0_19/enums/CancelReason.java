package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Reason for the cancellation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Most rejects due to field validation errors will be reported with a reason of Admin
     */
    ADMIN('A'),

    /**
     * Duplicate Identifier
     */
    DUPLICATE_IDENTIFIER('D'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Incorrect Data Center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Order Rate Threshold Exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K'),

    /**
     * Order Would Cross Or Lock Nbbo
     */
    ORDER_WOULD_CROSS_OR_LOCK_NBBO('L'),

    /**
     * Ran Out Of Liquidity To Execute Against
     */
    RAN_OUT_OF_LIQUIDITY_TO_EXECUTE_AGAINST('N'),

    /**
     * Cl Ord Id Does Not Match A Known Order
     */
    CL_ORD_ID_DOES_NOT_MATCH_A_KNOWN_ORDER('O'),

    /**
     * User Requested
     */
    USER_REQUESTED('U'),

    /**
     * Add Liquidity Only Order Would Remove
     */
    ADD_LIQUIDITY_ONLY_ORDER_WOULD_REMOVE('W'),

    /**
     * Order Expired
     */
    ORDER_EXPIRED('X'),

    /**
     * Symbol Not Supported
     */
    SYMBOL_NOT_SUPPORTED('Y'),

    /**
     * Unforeseen Reason
     */
    UNFORESEEN_REASON('Z'),

    /**
     * Max Open Orders Count Exceeded
     */
    MAX_OPEN_ORDERS_COUNT_EXCEEDED('o'),

    /**
     * Circuit Breaker Threshold Breach Limit Up Down
     */
    CIRCUIT_BREAKER_THRESHOLD_BREACH_LIMIT_UP_DOWN('u'),

    /**
     * Order Received By Cboe Canada During Replay
     */
    ORDER_RECEIVED_BY_CBOE_CANADA_DURING_REPLAY('y'),

    /**
     * Session End
     */
    SESSION_END('z');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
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
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
