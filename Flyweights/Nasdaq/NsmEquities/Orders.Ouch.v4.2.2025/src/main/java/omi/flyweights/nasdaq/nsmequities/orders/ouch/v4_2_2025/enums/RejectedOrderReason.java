package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums;

/**
 * The reason the order was rejected. See currently supported Rejected Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectedOrderReason {

    /**
     * Risk: Restricted Stock
     */
    RISK_RESTRICTED_STOCK('a'),

    /**
     * Risk: Short Sell Restricted
     */
    RISK_SHORT_SELL_RESTRICTED('b'),

    /**
     * Risk: Order Type Restricted
     */
    RISK_ORDER_TYPE_RESTRICTED('c'),

    /**
     * NASDAQ is closed
     */
    NASDAQ_IS_CLOSED('C'),

    /**
     * Risk: Exceeds ADV Limit
     */
    RISK_EXCEEDS_ADV_LIMIT('d'),

    /**
     * Invalid Display Type - Sent when Display Type entered cannot be accepted in current circumstances and can't be simply converted to a valid Display Type.
     */
    INVALID_DISPLAY_TYPE('D'),

    /**
     * Risk: Fat Finger
     */
    RISK_FAT_FINGER('e'),

    /**
     * Halted — There is currently a trading halt so no orders can be accepted in this stock at this time.
     */
    HALTED('H'),

    /**
     * Requested firm not authorized for requested clearing type on this account — To authorize additional firms, use the NASDAQ Service Bureau Agreement.
     */
    REQUESTED_FIRM_NOT_AUTHORIZED_FOR_REQUESTED_CLEARING_TYPE_ON_THIS_ACCOUNT('L'),

    /**
     * Risk: Max Shares Exceeded
     */
    RISK_MAX_SHARES_EXCEEDED('m'),

    /**
     * Outside of permitted times for requested clearing type
     */
    OUTSIDE_OF_PERMITTED_TIMES('M'),

    /**
     * Risk: Max Notional Exceeded
     */
    RISK_MAX_NOTIONAL_EXCEEDED('n'),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM('N'),

    /**
     * There is no reference price in the 9:28 a.m. ET NOII dissemination and no previous day’s closing price, or there is no reference price in the 3:50 p.m. and 3:55 p.m. ET NOII dissemination, and so no LOO or LOC orders, respectively, can be accepted in this stock at this time
     */
    THERE_IS_NO_REFERENCE_PRICE('o'),

    /**
     * Other
     */
    OTHER('O'),

    /**
     * Midpoint Peg orders are not accepted in a crossed market
     */
    MIDPOINT_PEG_ORDERS_ARE_NOT_ACCEPTED('q'),

    /**
     * Risk: Market Impact
     */
    RISK_MARKET_IMPACT('r'),

    /**
     * This order is not allowed in this type of cross (stock or time restrictions)
     */
    THIS_ORDER_IS_NOT_ALLOWED_IN_THIS_TYPE_OF_CROSS('R'),

    /**
     * Invalid stock — The stock field must be a valid issue, tradable on NASDAQ.
     */
    INVALID_STOCK('S'),

    /**
     * Test Mode — This OUCH Account is configured for test mode and is not able to accept orders in non-TEST securities.
     */
    TEST_MODE('T'),

    /**
     * LOO Order priced more aggressively than either the 9:28 a.m. ET NOII reference price or the previous day’s closing price; or LOC Order priced more aggressively than either the 3:50 p.m. or 3:55 p.m. NOII reference prices
     */
    ORDER_PRICED_MORE_AGGRESSIVELY('u'),

    /**
     * Risk: Aggregate Exposure Exceeded
     */
    RISK_AGGREGATE_EXPOSURE_EXCEEDED('v'),

    /**
     * Retail Not Allowed
     */
    RETAIL_NOT_ALLOWED('V'),

    /**
     * Risk: Symbol Message Rate Restriction
     */
    RISK_SYMBOL_MESSAGE_RATE_RESTRICTION('w'),

    /**
     * Invalid Midpoint Post Only Price
     */
    INVALID_MIDPOINT('W'),

    /**
     * Risk: Port Message Rate Restriction
     */
    RISK_PORT_MESSAGE_RATE_RESTRICTION('x'),

    /**
     * Invalid price
     */
    INVALID_PRICE('X'),

    /**
     * Risk: Duplicate Message Rate Restriction
     */
    RISK_DUPLICATE_MESSAGE_RATE_RESTRICTION('y'),

    /**
     * Shares exceeds configured safety threshold — The number of shares entered must be less than the safety threshold configured for this Account. The safety threshold can be added/updated through NASDAQ Subscriber Services.
     */
    SHARES_EXCEEDS_CONFIGURED_SAFETY_THRESHOLD('Z');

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
