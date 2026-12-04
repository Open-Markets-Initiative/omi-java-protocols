package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums;

/**
 * The type of message being sent
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Client initiates a session by submitting a Logon message
     */
    LOGON('A'),

    /**
     * Terminate a session by sending a Logout message
     */
    LOGOUT('B'),

    /**
     * Keep-alive ping sent every three seconds; client must respond
     */
    HEARTBEAT('C'),

    /**
     * Request list of supported instruments
     */
    INSTRUMENT_INFO_REQUEST('E'),

    /**
     * Definition of a currency or metal instrument
     */
    INSTRUMENT_INFO('D'),

    /**
     * Submit a new order request
     */
    NEW_ORDER_REQUEST('L'),

    /**
     * Acknowledge new order
     */
    NEW_ORDER_ACK('M'),

    /**
     * Request cancellation of an order
     */
    ORDER_CANCEL_REQUEST('N'),

    /**
     * Rejection of Order Cancel Request
     */
    ORDER_CANCEL_REJECT('O'),

    /**
     * Replace or cancel an order
     */
    ORDER_REPLACE_OR_CANCEL_REQUEST('P'),

    /**
     * Acknowledge replace/cancel
     */
    ORDER_REPLACE_OR_CANCEL_ACK('Q'),

    /**
     * Unsolicited cancellation/expiry notice
     */
    ORDER_CANCELED_OR_EXPIRED('R'),

    /**
     * Trade execution notification
     */
    TRADE('T'),

    /**
     * Notification of expected fill
     */
    PENDING_FILL('U'),

    /**
     * Notification of pending fill cancellation
     */
    PENDING_FILL_CANCEL('V'),

    /**
     * Trade notification linked to pending fill
     */
    TRADE_PENDING('t'),

    /**
     * Request retransmission of missed messages
     */
    RESEND_REQUEST('2'),

    /**
     * Skip non-resendable or unavailable messages
     */
    GAP_FILL('4');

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
