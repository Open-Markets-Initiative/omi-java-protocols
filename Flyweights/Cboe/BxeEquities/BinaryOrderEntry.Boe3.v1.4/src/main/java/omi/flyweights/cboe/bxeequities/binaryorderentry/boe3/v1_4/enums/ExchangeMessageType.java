package omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_4.enums;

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
     * Confirms that a new order has been accepted, or that a GTC or GTD order was carried from a previous day
     */
    ORDER_ACKNOWLEDGEMENT_EU_EQUITIES_V1(7501),

    /**
     * Sent when a new order is rejected
     */
    ORDER_REJECTED_EU_EQUITIES_V1(7502),

    /**
     * Confirms that an order has been cancelled, solicited or unsolicited
     */
    ORDER_CANCELLED_EU_EQUITIES_V1(7506),

    /**
     * Sent when a cancel request is rejected
     */
    CANCEL_REJECTED_EU_EQUITIES_V1(7507),

    /**
     * Confirms that an order has been modified
     */
    ORDER_MODIFIED_EU_EQUITIES_V1(7503),

    /**
     * Sent when a modify request is rejected
     */
    MODIFY_REJECTED_EU_EQUITIES_V1(7504),

    /**
     * Sent when an order is partially or fully executed
     */
    ORDER_EXECUTION_EU_EQUITIES_V1(7505),

    /**
     * Confirms that a purge request has been processed
     */
    PURGE_ACKNOWLEDGEMENT_EU_EQUITIES_V1(7509),

    /**
     * Sent when a purge request is rejected
     */
    PURGE_REJECTED_EU_EQUITIES_V1(7510),

    /**
     * An order was modified without an explicit Modify Order request
     */
    ORDER_RESTATED_EU_EQUITIES_V1(7511),

    /**
     * Sent when a previously reported execution is cancelled (busted); trade corrections are not supported in Europe
     */
    TRADE_CANCEL_CORRECT_EU_EQUITIES_V1(7508),

    /**
     * Sent at the end of the trading day for each GTC or GTD order that persists to a later trading day
     */
    DONE_FOR_DAY_EU_EQUITIES_V1(7512),

    /**
     * Sent in response to every Purge Reset message
     */
    PURGE_RESET_ACKNOWLEDGEMENT_EU_EQUITIES_V1(7513);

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
