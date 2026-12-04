package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Type of message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Allows the Participant and server to establish a session.
     */
    LOGON_MESSAGE('A', "Allows the Participant and server to establish a session."),

    /**
     * Allows the server to acknowledge a Participant's Logon.
     */
    LOGON_REPLY_MESSAGE('B', "Allows the server to acknowledge a Participant's Logon."),

    /**
     * Allows the Participant and server to terminate a session.
     */
    LOGOUT_MESSAGE('5', "Allows the Participant and server to terminate a session."),

    /**
     * Allows the Participant and server to exercise the communication line during periods of inactivity and verify that the interfaces at each end are available.
     */
    HEARTBEAT_MESSAGE('0', "Allows the Participant and server to exercise the communication line during periods of inactivity and verify that the interfaces at each end are available."),

    /**
     * Allows the Server to reject a message that does not comply with the Native Trading Gateway messaging protocol.
     */
    REJECT_MESSAGE('3', "Allows the Server to reject a message that does not comply with the Native Trading Gateway messaging protocol."),

    /**
     * Allows the Participant to submit a new order.
     */
    NEW_ORDER_MESSAGE('D', "Allows the Participant to submit a new order."),

    /**
     * Allows the Participant to cancel/replace a live order.
     */
    ORDER_CANCEL_REPLACE_REQUEST_MESSAGE('G', "Allows the Participant to cancel/replace a live order."),

    /**
     * Allows the Participant to cancel a live order.
     */
    ORDER_CANCEL_REQUEST_MESSAGE('F', "Allows the Participant to cancel a live order."),

    /**
     * Allows the Participant to mass cancel all live orders, those for an instrument or those for a segment.
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE('q', "Allows the Participant to mass cancel all live orders, those for an instrument or those for a segment."),

    /**
     * Indicates order accepted, rejected, executed, expired, cancelled, cancel/replaced, trade cancel, BI triggered or pending cancel.
     */
    EXECUTION_REPORT_MESSAGE('8', "Indicates order accepted, rejected, executed, expired, cancelled, cancel/replaced, trade cancel, BI triggered or pending cancel."),

    /**
     * Indicates that an Order Cancel Request or Order Cancel/Replace Request has been rejected.
     */
    ORDER_CANCEL_REJECT_MESSAGE('9', "Indicates that an Order Cancel Request or Order Cancel/Replace Request has been rejected."),

    /**
     * Indicates a mass order cancel request was accepted or rejected.
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE('r', "Indicates a mass order cancel request was accepted or rejected."),

    /**
     * Allows the client to submit a BTF pre-arranged Trade.
     */
    NEW_CROSS_BTF_MESSAGE('C', "Allows the client to submit a BTF pre-arranged Trade."),

    /**
     * Allows the client to cancel a Committed BTF pre-arranged Trade.
     */
    CROSS_BTF_CANCEL_REQUEST_MESSAGE('H', "Allows the client to cancel a Committed BTF pre-arranged Trade."),

    /**
     * Indicates that an application message could not be processed.
     */
    BUSINESS_REJECT_MESSAGE('j', "Indicates that an application message could not be processed.");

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
            case 'A' -> Optional.of(LOGON_MESSAGE);
            case 'B' -> Optional.of(LOGON_REPLY_MESSAGE);
            case '5' -> Optional.of(LOGOUT_MESSAGE);
            case '0' -> Optional.of(HEARTBEAT_MESSAGE);
            case '3' -> Optional.of(REJECT_MESSAGE);
            case 'D' -> Optional.of(NEW_ORDER_MESSAGE);
            case 'G' -> Optional.of(ORDER_CANCEL_REPLACE_REQUEST_MESSAGE);
            case 'F' -> Optional.of(ORDER_CANCEL_REQUEST_MESSAGE);
            case 'q' -> Optional.of(ORDER_MASS_CANCEL_REQUEST_MESSAGE);
            case '8' -> Optional.of(EXECUTION_REPORT_MESSAGE);
            case '9' -> Optional.of(ORDER_CANCEL_REJECT_MESSAGE);
            case 'r' -> Optional.of(ORDER_MASS_CANCEL_REPORT_MESSAGE);
            case 'C' -> Optional.of(NEW_CROSS_BTF_MESSAGE);
            case 'H' -> Optional.of(CROSS_BTF_CANCEL_REQUEST_MESSAGE);
            case 'j' -> Optional.of(BUSINESS_REJECT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
