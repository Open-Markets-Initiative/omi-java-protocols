package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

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
    ORDER_ACKNOWLEDGEMENT_AU_EQUITIES_V1(3501),

    /**
     * Order Rejected messages are sent in response to a New Order which must be rejected
     */
    ORDER_REJECTED_AU_EQUITIES_V1(3502),

    /**
     * Order Modified messages are sent in response to a Modify Order to indicate that the order has been successfully modified
     */
    ORDER_MODIFIED_AU_EQUITIES_V1(3503),

    /**
     * Modify Rejected messages are sent in response to a Modify Order for an order which cannot be modified
     */
    MODIFY_REJECTED_AU_EQUITIES_V1(3504),

    /**
     * Order restatement for an iceberg reload or a Self-Trade Protection reduction or cancellation
     */
    ORDER_RESTATED_AU_EQUITIES_V1(3505),

    /**
     * An Order Execution is sent for each fill on an order
     */
    ORDER_EXECUTION_AU_EQUITIES_V1(3506),

    /**
     * Order Cancelled message
     */
    ORDER_CANCELLED_AU_EQUITIES_V1(3507),

    /**
     * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur
     */
    CANCEL_REJECTED_AU_EQUITIES_V1(3508),

    /**
     * Order Execution Restated messages will be issued for all (unbroken) fills of MOC orders after the closing price has been determined
     */
    EXECUTION_RESTATEMENT_AU_EQUITIES_V1(3509),

    /**
     * A Purge Acknowledgment is an unsequenced message sent when a Purge Orders message requesting an order purge has completed cancelling all individual orders
     */
    PURGE_ACKNOWLEDGEMENT_AU_EQUITIES_V1(3510),

    /**
     * A Purge Rejected message is sent in response to a Purge Orders message to indicate that the mass cancellation cannot occur
     */
    PURGE_REJECTED_AU_EQUITIES_V1(3511),

    /**
     * Used to provide notification that a trade has been cancelled (busted) or corrected (price change only)
     */
    TRADE_CANCEL_CORRECT_AU_EQUITIES_V1(3512),

    /**
     * Order Modified messages are sent in response to a Modify Order, with ExpireDate for multi-day orders
     */
    ORDER_MODIFIED_AU_EQUITIES_V2(3513),

    /**
     * The Carried Restatement message is used to indicate the restoration of a multi-day GTC or GTD orders at the start of a new business day
     */
    CARRIED_RESTATEMENT_AU_EQUITIES_V1(3514),

    /**
     * Done For Day messages represent orders persisted during the current day session to carry over to the next session
     */
    DONE_FOR_DAY_AU_EQUITIES_V1(3515);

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
