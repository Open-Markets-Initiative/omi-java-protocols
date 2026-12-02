package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

/**
 * Return message type for which the bitfields are being specified (e.g., 0x25 for an Order Acknowledgment message).
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Login Request Message.
     */
    LOGIN_REQUEST_MESSAGE((short) 55),

    /**
     * Logout Request Message.
     */
    LOGOUT_REQUEST_MESSAGE((short) 2),

    /**
     * Client Heartbeat Message.
     */
    CLIENT_HEARTBEAT_MESSAGE((short) 3),

    /**
     * Login Response Message.
     */
    LOGIN_RESPONSE_MESSAGE((short) 36),

    /**
     * Logout Message.
     */
    LOGOUT_MESSAGE((short) 8),

    /**
     * Server Heartbeat Message.
     */
    SERVER_HEARTBEAT_MESSAGE((short) 9),

    /**
     * Replay Complete Message.
     */
    REPLAY_COMPLETE_MESSAGE((short) 19),

    /**
     * New Order Message.
     */
    NEW_ORDER_MESSAGE((short) 56),

    /**
     * Cancel Order Message.
     */
    CANCEL_ORDER_MESSAGE((short) 57),

    /**
     * Modify Order Message.
     */
    MODIFY_ORDER_MESSAGE((short) 58),

    /**
     * Quote Update Message.
     */
    QUOTE_UPDATE_MESSAGE((short) 112),

    /**
     * Purge Orders Message.
     */
    PURGE_ORDERS_MESSAGE((short) 71),

    /**
     * Reset Risk Message.
     */
    RESET_RISK_MESSAGE((short) 86),

    /**
     * Order Acknowledgment Message.
     */
    ORDER_ACKNOWLEDGMENT_MESSAGE((short) 37),

    /**
     * Quote Update Acknowledgment Message.
     */
    QUOTE_UPDATE_ACKNOWLEDGMENT_MESSAGE((short) 113),

    /**
     * Order Rejected Message.
     */
    ORDER_REJECTED_MESSAGE((short) 38),

    /**
     * Quote Update Rejected Message.
     */
    QUOTE_UPDATE_REJECTED_MESSAGE((short) 120),

    /**
     * Order Modified Message.
     */
    ORDER_MODIFIED_MESSAGE((short) 39),

    /**
     * Quote Restated Message.
     */
    QUOTE_RESTATED_MESSAGE((short) 114),

    /**
     * User Modify Rejected Message.
     */
    USER_MODIFY_REJECTED_MESSAGE((short) 41),

    /**
     * Order Cancelled Message.
     */
    ORDER_CANCELLED_MESSAGE((short) 42),

    /**
     * Quote Cancelled Message.
     */
    QUOTE_CANCELLED_MESSAGE((short) 115),

    /**
     * Cancel Rejected Message.
     */
    CANCEL_REJECTED_MESSAGE((short) 43),

    /**
     * Order Execution Message.
     */
    ORDER_EXECUTION_MESSAGE((short) 44),

    /**
     * Quote Execution Message.
     */
    QUOTE_EXECUTION_MESSAGE((short) 116),

    /**
     * Trade Cancel or Correct Message.
     */
    TRADE_CANCEL_OR_CORRECT_MESSAGE((short) 45),

    /**
     * Purge Rejected Message.
     */
    PURGE_REJECTED_MESSAGE((short) 72),

    /**
     * Reset Risk Acknowledgment Message.
     */
    RESET_RISK_ACKNOWLEDGMENT_MESSAGE((short) 87),

    /**
     * Mass Cancel Acknowledgment Message.
     */
    MASS_CANCEL_ACKNOWLEDGMENT_MESSAGE((short) 54),

    /**
     * TAS Restatement (New Order Message) Message.
     */
    TAS_RESTATEMENT_NEW_ORDER_MESSAGE_MESSAGE((short) 73),

    /**
     * Variance Restatement (New Order Message) Message.
     */
    VARIANCE_RESTATEMENT_NEW_ORDER_MESSAGE_MESSAGE((short) 74),

    /**
     * TAS Quote Restatement Message.
     */
    TAS_QUOTE_RESTATEMENT_MESSAGE((short) 117),

    /**
     * Variance Quote Restatement Message.
     */
    VARIANCE_QUOTE_RESTATEMENT_MESSAGE((short) 118);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
