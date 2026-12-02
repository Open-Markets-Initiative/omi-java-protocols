package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.enums;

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
     * Order Acknowledgement messages are sent in response to a new order message
     */
    ORDER_ACKNOWLEDGEMENT_MESSAGE(1501),

    /**
     * Order Rejected messages are sent in response to a New Order which must be rejected
     */
    ORDER_REJECTED_MESSAGE(1502),

    /**
     * Order Modified messages are sent in response to a Modify Order to indicate that the orderhas been successfully modified
     */
    ORDER_MODIFIED_MESSAGE(1503),

    /**
     * Modify Rejected messages are sent in response to a Modify Order for an order which cannot be modified
     */
    MODIFY_REJECTED_MESSAGE(1504),

    /**
     * An Order Execution is sent for each fill on an order
     */
    ORDER_EXECUTION_MESSAGE(1505),

    /**
     * Order Cancelled message
     */
    ORDER_CANCELLED_MESSAGE(1506),

    /**
     * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur
     */
    CANCEL_REJECTED_MESSAGE(1507),

    /**
     * A Mass Cancel Acknowledgment is an unsequenced message sent when a Cancel Order or Purge Orders message requesting a mass cancellation has completed cancelling all individual orders
     */
    MASS_CANCEL_ACKNOWLEDGEMENT_MESSAGE(1508),

    /**
     * A Mass Cancel Rejected message is sent in response to a Mass Cancel Order message to indicate that the mass cancellation cannot occur
     */
    MASS_CANCEL_REJECTED_MESSAGE(1509),

    /**
     * A Purge Acknowledgment is an unsequenced message sent when a Purge Orders message requesting an order purge has completed cancelling all individual orders
     */
    PURGE_ACKNOWLEDGEMENT_MESSAGE(1510),

    /**
     * A Purge Rejected message is sent in response to a Purge Orders message to indicate that the mass cancellation cannot occur
     */
    PURGE_REJECTED_MESSAGE(1511),

    /**
     * Used to provide notification that a trade has been cancelled or corrected
     */
    TRADE_CANCEL_OR_CORRECT_MESSAGE(1512),

    /**
     * A Tas Restatement is sent post-settlement time for each TAS execution during the associated business day to communicate the updated Price and Symbol associated with the cleared execution
     */
    TAS_RESTATEMENT_MESSAGE(1513),

    /**
     * A Variance Restatement is sent post-settlement time for each VA and VAO execution during the associated business day to communicate updated Price, Size and Symbol associated with the cleared execution
     */
    VARIANCE_RESTATEMENT_MESSAGE(1514),

    /**
     * Quote Update Acknowledgment messages are sent in response to a Quote Update or Quote Update Option message
     */
    QUOTE_UPDATE_ACKNOWLEDGEMENT_MESSAGE(1515),

    /**
     * Quote Update Rejected messages are sent in response to a Quote Update or Quote Update Option message when the entire quote block is rejected by the order handler
     */
    QUOTE_UPDATE_REJECTED_MESSAGE(1516),

    /**
     * Quote Restated messages are sent to inform the TPH that an order has been asynchronously modified for some reason by CFE
     */
    QUOTE_RESTATED_MESSAGE(1517),

    /**
     * A Quote Execution message is used to indicate an execution has occurred on a resting quote
     */
    QUOTE_EXECUTION_MESSAGE(1518),

    /**
     * A Quote Cancelled message will be sent to indicate an unsolicited cancellation of a quote entered with a Quote Update message
     */
    QUOTE_CANCELLED_MESSAGE(1519),

    /**
     * A TAS Quote Restatement is sent post-settlement time for each TAS quote execution during the associated business day to communicate the updated Price and Symbol associated with the cleared execution
     */
    TAS_QUOTE_RESTATEMENT_MESSAGE(1520),

    /**
     * A Variance Quote Restatement is sent post-settlement time for each VA and VAO execution during the associated business day to communicate updated Price, Size, and Symbol values associated with the cleared execution
     */
    VARIANCE_QUOTE_RESTATEMENT_MESSAGE(1521),

    /**
     * Response to a Reset Risk request
     */
    RESET_RISK_ACKNOWLEDGEMENT_MESSAGE(1522);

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
