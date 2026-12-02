package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums;

/**
 * Message type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * A Login Response message is sent in response to a Login Request message. On a successful login, the LoginResponseStatus will be set to ‘A’. On a failed login, LoginResponseStatus will be set to a value other than ‘A’, and LoginResponseText will be set to an appropriate failure description.
     */
    LOGIN_REQUEST_MESSAGE((short) 55),

    /**
     * To end the session, the Member should send a Logout Request message. Cboe will finish sending any queued data and finally respond with a Logout message and close the connection.
     */
    LOGOUT_REQUEST_MESSAGE((short) 2),

    /**
     * Heartbeat.
     */
    CLIENT_HEARTBEAT_MESSAGE((short) 3),

    /**
     * A Login Response message is sent in response to a Login Request message. On a successful login, the LoginResponseStatus will be set to ‘A’. On a failed login, LoginResponseStatus will be set to a value other than ‘A’, and LoginResponseText will be set to an appropriate failure description.
     */
    LOGIN_RESPONSE_MESSAGE((short) 36),

    /**
     * A Logout is usually sent in response to a Logout Request. Any queued data is transmitted, a Logout is sent, and Cboe will close the connection.
     */
    LOGOUT_MESSAGE((short) 8),

    /**
     * Heartbeat.
     */
    SERVER_HEARTBEAT_MESSAGE((short) 9),

    /**
     * Replay Complete.
     */
    REPLAY_COMPLETE_MESSAGE((short) 19),

    /**
     * A new order message consists of a number of required fields followed by a number of optional fields.
     */
    NEW_ORDER_MESSAGE((short) 56),

    /**
     * Request to cancel either a single order or mass cancellation of a group of orders.
     */
    CANCEL_ORDER_MESSAGE((short) 57),

    /**
     * Request to modify an order.
     */
    MODIFY_ORDER_MESSAGE((short) 58),

    /**
     * Request to enter or update one or more quotes
     */
    QUOTE_UPDATE_MESSAGE((short) 112),

    /**
     * Request to cancel a group of orders across all the firm’s sessions.
     */
    PURGE_ORDER_MESSAGE((short) 71),

    /**
     * Reset or release Firm/EFID, Product, or Custom Group ID level lockout conditions resulting from risk profile trips or self-imposed lockouts issued via Cancel Order or Purge Orders messages.
     */
    RESET_RISK_MESSAGE((short) 86),

    /**
     * An order has been acknowledged
     */
    ORDER_ACKNOWLEDGMENT_MESSAGE((short) 37),

    /**
     * Quote Update Acknowledgment messages are sent in response to a Quote Update message.
     */
    QUOTE_UPDATE_ACKNOWLEDGMENT_MESSAGE((short) 113),

    /**
     * Order Rejected messages are sent in response to a New Order which must be rejected.
     */
    ORDER_REJECTED_MESSAGE((short) 38),

    /**
     * Quote Update Rejected messages are sent in response to a Quote Update message when the entire quote block is rejected by the order handler.
     */
    QUOTE_UPDATE_REJECTED_MESSAGE((short) 120),

    /**
     * Order Modified messages are sent in response to a Modify Request to indicate that the order has been successfully modified.
     */
    ORDER_MODIFIED_MESSAGE((short) 39),

    /**
     * Quote Restated messages are sent to inform the Member that an order has been asynchronously modified for some reason by the Exchange. For quotes, this could happen if the MTP decrement method has been used by an inbound order against a resting quote.
     */
    QUOTE_RESTATED_MESSAGE((short) 114),

    /**
     * User Modify Rejected messages are sent in response to a Modify Order for an order which cannot be modified.
     */
    USER_MODIFY_REJECTED_MESSAGE((short) 41),

    /**
     * An order has been cancelled.
     */
    ORDER_CANCELLED_MESSAGE((short) 42),

    /**
     * A Quote Cancelled message will be sent to indicate an unsolicited cancellation of a quote entered with a Quote Update message.
     */
    QUOTE_CANCELLED_MESSAGE((short) 115),

    /**
     * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur. Cancel Rejected messages are unsequenced.
     */
    CANCEL_REJECTED_MESSAGE((short) 43),

    /**
     * An Order Execution is sent for each fill on an order.
     */
    ORDER_EXECUTION_MESSAGE((short) 44),

    /**
     * A Quote Execution message is used to indicate an execution has occurred on a resting quote.
     */
    QUOTE_EXECUTION_MESSAGE((short) 116),

    /**
     * Used to relay a trade which has been cancelled (busted) or corrected (price or size change only).
     */
    TRADE_CANCEL_OR_CORRECT_MESSAGE((short) 45),

    /**
     * A Purge Rejected message is sent in response to a Purge Orders message to indicate that the mass cancellation cannot occur.
     */
    PURGE_REJECTED_MESSAGE((short) 72),

    /**
     * Response to a Reset Risk request.
     */
    RISK_RESET_ACKNOWLEDGMENT_MESSAGE((short) 87),

    /**
     * A Mass Cancel Acknowledgment is an unsequenced message sent when a Cancel Order or Purge Orders message requesting a mass cancellation has completed cancelling all individual orders.
     */
    MASS_CANCEL_ACKNOWLEDGMENT_MESSAGE((short) 54),

    /**
     * A Tas Restatement is sent post-settlement time for each TAS (VXT) execution during the associated business day to communicate the updated Price and Symbol associated with the cleared execution.
     */
    TAS_RESTATEMENT_MESSAGE((short) 73),

    /**
     * A Variance Restatement is sent post-settlement time for each VA and VAO execution during the associated business day is used to communicate updated Price, Size and Symbol associated with the cleared execution.
     */
    VARIANCE_RESTATEMENT_MESSAGE((short) 74),

    /**
     * A TAS Quote Restatement is sent post-settlement time for each TAS (VXT) quote execution during the associated business day to communicate the updated Price and Symbol associated with the cleared execution.
     */
    TAS_QUOTE_RESTATEMENT_MESSAGE((short) 117),

    /**
     * A Variance Quote Restatement is sent post-settlement time for each VA and VAO execution during the associated business day is used to communicate updated Price, Size and Symbol associated with the cleared execution.
     */
    VARIANCE_QUOTE_RESTATEMENT_MESSAGE((short) 118);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
