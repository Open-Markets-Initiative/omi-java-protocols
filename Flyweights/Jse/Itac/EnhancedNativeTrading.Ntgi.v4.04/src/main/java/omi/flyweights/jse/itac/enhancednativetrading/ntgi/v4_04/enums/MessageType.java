package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums;

/**
 * Type of message rejected
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Allows the client to login to the server.
     */
    LOGON_MESSAGE('A'),

    /**
     * Used by the server to accept or reject a login request.
     */
    LOGON_RESPONSE_MESSAGE('B'),

    /**
     * Used by the client or server to terminate a session.
     */
    LOGOUT_MESSAGE('5'),

    /**
     * Used by the client and server to exercise the communication line during periods of inactivity.
     */
    HEARTBEAT_MESSAGE('0'),

    /**
     * Used by the server to reject a message that does not comply with the specifications.
     */
    REJECT_MESSAGE('3'),

    /**
     * Used by the client to recover missed messages through the Recovery Channel.
     */
    MISSED_MESSAGE_REQUEST_MESSAGE('M'),

    /**
     * Used by the server to accept or reject a request for missed messages.
     */
    MISSED_MESSAGE_REQUEST_ACK_MESSAGE('N'),

    /**
     * Used by the server to indicate that the transmission of missed messages is complete.
     */
    TRANSMISSION_COMPLETE_MESSAGE('P'),

    /**
     * Disseminated in the recovery channel to indicate the status of a partition.
     */
    SYSTEM_STATUS_MESSAGE('n'),

    /**
     * Allows the client to submit a new order.
     */
    NEW_ORDER_MESSAGE('D'),

    /**
     * Allows the client to cancel an Open or Parked order.
     */
    ORDER_CANCEL_REQUEST_MESSAGE('F'),

    /**
     * Allows the client to mass cancel orders.
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE('q'),

    /**
     * Allows the client to modify an Open or Parked order.
     */
    ORDER_CANCEL_REPLACE_REQUEST_MESSAGE('G'),

    /**
     * Allows the client to request an instrument creation intra-day.
     */
    SECURITY_DEFINITION_REQUEST_MESSAGE('O'),

    /**
     * Indicates the status of an order.
     */
    EXECUTION_REPORT_MESSAGE('8'),

    /**
     * Indicates that an order cancel or cancel replace request has been rejected.
     */
    ORDER_CANCEL_REJECT_MESSAGE('9'),

    /**
     * Indicates the outcome of an order mass cancel request.
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE('r'),

    /**
     * Indicates that a Security Definition Request has been accepted or rejected.
     */
    SECURITY_DEFINITION_RESPONSE_MESSAGE('R'),

    /**
     * Carries a market operations announcement.
     */
    NEWS_MESSAGE('Z'),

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
