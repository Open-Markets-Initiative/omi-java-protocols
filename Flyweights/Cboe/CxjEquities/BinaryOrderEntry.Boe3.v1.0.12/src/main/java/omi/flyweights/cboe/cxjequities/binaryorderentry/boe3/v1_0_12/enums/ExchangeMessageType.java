package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums;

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
     * Order Acknowledgement messages are sent in response to a New Order message
     */
    ORDER_ACKNOWLEDGEMENT_JP_EQUITIES_V1(5501),

    /**
     * Order Rejected messages are sent in response to a New Order which must be rejected
     */
    ORDER_REJECTED_JP_EQUITIES_V1(5502),

    /**
     * Order Modified messages are sent in response to a Modify Order to indicate that the order has been successfully modified
     */
    ORDER_MODIFIED_JP_EQUITIES_V1(5503),

    /**
     * Modify Rejected messages are sent in response to a Modify Order for an order which cannot be modified
     */
    MODIFY_REJECTED_JP_EQUITIES_V1(5504),

    /**
     * If an order is cancelled or reduced due to Self-Trade Protection instructions, the order will be restated with reductions to OrderQty and/or LeavesQty
     */
    ORDER_RESTATED_JP_EQUITIES_V1(5505),

    /**
     * An Order Execution is sent for each fill on an order
     */
    ORDER_EXECUTION_JP_EQUITIES_V1(5506),

    /**
     * Order Cancelled message
     */
    ORDER_CANCELLED_JP_EQUITIES_V1(5507),

    /**
     * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur
     */
    CANCEL_REJECTED_JP_EQUITIES_V1(5508),

    /**
     * A Purge Acknowledgment is an unsequenced message sent when a Purge Orders message requesting an order purge has completed cancelling all individual orders
     */
    PURGE_ACKNOWLEDGEMENT_JP_EQUITIES_V1(5510),

    /**
     * A Purge Rejected message is sent in response to a Purge Orders message to indicate that the mass cancellation cannot occur
     */
    PURGE_REJECTED_JP_EQUITIES_V1(5511);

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
