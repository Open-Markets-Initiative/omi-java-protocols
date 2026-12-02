package omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums;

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
     * A New Order Cross message contains the details for both the agency (initiating) and contra side(s) of a cross order (such as an AIM order).
     */
    NEW_ORDER_CROSS_MESSAGE((short) 65),

    /**
     * A New Complex Order message contains the details required to enter an order on a complex instrument created with previously entered New Complex Instrument request.
     */
    NEW_ORDER_COMPLEX_MESSAGE((short) 75),

    /**
     * A New Order Cross Multileg message contains the details for both the agency (initiating) and contra side(s) of a cross order (such as an AIM order).
     */
    NEW_ORDER_CROSS_MULTILEG_MESSAGE((short) 90),

    /**
     * Request to cancel either a single order or mass cancellation of a group of orders.
     */
    CANCEL_ORDER_MESSAGE((short) 57),

    /**
     * Request to modify an order. T.
     */
    MODIFY_ORDER_MESSAGE((short) 58),

    /**
     * Request to enter or update one or more quotes.
     */
    QUOTE_UPDATE_MESSAGE((short) 85),

    /**
     * A shorter version of Quote Update which restricts the information which can be presented.
     */
    SHORT_QUOTE_UPDATE_MESSAGE((short) 89),

    /**
     * Request to cancel a group of orders across all the firm’s sessions.
     */
    PURGE_ORDER_MESSAGE((short) 71),

    /**
     * Reset or release Firm, Risk Root, or Custom Group ID level lockout conditions resulting from risk profile trips or self-imposed lockouts issued via Cancel Order or Purge Orders messages.
     */
    RISK_RESET_MESSAGE((short) 86),

    /**
     * A New Complex Instrument message is used to request that the system create a complex strategy.
     */
    NEW_COMPLEX_INSTRUMENT_MESSAGE((short) 76),

    /**
     * TPHs having in-person Market Makers on the Cboe trading floor can enter their version of a floor trade via the Add Floor Trade message type.
     */
    ADD_FLOOR_TRADE_MESSAGE((short) 92),

    /**
     * TPHs are encouraged to use Floor Trade Confirmation messages to respond to Floor Trade Notification messages if they agree with the terms of the trade. Alternatively, an Add Floor Trade message may be used to enter their version of the floor trade.
     */
    FLOOR_TRADE_CONFIRMATION_MESSAGE((short) 91),

    /**
     * TPHs having in-person Market Makers on the Cboe trading floor can request the deletion of their version of a floor trade via the Delete Floor Trade message type.
     */
    DELETE_FLOOR_TRADE_MESSAGE((short) 93),

    /**
     * An order has been acknowledged
     */
    ORDER_ACKNOWLEDGMENT_MESSAGE((short) 37),

    /**
     * Cross Order Acknowledgment messages are sent in response to New Order Cross and New Order Cross Multileg messages.
     */
    CROSS_ORDER_ACKNOWLEDGMENT_MESSAGE((short) 67),

    /**
     * Quote Update Acknowledgment messages are sent in response to a Quote Update message.
     */
    QUOTE_UPDATE_ACKNOWLEDGMENT_MESSAGE((short) 81),

    /**
     * Order Rejected messages are sent in response to a New Order which must be rejected.
     */
    ORDER_REJECTED_MESSAGE((short) 38),

    /**
     * Cross Order Rejected messages are sent in response to a New Order Cross and New Order Cross Multileg.
     */
    CROSS_ORDER_REJECTED_MESSAGE((short) 68),

    /**
     * Quote Update Rejected messages are sent in response to a Quote Update message when the entire quote block is rejected by the order handler.
     */
    QUOTE_UPDATE_REJECTED_MESSAGE((short) 88),

    /**
     * Order Modified messages are sent in response to a Modify Request to indicate that the order has been successfully modified.
     */
    ORDER_MODIFIED_MESSAGE((short) 39),

    /**
     * Order Restated messages are sent to inform the Member that an order has been asynchronously modified.
     */
    ORDER_RESTATED_MESSAGE((short) 40),

    /**
     * Quote Restated messages are sent to inform the Member that an order has been asynchronously modified for some reason by the Exchange. For quotes, this could happen if the MTP decrement method has been used by an inbound order against a resting quote.
     */
    QUOTE_RESTATED_MESSAGE((short) 82),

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
    QUOTE_CANCELLED_MESSAGE((short) 83),

    /**
     * A New Order Cross has been cancelled. Individual order allocations from the original New Order Cross and New Order Cross Multileg message will be echoed back in the repeating groups.
     */
    CROSS_ORDER_CANCELLED_MESSAGE((short) 70),

    /**
     * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur. Cancel Rejected messages are unsequenced.
     */
    CANCEL_REJECTED_MESSAGE((short) 43),

    /**
     * A Quote Execution message is used to indicate an execution has occurred on a resting quote.
     */
    QUOTE_EXECUTION_MESSAGE((short) 84),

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
    RESET_RISK_ACKNOWLEDGMENT_MESSAGE((short) 87),

    /**
     * A Mass Cancel Acknowledgment is an unsequenced message sent when a Cancel Order or Purge Orders message requesting a mass cancellation has completed cancelling all individual orders.
     */
    MASS_CANCEL_ACKNOWLEDGMENT_MESSAGE((short) 54),

    /**
     * The Complex Instrument Accepted is used to indicate acceptance of a complex strategy.
     */
    COMPLEX_INSTRUMENT_ACCEPTED_MESSAGE((short) 77),

    /**
     * The Complex Instrument Rejected message is used to indicate that a requested complex strategy has been rejected. Complex Instrument Rejected messages are unsequenced.
     */
    COMPLEX_INSTRUMENT_REJECTED_MESSAGE((short) 78),

    /**
     * TPHs having in-person Market Makers on the Cboe trading floor may optionally receive Floor Trade Notification messages.
     */
    FLOOR_TRADE_NOTIFICATION_MESSAGE((short) 98),

    /**
     * The Add Floor Trade Rejected message is used to indicate that a requested Add Floor Trade has been rejected.
     */
    ADD_FLOOR_TRADE_REJECTED_MESSAGE((short) 95),

    /**
     * The Floor Trade Confirmation Rejected message is used to indicate that a requested Floor Trade Confirmation has been rejected.
     */
    FLOOR_TRADE_CONFIRMATION_REJECTED_MESSAGE((short) 94),

    /**
     * The Delete Floor Trade Rejected message is used to indicate that a requested Delete Floor Trade has been rejected.
     */
    DELETE_FLOOR_TRADE_REJECTED_MESSAGE((short) 96),

    /**
     * An Order Execution is sent for each fill on an order.
     */
    ORDER_EXECUTION_MESSAGE((short) 44);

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
