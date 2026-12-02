package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Reason for the purge rejection. See Section 4.4 - Order Reason Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PurgeRejectReason {

    /**
     * Most rejects due to field validation errors will be reported with a reason of Admin.
     */
    ADMIN('A'),

    /**
     * Duplicate ClOrdID detected. Note that Cboe Australia will not detect every possible occurrence of a duplicate by a participant.
     */
    DUPLICATE_IDENTIFIER_EG_CL_ORD_ID('D'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Message directed to the DR data centre
     */
    INCORRECT_DATA_CENTRE('I'),

    /**
     * Order Rate Threshold Exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K'),

    /**
     * Order Would Lock Or Cross Nbbo
     */
    ORDER_WOULD_LOCK_OR_CROSS_NBBO('L'),

    /**
     * Cancel reason for the unexecuted size of an IOC/FOK order.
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
     * Cancellation of an expired GTD order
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
     * Order Received By Cboe Australia During Replay
     */
    ORDER_RECEIVED_BY_CBOE_AUSTRALIA_DURING_REPLAY('y'),

    /**
     * Session End
     */
    SESSION_END('z');

    private static final PurgeRejectReason[] BY_WIRE = new PurgeRejectReason[256];

    static {
        for (PurgeRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PurgeRejectReason(char wire) {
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
    public static PurgeRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
