package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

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
     * Allows the Participant to subscribe to missed messages through the Recovery Channel.
     */
    MISSED_MESSAGE_REQUEST_MESSAGE('M', "Allows the Participant to subscribe to missed messages through the Recovery Channel."),

    /**
     * Allows the server to acknowledge a Participant's Missed Message Request.
     */
    MISSED_MESSAGE_REQUEST_ACK_MESSAGE('N', "Allows the server to acknowledge a Participant's Missed Message Request."),

    /**
     * Allows the Server to communicate the result of a Missed Message Request.
     */
    MISSED_MESSAGE_REPORT_MESSAGE('P', "Allows the Server to communicate the result of a Missed Message Request."),

    /**
     * Allows the Server to reject a message that does not comply with the Native Trading Gateway messaging protocol.
     */
    REJECT_MESSAGE('3', "Allows the Server to reject a message that does not comply with the Native Trading Gateway messaging protocol."),

    /**
     * Sent to All Native Recovery Channel Participants on the event of Order Cache Outage.
     */
    SYSTEM_STATUS_MESSAGE('n', "Sent to All Native Recovery Channel Participants on the event of Order Cache Outage."),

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
            case 'M' -> Optional.of(MISSED_MESSAGE_REQUEST_MESSAGE);
            case 'N' -> Optional.of(MISSED_MESSAGE_REQUEST_ACK_MESSAGE);
            case 'P' -> Optional.of(MISSED_MESSAGE_REPORT_MESSAGE);
            case '3' -> Optional.of(REJECT_MESSAGE);
            case 'n' -> Optional.of(SYSTEM_STATUS_MESSAGE);
            case '8' -> Optional.of(EXECUTION_REPORT_MESSAGE);
            case '9' -> Optional.of(ORDER_CANCEL_REJECT_MESSAGE);
            case 'r' -> Optional.of(ORDER_MASS_CANCEL_REPORT_MESSAGE);
            case 'j' -> Optional.of(BUSINESS_REJECT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
