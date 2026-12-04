package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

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
     * Resend report message, carrying the messages in the interval between request_start_seq+1 and end_out_bound_num.
     */
    RESEND_REPORT_MESSAGE((short) 41),

    /**
     * Resend report message confirmed, sent by the futures commission merchant to Taifex.
     */
    RESEND_REPORT_CONFIRMED_MESSAGE((short) 42),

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
     * Trade session status request, with which a futures commission merchant queries the trade session status and determines whether the trading system is halted.
     */
    TRADE_SESSION_STATUS_REQUEST_MESSAGE((short) 111),

    /**
     * Trade session status report, with which Taifex answers a trade session status request and reports each subsequent change of status.
     */
    TRADE_SESSION_STATUS_REPORT_MESSAGE((short) 112),

    /**
     * Order input, sent by the futures commission merchant to Taifex to add, cancel, decrease, reprice or query an order, naming its product in the short product format.
     */
    ORDER_INPUT_MESSAGE((short) 101),

    /**
     * Order input, sent by the futures commission merchant to Taifex to add, cancel, decrease, reprice or query an order, naming its product in the long product format.
     */
    ORDER_INPUT_LONG_FORMAT_MESSAGE((short) 131),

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
     * Price inquiry input, sent by the futures commission merchant to Taifex, naming its product in the short product format.
     */
    PRICE_INQUIRY_INPUT_MESSAGE((short) 107),

    /**
     * Price inquiry input, sent by the futures commission merchant to Taifex, naming its product in the long product format.
     */
    PRICE_INQUIRY_INPUT_LONG_FORMAT_MESSAGE((short) 137),

    /**
     * Price inquiry reply, with which Taifex answers a price inquiry input, naming its product in the short product format.
     */
    PRICE_INQUIRY_REPLY_MESSAGE((short) 108),

    /**
     * Price inquiry reply, with which Taifex answers a price inquiry input, naming its product in the long product format.
     */
    PRICE_INQUIRY_REPLY_LONG_FORMAT_MESSAGE((short) 138),

    /**
     * Quote input, sent by a market maker to Taifex to add, cancel, decrease, reprice one side of or query a quote, naming its product in the short product format.
     */
    QUOTE_INPUT_MESSAGE((short) 109),

    /**
     * Quote input, sent by a market maker to Taifex to add, cancel, decrease, reprice one side of or query a quote, naming its product in the long product format.
     */
    QUOTE_INPUT_LONG_FORMAT_MESSAGE((short) 139),

    /**
     * Order status report in its condensed version, which a session receives in place of R02 and R32 when it entered 6 in the ap_code of its request logon.
     */
    CONDENSED_VERSION_ORDER_STATUS_REPORT_MESSAGE((short) 122),

    /**
     * Execution report including head office and branch offices, which carries the executions of every protocol and neither the order response nor a deletion or decrease.
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_MESSAGE((short) 106),

    /**
     * Bulletin request, with which the futures commission merchant requests a file from Taifex, one request per session in ten seconds.
     */
    BULLETIN_REQUEST_MESSAGE((short) 113),

    /**
     * Bulletin news and file ready notice, which Taifex sends to report a bulletin or to notify the futures commission merchant that a file is ready.
     */
    BULLETIN_REPORT_MESSAGE((short) 114),

    /**
     * System setting, with which the futures commission merchant requests a setting such as the Kill Switch.
     */
    SYSTEM_SETTING_MESSAGE((short) 117),

    /**
     * System notification, which Taifex sends on its own initiative and for which the futures commission merchant need not apply.
     */
    SYSTEM_NOTIFICATION_MESSAGE((short) 118),

    /**
     * FLEX Order input, sent by the futures commission merchant to Taifex and not accepted if the L20 version is 0.
     */
    FLEX_ORDER_INPUT_SINGLE_MESSAGE((short) 201),

    /**
     * FLEX Price inquiry input, sent by the futures commission merchant to Taifex.
     */
    FLEX_PRICE_INQUIRY_INPUT_MESSAGE((short) 207),

    /**
     * FLEX Quote input, sent by a market maker to Taifex.
     */
    FLEX_QUOTE_INPUT_MESSAGE((short) 209),

    /**
     * Request for supplementary FLEX group report message, with which the futures commission merchant requests the group messages from request_start_seq plus one to end_out_bound_num.
     */
    REQUEST_FOR_SUPPLEMENTARY_FLEX_GROUP_REPORT_MESSAGE((short) 240),

    /**
     * Temporary suspension of supplementary FLEX group report message, with which the futures commission merchant pauses the supplementation of a partition.
     */
    TEMPORARY_SUSPENSION_OF_SUPPLEMENTARY_FLEX_GROUP_REPORT_MESSAGE((short) 242),

    /**
     * FLEX Product Definition request message, which the futures commission merchant submits through the order and execution report line and Taifex answers with RX20.
     */
    FLEX_PRODUCT_DEFINITION_REQUEST_MESSAGE((short) 219),

    /**
     * FLEX Order status report, with which Taifex answers a FLEX order input and reports each execution against it, and which is not reported if the L20 version is 0.
     */
    FLEX_ORDER_STATUS_REPORT_MESSAGE((short) 202),

    /**
     * FLEX Error Report, with which Taifex rejects a FLEX order, quote or inquiry.
     */
    FLEX_ERROR_REPORT_MESSAGE((short) 203),

    /**
     * FLEX Price inquiry reply, with which Taifex answers a FLEX price inquiry input.
     */
    FLEX_PRICE_INQUIRY_REPLY_MESSAGE((short) 208),

    /**
     * Send FLEX group report resend message, which carries the group report messages between request_start_seq plus one and end_out_bound_num, split across several messages where they exceed one message.
     */
    SEND_FLEX_GROUP_REPORT_RESEND_MESSAGE((short) 241),

    /**
     * FLEX Product Definition message, with which Taifex answers a FLEX Product Definition request.
     */
    FLEX_PRODUCT_DEFINITION_MESSAGE((short) 220),

    /**
     * FLEX Bulletin request, with which the futures commission merchant requests a FLEX file from Taifex, one request per session in ten seconds.
     */
    FLEX_BULLETIN_REQUEST_MESSAGE((short) 213),

    /**
     * FLEX bulletin news and file ready notice, which Taifex sends to report a FLEX bulletin or to notify the futures commission merchant that a FLEX file is ready.
     */
    FLEX_BULLETIN_REPORT_MESSAGE((short) 214);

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
