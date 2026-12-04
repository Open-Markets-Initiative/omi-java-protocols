package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.enums;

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
     * OrderAcknowledgementMessage
     */
    ORDER_ACKNOWLEDGEMENT_MESSAGE(2501),

    /**
     * OrderAcknowledgementMessage
     */
    CROSS_ORDER_ACKNOWLEDGMENT_MESSAGE(2502),

    /**
     * Quote Update Acknowledgment messages are sent in response to a Quote Update message
     */
    QUOTE_UPDATE_ACKNOWLEDGEMENT_MESSAGE(2517),

    /**
     * Order Rejected messages are sent in response to a New Order message which must be rejected
     */
    ORDER_REJECTED_MESSAGE(2503),

    /**
     * Cross Order Rejected messages are sent in response to a New Order Cross and New Order Cross Multileg message which must be rejected
     */
    CROSS_ORDER_REJECTED_MESSAGE(2504),

    /**
     * Quote Update Rejected messages are sent in response to a Quote Update message when the entire quote block is rejected by the order handler
     */
    QUOTE_UPDATE_REJECTED_MESSAGE(2518),

    /**
     * Order Modified messages are sent in response to a Modify Request message to indicate that the order has been successfully modified
     */
    ORDER_MODIFIED_MESSAGE(2507),

    /**
     * Order Restated messages are sent to inform the Member that an order has been asynchronously modified
     */
    ORDER_RESTATED_MESSAGE(2509),

    /**
     * Quote Restated messages are sent to inform the Member that an order has been asynchronously modified for some reason by the Exchange
     */
    QUOTE_RESTATED_MESSAGE(2521),

    /**
     * User Modify Rejected messages are sent in response to a Modify Order message for an order which cannot be modified
     */
    MODIFY_REJECTED_MESSAGE(2508),

    /**
     * This message indicates an order has been cancelled
     */
    ORDER_CANCELLED_MESSAGE(2512),

    /**
     * A Quote Cancelled message will be sent to indicate an unsolicited cancellation of a quote entered with a Quote Update message
     */
    QUOTE_CANCELLED_MESSAGE(2519),

    /**
     * A New Order Cross message has been cancelled
     */
    CROSS_ORDER_CANCELLED_MESSAGE(2513),

    /**
     * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur
     */
    CANCEL_REJECTED_MESSAGE(2514),

    /**
     * An Order Execution message is sent for each fill on an order
     */
    ORDER_EXECUTION_MESSAGE(2515),

    /**
     * A Quote Execution message is used to indicate an execution has occurred on a resting quote
     */
    QUOTE_EXECUTION_MESSAGE(2520),

    /**
     * A Complex Quote Execution message is used to indicate an execution has occurred on a resting complex quote
     */
    COMPLEX_QUOTE_EXECUTION_MESSAGE(2529),

    /**
     * Used to relay a trade which has been cancelled (busted) or corrected
     */
    TRADE_CANCEL_CORRECT_MESSAGE(2516),

    /**
     * A Purge Rejected message is sent in response to a Purge Orders message to indicate that the mass cancellation cannot occur
     */
    PURGE_REJECTED_MESSAGE(2526),

    /**
     * Response to a Reset Risk message request
     */
    RESET_RISK_ACKNOWLEDGEMENT_MESSAGE(2522),

    /**
     * A Mass Cancel Acknowledgment message is an unsequenced message sent when a Mass Cancel Order message requesting a mass cancellation has completed canceling all individual orders
     */
    MASS_CANCEL_ACKNOWLEDGMENT_MESSAGE(2523),

    /**
     * A Mass Cancel Rejected message is sent in response to a Mass Cancel message to indicate that the mass cancellation cannot occur
     */
    MASS_CANCEL_REJECTED_MESSAGE(2524),

    /**
     * A Purge Acknowledgment message is an unsequenced message sent when a Purge Orders message requesting an order purge has completed canceling all individual orders
     */
    PURGE_ACKNOWLEDGEMENT_MESSAGE(2525),

    /**
     * One Purge Notification message is sent for each matching unit that cancelled orders for that order entry port
     */
    PURGE_NOTIFICATION_MESSAGE(2527),

    /**
     * The New Complex Instrument Accepted message is used to indicate acceptance of a complex strategy
     */
    NEW_COMPLEX_INSTRUMENT_ACCEPTED_MESSAGE(2505),

    /**
     * The New Complex Instrument Rejected message is used to indicate that a requested complex strategy has been rejected
     */
    NEW_COMPLEX_INSTRUMENT_REJECTED_MESSAGE(2506),

    /**
     * The Carried Restatement message is used to indicate the restoration of a multi-day GTC or GTD order at the start of a new business day
     */
    CARRIED_RESTATEMENT_MESSAGE(2510),

    /**
     * The Done For Day messages represent orders persisted during the current day session to carry over to the next session
     */
    DONE_FOR_DAY_MESSAGE(2511),

    /**
     * TPHs with Market Makers on the Cboe trading floor may optionally receive Floor Trade Notification messages
     */
    FLOOR_TRADE_NOTIFICATION_MESSAGE(2530),

    /**
     * The Add Floor Trade Rejected message is used to indicate that a requested Add Floor Trade message has been rejected
     */
    FLOOR_TRADE_CONFIRMATION_REJECTED_MESSAGE(2532),

    /**
     * The Add Floor Trade Rejected message is used to indicate that a requested Add Floor Trade message has been rejected
     */
    ADD_FLOOR_TRADE_REJECTED_MESSAGE(2531),

    /**
     * The Delete Floor Trade Rejected message is used to indicate that a requested Delete Floor Trade message has been rejected
     */
    DELETE_FLOOR_TRADE_REJECTED_MESSAGE(2533),

    /**
     * Orders routed to the trading floor will be represented before being traded in open outcry
     */
    FLOOR_ORDER_REPRESENTED_MESSAGE(2535),

    /**
     * A Delete Floor Trade Acknowledgment message is an unsequenced message sent when a Delete Floor Trade message has been accepted
     */
    DELETE_FLOOR_TRADE_ACKNOWLEDGEMENT_MESSAGE(2534);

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
