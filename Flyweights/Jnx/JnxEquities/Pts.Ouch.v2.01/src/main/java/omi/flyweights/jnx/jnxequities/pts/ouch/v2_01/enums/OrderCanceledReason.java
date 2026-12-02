package omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums;

/**
 * Reason order was reduced or canceled
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderCanceledReason {

    /**
     * User Requested Cancel
     */
    USER_REQUESTED_CANCEL('U'),

    /**
     * User Logged Off
     */
    USER_LOGGED_OFF('L'),

    /**
     * Canceled By Supervisory Terminal
     */
    CANCELED_BY_SUPERVISORY_TERMINAL('S'),

    /**
     * Immediate Order Remaining Quantity Canceled
     */
    IMMEDIATE_ORDER_REMAINING_QUANTITY_CANCELED('I'),

    /**
     * Order Expired During Matching
     */
    ORDER_EXPIRED_DURING_MATCHING('M'),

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
     * Margin Order Canceled Due To Margin Restriction
     */
    MARGIN_ORDER_CANCELED_DUE_TO_MARGIN_RESTRICTION('G'),

    /**
     * Other
     */
    OTHER('O');

    private static final OrderCanceledReason[] BY_WIRE = new OrderCanceledReason[256];

    static {
        for (OrderCanceledReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderCanceledReason(char wire) {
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
    public static OrderCanceledReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
