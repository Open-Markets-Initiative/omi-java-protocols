package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.enums;

/**
 * Reason the order was cancelled. See enum for Cancel Order, unsolicited and Replace Order response codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelledReason {

    /**
     * User Requested
     */
    USER_REQUESTED('U'),

    /**
     * User Logged Off
     */
    USER_LOGGED_OFF('L'),

    /**
     * Supervisory Cancel By Market Control
     */
    SUPERVISORY_CANCEL_BY_MARKET_CONTROL('S'),

    /**
     * Immediate Order Expired
     */
    IMMEDIATE_ORDER_EXPIRED('I'),

    /**
     * Timeout Order Expired
     */
    TIMEOUT_ORDER_EXPIRED('T'),

    /**
     * Order Not Allowed At This Time
     */
    ORDER_NOT_ALLOWED_AT_THIS_TIME('R'),

    /**
     * Orderbook Is Not Tradeable
     */
    ORDERBOOK_IS_NOT_TRADEABLE('H'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('X'),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY('Z'),

    /**
     * Flow Control
     */
    FLOW_CONTROL('F'),

    /**
     * No Change In Order
     */
    NO_CHANGE_IN_ORDER('n'),

    /**
     * Self Match Prevention
     */
    SELF_MATCH_PREVENTION('C'),

    /**
     * Unknown Contact Support
     */
    UNKNOWN_CONTACT_SUPPORT('W');

    private static final CancelledReason[] BY_WIRE = new CancelledReason[256];

    static {
        for (CancelledReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelledReason(char wire) {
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
    public static CancelledReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
