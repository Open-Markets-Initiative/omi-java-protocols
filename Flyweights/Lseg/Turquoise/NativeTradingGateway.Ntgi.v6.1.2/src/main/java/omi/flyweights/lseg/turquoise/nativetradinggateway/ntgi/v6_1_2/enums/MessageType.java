package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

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
     * Allows the Server to reject a message that does not comply with the Native Trading Gateway messaging protocol.
     */
    REJECT_MESSAGE('3'),

    /**
     * Allows the Participant to submit a new order.
     */
    NEW_ORDER_MESSAGE('D'),

    /**
     * Allows the Participant to cancel/replace a live order.
     */
    ORDER_CANCEL_REPLACE_REQUEST_MESSAGE('G'),

    /**
     * Allows the Participant to cancel a live order.
     */
    ORDER_CANCEL_REQUEST_MESSAGE('F'),

    /**
     * Allows the Participant to mass cancel all live orders, those for an instrument or those for a segment.
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE('q'),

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
     * Allows the client to submit a BTF pre-arranged Trade.
     */
    NEW_CROSS_BTF_MESSAGE('C'),

    /**
     * Allows the client to cancel a Committed BTF pre-arranged Trade.
     */
    CROSS_BTF_CANCEL_REQUEST_MESSAGE('H'),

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
