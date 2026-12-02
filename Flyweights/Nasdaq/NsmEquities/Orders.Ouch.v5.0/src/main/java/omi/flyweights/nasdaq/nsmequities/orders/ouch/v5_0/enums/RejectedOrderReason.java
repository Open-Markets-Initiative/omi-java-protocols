package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * The reason the order was rejected.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectedOrderReason {

    /**
     * Quote Unavailable
     */
    QUOTE_UNAVAILABLE(1),

    /**
     * Destination Closed
     */
    DESTINATION_CLOSED(2),

    /**
     * Invalid Display
     */
    INVALID_DISPLAY(3),

    /**
     * Invalid Max Floor
     */
    INVALID_MAX_FLOOR(4),

    /**
     * Invalid Peg Type
     */
    INVALID_PEG_TYPE(5),

    /**
     * Fat Finger
     */
    FAT_FINGER(6),

    /**
     * Halted
     */
    HALTED(7),

    /**
     * ISO Not Allowed
     */
    ISO_NOT_ALLOWED(8),

    /**
     * Invalid Side
     */
    INVALID_SIDE(9),

    /**
     * Processing Error
     */
    PROCESSING_ERROR(10),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING(11),

    /**
     * Firm Not Authorized
     */
    FIRM_NOT_AUTHORIZED(12),

    /**
     * Invalid Min Quantity
     */
    INVALID_MIN_QUANTITY(13),

    /**
     * No Closing Reference Price
     */
    NO_CLOSING_REFERENCE_PRICE(14),

    /**
     * Other
     */
    OTHER(15),

    /**
     * Cancel Not Allowed
     */
    CANCEL_NOT_ALLOWED(16),

    /**
     * Pegging Not Allowed
     */
    PEGGING_NOT_ALLOWED(17),

    /**
     * Crossed Market
     */
    CROSSED_MARKET(18),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY(19),

    /**
     * Invalid Cross Order
     */
    INVALID_CROSS_ORDER(20),

    /**
     * Replace Not Allowed
     */
    REPLACE_NOT_ALLOWED(21),

    /**
     * Routing Not Allowed
     */
    ROUTING_NOT_ALLOWED(22),

    /**
     * Invalid Symbol
     */
    INVALID_SYMBOL(23),

    /**
     * Test
     */
    TEST(24),

    /**
     * Late LOC Too Aggressive
     */
    LATE_LOC_TOO_AGGRESSIVE(25),

    /**
     * Retail Not Allowed
     */
    RETAIL_NOT_ALLOWED(26),

    /**
     * Invalid Midpoint Post Only Price
     */
    INVALID_MIDPOINT_POST_ONLY_PRICE(27),

    /**
     * Invalid Destination
     */
    INVALID_DESTINATION(28),

    /**
     * Invalid Price
     */
    INVALID_PRICE(29),

    /**
     * Shares Exceed Threshold
     */
    SHARES_EXCEED_THRESHOLD(30),

    /**
     * Exceeds Maximum Allowed Notional Value
     */
    EXCEEDS_MAXIMUM_ALLOWED_NOTIONAL_VALUE(31),

    /**
     * Risk: Aggregate Exposure Exceeded
     */
    RISK_AGGREGATE_EXPOSURE_EXCEEDED(32),

    /**
     * Risk: Market Impact
     */
    RISK_MARKET_IMPACT(33),

    /**
     * Risk: Restricted Stock
     */
    RISK_RESTRICTED_STOCK(34),

    /**
     * Risk: Short Sell Restricted
     */
    RISK_SHORT_SELL_RESTRICTED(35),

    /**
     * Risk: ISO Not Allowed.
     */
    RISK_ISO_NOT_ALLOWED(36),

    /**
     * Risk: Exceeds ADV Limit
     */
    RISK_EXCEEDS_ADV_LIMIT(37),

    /**
     * Risk: Fat Finger
     */
    RISK_FAT_FINGER(38),

    /**
     * Risk: Locate Required
     */
    RISK_LOCATE_REQUIRED(39),

    /**
     * Risk: Symbol Message Rate Restriction
     */
    RISK_SYMBOL_MESSAGE_RATE_RESTRICTION(40),

    /**
     * Risk: Port Message Rate Restriction
     */
    RISK_PORT_MESSAGE_RATE_RESTRICTION(41),

    /**
     * Risk: Duplicate Message Rate Restriction
     */
    RISK_DUPLICATE_MESSAGE_RATE_RESTRICTION(42),

    /**
     * Risk: Short Sell Not Allowed
     */
    RISK_SHORT_SELL_NOT_ALLOWED(43),

    /**
     * Risk: Market Order Not Allowed
     */
    RISK_MARKET_ORDER_NOT_ALLOWED(44),

    /**
     * Risk: Pre-Market Not Allowed
     */
    RISK_PRE_MARKET_NOT_ALLOWED(45),

    /**
     * Risk: Post-Market Not Allowed
     */
    RISK_POST_MARKET_NOT_ALLOWED(46),

    /**
     * Risk: Short Sell Exempt Not Allowed
     */
    RISK_SHORT_SELL_EXEMPT_NOT_ALLOWED(47),

    /**
     * Risk: Single Order Notional Exceeded
     */
    RISK_SINGLE_ORDER_NOTIONAL_EXCEEDED(48),

    /**
     * Risk: Max Quantity Exceeded
     */
    RISK_MAX_QUANTITY_EXCEEDED(49),

    /**
     * Reg SHO State Not Available
     */
    REG_SHO_STATE_NOT_AVAILABLE(50),

    /**
     * Risk: IPO Market Buy Not Allowed
     */
    RISK_IPO_MARKET_BUY_NOT_ALLOWED(51),

    /**
     * Invalid AIQ
     */
    INVALID_AIQ(64);

    private static final RejectedOrderReason[] VALUES = values();

    private final int wire;

    RejectedOrderReason(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejectedOrderReason get(int wire) {
        for (RejectedOrderReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
