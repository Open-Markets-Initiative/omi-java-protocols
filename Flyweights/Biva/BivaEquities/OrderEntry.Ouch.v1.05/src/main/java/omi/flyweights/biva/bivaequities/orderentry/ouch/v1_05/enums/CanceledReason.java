package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums;

/**
 * Reason the order was cancelled
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CanceledReason {

    /**
     * User Requested Cancel
     */
    USER_REQUESTED_CANCEL('U'),

    /**
     * Immediate Order Expired
     */
    IMMEDIATE_ORDER_EXPIRED('I'),

    /**
     * Timeout Session Or Day Order Expired
     */
    TIMEOUT_SESSION_OR_DAY_ORDER_EXPIRED('T'),

    /**
     * Supervisory
     */
    SUPERVISORY('S'),

    /**
     * User Logged Off
     */
    USER_LOGGED_OFF('L'),

    /**
     * Invalid Quantity Or Quantity Exceeds Maximum Limit
     */
    INVALID_QUANTITY_OR_QUANTITY_EXCEEDS_MAXIMUM_LIMIT('Z'),

    /**
     * Order Not Allowed At This Time
     */
    ORDER_NOT_ALLOWED_AT_THIS_TIME('R'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('X'),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM_QUANTITY('N'),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE('Y'),

    /**
     * Flow Control In Place For User
     */
    FLOW_CONTROL_IN_PLACE_FOR_USER('F'),

    /**
     * Unknown
     */
    UNKNOWN('W');

    private static final CanceledReason[] BY_WIRE = new CanceledReason[256];

    static {
        for (CanceledReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CanceledReason(char wire) {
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
    public static CanceledReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
