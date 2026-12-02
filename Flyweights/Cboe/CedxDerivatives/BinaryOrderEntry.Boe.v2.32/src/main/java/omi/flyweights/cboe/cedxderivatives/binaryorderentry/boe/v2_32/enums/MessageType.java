package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums;

/**
 * Return message type for which the bitfields are being specified (e.g., 0x25 for an Order Ac- knowledgment V2 message)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Login Request V2 Message.
     */
    LOGIN_REQUEST_V2_MESSAGE((short) 55),

    /**
     * Logout Request Message.
     */
    LOGOUT_REQUEST_MESSAGE((short) 2),

    /**
     * Client Heartbeat Message.
     */
    CLIENT_HEARTBEAT_MESSAGE((short) 3),

    /**
     * Login Response V2 Message.
     */
    LOGIN_RESPONSE_V2_MESSAGE((short) 36),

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
     * New Order V2 Message.
     */
    NEW_ORDER_V2_MESSAGE((short) 56),

    /**
     * New Order Cross Message.
     */
    NEW_ORDER_CROSS_MESSAGE((short) 122),

    /**
     * New Complex Order Message.
     */
    NEW_COMPLEX_ORDER_MESSAGE((short) 75),

    /**
     * New Order Cross Multileg Message.
     */
    NEW_ORDER_CROSS_MULTILEG_MESSAGE((short) 133),

    /**
     * Cancel Order V2 Message.
     */
    CANCEL_ORDER_V2_MESSAGE((short) 57),

    /**
     * Modify Order V2 Message.
     */
    MODIFY_ORDER_V2_MESSAGE((short) 58),

    /**
     * Quote Update Message.
     */
    QUOTE_UPDATE_MESSAGE((short) 123),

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
     * Trade Capture Report V2 Message.
     */
    TRADE_CAPTURE_REPORT_V2_MESSAGE((short) 60),

    /**
     * Order Acknowledgment V2 Message.
     */
    ORDER_ACKNOWLEDGMENT_V2_MESSAGE((short) 37),

    /**
     * Cross Order Acknowledgment Message.
     */
    CROSS_ORDER_ACKNOWLEDGMENT_MESSAGE((short) 124),

    /**
     * Quote Update Acknowledgment Message.
     */
    QUOTE_UPDATE_ACKNOWLEDGMENT_MESSAGE((short) 125),

    /**
     * Order Rejected V2 Message.
     */
    ORDER_REJECTED_V2_MESSAGE((short) 38),

    /**
     * Cross Order Rejected Message.
     */
    CROSS_ORDER_REJECTED_MESSAGE((short) 126),

    /**
     * Quote Update Rejected Message.
     */
    QUOTE_UPDATE_REJECTED_MESSAGE((short) 127),

    /**
     * Order Modified V2 Message.
     */
    ORDER_MODIFIED_V2_MESSAGE((short) 39),

    /**
     * Order Restated Message.
     */
    ORDER_RESTATED_MESSAGE((short) 40),

    /**
     * Quote Restated Message.
     */
    QUOTE_RESTATED_MESSAGE((short) 128),

    /**
     * User Modify Rejected V2 Message.
     */
    USER_MODIFY_REJECTED_V2_MESSAGE((short) 41),

    /**
     * Order Cancelled V2 Message.
     */
    ORDER_CANCELLED_V2_MESSAGE((short) 42),

    /**
     * Quote Cancelled Message.
     */
    QUOTE_CANCELLED_MESSAGE((short) 129),

    /**
     * Cross Order Cancelled Message.
     */
    CROSS_ORDER_CANCELLED_MESSAGE((short) 130),

    /**
     * Cancel Rejected V2 Message.
     */
    CANCEL_REJECTED_V2_MESSAGE((short) 43),

    /**
     * Order Execution V2 Message.
     */
    ORDER_EXECUTION_V2_MESSAGE((short) 44),

    /**
     * Quote Execution Message.
     */
    QUOTE_EXECUTION_MESSAGE((short) 131),

    /**
     * Trade Cancel or Correct V2 Message.
     */
    TRADE_CANCEL_OR_CORRECT_V2_MESSAGE((short) 45),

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
     * Complex Instrument Accepted Message.
     */
    COMPLEX_INSTRUMENT_ACCEPTED_MESSAGE((short) 77),

    /**
     * Complex Instrument Rejected Message.
     */
    COMPLEX_INSTRUMENT_REJECTED_MESSAGE((short) 78),

    /**
     * Trade Capture Report Acknowledgment V2 Message.
     */
    TRADE_CAPTURE_REPORT_ACKNOWLEDGMENT_V2_MESSAGE((short) 48),

    /**
     * Trade Capture Report Reject V2 Message.
     */
    TRADE_CAPTURE_REPORT_REJECT_V2_MESSAGE((short) 49),

    /**
     * Trade Capture Confirm V2 Message.
     */
    TRADE_CAPTURE_CONFIRM_V2_MESSAGE((short) 50),

    /**
     * Trade Capture Report Decline V2 Message.
     */
    TRADE_CAPTURE_REPORT_DECLINE_V2_MESSAGE((short) 51);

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
