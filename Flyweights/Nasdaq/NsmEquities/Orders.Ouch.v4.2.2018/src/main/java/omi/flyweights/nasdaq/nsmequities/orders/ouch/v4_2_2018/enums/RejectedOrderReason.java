package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums;

/**
 * The reason the order was rejected. See currently supported Rejected Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectedOrderReason {

    /**
     * Test Mode — This OUCH Account is configured for test mode and is not able to accept orders in non-TEST securities.
     */
    TEST_MODE('T'),

    /**
     * Halted — There is currently a trading halt so no orders can be accepted in this stock at this time.
     */
    HALTED('H'),

    /**
     * Shares exceeds configured safety threshold — The number of shares entered must be less than the safety threshold configured for this Account. The safety threshold can be added/updated through NASDAQ Subscriber Services.
     */
    SHARES_EXCEEDS_CONFIGURED_SAFETY_THRESHOLD('Z'),

    /**
     * Invalid stock — The stock field must be a valid issue, tradable on NASDAQ.
     */
    INVALID_STOCK('S'),

    /**
     * Invalid Display Type — Sent when Display Type Entered cannot be accepted in current circumstances and can’t be simply converted to a valid Display Type.
     */
    INVALID_DISPLAY_TYPE('D'),

    /**
     * NASDAQ is closed.
     */
    NASDAQ_IS_CLOSED('C'),

    /**
     * Requested firm not authorized for requested clearing type on this account — To authorize additional firms, use the NASDAQ Service Bureau Agreement.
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
    INVALID_MINIMUM('N'),

    /**
     * Other
     */
    OTHER('O'),

    /**
     * Invalid Mid-point Post Only Price
     */
    INVALID_MIDPOINT('W'),

    /**
     * There is no reference price in the first NOII dissemination and so no LOC orders can be accepted in this stock at this time
     */
    THERE_IS_NO_REFERENCE_PRICE('o'),

    /**
     * Midpoint Peg orders are not accepted in a crossed market
     */
    MIDPOINT_PEG_ORDERS_ARE_NOT_ACCEPTED('q'),

    /**
     * LOC Order priced more aggressively than the first NOII reference price
     */
    LOC_ORDER_PRICED_MORE_AGGRESSIVELY('u'),

    /**
     * Reject All enabled
     */
    REJECT('a'),

    /**
     * Easy to Borrow (ETB) reject
     */
    EASY_TO_BORROW_ETB('b'),

    /**
     * Restricted symbol list reject
     */
    RESTRICTED('c'),

    /**
     * ISO order restriction
     */
    ISO('d'),

    /**
     * Odd lot order restriction
     */
    ODD('e'),

    /**
     * Mid-Point order restriction
     */
    MID_POINT('f'),

    /**
     * Pre-Market order restriction
     */
    PRE_MARKET('g'),

    /**
     * Post market order restriction
     */
    POST_MARKET('h'),

    /**
     * Short sale order restriction
     */
    SHORT_SALE('i'),

    /**
     * On Open order restriction
     */
    ON_OPEN('j'),

    /**
     * On Close order restriction
     */
    ON_CLOSE('k'),

    /**
     * Two sided quote reject
     */
    TWO_SIDED('l'),

    /**
     * Exceeded shares limit
     */
    EXCEEDED_SHARES_LIMIT('m'),

    /**
     * Exceeded dollar value limit
     */
    EXCEEDED_DOLLAR_VALUE_LIMIT('n');

    private static final RejectedOrderReason[] BY_WIRE = new RejectedOrderReason[256];

    static {
        for (RejectedOrderReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectedOrderReason(char wire) {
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
    public static RejectedOrderReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
