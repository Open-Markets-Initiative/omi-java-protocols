package omi.flyweights.nasdaq.psxequities.rash.asciirash.v1_1.enums;

/**
 * See Rejected Order Reasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectReason {

    /**
     * Risk: Restricted Stock
     */
    RISK_RESTRICTED_STOCK('a'),

    /**
     * Advance Features Not Allowed
     */
    ADVANCE_FEATURES_NOT_ALLOWED('A'),

    /**
     * Risk: Short Sell Restricted
     */
    RISK_SHORT_SELL_RESTRICTED('b'),

    /**
     * Quote not available for pegged order.
     */
    QUOTE_NOT_AVAILABLE_FOR_PEGGED_ORDER('B'),

    /**
     * NASDAQ OMX PSX is Closed
     */
    NASDAQ_OMX_PSX_IS_CLOSED('C'),

    /**
     * Risk: Exceeds ADV Limit
     */
    RISK_EXCEEDS_ADV_LIMIT('d'),

    /**
     * Invalid Display value
     */
    INVALID_DISPLAY_VALUE('D'),

    /**
     * Risk: Fat Finger
     */
    RISK_FAT_FINGER('e'),

    /**
     * Invalid Peg
     */
    INVALID_PEG('E'),

    /**
     * Order not marketable; Conflicting instructions; Improper cross type
     */
    ORDER_NOT_MARKETABLE('F'),

    /**
     * Destination Not Available
     */
    DESTINATION_NOT_AVAILABLE('G'),

    /**
     * Security is Halted
     */
    SECURITY_IS_HALTED('H'),

    /**
     * Invalid Order Side
     */
    INVALID_ORDER_SIDE('I'),

    /**
     * Processing Error
     */
    PROCESSING_ERROR('J'),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM_QUANTITY('K'),

    /**
     * Risk: Locate Required
     */
    RISK_LOCATE_REQUIRED('l'),

    /**
     * Invalid Firm
     */
    INVALID_FIRM('L'),

    /**
     * Outside of Permitted Times for Clearing Destination
     */
    OUTSIDE_OF_PERMITTED_TIMES_FOR_CLEARING_DESTINATION('M'),

    /**
     * Risk: Max Notional Exceeded
     */
    RISK_MAX_NOTIONAL_EXCEEDED('n'),

    /**
     * Invalid Routing Instructions
     */
    INVALID_ROUTING_INSTRUCTIONS('N'),

    /**
     * Risk: Order Type Restricted
     */
    RISK_ORDER_TYPE_RESTRICTED('o'),

    /**
     * Other. A reason not contemplated in this version of RASH.
     */
    OTHER('O'),

    /**
     * Pegging Not Allowed
     */
    PEGGING_NOT_ALLOWED('P'),

    /**
     * Risk: Max Shares Exceeded
     */
    RISK_MAX_SHARES_EXCEEDED('p'),

    /**
     * Midpoint Peg orders are not accepted in a crossed market
     */
    MIDPOINT_PEG_NOT_ACCEPTED_IN_CROSSED_MARKET('q'),

    /**
     * Invalid Order Quantity
     */
    INVALID_ORDER_QUANTITY('Q'),

    /**
     * Risk: Open Exposure Exceeded
     */
    RISK_OPEN_EXPOSURE_EXCEEDED('s'),

    /**
     * Invalid Symbol
     */
    INVALID_SYMBOL('S'),

    /**
     * Risk: Market Impact
     */
    RISK_MARKET_IMPACT('r'),

    /**
     * Routing Not Allowed
     */
    ROUTING_NOT_ALLOWED('R'),

    /**
     * Test Mode
     */
    TEST_MODE('T'),

    /**
     * Risk: Port Message Rate Exceeded
     */
    RISK_PORT_MESSAGE_RATE_EXCEEDED('u'),

    /**
     * Possible Duplicate Order
     */
    POSSIBLE_DUPLICATE_ORDER('U'),

    /**
     * Risk: Symbol Message Rate Exceeded
     */
    RISK_SYMBOL_MESSAGE_RATE_EXCEEDED('v'),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE('V'),

    /**
     * Risk: Duplicate Message Rate Exceeded
     */
    RISK_DUPLICATE_MESSAGE_RATE_EXCEEDED('w'),

    /**
     * Invalid Destination
     */
    INVALID_DESTINATION('W'),

    /**
     * Risk: Executed Exposure Exceeded
     */
    RISK_EXECUTED_EXPOSURE_EXCEEDED('x'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('X'),

    /**
     * Risk: Notional Exposure Exceeded
     */
    RISK_NOTIONAL_EXPOSURE_EXCEEDED('y'),

    /**
     * No Shares Found for Routing
     */
    NO_SHARES_FOUND_FOR_ROUTING('Y'),

    /**
     * Quantity Exceeds Threshold
     */
    QUANTITY_EXCEEDS_THRESHOLD('Z');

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
