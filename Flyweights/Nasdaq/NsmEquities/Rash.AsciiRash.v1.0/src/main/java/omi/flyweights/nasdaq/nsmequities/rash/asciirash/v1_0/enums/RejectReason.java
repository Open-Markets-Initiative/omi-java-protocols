package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0.enums;

/**
 * See Rejected Order Reasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectReason {

    /**
     * No Shares Found for Routing
     */
    NO_SHARES_FOUND_FOR_ROUTING('Y'),

    /**
     * NASDAQ is Closed
     */
    NASDAQ_IS_CLOSED('C'),

    /**
     * Invalid Order Side
     */
    INVALID_ORDER_SIDE('I'),

    /**
     * Invalid Peg
     */
    INVALID_PEG('E'),

    /**
     * Invalid Firm
     */
    INVALID_FIRM('L'),

    /**
     * Quantity Exceeds Threshold
     */
    QUANTITY_EXCEEDS_THRESHOLD('Z'),

    /**
     * Other. A reason not contemplated in this version of RASH.
     */
    OTHER('O'),

    /**
     * Quote not available for pegged order.
     */
    QUOTE_NOT_AVAILABLE_FOR_PEGGED_ORDER('B'),

    /**
     * Pegging Not Allowed
     */
    PEGGING_NOT_ALLOWED('P'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('X'),

    /**
     * Destination Not Available
     */
    DESTINATION_NOT_AVAILABLE('G'),

    /**
     * Processing Error
     */
    PROCESSING_ERROR('J'),

    /**
     * Invalid Routing Instructions
     */
    INVALID_ROUTING_INSTRUCTIONS('N'),

    /**
     * Invalid Display value
     */
    INVALID_DISPLAY_VALUE('D'),

    /**
     * Outside of Permitted Times for Clearing Destination
     */
    OUTSIDE_OF_PERMITTED_TIMES_FOR_CLEARING_DESTINATION('M'),

    /**
     * Security is Halted
     */
    SECURITY_IS_HALTED('H'),

    /**
     * Invalid Symbol
     */
    INVALID_SYMBOL('S'),

    /**
     * Invalid Order Quantity
     */
    INVALID_ORDER_QUANTITY('Q'),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM_QUANTITY('K'),

    /**
     * Invalid Destination
     */
    INVALID_DESTINATION('W'),

    /**
     * Advance Features Not Allowed
     */
    ADVANCE_FEATURES_NOT_ALLOWED('A'),

    /**
     * Possible Duplicate Order
     */
    POSSIBLE_DUPLICATE_ORDER('U'),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE('V'),

    /**
     * Test Mode
     */
    TEST_MODE('T'),

    /**
     * Routing Not Allowed
     */
    ROUTING_NOT_ALLOWED('R'),

    /**
     * Order not marketable; Conflicting instructions; Improper cross type
     */
    ORDER_NOT_MARKETABLE('F'),

    /**
     * There is no reference price in the first NOII dissemination and so no LOC orders can be accepted in this stock at this time.
     */
    NO_NOII_REFERENCE_PRICE_FOR_LOC('o'),

    /**
     * Midpoint Peg orders are not accepted in a crossed market
     */
    MIDPOINT_PEG_NOT_ACCEPTED_IN_CROSSED_MARKET('q'),

    /**
     * LOC Order priced more aggressively than the first NOII reference price
     */
    LOC_PRICED_MORE_AGGRESSIVELY_THAN_NOII_REFERENCE_PRICE('u'),

    /**
     * Pre-Trade Risk Management: invalid message format
     */
    PRM_INVALID_MESSAGE_FORMAT('a'),

    /**
     * Pre-Trade Risk Management: No quote
     */
    PRM_NO_QUOTE('b'),

    /**
     * Pre-Trade Risk Management: invalid account
     */
    PRM_INVALID_ACCOUNT('c'),

    /**
     * Pre-Trade Risk Management: short sale violation
     */
    PRM_SHORT_SALE_VIOLATION('d'),

    /**
     * Pre-Trade Risk Management: order rejected due to ISO order check
     */
    PRM_ISO_ORDER_CHECK('e'),

    /**
     * Pre-Trade Risk Management: order rejected due to GTC order check
     */
    PRM_GTC_ORDER_CHECK('f'),

    /**
     * Pre-Trade Risk Management: order rejected due to pre-market order check
     */
    PRM_PRE_MARKET_ORDER_CHECK('g'),

    /**
     * Pre-Trade Risk Management: order rejected due to post-market order check
     */
    PRM_POST_MARKET_ORDER_CHECK('h'),

    /**
     * Pre-Trade Risk Management: order rejected due to the delayed checking flag turned off
     */
    PRM_DELAYED_CHECKING_FLAG_OFF('i'),

    /**
     * Pre-Trade Risk Management: Exceeded maximum shares threshold
     */
    PRM_EXCEEDED_MAXIMUM_SHARES_THRESHOLD('j'),

    /**
     * Pre-Trade Risk Management: Exceeded maximum value threshold
     */
    PRM_EXCEEDED_MAXIMUM_VALUE_THRESHOLD('k'),

    /**
     * Pre-Trade Risk Management: order rejected due to previous command to reject all orders
     */
    PRM_REJECT_ALL_ORDERS('m'),

    /**
     * Pre-Trade Risk Management: order rejected due to invalid price (fat finger)
     */
    PRM_INVALID_PRICE_FAT_FINGER('n'),

    /**
     * Pre-Trade Risk Management: PRM is Not Available
     */
    PRM_NOT_AVAILABLE('p'),

    /**
     * Pre-Trade Risk Management: Snap Is In Process
     */
    PRM_SNAP_IN_PROCESS('r'),

    /**
     * Pre-Trade Risk Management: Symbol Halted
     */
    PRM_SYMBOL_HALTED('s'),

    /**
     * Pre-Trade Risk Management: Order Rejected Due To On Open
     */
    PRM_ON_OPEN('t'),

    /**
     * Pre-Trade Risk Management: Order Rejected Due To Program Trading
     */
    PRM_PROGRAM_TRADING('v'),

    /**
     * Pre-Trade Risk Management: Order rejected due to symbol not listed on restricted list
     */
    PRM_NOT_ON_RESTRICTED_LIST('{');

    private static final RejectReason[] BY_WIRE = new RejectReason[256];

    static {
        for (RejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectReason(char wire) {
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
    public static RejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
