package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums;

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
     * Resend report message, carrying the messages in the interval between request_start_seq+1 and end_out_bound_num.
     */
    RESEND_REPORT_MESSAGE((short) 41, "Resend report message, carrying the messages in the interval between request_start_seq+1 and end_out_bound_num."),

    /**
     * Resend report message confirmed, sent by the futures commission merchant to Taifex.
     */
    RESEND_REPORT_CONFIRMED_MESSAGE((short) 42, "Resend report message confirmed, sent by the futures commission merchant to Taifex."),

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
     * Trade session status request, with which a futures commission merchant queries the trade session status and determines whether the trading system is halted.
     */
    TRADE_SESSION_STATUS_REQUEST_MESSAGE((short) 111, "Trade session status request, with which a futures commission merchant queries the trade session status and determines whether the trading system is halted."),

    /**
     * Trade session status report, with which Taifex answers a trade session status request and reports each subsequent change of status.
     */
    TRADE_SESSION_STATUS_REPORT_MESSAGE((short) 112, "Trade session status report, with which Taifex answers a trade session status request and reports each subsequent change of status."),

    /**
     * Order input, sent by the futures commission merchant to Taifex to add, cancel, decrease, reprice or query an order, naming its product in the short product format.
     */
    ORDER_INPUT_MESSAGE((short) 101, "Order input, sent by the futures commission merchant to Taifex to add, cancel, decrease, reprice or query an order, naming its product in the short product format."),

    /**
     * Order input, sent by the futures commission merchant to Taifex to add, cancel, decrease, reprice or query an order, naming its product in the long product format.
     */
    ORDER_INPUT_LONG_FORMAT_MESSAGE((short) 131, "Order input, sent by the futures commission merchant to Taifex to add, cancel, decrease, reprice or query an order, naming its product in the long product format."),

    /**
     * Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the short product format.
     */
    ORDER_STATUS_REPORT_MESSAGE((short) 102, "Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the short product format."),

    /**
     * Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the long product format.
     */
    ORDER_STATUS_REPORT_LONG_FORMAT_MESSAGE((short) 132, "Order status report, with which Taifex answers an order input and reports each execution against it, naming its product in the long product format."),

    /**
     * Error report, with which Taifex rejects an order, quote or inquiry the futures commission merchant sent.
     */
    ERROR_REPORT_MESSAGE((short) 103, "Error report, with which Taifex rejects an order, quote or inquiry the futures commission merchant sent."),

    /**
     * Price inquiry input, sent by the futures commission merchant to Taifex, naming its product in the short product format.
     */
    PRICE_INQUIRY_INPUT_MESSAGE((short) 107, "Price inquiry input, sent by the futures commission merchant to Taifex, naming its product in the short product format."),

    /**
     * Price inquiry input, sent by the futures commission merchant to Taifex, naming its product in the long product format.
     */
    PRICE_INQUIRY_INPUT_LONG_FORMAT_MESSAGE((short) 137, "Price inquiry input, sent by the futures commission merchant to Taifex, naming its product in the long product format."),

    /**
     * Price inquiry reply, with which Taifex answers a price inquiry input, naming its product in the short product format.
     */
    PRICE_INQUIRY_REPLY_MESSAGE((short) 108, "Price inquiry reply, with which Taifex answers a price inquiry input, naming its product in the short product format."),

    /**
     * Price inquiry reply, with which Taifex answers a price inquiry input, naming its product in the long product format.
     */
    PRICE_INQUIRY_REPLY_LONG_FORMAT_MESSAGE((short) 138, "Price inquiry reply, with which Taifex answers a price inquiry input, naming its product in the long product format."),

    /**
     * Quote input, sent by a market maker to Taifex to add, cancel, decrease, reprice one side of or query a quote, naming its product in the short product format.
     */
    QUOTE_INPUT_MESSAGE((short) 109, "Quote input, sent by a market maker to Taifex to add, cancel, decrease, reprice one side of or query a quote, naming its product in the short product format."),

    /**
     * Quote input, sent by a market maker to Taifex to add, cancel, decrease, reprice one side of or query a quote, naming its product in the long product format.
     */
    QUOTE_INPUT_LONG_FORMAT_MESSAGE((short) 139, "Quote input, sent by a market maker to Taifex to add, cancel, decrease, reprice one side of or query a quote, naming its product in the long product format."),

    /**
     * Order status report in its condensed version, which a session receives in place of R02 and R32 when it entered 6 in the ap_code of its request logon.
     */
    CONDENSED_VERSION_ORDER_STATUS_REPORT_MESSAGE((short) 122, "Order status report in its condensed version, which a session receives in place of R02 and R32 when it entered 6 in the ap_code of its request logon."),

    /**
     * Execution report including head office and branch offices, which carries the executions of every protocol and neither the order response nor a deletion or decrease.
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_MESSAGE((short) 106, "Execution report including head office and branch offices, which carries the executions of every protocol and neither the order response nor a deletion or decrease."),

    /**
     * Bulletin request, with which the futures commission merchant requests a file from Taifex, one request per session in ten seconds.
     */
    BULLETIN_REQUEST_MESSAGE((short) 113, "Bulletin request, with which the futures commission merchant requests a file from Taifex, one request per session in ten seconds."),

    /**
     * Bulletin news and file ready notice, which Taifex sends to report a bulletin or to notify the futures commission merchant that a file is ready.
     */
    BULLETIN_REPORT_MESSAGE((short) 114, "Bulletin news and file ready notice, which Taifex sends to report a bulletin or to notify the futures commission merchant that a file is ready."),

    /**
     * System setting, with which the futures commission merchant requests a setting such as the Kill Switch.
     */
    SYSTEM_SETTING_MESSAGE((short) 117, "System setting, with which the futures commission merchant requests a setting such as the Kill Switch."),

    /**
     * System notification, which Taifex sends on its own initiative and for which the futures commission merchant need not apply.
     */
    SYSTEM_NOTIFICATION_MESSAGE((short) 118, "System notification, which Taifex sends on its own initiative and for which the futures commission merchant need not apply."),

    /**
     * FLEX Order input, sent by the futures commission merchant to Taifex and not accepted if the L20 version is 0.
     */
    FLEX_ORDER_INPUT_SINGLE_MESSAGE((short) 201, "FLEX Order input, sent by the futures commission merchant to Taifex and not accepted if the L20 version is 0."),

    /**
     * FLEX Price inquiry input, sent by the futures commission merchant to Taifex.
     */
    FLEX_PRICE_INQUIRY_INPUT_MESSAGE((short) 207, "FLEX Price inquiry input, sent by the futures commission merchant to Taifex."),

    /**
     * FLEX Quote input, sent by a market maker to Taifex.
     */
    FLEX_QUOTE_INPUT_MESSAGE((short) 209, "FLEX Quote input, sent by a market maker to Taifex."),

    /**
     * Request for supplementary FLEX group report message, with which the futures commission merchant requests the group messages from request_start_seq plus one to end_out_bound_num.
     */
    REQUEST_FOR_SUPPLEMENTARY_FLEX_GROUP_REPORT_MESSAGE((short) 240, "Request for supplementary FLEX group report message, with which the futures commission merchant requests the group messages from request_start_seq plus one to end_out_bound_num."),

    /**
     * Temporary suspension of supplementary FLEX group report message, with which the futures commission merchant pauses the supplementation of a partition.
     */
    TEMPORARY_SUSPENSION_OF_SUPPLEMENTARY_FLEX_GROUP_REPORT_MESSAGE((short) 242, "Temporary suspension of supplementary FLEX group report message, with which the futures commission merchant pauses the supplementation of a partition."),

    /**
     * FLEX Product Definition request message, which the futures commission merchant submits through the order and execution report line and Taifex answers with RX20.
     */
    FLEX_PRODUCT_DEFINITION_REQUEST_MESSAGE((short) 219, "FLEX Product Definition request message, which the futures commission merchant submits through the order and execution report line and Taifex answers with RX20."),

    /**
     * FLEX Order status report, with which Taifex answers a FLEX order input and reports each execution against it, and which is not reported if the L20 version is 0.
     */
    FLEX_ORDER_STATUS_REPORT_MESSAGE((short) 202, "FLEX Order status report, with which Taifex answers a FLEX order input and reports each execution against it, and which is not reported if the L20 version is 0."),

    /**
     * FLEX Error Report, with which Taifex rejects a FLEX order, quote or inquiry.
     */
    FLEX_ERROR_REPORT_MESSAGE((short) 203, "FLEX Error Report, with which Taifex rejects a FLEX order, quote or inquiry."),

    /**
     * FLEX Price inquiry reply, with which Taifex answers a FLEX price inquiry input.
     */
    FLEX_PRICE_INQUIRY_REPLY_MESSAGE((short) 208, "FLEX Price inquiry reply, with which Taifex answers a FLEX price inquiry input."),

    /**
     * Send FLEX group report resend message, which carries the group report messages between request_start_seq plus one and end_out_bound_num, split across several messages where they exceed one message.
     */
    SEND_FLEX_GROUP_REPORT_RESEND_MESSAGE((short) 241, "Send FLEX group report resend message, which carries the group report messages between request_start_seq plus one and end_out_bound_num, split across several messages where they exceed one message."),

    /**
     * FLEX Product Definition message, with which Taifex answers a FLEX Product Definition request.
     */
    FLEX_PRODUCT_DEFINITION_MESSAGE((short) 220, "FLEX Product Definition message, with which Taifex answers a FLEX Product Definition request."),

    /**
     * FLEX Bulletin request, with which the futures commission merchant requests a FLEX file from Taifex, one request per session in ten seconds.
     */
    FLEX_BULLETIN_REQUEST_MESSAGE((short) 213, "FLEX Bulletin request, with which the futures commission merchant requests a FLEX file from Taifex, one request per session in ten seconds."),

    /**
     * FLEX bulletin news and file ready notice, which Taifex sends to report a FLEX bulletin or to notify the futures commission merchant that a FLEX file is ready.
     */
    FLEX_BULLETIN_REPORT_MESSAGE((short) 214, "FLEX bulletin news and file ready notice, which Taifex sends to report a FLEX bulletin or to notify the futures commission merchant that a FLEX file is ready.");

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
            case 41 -> Optional.of(RESEND_REPORT_MESSAGE);
            case 42 -> Optional.of(RESEND_REPORT_CONFIRMED_MESSAGE);
            case 50 -> Optional.of(ACTIVATE_APPLICATION_SYSTEM_MESSAGE);
            case 60 -> Optional.of(ACTIVATE_APPLICATION_SYSTEM_CONFIRMED_MESSAGE);
            case 70 -> Optional.of(LOGOUT_MESSAGE);
            case 80 -> Optional.of(LOGOUT_CONFIRMED_MESSAGE);
            case 104 -> Optional.of(CONFIRM_CONNECTION_MESSAGE);
            case 105 -> Optional.of(CONNECTION_CONFIRMED_MESSAGE);
            case 111 -> Optional.of(TRADE_SESSION_STATUS_REQUEST_MESSAGE);
            case 112 -> Optional.of(TRADE_SESSION_STATUS_REPORT_MESSAGE);
            case 101 -> Optional.of(ORDER_INPUT_MESSAGE);
            case 131 -> Optional.of(ORDER_INPUT_LONG_FORMAT_MESSAGE);
            case 102 -> Optional.of(ORDER_STATUS_REPORT_MESSAGE);
            case 132 -> Optional.of(ORDER_STATUS_REPORT_LONG_FORMAT_MESSAGE);
            case 103 -> Optional.of(ERROR_REPORT_MESSAGE);
            case 107 -> Optional.of(PRICE_INQUIRY_INPUT_MESSAGE);
            case 137 -> Optional.of(PRICE_INQUIRY_INPUT_LONG_FORMAT_MESSAGE);
            case 108 -> Optional.of(PRICE_INQUIRY_REPLY_MESSAGE);
            case 138 -> Optional.of(PRICE_INQUIRY_REPLY_LONG_FORMAT_MESSAGE);
            case 109 -> Optional.of(QUOTE_INPUT_MESSAGE);
            case 139 -> Optional.of(QUOTE_INPUT_LONG_FORMAT_MESSAGE);
            case 122 -> Optional.of(CONDENSED_VERSION_ORDER_STATUS_REPORT_MESSAGE);
            case 106 -> Optional.of(EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_MESSAGE);
            case 113 -> Optional.of(BULLETIN_REQUEST_MESSAGE);
            case 114 -> Optional.of(BULLETIN_REPORT_MESSAGE);
            case 117 -> Optional.of(SYSTEM_SETTING_MESSAGE);
            case 118 -> Optional.of(SYSTEM_NOTIFICATION_MESSAGE);
            case 201 -> Optional.of(FLEX_ORDER_INPUT_SINGLE_MESSAGE);
            case 207 -> Optional.of(FLEX_PRICE_INQUIRY_INPUT_MESSAGE);
            case 209 -> Optional.of(FLEX_QUOTE_INPUT_MESSAGE);
            case 240 -> Optional.of(REQUEST_FOR_SUPPLEMENTARY_FLEX_GROUP_REPORT_MESSAGE);
            case 242 -> Optional.of(TEMPORARY_SUSPENSION_OF_SUPPLEMENTARY_FLEX_GROUP_REPORT_MESSAGE);
            case 219 -> Optional.of(FLEX_PRODUCT_DEFINITION_REQUEST_MESSAGE);
            case 202 -> Optional.of(FLEX_ORDER_STATUS_REPORT_MESSAGE);
            case 203 -> Optional.of(FLEX_ERROR_REPORT_MESSAGE);
            case 208 -> Optional.of(FLEX_PRICE_INQUIRY_REPLY_MESSAGE);
            case 241 -> Optional.of(SEND_FLEX_GROUP_REPORT_RESEND_MESSAGE);
            case 220 -> Optional.of(FLEX_PRODUCT_DEFINITION_MESSAGE);
            case 213 -> Optional.of(FLEX_BULLETIN_REQUEST_MESSAGE);
            case 214 -> Optional.of(FLEX_BULLETIN_REPORT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
