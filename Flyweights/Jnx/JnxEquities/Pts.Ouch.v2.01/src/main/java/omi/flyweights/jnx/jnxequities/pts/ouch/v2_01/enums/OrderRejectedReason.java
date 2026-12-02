package omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums;

/**
 * Reason the order was rejected
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderRejectedReason {

    /**
     * Trading Halt
     */
    TRADING_HALT('H'),

    /**
     * Invalid Order Book Identifier
     */
    INVALID_ORDER_BOOK_IDENTIFIER('S'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('X'),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY('Z'),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM_QUANTITY('N'),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE('Y'),

    /**
     * Invalid Display Type
     */
    INVALID_DISPLAY_TYPE('D'),

    /**
     * Exceeded Order Value Limit
     */
    EXCEEDED_ORDER_VALUE_LIMIT('V'),

    /**
     * Short Sell Order Restriction
     */
    SHORT_SELL_ORDER_RESTRICTION('i'),

    /**
     * Order Not Allowed At This Time
     */
    ORDER_NOT_ALLOWED_AT_THIS_TIME('R'),

    /**
     * Flow Control Throttled
     */
    FLOW_CONTROL_THROTTLED('F'),

    /**
     * Invalid Margin Specification
     */
    INVALID_MARGIN_SPECIFICATION('G'),

    /**
     * Mpid Not Allowed For This Port
     */
    MPID_NOT_ALLOWED_FOR_THIS_PORT('L'),

    /**
     * No Permission To Enter Order On Given Board
     */
    NO_PERMISSION_TO_ENTER_ORDER_ON_GIVEN_BOARD('c'),

    /**
     * Other
     */
    OTHER('O');

    private static final OrderRejectedReason[] BY_WIRE = new OrderRejectedReason[256];

    static {
        for (OrderRejectedReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderRejectedReason(char wire) {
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
    public static OrderRejectedReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
