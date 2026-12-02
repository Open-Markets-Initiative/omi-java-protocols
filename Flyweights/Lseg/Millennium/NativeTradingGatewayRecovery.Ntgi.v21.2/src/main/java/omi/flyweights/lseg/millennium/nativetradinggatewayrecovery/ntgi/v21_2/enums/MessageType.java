package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Type of message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Allows the client and server to establish a session.
     */
    LOGON_MESSAGE('A'),

    /**
     * Allows the server to acknowledge a client's Logon.
     */
    LOGON_REPLY_MESSAGE('B'),

    /**
     * Allows the client and server to terminate a session.
     */
    LOGOUT_MESSAGE('5'),

    /**
     * Allows the client and server to exercise the communication line during periods of inactivity and verify that the interfaces at each end are available.
     */
    HEARTBEAT_MESSAGE('0'),

    /**
     * Allows the client to subscribe to missed messages through the Recovery Channel.
     */
    MISSED_MESSAGE_REQUEST_MESSAGE('M'),

    /**
     * Allows the server to acknowledge a client's Missed Message Request.
     */
    MISSED_MESSAGE_REQUEST_ACK_MESSAGE('N'),

    /**
     * Allows the server to communicate the result of a Missed Message Request.
     */
    MISSED_MESSAGE_REPORT_MESSAGE('P'),

    /**
     * Used to reject a message that does not comply with the Native Trading Gateway messaging protocol.
     */
    REJECT_MESSAGE('3'),

    /**
     * Indicates service non availability of a partition, disseminated on the recovery and realtime channels.
     */
    SYSTEM_STATUS_MESSAGE('n'),

    /**
     * Indicates order accepted, rejected, executed, expired, cancelled, cancel/replaced, restated or suspended, or a trade cancel.
     */
    EXECUTION_REPORT_MESSAGE('8'),

    /**
     * Indicates that a mass order cancel request was accepted or rejected.
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE('r'),

    /**
     * Carries a Request For Quote. Sent by the Requester to submit an RFQ, and by the server to deliver it to the Market Maker.
     */
    QUOTE_REQUEST_MESSAGE('a'),

    /**
     * Allows the server to communicate the status of the RFQ to the Requester.
     */
    QUOTE_STATUS_REPORT_MESSAGE('c'),

    /**
     * Rejects an RFQ. Sent by the Market Maker to reject, and by the server to reject or to relay a Market Maker rejection.
     */
    QUOTE_REQUEST_REJECT_MESSAGE('b'),

    /**
     * Carries an RFQ Quote. Sent by the Market Maker to accept an RFQ, and by the server to deliver the quote to the Requester.
     */
    RFQ_QUOTE_MESSAGE('d'),

    /**
     * Allows the server to acknowledge a new or modified RFQ Quote to the Market Maker.
     */
    QUOTE_ACK_MESSAGE('e'),

    /**
     * Carries an RFQ response. Sent by the Requester to execute or cancel an RFQ Quote, and by the server to report quote and RFQ status.
     */
    QUOTE_RESPONSE_MESSAGE('f'),

    /**
     * Allows the system to notify the Requester and the Market Maker about a trade or the status of the quote.
     */
    RFQ_EXECUTION_REPORT_MESSAGE('g');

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
