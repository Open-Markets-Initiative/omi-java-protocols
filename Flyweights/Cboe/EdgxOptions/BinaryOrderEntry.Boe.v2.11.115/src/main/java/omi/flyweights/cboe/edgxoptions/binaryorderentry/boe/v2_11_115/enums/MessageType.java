package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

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
     * New Order Cross Message.
     */
    NEW_ORDER_CROSS_MESSAGE((short) 65),

    /**
     * New Complex Order Message.
     */
    NEW_COMPLEX_ORDER_MESSAGE((short) 75),

    /**
     * New Order Cross Multileg Message.
     */
    NEW_ORDER_CROSS_MULTILEG_MESSAGE((short) 90),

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
    QUOTE_UPDATE_MESSAGE((short) 85),

    /**
     * Quote Update (Short) Message.
     */
    QUOTE_UPDATE_SHORT_MESSAGE((short) 89),

    /**
     * Complex Quote Update Message.
     */
    COMPLEX_QUOTE_UPDATE_MESSAGE((short) 132),

    /**
     * Complex Quote Update (Short) Message.
     */
    COMPLEX_QUOTE_UPDATE_SHORT_MESSAGE((short) 134),

    /**
     * Purge Orders Message.
     */
    PURGE_ORDERS_MESSAGE((short) 71),

    /**
     * Reset Risk Message.
     */
    RESET_RISK_MESSAGE((short) 86),

    /**
     * New Complex Instrument Message.
     */
    NEW_COMPLEX_INSTRUMENT_MESSAGE((short) 76),

    /**
     * Add Floor Trade Message.
     */
    ADD_FLOOR_TRADE_MESSAGE((short) 92),

    /**
     * Floor Trade Confirmation Message.
     */
    FLOOR_TRADE_CONFIRMATION_MESSAGE((short) 91),

    /**
     * Delete Floor Trade Message.
     */
    DELETE_FLOOR_TRADE_MESSAGE((short) 93),

    /**
     * Order Acknowledgment Message.
     */
    ORDER_ACKNOWLEDGMENT_MESSAGE((short) 37),

    /**
     * Cross Order Acknowledgment Message.
     */
    CROSS_ORDER_ACKNOWLEDGMENT_MESSAGE((short) 67),

    /**
     * Quote Update Acknowledgment Message.
     */
    QUOTE_UPDATE_ACKNOWLEDGMENT_MESSAGE((short) 81),

    /**
     * Order Rejected Message.
     */
    ORDER_REJECTED_MESSAGE((short) 38),

    /**
     * Cross Order Rejected Message.
     */
    CROSS_ORDER_REJECTED_MESSAGE((short) 68),

    /**
     * Quote Update Rejected Message.
     */
    QUOTE_UPDATE_REJECTED_MESSAGE((short) 88),

    /**
     * Order Modified Message.
     */
    ORDER_MODIFIED_MESSAGE((short) 39),

    /**
     * Order Restated Message.
     */
    ORDER_RESTATED_MESSAGE((short) 40),

    /**
     * Quote Restated Message.
     */
    QUOTE_RESTATED_MESSAGE((short) 82),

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
    QUOTE_CANCELLED_MESSAGE((short) 83),

    /**
     * Cross Order Cancelled Message.
     */
    CROSS_ORDER_CANCELLED_MESSAGE((short) 70),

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
    QUOTE_EXECUTION_MESSAGE((short) 84),

    /**
     * Complex Quote Execution Message.
     */
    COMPLEX_QUOTE_EXECUTION_MESSAGE((short) 135),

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
     * Purge Notification Message.
     */
    PURGE_NOTIFICATION_MESSAGE((short) 99),

    /**
     * Complex Instrument Accepted Message.
     */
    COMPLEX_INSTRUMENT_ACCEPTED_MESSAGE((short) 77),

    /**
     * Complex Instrument Rejected Message.
     */
    COMPLEX_INSTRUMENT_REJECTED_MESSAGE((short) 78),

    /**
     * Floor Trade Notification Message.
     */
    FLOOR_TRADE_NOTIFICATION_MESSAGE((short) 98),

    /**
     * Add Floor Trade Rejected Message.
     */
    ADD_FLOOR_TRADE_REJECTED_MESSAGE((short) 95),

    /**
     * Floor Trade Confirmation Rejected Message.
     */
    FLOOR_TRADE_CONFIRMATION_REJECTED_MESSAGE((short) 94),

    /**
     * Delete Floor Trade Rejected Message.
     */
    DELETE_FLOOR_TRADE_REJECTED_MESSAGE((short) 96),

    /**
     * Delete Floor Trade Acknowledgement Message.
     */
    DELETE_FLOOR_TRADE_ACKNOWLEDGEMENT_MESSAGE((short) 97);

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
