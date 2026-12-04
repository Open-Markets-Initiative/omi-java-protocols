package omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.enums;

/**
 * Message code, which section 2.1 names by a letter and a number, L for a Link Subsystem message and R for a Trading Subsystem message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Wake up call message, which either Taifex or the futures commission merchant may initiate in the logon phase of the Link Subsystem.
     */
    WAKE_UP_CALL_MESSAGE((short) 10),

    /**
     * Wake up call confirmed message, sent by the futures commission merchant to Taifex.
     */
    WAKE_UP_CALL_CONFIRMED_MESSAGE((short) 20),

    /**
     * Logon notice message, carrying the sequence No of the last message Taifex sent the futures commission merchant in the session.
     */
    LOGON_NOTICE_MESSAGE((short) 30),

    /**
     * Final Sequential Number Notification Message for Group, transmitting the group's last report sequence number to the futures commission merchant.
     */
    FINAL_SEQUENTIAL_NUMBER_NOTIFICATION_FOR_GROUP_MESSAGE((short) 230),

    /**
     * Request logon, sent by the futures commission merchant to Taifex with the start sequence of the messages it requests Taifex to resend.
     */
    REQUEST_LOGON_MESSAGE((short) 40),

    /**
     * Activate application system, sent by Taifex to the futures commission merchant.
     */
    ACTIVATE_APPLICATION_SYSTEM_MESSAGE((short) 50),

    /**
     * Activate application system confirmed, from which Taifex calculates the round trip time of the L50 message to determine the maximum peak flow per second.
     */
    ACTIVATE_APPLICATION_SYSTEM_CONFIRMED_MESSAGE((short) 60),

    /**
     * Logout message, sent by the futures commission merchant to Taifex, and carrying no field of its own beyond the common message header and the check sum.
     */
    LOGOUT_MESSAGE((short) 70),

    /**
     * Logout confirmed message, sent by Taifex to the futures commission merchant.
     */
    LOGOUT_CONFIRMED_MESSAGE((short) 80),

    /**
     * Confirm connection message, which either party sends when no new message has arrived from the other after the number of seconds set in the HeartBtInt field of L50.
     */
    CONFIRM_CONNECTION_MESSAGE((short) 104),

    /**
     * Connection confirmed message, with which a party answers the confirm connection message of the other.
     */
    CONNECTION_CONFIRMED_MESSAGE((short) 105),

    /**
     * Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the short product format.
     */
    ORDER_STATUS_REPORT_MESSAGE((short) 102),

    /**
     * Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the long product format.
     */
    ORDER_STATUS_REPORT_LONG_FORMAT_MESSAGE((short) 132),

    /**
     * Error report, with which Taifex rejects an order, quote or inquiry the futures commission merchant sent.
     */
    ERROR_REPORT_MESSAGE((short) 103),

    /**
     * FLEX Order status report, with which Taifex answers a FLEX order input and reports each execution against it, and which is not reported if the L20 version is 0.
     */
    FLEX_ORDER_STATUS_REPORT_MESSAGE((short) 202),

    /**
     * FLEX Error Report, with which Taifex rejects a FLEX order, quote or inquiry.
     */
    FLEX_ERROR_REPORT_MESSAGE((short) 203),

    /**
     * TMPDC initiate operation message, with which the broker requests the starting sequence of its drop copies.
     */
    DROP_COPY_INITIATE_OPERATION_MESSAGE((short) 115),

    /**
     * TMPDC initiate operation confirmed message, with which Taifex answers with a report start notice.
     */
    DROP_COPY_INITIATE_OPERATION_CONFIRMED_MESSAGE((short) 116),

    /**
     * TMPDC initiate FLEX operation message, with which the broker subscribes to the FLEX drop copies of a partition.
     */
    FLEX_DROP_COPY_INITIATE_OPERATION_MESSAGE((short) 215),

    /**
     * TMPDC initiate FLEX operation confirmed message, with which Taifex confirms the FLEX drop copy subscription.
     */
    FLEX_DROP_COPY_INITIATE_OPERATION_CONFIRMED_MESSAGE((short) 216);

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
