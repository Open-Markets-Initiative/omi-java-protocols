package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.enums;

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
     * Submission of a new order to Cboe
     */
    NEW_ORDER_US_EQUITIES_V1(4001),

    /**
     * Submission of a new order to Cboe
     */
    NEW_ORDER_SHORT_US_EQUITIES_V1(4006),

    /**
     * Request to cancel a single order
     */
    CANCEL_ORDER_US_EQUITIES_V1(4003),

    /**
     * Request to modify an order
     */
    MODIFY_ORDER_US_EQUITIES_V1(4002),

    /**
     * Request to cancel a group of orders across all of the firm's sessions
     */
    PURGE_ORDERS_US_EQUITIES_V1(4005),

    /**
     * Reset or release Firm, Symbol, or Risk Group ID level lockout conditions resulting from risk profile trips or self-imposed lockouts issued via Purge Orders messages
     */
    RESET_RISK_US_EQUITIES_V1(4004);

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
