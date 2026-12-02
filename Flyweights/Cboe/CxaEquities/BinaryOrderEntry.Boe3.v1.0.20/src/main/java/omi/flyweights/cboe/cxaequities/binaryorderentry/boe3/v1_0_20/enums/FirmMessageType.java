package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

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
     * Submission of a new order to Cboe Australia
     */
    NEW_ORDER_AU_EQUITIES_V1(3001),

    /**
     * Submission of a new order to Cboe Australia, with Post Only and multi-day order fields
     */
    NEW_ORDER_AU_EQUITIES_V2(3005),

    /**
     * Request to modify an order
     */
    MODIFY_ORDER_AU_EQUITIES_V1(3002),

    /**
     * Request to modify an order, with ExpireDate for multi-day orders
     */
    MODIFY_ORDER_AU_EQUITIES_V2(3006),

    /**
     * Request to cancel a single order
     */
    CANCEL_ORDER_AU_EQUITIES_V1(3003),

    /**
     * Request to cancel a group of orders across all of the participant's sessions
     */
    PURGE_ORDERS_AU_EQUITIES_V1(3004);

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
