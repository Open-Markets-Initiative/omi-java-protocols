package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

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
     * New order message for Cboe Canada Equities
     */
    NEW_ORDER_CA_EQUITIES_V1(6001),

    /**
     * New order V2 message for Cboe Canada Equities, adds PegDifference
     */
    NEW_ORDER_CA_EQUITIES_V2(6006),

    /**
     * Request to modify an existing order
     */
    MODIFY_ORDER_CA_EQUITIES_V1(6002),

    /**
     * Request to cancel a single order
     */
    CANCEL_ORDER_CA_EQUITIES_V1(6003),

    /**
     * New Order Cross message for pre-arranged two-sided trades
     */
    NEW_ORDER_CROSS_CA_EQUITIES_V1(6004),

    /**
     * New Order Cross V2 message with Anonymous flag
     */
    NEW_ORDER_CROSS_CA_EQUITIES_V2(6005);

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
