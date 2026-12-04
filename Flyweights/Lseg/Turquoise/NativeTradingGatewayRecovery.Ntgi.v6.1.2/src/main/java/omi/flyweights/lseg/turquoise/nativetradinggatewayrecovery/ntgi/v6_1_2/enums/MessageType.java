package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Type of message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Allows the Participant and server to establish a session.
     */
    LOGON_MESSAGE('A'),

    /**
     * Allows the server to acknowledge a Participant's Logon.
     */
    LOGON_REPLY_MESSAGE('B'),

    /**
     * Allows the Participant and server to terminate a session.
     */
    LOGOUT_MESSAGE('5'),

    /**
     * Allows the Participant and server to exercise the communication line during periods of inactivity and verify that the interfaces at each end are available.
     */
    HEARTBEAT_MESSAGE('0'),

    /**
     * Allows the Participant to subscribe to missed messages through the Recovery Channel.
     */
    MISSED_MESSAGE_REQUEST_MESSAGE('M'),

    /**
     * Allows the server to acknowledge a Participant's Missed Message Request.
     */
    MISSED_MESSAGE_REQUEST_ACK_MESSAGE('N'),

    /**
     * Allows the Server to communicate the result of a Missed Message Request.
     */
    MISSED_MESSAGE_REPORT_MESSAGE('P'),

    /**
     * Allows the Server to reject a message that does not comply with the Native Trading Gateway messaging protocol.
     */
    REJECT_MESSAGE('3'),

    /**
     * Sent to All Native Recovery Channel Participants on the event of Order Cache Outage.
     */
    SYSTEM_STATUS_MESSAGE('n'),

    /**
     * Indicates order accepted, rejected, executed, expired, cancelled, cancel/replaced, trade cancel, BI triggered or pending cancel.
     */
    EXECUTION_REPORT_MESSAGE('8'),

    /**
     * Indicates that an Order Cancel Request or Order Cancel/Replace Request has been rejected.
     */
    ORDER_CANCEL_REJECT_MESSAGE('9'),

    /**
     * Indicates a mass order cancel request was accepted or rejected.
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE('r'),

    /**
     * Indicates that an application message could not be processed.
     */
    BUSINESS_REJECT_MESSAGE('j');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
