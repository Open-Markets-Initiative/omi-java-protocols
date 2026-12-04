package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Message code, which section 2.1 names by a letter and a number, L for a Link Subsystem message and R for a Trading Subsystem message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Wake up call message, which either Taifex or the futures commission merchant may initiate in the logon phase of the Link Subsystem.
     */
    WAKE_UP_CALL_MESSAGE((short) 10, "Wake up call message, which either Taifex or the futures commission merchant may initiate in the logon phase of the Link Subsystem."),

    /**
     * Wake up call confirmed message, sent by the futures commission merchant to Taifex.
     */
    WAKE_UP_CALL_CONFIRMED_MESSAGE((short) 20, "Wake up call confirmed message, sent by the futures commission merchant to Taifex."),

    /**
     * Logon notice message, carrying the sequence No of the last message Taifex sent the futures commission merchant in the session.
     */
    LOGON_NOTICE_MESSAGE((short) 30, "Logon notice message, carrying the sequence No of the last message Taifex sent the futures commission merchant in the session."),

    /**
     * Final Sequential Number Notification Message for Group, transmitting the group's last report sequence number to the futures commission merchant.
     */
    FINAL_SEQUENTIAL_NUMBER_NOTIFICATION_FOR_GROUP_MESSAGE((short) 230, "Final Sequential Number Notification Message for Group, transmitting the group's last report sequence number to the futures commission merchant."),

    /**
     * Request logon, sent by the futures commission merchant to Taifex with the start sequence of the messages it requests Taifex to resend.
     */
    REQUEST_LOGON_MESSAGE((short) 40, "Request logon, sent by the futures commission merchant to Taifex with the start sequence of the messages it requests Taifex to resend."),

    /**
     * Activate application system, sent by Taifex to the futures commission merchant.
     */
    ACTIVATE_APPLICATION_SYSTEM_MESSAGE((short) 50, "Activate application system, sent by Taifex to the futures commission merchant."),

    /**
     * Activate application system confirmed, from which Taifex calculates the round trip time of the L50 message to determine the maximum peak flow per second.
     */
    ACTIVATE_APPLICATION_SYSTEM_CONFIRMED_MESSAGE((short) 60, "Activate application system confirmed, from which Taifex calculates the round trip time of the L50 message to determine the maximum peak flow per second."),

    /**
     * Logout message, sent by the futures commission merchant to Taifex, and carrying no field of its own beyond the common message header and the check sum.
     */
    LOGOUT_MESSAGE((short) 70, "Logout message, sent by the futures commission merchant to Taifex, and carrying no field of its own beyond the common message header and the check sum."),

    /**
     * Logout confirmed message, sent by Taifex to the futures commission merchant.
     */
    LOGOUT_CONFIRMED_MESSAGE((short) 80, "Logout confirmed message, sent by Taifex to the futures commission merchant."),

    /**
     * Confirm connection message, which either party sends when no new message has arrived from the other after the number of seconds set in the HeartBtInt field of L50.
     */
    CONFIRM_CONNECTION_MESSAGE((short) 104, "Confirm connection message, which either party sends when no new message has arrived from the other after the number of seconds set in the HeartBtInt field of L50."),

    /**
     * Connection confirmed message, with which a party answers the confirm connection message of the other.
     */
    CONNECTION_CONFIRMED_MESSAGE((short) 105, "Connection confirmed message, with which a party answers the confirm connection message of the other."),

    /**
     * Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the short product format.
     */
    ORDER_STATUS_REPORT_MESSAGE((short) 102, "Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the short product format."),

    /**
     * Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the long product format.
     */
    ORDER_STATUS_REPORT_LONG_FORMAT_MESSAGE((short) 132, "Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the long product format."),

    /**
     * Execution report including head office and branch offices, which carries the executions of every protocol and neither the order response nor a deletion or decrease.
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_MESSAGE((short) 106, "Execution report including head office and branch offices, which carries the executions of every protocol and neither the order response nor a deletion or decrease."),

    /**
     * FLEX Order status report, with which Taifex answers a FLEX order input and reports each execution against it, and which is not reported if the L20 version is 0.
     */
    FLEX_ORDER_STATUS_REPORT_MESSAGE((short) 202, "FLEX Order status report, with which Taifex answers a FLEX order input and reports each execution against it, and which is not reported if the L20 version is 0."),

    /**
     * Clearing member initiate operation message, with which the clearing member requests the report start sequence of its downline FCM data.
     */
    CLEARING_MEMBER_INITIATE_OPERATION_MESSAGE((short) 115, "Clearing member initiate operation message, with which the clearing member requests the report start sequence of its downline FCM data."),

    /**
     * Clearing member initiate operation confirmed message, with which Taifex answers the clearing member with a report start notice.
     */
    CLEARING_MEMBER_INITIATE_OPERATION_CONFIRMED_MESSAGE((short) 116, "Clearing member initiate operation confirmed message, with which Taifex answers the clearing member with a report start notice."),

    /**
     * Clearing member initiate FLEX operation message, with which the clearing member subscribes to the FLEX order and execution data of a partition.
     */
    FLEX_CLEARING_MEMBER_INITIATE_OPERATION_MESSAGE((short) 215, "Clearing member initiate FLEX operation message, with which the clearing member subscribes to the FLEX order and execution data of a partition."),

    /**
     * Clearing member initiate FLEX operation confirmed message, with which Taifex confirms the FLEX subscription.
     */
    FLEX_CLEARING_MEMBER_INITIATE_OPERATION_CONFIRMED_MESSAGE((short) 216, "Clearing member initiate FLEX operation confirmed message, with which Taifex confirms the FLEX subscription.");

    private final short wire;

    private final String description;

    MessageType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MessageType> fromWire(short wire) {
        return switch (wire) {
            case 10 -> Optional.of(WAKE_UP_CALL_MESSAGE);
            case 20 -> Optional.of(WAKE_UP_CALL_CONFIRMED_MESSAGE);
            case 30 -> Optional.of(LOGON_NOTICE_MESSAGE);
            case 230 -> Optional.of(FINAL_SEQUENTIAL_NUMBER_NOTIFICATION_FOR_GROUP_MESSAGE);
            case 40 -> Optional.of(REQUEST_LOGON_MESSAGE);
            case 50 -> Optional.of(ACTIVATE_APPLICATION_SYSTEM_MESSAGE);
            case 60 -> Optional.of(ACTIVATE_APPLICATION_SYSTEM_CONFIRMED_MESSAGE);
            case 70 -> Optional.of(LOGOUT_MESSAGE);
            case 80 -> Optional.of(LOGOUT_CONFIRMED_MESSAGE);
            case 104 -> Optional.of(CONFIRM_CONNECTION_MESSAGE);
            case 105 -> Optional.of(CONNECTION_CONFIRMED_MESSAGE);
            case 102 -> Optional.of(ORDER_STATUS_REPORT_MESSAGE);
            case 132 -> Optional.of(ORDER_STATUS_REPORT_LONG_FORMAT_MESSAGE);
            case 106 -> Optional.of(EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_MESSAGE);
            case 202 -> Optional.of(FLEX_ORDER_STATUS_REPORT_MESSAGE);
            case 115 -> Optional.of(CLEARING_MEMBER_INITIATE_OPERATION_MESSAGE);
            case 116 -> Optional.of(CLEARING_MEMBER_INITIATE_OPERATION_CONFIRMED_MESSAGE);
            case 215 -> Optional.of(FLEX_CLEARING_MEMBER_INITIATE_OPERATION_MESSAGE);
            case 216 -> Optional.of(FLEX_CLEARING_MEMBER_INITIATE_OPERATION_CONFIRMED_MESSAGE);
            default -> Optional.empty();
        };
    }
}
