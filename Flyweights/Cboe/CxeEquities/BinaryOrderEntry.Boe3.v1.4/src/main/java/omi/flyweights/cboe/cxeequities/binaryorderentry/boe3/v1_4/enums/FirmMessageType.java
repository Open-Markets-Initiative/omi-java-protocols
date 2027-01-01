package omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums;

/**
 * type of message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum FirmMessageType {

    /**
     * A Login Request message must be sent as the first message upon connection
     */
    LOGIN_REQUEST_MESSAGE(1),

    /**
     * A Login Request message must be sent as the first message upon connection
     */
    LOGOUT_REQUEST_MESSAGE(2),

    /**
     * Client Heartbeat
     */
    CLIENT_HEARTBEAT_MESSAGE(3),

    /**
     * Submits a new order; every field is fixed and must be present
     */
    NEW_ORDER_EU_EQUITIES_V1(7001),

    /**
     * Requests cancellation of a resting order
     */
    CANCEL_ORDER_EU_EQUITIES_V1(7003),

    /**
     * Requests modification of the price, quantity, type or expiry of a resting order
     */
    MODIFY_ORDER_EU_EQUITIES_V1(7002),

    /**
     * Requests cancellation of a group of orders across all of the firm's sessions; accepted only on purge ports
     */
    PURGE_ORDERS_EU_EQUITIES_V1(7004),

    /**
     * Releases a self-imposed lockout set by a Purge Orders message
     */
    PURGE_RESET_EU_EQUITIES_V1(7005);

    private static final FirmMessageType[] VALUES = values();

    private final int wire;

    FirmMessageType(int wire) {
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
    public static FirmMessageType get(int wire) {
        for (FirmMessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
