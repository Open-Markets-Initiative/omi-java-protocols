package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.enums;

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
     * Order Acknowledgment messages are sent in response to New Order messages
     */
    ORDER_ACKNOWLEDGEMENT_US_EQUITIES_V1(4501),

    /**
     * Order Rejected messages are sent in response to a New Order message which must be rejected
     */
    ORDER_REJECTED_US_EQUITIES_V1(4502),

    /**
     * Order Modified messages are sent in response to a Modify Request message to indicate that the order has been successfully modified
     */
    ORDER_MODIFIED_US_EQUITIES_V1(4503),

    /**
     * Order Restated messages are sent to inform the Member that an order has been asynchronously modified for some reason without an explicit Modify Order message request having been sent
     */
    ORDER_RESTATED_US_EQUITIES_V1(4505),

    /**
     * User Modify Rejected messages are sent in response to a Modify Order message for an order which cannot be modified
     */
    MODIFY_REJECTED_US_EQUITIES_V1(4504),

    /**
     * This message indicates an order has been cancelled
     */
    ORDER_CANCELLED_US_EQUITIES_V1(4506),

    /**
     * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur
     */
    CANCEL_REJECTED_US_EQUITIES_V1(4507),

    /**
     * An Order Execution message is sent for each fill on an order
     */
    ORDER_EXECUTION_US_EQUITIES_V1(4508),

    /**
     * Used to relay a trade which has been cancelled (busted) or corrected (price change only)
     */
    TRADE_CANCEL_CORRECT_US_EQUITIES_V1(4509),

    /**
     * A Purge Rejected message is sent in response to a Purge Orders message to indicate that the mass cancellation cannot occur
     */
    PURGE_REJECTED_US_EQUITIES_V1(4512),

    /**
     * Response to a Reset Risk message request
     */
    RESET_RISK_ACKNOWLEDGEMENT_US_EQUITIES_V1(4510),

    /**
     * A Purge Acknowledgment message is an unsequenced message sent when a Purge Orders message requesting an order purge has completed canceling all individual orders
     */
    PURGE_ACKNOWLEDGEMENT_US_EQUITIES_V1(4511);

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
