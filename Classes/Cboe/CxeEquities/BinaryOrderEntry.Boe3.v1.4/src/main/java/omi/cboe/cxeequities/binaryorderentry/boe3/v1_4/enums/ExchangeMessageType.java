package omi.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * type of message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ExchangeMessageType {

    /**
     * A Login Response message is sent in response to a Login Request message
     */
    LOGIN_RESPONSE_MESSAGE(501, "A Login Response message is sent in response to a Login Request message"),

    /**
     * Replay Complete
     */
    REPLAY_COMPLETE_MESSAGE(502, "Replay Complete"),

    /**
     * A Logout Response is usually sent in response to a Logout Request
     */
    LOGOUT_RESPONSE_MESSAGE(503, "A Logout Response is usually sent in response to a Logout Request"),

    /**
     * Server Heartbeat
     */
    SERVER_HEARTBEAT_MESSAGE(504, "Server Heartbeat"),

    /**
     * Confirms that a new order has been accepted, or that a GTC or GTD order was carried from a previous day
     */
    ORDER_ACKNOWLEDGEMENT_EU_EQUITIES_V1(7501, "Confirms that a new order has been accepted, or that a GTC or GTD order was carried from a previous day"),

    /**
     * Sent when a new order is rejected
     */
    ORDER_REJECTED_EU_EQUITIES_V1(7502, "Sent when a new order is rejected"),

    /**
     * Confirms that an order has been cancelled, solicited or unsolicited
     */
    ORDER_CANCELLED_EU_EQUITIES_V1(7506, "Confirms that an order has been cancelled, solicited or unsolicited"),

    /**
     * Sent when a cancel request is rejected
     */
    CANCEL_REJECTED_EU_EQUITIES_V1(7507, "Sent when a cancel request is rejected"),

    /**
     * Confirms that an order has been modified
     */
    ORDER_MODIFIED_EU_EQUITIES_V1(7503, "Confirms that an order has been modified"),

    /**
     * Sent when a modify request is rejected
     */
    MODIFY_REJECTED_EU_EQUITIES_V1(7504, "Sent when a modify request is rejected"),

    /**
     * Sent when an order is partially or fully executed
     */
    ORDER_EXECUTION_EU_EQUITIES_V1(7505, "Sent when an order is partially or fully executed"),

    /**
     * Confirms that a purge request has been processed
     */
    PURGE_ACKNOWLEDGEMENT_EU_EQUITIES_V1(7509, "Confirms that a purge request has been processed"),

    /**
     * Sent when a purge request is rejected
     */
    PURGE_REJECTED_EU_EQUITIES_V1(7510, "Sent when a purge request is rejected"),

    /**
     * An order was modified without an explicit Modify Order request
     */
    ORDER_RESTATED_EU_EQUITIES_V1(7511, "An order was modified without an explicit Modify Order request"),

    /**
     * Sent when a previously reported execution is cancelled (busted); trade corrections are not supported in Europe
     */
    TRADE_CANCEL_CORRECT_EU_EQUITIES_V1(7508, "Sent when a previously reported execution is cancelled (busted); trade corrections are not supported in Europe"),

    /**
     * Sent at the end of the trading day for each GTC or GTD order that persists to a later trading day
     */
    DONE_FOR_DAY_EU_EQUITIES_V1(7512, "Sent at the end of the trading day for each GTC or GTD order that persists to a later trading day"),

    /**
     * Sent in response to every Purge Reset message
     */
    PURGE_RESET_ACKNOWLEDGEMENT_EU_EQUITIES_V1(7513, "Sent in response to every Purge Reset message");

    private final int wire;

    private final String description;

    ExchangeMessageType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ExchangeMessageType> fromWire(int wire) {
        return switch (wire) {
            case 501 -> Optional.of(LOGIN_RESPONSE_MESSAGE);
            case 502 -> Optional.of(REPLAY_COMPLETE_MESSAGE);
            case 503 -> Optional.of(LOGOUT_RESPONSE_MESSAGE);
            case 504 -> Optional.of(SERVER_HEARTBEAT_MESSAGE);
            case 7501 -> Optional.of(ORDER_ACKNOWLEDGEMENT_EU_EQUITIES_V1);
            case 7502 -> Optional.of(ORDER_REJECTED_EU_EQUITIES_V1);
            case 7506 -> Optional.of(ORDER_CANCELLED_EU_EQUITIES_V1);
            case 7507 -> Optional.of(CANCEL_REJECTED_EU_EQUITIES_V1);
            case 7503 -> Optional.of(ORDER_MODIFIED_EU_EQUITIES_V1);
            case 7504 -> Optional.of(MODIFY_REJECTED_EU_EQUITIES_V1);
            case 7505 -> Optional.of(ORDER_EXECUTION_EU_EQUITIES_V1);
            case 7509 -> Optional.of(PURGE_ACKNOWLEDGEMENT_EU_EQUITIES_V1);
            case 7510 -> Optional.of(PURGE_REJECTED_EU_EQUITIES_V1);
            case 7511 -> Optional.of(ORDER_RESTATED_EU_EQUITIES_V1);
            case 7508 -> Optional.of(TRADE_CANCEL_CORRECT_EU_EQUITIES_V1);
            case 7512 -> Optional.of(DONE_FOR_DAY_EU_EQUITIES_V1);
            case 7513 -> Optional.of(PURGE_RESET_ACKNOWLEDGEMENT_EU_EQUITIES_V1);
            default -> Optional.empty();
        };
    }
}
