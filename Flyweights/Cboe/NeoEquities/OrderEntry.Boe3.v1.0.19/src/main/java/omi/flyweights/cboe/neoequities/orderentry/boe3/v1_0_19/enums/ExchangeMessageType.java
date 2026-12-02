package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * type of message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ExchangeMessageType {

    /**
     * A Login Response message is sent in response to a Login Request message
     */
    LOGIN_RESPONSE_MESSAGE(501),

    /**
     * Replay Complete
     */
    REPLAY_COMPLETE_MESSAGE(502),

    /**
     * A Logout Response is usually sent in response to a Logout Request
     */
    LOGOUT_RESPONSE_MESSAGE(503),

    /**
     * Server Heartbeat
     */
    SERVER_HEARTBEAT_MESSAGE(504),

    /**
     * Order Acknowledgement sent in response to a New Order message
     */
    ORDER_ACKNOWLEDGEMENT_CA_EQUITIES_V1(6501),

    /**
     * Order Rejected message sent in response to a New Order or New Order Cross that must be rejected
     */
    ORDER_REJECTED_CA_EQUITIES_V1(6502),

    /**
     * Order Modified message sent in response to a Modify Order indicating successful modification
     */
    ORDER_MODIFIED_CA_EQUITIES_V1(6503),

    /**
     * Modify Rejected message sent in response to a Modify Order that cannot be modified
     */
    MODIFY_REJECTED_CA_EQUITIES_V1(6504),

    /**
     * Order Restated message sent when iceberg order reloads or when self-trade protection reduces an order
     */
    ORDER_RESTATED_CA_EQUITIES_V1(6505),

    /**
     * Order Execution message sent for each fill on an order
     */
    ORDER_EXECUTION_CA_EQUITIES_V1(6506),

    /**
     * Order Cancelled message
     */
    ORDER_CANCELLED_CA_EQUITIES_V1(6507),

    /**
     * Cancel Rejected message sent when a Cancel Order cancellation cannot occur
     */
    CANCEL_REJECTED_CA_EQUITIES_V1(6508),

    /**
     * Carried Restatement message used to indicate restoration of a multi-day GTC or GTD order at the start of a new business day
     */
    CARRIED_RESTATEMENT_CA_EQUITIES_V1(6510),

    /**
     * Done For Day message representing orders persisted during the current day session to carry over to the next session
     */
    DONE_FOR_DAY_CA_EQUITIES_V1(6511),

    /**
     * Trade Cancel or Correct notification that a trade has been busted or corrected
     */
    TRADE_CANCEL_CORRECT_CA_EQUITIES_V1(6512);

    private static final ExchangeMessageType[] VALUES = values();

    private final int wire;

    ExchangeMessageType(int wire) {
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
    public static ExchangeMessageType get(int wire) {
        for (ExchangeMessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
