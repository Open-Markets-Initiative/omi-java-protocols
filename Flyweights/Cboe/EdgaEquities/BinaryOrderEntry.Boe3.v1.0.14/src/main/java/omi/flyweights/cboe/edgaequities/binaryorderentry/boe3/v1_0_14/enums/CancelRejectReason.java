package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums;

/**
 * Single character code for the cancellation Rejection reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelRejectReason {

    /**
     * Admin
     */
    ADMIN('A'),

    /**
     * Capacity Undefined
     */
    CAPACITY_UNDEFINED('C'),

    /**
     * Duplicate Identifier Eg Cl Ord Id
     */
    DUPLICATE_IDENTIFIER_EG_CL_ORD_ID('D'),

    /**
     * Size Reduction Due To Swp Restatement
     */
    SIZE_REDUCTION_DUE_TO_SWP_RESTATEMENT('E'),

    /**
     * Failed To Quote
     */
    FAILED_TO_QUOTE('F'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Incorrect Data Center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Too Late To Cancel
     */
    TOO_LATE_TO_CANCEL('J'),

    /**
     * Order Rate Threshold Exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K'),

    /**
     * Order Would Lock Or Cross Nbbo
     */
    ORDER_WOULD_LOCK_OR_CROSS_NBBO('L'),

    /**
     * Order Size Exceeded
     */
    ORDER_SIZE_EXCEEDED('M'),

    /**
     * Ran Out Of Liquidity To Execute Against
     */
    RAN_OUT_OF_LIQUIDITY_TO_EXECUTE_AGAINST('N'),

    /**
     * Cl Ord Id Doesnt Match A Known Order
     */
    CL_ORD_ID_DOESNT_MATCH_A_KNOWN_ORDER('O'),

    /**
     * Cant Modify An Order That Is Pending Fill
     */
    CANT_MODIFY_AN_ORDER_THAT_IS_PENDING_FILL('P'),

    /**
     * Waiting For First Trade
     */
    WAITING_FOR_FIRST_TRADE('Q'),

    /**
     * Routing Unavailable
     */
    ROUTING_UNAVAILABLE('R'),

    /**
     * Short Sale Price Violation
     */
    SHORT_SALE_PRICE_VIOLATION('S'),

    /**
     * Fill Would Trade Through The Nbbo
     */
    FILL_WOULD_TRADE_THROUGH_THE_NBBO('T'),

    /**
     * User Requested
     */
    USER_REQUESTED('U'),

    /**
     * Would Wash
     */
    WOULD_WASH('V'),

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
     * Risk Management Mpid Or Risk Group Id Level
     */
    RISK_MANAGEMENT_MPID_OR_RISK_GROUP_ID_LEVEL('f'),

    /**
     * Market Access Risk Limit Exceeded
     */
    MARKET_ACCESS_RISK_LIMIT_EXCEEDED('m'),

    /**
     * Max Open Orders Count Exceeded
     */
    MAX_OPEN_ORDERS_COUNT_EXCEEDED('o'),

    /**
     * Reserve Reload
     */
    RESERVE_RELOAD('r'),

    /**
     * Risk Management Symbol Level
     */
    RISK_MANAGEMENT_SYMBOL_LEVEL('s'),

    /**
     * Limit Up Limit Down Luld
     */
    LIMIT_UP_LIMIT_DOWN_LULD('u'),

    /**
     * Would Remove On Unslide
     */
    WOULD_REMOVE_ON_UNSLIDE('w'),

    /**
     * Crossed Market
     */
    CROSSED_MARKET('x'),

    /**
     * Order Received By Cboe During Replay
     */
    ORDER_RECEIVED_BY_CBOE_DURING_REPLAY('y'),

    /**
     * Session End
     */
    SESSION_END('z');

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
