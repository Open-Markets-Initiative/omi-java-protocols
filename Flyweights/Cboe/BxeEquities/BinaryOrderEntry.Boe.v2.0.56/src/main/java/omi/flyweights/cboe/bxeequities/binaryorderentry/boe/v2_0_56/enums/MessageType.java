package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_56.enums;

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
     * Cancel Order V2 Message.
     */
    CANCEL_ORDER_V2_MESSAGE((short) 57),

    /**
     * Modify Order V2 Message.
     */
    MODIFY_ORDER_V2_MESSAGE((short) 58),

    /**
     * Purge Orders V2 Message.
     */
    PURGE_ORDERS_V2_MESSAGE((short) 71),

    /**
     * Trade Capture Report V2 Message.
     */
    TRADE_CAPTURE_REPORT_V2_MESSAGE((short) 60),

    /**
     * Order Acknowledgment V2 Message.
     */
    ORDER_ACKNOWLEDGMENT_V2_MESSAGE((short) 37),

    /**
     * Order Rejected V2 Message.
     */
    ORDER_REJECTED_V2_MESSAGE((short) 38),

    /**
     * Order Modified V2 Message.
     */
    ORDER_MODIFIED_V2_MESSAGE((short) 39),

    /**
     * Order Restated V2 Message.
     */
    ORDER_RESTATED_V2_MESSAGE((short) 40),

    /**
     * User Modify Rejected V2 Message.
     */
    USER_MODIFY_REJECTED_V2_MESSAGE((short) 41),

    /**
     * Order Cancelled V2 Message.
     */
    ORDER_CANCELLED_V2_MESSAGE((short) 42),

    /**
     * Cancel Rejected V2 Message.
     */
    CANCEL_REJECTED_V2_MESSAGE((short) 43),

    /**
     * Order Execution V2 Message.
     */
    ORDER_EXECUTION_V2_MESSAGE((short) 44),

    /**
     * Trade Cancel or Correct V2 Message.
     */
    TRADE_CANCEL_OR_CORRECT_V2_MESSAGE((short) 45),

    /**
     * Purge Rejected V2 Message.
     */
    PURGE_REJECTED_V2_MESSAGE((short) 72),

    /**
     * Mass Cancel Acknowledgment V2 Message.
     */
    MASS_CANCEL_ACKNOWLEDGMENT_V2_MESSAGE((short) 54),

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
