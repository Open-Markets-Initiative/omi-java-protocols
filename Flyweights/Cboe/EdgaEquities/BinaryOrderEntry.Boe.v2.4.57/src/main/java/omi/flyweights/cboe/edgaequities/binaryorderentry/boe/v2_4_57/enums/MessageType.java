package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums;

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
     * Purge Order Message.
     */
    PURGE_ORDER_MESSAGE((short) 71),

    /**
     * Order Acknowledgment Message.
     */
    ORDER_ACKNOWLEDGMENT_MESSAGE((short) 37),

    /**
     * Order Rejected Message.
     */
    ORDER_REJECTED_MESSAGE((short) 38),

    /**
     * Order Modified Message.
     */
    ORDER_MODIFIED_MESSAGE((short) 39),

    /**
     * Order Restated Message.
     */
    ORDER_RESTATED_MESSAGE((short) 40),

    /**
     * User Modify Rejected Message.
     */
    USER_MODIFY_REJECTED_MESSAGE((short) 41),

    /**
     * Order Cancelled Message.
     */
    ORDER_CANCELLED_MESSAGE((short) 42),

    /**
     * Cancel Rejected Message.
     */
    CANCEL_REJECTED_MESSAGE((short) 43),

    /**
     * Order Execution Message.
     */
    ORDER_EXECUTION_MESSAGE((short) 44),

    /**
     * Trade Cancel or Correct Message.
     */
    TRADE_CANCEL_OR_CORRECT_MESSAGE((short) 45),

    /**
     * Mass Cancel Acknowledgment Message.
     */
    MASS_CANCEL_ACKNOWLEDGMENT_MESSAGE((short) 54),

    /**
     * Purge Rejected Message.
     */
    PURGE_REJECTED_MESSAGE((short) 72);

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
