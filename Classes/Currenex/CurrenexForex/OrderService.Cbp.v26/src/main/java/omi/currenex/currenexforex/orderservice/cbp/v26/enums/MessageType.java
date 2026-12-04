package omi.currenex.currenexforex.orderservice.cbp.v26.enums;

import java.util.Optional;

/**
 * The type of message being sent
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Client initiates a session by submitting a Logon message
     */
    LOGON('A', "Client initiates a session by submitting a Logon message"),

    /**
     * Terminate a session by sending a Logout message
     */
    LOGOUT('B', "Terminate a session by sending a Logout message"),

    /**
     * Keep-alive ping sent every three seconds; client must respond
     */
    HEARTBEAT('C', "Keep-alive ping sent every three seconds; client must respond"),

    /**
     * Request list of supported instruments
     */
    INSTRUMENT_INFO_REQUEST('E', "Request list of supported instruments"),

    /**
     * Definition of a currency or metal instrument
     */
    INSTRUMENT_INFO('D', "Definition of a currency or metal instrument"),

    /**
     * Submit a new order request
     */
    NEW_ORDER_REQUEST('L', "Submit a new order request"),

    /**
     * Acknowledge new order
     */
    NEW_ORDER_ACK('M', "Acknowledge new order"),

    /**
     * Request cancellation of an order
     */
    ORDER_CANCEL_REQUEST('N', "Request cancellation of an order"),

    /**
     * Rejection of Order Cancel Request
     */
    ORDER_CANCEL_REJECT('O', "Rejection of Order Cancel Request"),

    /**
     * Replace or cancel an order
     */
    ORDER_REPLACE_OR_CANCEL_REQUEST('P', "Replace or cancel an order"),

    /**
     * Acknowledge replace/cancel
     */
    ORDER_REPLACE_OR_CANCEL_ACK('Q', "Acknowledge replace/cancel"),

    /**
     * Unsolicited cancellation/expiry notice
     */
    ORDER_CANCELED_OR_EXPIRED('R', "Unsolicited cancellation/expiry notice"),

    /**
     * Trade execution notification
     */
    TRADE('T', "Trade execution notification"),

    /**
     * Notification of expected fill
     */
    PENDING_FILL('U', "Notification of expected fill"),

    /**
     * Notification of pending fill cancellation
     */
    PENDING_FILL_CANCEL('V', "Notification of pending fill cancellation"),

    /**
     * Trade notification linked to pending fill
     */
    TRADE_PENDING('t', "Trade notification linked to pending fill"),

    /**
     * Request retransmission of missed messages
     */
    RESEND_REQUEST('2', "Request retransmission of missed messages"),

    /**
     * Skip non-resendable or unavailable messages
     */
    GAP_FILL('4', "Skip non-resendable or unavailable messages");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(LOGON);
            case 'B' -> Optional.of(LOGOUT);
            case 'C' -> Optional.of(HEARTBEAT);
            case 'E' -> Optional.of(INSTRUMENT_INFO_REQUEST);
            case 'D' -> Optional.of(INSTRUMENT_INFO);
            case 'L' -> Optional.of(NEW_ORDER_REQUEST);
            case 'M' -> Optional.of(NEW_ORDER_ACK);
            case 'N' -> Optional.of(ORDER_CANCEL_REQUEST);
            case 'O' -> Optional.of(ORDER_CANCEL_REJECT);
            case 'P' -> Optional.of(ORDER_REPLACE_OR_CANCEL_REQUEST);
            case 'Q' -> Optional.of(ORDER_REPLACE_OR_CANCEL_ACK);
            case 'R' -> Optional.of(ORDER_CANCELED_OR_EXPIRED);
            case 'T' -> Optional.of(TRADE);
            case 'U' -> Optional.of(PENDING_FILL);
            case 'V' -> Optional.of(PENDING_FILL_CANCEL);
            case 't' -> Optional.of(TRADE_PENDING);
            case '2' -> Optional.of(RESEND_REQUEST);
            case '4' -> Optional.of(GAP_FILL);
            default -> Optional.empty();
        };
    }
}
