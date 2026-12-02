package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums;

/**
 * Cancel By Exchange Order ID Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelByExchangeOrderIdStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' '),

    /**
     * Duplicate Client Order Id
     */
    DUPLICATE_CLIENT_ORDER_ID('A'),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('B'),

    /**
     * Matching Engine Is Not Available
     */
    MATCHING_ENGINE_IS_NOT_AVAILABLE('C'),

    /**
     * Cannot Find Order With Specified Order Id
     */
    CANNOT_FIND_ORDER_WITH_SPECIFIED_ORDER_ID('D'),

    /**
     * Exceeded Test Symbol Throttle Or Test Symbol Not Allowed
     */
    EXCEEDED_TEST_SYMBOL_THROTTLE_OR_TEST_SYMBOL_NOT_ALLOWED('E'),

    /**
     * Routed Order Already Pending Cancel
     */
    ROUTED_ORDER_ALREADY_PENDING_CANCEL('F'),

    /**
     * Cannot Cancel Order Submitted By A Fix Session
     */
    CANNOT_CANCEL_ORDER_SUBMITTED_BY_A_FIX_SESSION('G'),

    /**
     * Invalid Order Id
     */
    INVALID_ORDER_ID('H'),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O'),

    /**
     * Request Is Not Permitted For This Session
     */
    REQUEST_IS_NOT_PERMITTED_FOR_THIS_SESSION('P'),

    /**
     * Specified Mpid Does Not Match Target Order
     */
    SPECIFIED_MPID_DOES_NOT_MATCH_TARGET_ORDER('Q'),

    /**
     * Invalid Symbol Id
     */
    INVALID_SYMBOL_ID('S'),

    /**
     * Mpid Not Permitted
     */
    MPID_NOT_PERMITTED('X'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Cancellation Request Is Routed To Another Market And Pending Completion
     */
    CANCELLATION_REQUEST_IS_ROUTED_TO_ANOTHER_MARKET_AND_PENDING_COMPLETION('c'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final CancelByExchangeOrderIdStatus[] BY_WIRE = new CancelByExchangeOrderIdStatus[256];

    static {
        for (CancelByExchangeOrderIdStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelByExchangeOrderIdStatus(char wire) {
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
    public static CancelByExchangeOrderIdStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
