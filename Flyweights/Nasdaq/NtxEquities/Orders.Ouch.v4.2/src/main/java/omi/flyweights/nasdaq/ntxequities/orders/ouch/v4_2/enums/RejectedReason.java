package omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.enums;

/**
 * The reason the order was rejected. See currently supported Rejected Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectedReason {

    /**
     * Test Mode — This OUCH Account is configured for test mode and is not able to accept orders in non-TEST securities.
     */
    TEST_MODE('T'),

    /**
     * Halted — There is currently a trading halt so no orders can be accepted in this stock at this time.
     */
    HALTED('H'),

    /**
     * Shares exceeds configured safety threshold — The number of shares entered must be less than the safety threshold configured for this Account. The safety threshold can be added/updated through NASDAQ OMX BX Subscriber Services.
     */
    SHARES_EXCEEDS_CONFIGURED_SAFETY_THRESHOLD('Z'),

    /**
     * Invalid stock — The stock field must be a valid issue, tradable on NASDAQ OMX BX.
     */
    INVALID_STOCK('S'),

    /**
     * Invalid Display Type — Sent when Display Type Entered cannot be accepted in current circumstances and can’t be simply converted to a valid Display Type.
     */
    INVALID_DISPLAY_TYPE('D'),

    /**
     * NASDAQ OMX BX is closed.
     */
    NASDAQ_OMX_BX_IS_CLOSED('C'),

    /**
     * Requested firm not authorized for requested clearing type on this account — To authorize additional firms, use the NASDAQ OMX BX Service Bureau Agreement.
     */
    REQUESTED_FIRM_NOT_AUTHORIZED_FOR_REQUESTED_CLEARING_TYPE_ON_THIS_ACCOUNT('L'),

    /**
     * Outside of permitted times for requested clearing type
     */
    OUTSIDE_OF_PERMITTED_TIMES('M'),

    /**
     * This order is not allowed in this type of cross (stock or time restrictions).
     */
    THIS_ORDER_IS_NOT_ALLOWED_IN_THIS_TYPE_OF_CROSS('R'),

    /**
     * Invalid price
     */
    INVALID_PRICE('X'),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM_QUANTITY('N'),

    /**
     * Invalid Mid-point Post Only Price
     */
    INVALID_MIDPOINT('W'),

    /**
     * Midpoint Peg orders are not accepted in a crossed market
     */
    MIDPOINT_PEG_ORDERS_ARE_NOT_ACCEPTED('q'),

    /**
     * Reject All enabled
     */
    REJECT_ALL_ENABLED('a'),

    /**
     * Easy to Borrow (ETB) reject
     */
    EASY_TO_BORROW_REJECT('b'),

    /**
     * Restricted symbol list reject
     */
    RESTRICTED_SYMBOL_LIST_REJECT('c'),

    /**
     * ISO order restriction
     */
    ISO_ORDER_RESTRICTION('d'),

    /**
     * Odd lot order restriction
     */
    ODD_LOT_ORDER_RESTRICTION('e'),

    /**
     * Mid-Point order restriction
     */
    MID_POINT_ORDER_RESTRICTION('f'),

    /**
     * Pre-Market order restriction
     */
    PRE_MARKET_ORDER_RESTRICTION('g'),

    /**
     * Post market order restriction
     */
    POST_MARKET_ORDER_RESTRICTION('h'),

    /**
     * Short sale order restriction
     */
    SHORT_SALE_ORDER_RESTRICTION('i'),

    /**
     * On Open order restriction
     */
    ON_OPEN_ORDER_RESTRICTION('j'),

    /**
     * On Close order restriction
     */
    ON_CLOSE_ORDER_RESTRICTION('k'),

    /**
     * Two sided quote reject
     */
    TWO_SIDED_QUOTE_REJECT('l'),

    /**
     * Exceeded shares limit
     */
    EXCEEDED_SHARES_LIMIT('m'),

    /**
     * Exceeded dollar value limit
     */
    EXCEEDED_DOLLAR_VALUE_LIMIT('n');

    private static final RejectedReason[] BY_WIRE = new RejectedReason[256];

    static {
        for (RejectedReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectedReason(char wire) {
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
    public static RejectedReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
