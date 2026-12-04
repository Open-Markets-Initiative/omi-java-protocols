package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.enums;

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
    ORDER_ACKNOWLEDGEMENT(1501),

    /**
     * Order Acknowledgement messages are sent in response to a new order message
     */
    ORDER_ACKNOWLEDGEMENT_OPTION(1523),

    /**
     * Order Rejected messages are sent in response to a New Order which must be rejected
     */
    ORDER_REJECTED(1502),

    /**
     * Order Modified messages are sent in response to a Modify Order to indicate that the orderhas been successfully modified
     */
    ORDER_MODIFIED(1503),

    /**
     * Modify Rejected messages are sent in response to a Modify Order for an order which cannot be modified
     */
    MODIFY_REJECTED(1504),

    /**
     * AnOrder Executionis sent for each fill on an order
     */
    ORDER_EXECUTION(1505),

    /**
     * An Order Execution is sent for each fill on an order
     */
    ORDER_EXECUTION_OPTION(1524),

    /**
     * Order Cancelled message
     */
    ORDER_CANCELLED(1506),

    /**
     * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur
     */
    CANCEL_REJECTED(1507),

    /**
     * A Mass Cancel Acknowledgment is an unsequenced message sent when a Cancel Order or Purge Orders message requesting a mass cancellation has completed cancelling all individual orders
     */
    MASS_CANCEL_ACKNOWLEDGEMENT(1508),

    /**
     * A Mass Cancel Rejected message is sent in response to a Mass Cancel Order message to indicate that the mass cancellation cannot occur
     */
    MASS_CANCEL_REJECTED(1509),

    /**
     * A Purge Acknowledgment is an unsequenced message sent when a Purge Orders message requesting an order purge has completed cancelling all individual orders
     */
    PURGE_ACKNOWLEDGEMENT(1510),

    /**
     * A Purge Rejected message is sent in response to a Purge Orders message to indicate that the mass cancellation cannot occur
     */
    PURGE_REJECTED(1511),

    /**
     * Used to provide notification that a trade has been cancelled or corrected
     */
    TRADE_CANCEL_CORRECT(1512),

    /**
     * Used to provide notification that an option trade has been cancelled or corrected
     */
    TRADE_CANCEL_CORRECT_OPTION(1525),

    /**
     * A Tas Restatement is sent post-settlement time for each TAS execution during the associated business day to communicate the updated Price and Symbol associated with the cleared execution
     */
    TAS_RESTATEMENT(1513),

    /**
     * Quote Update Acknowledgment messages are sent in response to a Quote Update or Quote Update Option message
     */
    QUOTE_UPDATE_ACKNOWLEDGEMENT(1515),

    /**
     * Quote Update Rejected messages are sent in response to a Quote Update or Quote Update Option message when the entire quote block is rejected by the order handler
     */
    QUOTE_UPDATE_REJECTED(1516),

    /**
     * Quote Restatedmessages are sent to inform the TPH that an order has been asynchronously modified for some reason by CFE
     */
    QUOTE_RESTATED(1517),

    /**
     * A Quote Execution message is used to indicate an execution has occurred on a resting quote
     */
    QUOTE_EXECUTION(1518),

    /**
     * A Quote Cancelled message will be sent to indicate an unsolicited cancellation of a quote entered with a Quote Update message
     */
    QUOTE_CANCELLED(1519),

    /**
     * A TAS Quote Restatement is sent post-settlement time for each TAS quote execution during the associated business day to communicate the updated Price and Symbol associated with the cleared execution
     */
    TAS_QUOTE_RESTATEMENT(1520),

    /**
     * Response to a Reset Risk request
     */
    RESET_RISK_ACKNOWLEDGEMENT(1522),

    /**
     * The New Complex Instrument Acceptedmessage indicates acceptance of a complex strategy
     */
    NEW_COMPLEX_INSTRUMENT_ACCEPTED_OPTION(1526),

    /**
     * The New Complex Instrument Rejected indicates that a requested complex strategy has been rejected
     */
    NEW_COMPLEX_INSTRUMENT_REJECTED_OPTION(1527);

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
