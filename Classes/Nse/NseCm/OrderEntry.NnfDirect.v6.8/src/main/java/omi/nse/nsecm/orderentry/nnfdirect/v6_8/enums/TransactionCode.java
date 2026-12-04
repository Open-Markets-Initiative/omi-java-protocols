package omi.nse.nsecm.orderentry.nnfdirect.v6_8.enums;

import java.util.Optional;

/**
 * The transaction code is ORDER_MOD_IN_TR (20040), TRIMMED_ORDER_MOD_ACK_IN (20402), ORDER_CANCEL_IN_TR (20070) or TRIMMED_ORDER_CANCEL_ACK_IN (20404)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request. Chapter 4 directs an order of book type 1, 11 or 12 to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000 or 20400
     */
    ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE_20000((short) 20000, "Trimmed order entry request, and the same structure sent as an immediate acknowledgement request. Chapter 4 directs an order of book type 1, 11 or 12 to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000 or 20400"),

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request. Chapter 4 directs an order of book type 1, 11 or 12 to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000 or 20400
     */
    ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE_20400((short) 20400, "Trimmed order entry request, and the same structure sent as an immediate acknowledgement request. Chapter 4 directs an order of book type 1, 11 or 12 to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000 or 20400"),

    /**
     * Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20040((short) 20040, "Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR"),

    /**
     * Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20070((short) 20070, "Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR"),

    /**
     * Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20402((short) 20402, "Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR"),

    /**
     * Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20404((short) 20404, "Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20012((short) 20012, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20042((short) 20042, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20072((short) 20072, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20073((short) 20073, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20074((short) 20074, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20075((short) 20075, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20231((short) 20231, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed trade confirmation, sent when an order of a trimmed book type trades
     */
    TRADE_CONFIRMATION_TRIMMED_MESSAGE((short) 20222, "Trimmed trade confirmation, sent when an order of a trimmed book type trades"),

    /**
     * Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20401((short) 20401, "Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server"),

    /**
     * Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20403((short) 20403, "Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server"),

    /**
     * Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20405((short) 20405, "Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server"),

    /**
     * Sent as AUCTION_INQUIRY_OUT
     */
    AUCTION_INQUIRY_RESPONSE_MESSAGE((short) 18017, "Sent as AUCTION_INQUIRY_OUT"),

    /**
     * Sent as BRANCH_ORDER_LIMIT_UPDATE_OUT
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_OUT_MESSAGE((short) 5717, "Sent as BRANCH_ORDER_LIMIT_UPDATE_OUT"),

    /**
     * Sent as BRANCH_ORDER_LIMIT_UPDATE_IN
     */
    BRANCH_ORDER_VALUE_LIMIT_UPDATE_IN_MESSAGE((short) 5716, "Sent as BRANCH_ORDER_LIMIT_UPDATE_IN"),

    /**
     * Sent as COL_USER_STATUS_CHANGE _IN
     */
    CANCEL_ON_LOGOUT_STATUS_REQUEST_MESSAGE((short) 5790, "Sent as COL_USER_STATUS_CHANGE _IN"),

    /**
     * Sent as COL_USER_STATUS_CHANGE _OUT
     */
    CANCEL_ON_LOGOUT_STATUS_RESPONSE_MESSAGE((short) 5791, "Sent as COL_USER_STATUS_CHANGE _OUT"),

    /**
     * Sent as ERROR_RESPONSE_OUT
     */
    ERROR_RESPONSE_MESSAGE((short) 2302, "Sent as ERROR_RESPONSE_OUT"),

    /**
     * Sent as DOWNLOAD_REQUEST
     */
    MESSAGE_DOWNLOAD_REQUEST_MESSAGE((short) 7000, "Sent as DOWNLOAD_REQUEST"),

    /**
     * Sent as SECURE_BOX_REGISTRATION_REQUE
     */
    SECURE_BOX_REGISTRATION_REQUEST_MESSAGE((short) 23008, "Sent as SECURE_BOX_REGISTRATION_REQUE"),

    /**
     * Sent as AUCTION_INQUIRY_IN
     */
    AUCTION_INQUIRY_REQUEST_MESSAGE((short) 18016, "Sent as AUCTION_INQUIRY_IN"),

    /**
     * Sent as BOX_SIGN_OFF
     */
    BOX_SIGN_OFF_MESSAGE((short) 20322, "Sent as BOX_SIGN_OFF"),

    /**
     * Sent as BOX_SIGN_ON_REQUEST_IN
     */
    BOX_SIGN_ON_REQUEST_MESSAGE((short) 23000, "Sent as BOX_SIGN_ON_REQUEST_IN"),

    /**
     * Sent as BOX_SIGN_ON_REQUEST_OUT
     */
    BOX_SIGN_ON_RESPONSE_MESSAGE((short) 23001, "Sent as BOX_SIGN_ON_REQUEST_OUT"),

    /**
     * Sent as GR_REQUEST
     */
    GATEWAY_ROUTER_REQUEST_MESSAGE((short) 2400, "Sent as GR_REQUEST"),

    /**
     * Sent as GR_RESPONSE
     */
    GATEWAY_ROUTER_RESPONSE_MESSAGE((short) 2401, "Sent as GR_RESPONSE"),

    /**
     * Sent as CTRL_MSG_TO_TRADER
     */
    CONTROL_MESSAGE_TO_TRADER_MESSAGE((short) 5295, "Sent as CTRL_MSG_TO_TRADER"),

    /**
     * Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others
     */
    TRADE_CONFIRMATION_MESSAGE_2212((short) 2212, "Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others"),

    /**
     * Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others
     */
    TRADE_CONFIRMATION_MESSAGE_2222((short) 2222, "Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others"),

    /**
     * Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others
     */
    TRADE_CONFIRMATION_MESSAGE_2282((short) 2282, "Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others"),

    /**
     * Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others
     */
    TRADE_CONFIRMATION_MESSAGE_2286((short) 2286, "Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others"),

    /**
     * Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others
     */
    TRADE_CONFIRMATION_MESSAGE_2287((short) 2287, "Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2012((short) 2012, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2042((short) 2042, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2061((short) 2061, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2072((short) 2072, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2073((short) 2073, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2074((short) 2074, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2075((short) 2075, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2170((short) 2170, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_2231((short) 2231, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others
     */
    ORDER_ENTRY_OUT_MESSAGE_9002((short) 9002, "Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others"),

    /**
     * Sent as BOARD_LOT_OUT, ORDER_CANCEL_OUT
     */
    ORDER_ENTRY_SHORT_MESSAGE_2001((short) 2001, "Sent as BOARD_LOT_OUT, ORDER_CANCEL_OUT"),

    /**
     * Sent as BOARD_LOT_OUT, ORDER_CANCEL_OUT
     */
    ORDER_ENTRY_SHORT_MESSAGE_2071((short) 2071, "Sent as BOARD_LOT_OUT, ORDER_CANCEL_OUT"),

    /**
     * Sent as BOARD_LOT_IN, ORDER_MOD_IN, KILL_SWITCH_IN, ORDER_CANCEL_IN
     */
    ORDER_ENTRY_IN_MESSAGE_2000((short) 2000, "Sent as BOARD_LOT_IN, ORDER_MOD_IN, KILL_SWITCH_IN, ORDER_CANCEL_IN"),

    /**
     * Sent as BOARD_LOT_IN, ORDER_MOD_IN, KILL_SWITCH_IN, ORDER_CANCEL_IN
     */
    ORDER_ENTRY_IN_MESSAGE_2040((short) 2040, "Sent as BOARD_LOT_IN, ORDER_MOD_IN, KILL_SWITCH_IN, ORDER_CANCEL_IN"),

    /**
     * Sent as BOARD_LOT_IN, ORDER_MOD_IN, KILL_SWITCH_IN, ORDER_CANCEL_IN
     */
    ORDER_ENTRY_IN_MESSAGE_2062((short) 2062, "Sent as BOARD_LOT_IN, ORDER_MOD_IN, KILL_SWITCH_IN, ORDER_CANCEL_IN"),

    /**
     * Sent as BOARD_LOT_IN, ORDER_MOD_IN, KILL_SWITCH_IN, ORDER_CANCEL_IN
     */
    ORDER_ENTRY_IN_MESSAGE_2070((short) 2070, "Sent as BOARD_LOT_IN, ORDER_MOD_IN, KILL_SWITCH_IN, ORDER_CANCEL_IN"),

    /**
     * Sent as DEALER_LIMIT_UPDATE_OUT
     */
    ORDER_LIMIT_UPDATE_OUT_MESSAGE((short) 5722, "Sent as DEALER_LIMIT_UPDATE_OUT"),

    /**
     * Sent as DEALER_LIMIT_UPDATE_IN
     */
    ORDER_LIMIT_UPDATE_IN_MESSAGE((short) 5721, "Sent as DEALER_LIMIT_UPDATE_IN"),

    /**
     * Sent as RESET_PASSWORD_OUT
     */
    PASSWORD_RESET_OUT_MESSAGE((short) 5739, "Sent as RESET_PASSWORD_OUT"),

    /**
     * Sent as RESET_PASSWORD_IN
     */
    PASSWORD_RESET_IN_MESSAGE((short) 5738, "Sent as RESET_PASSWORD_IN"),

    /**
     * Sent as BCAST_SECURITY_STATUS_CHG, BCAST_SECURITY_STATUS_CHG_PREO
     */
    SECURITY_STATUS_CHANGE_MESSAGE_18130((short) 18130, "Sent as BCAST_SECURITY_STATUS_CHG, BCAST_SECURITY_STATUS_CHG_PREO"),

    /**
     * Sent as BCAST_SECURITY_STATUS_CHG, BCAST_SECURITY_STATUS_CHG_PREO
     */
    SECURITY_STATUS_CHANGE_MESSAGE_18707((short) 18707, "Sent as BCAST_SECURITY_STATUS_CHG, BCAST_SECURITY_STATUS_CHG_PREO"),

    /**
     * Sent as BCAST_SECURITY_MSTR_CHG
     */
    SECURITY_MASTER_CHANGE_MESSAGE((short) 18720, "Sent as BCAST_SECURITY_MSTR_CHG"),

    /**
     * Sent as SIGN_OFF_TRADER_OUT
     */
    SIGN_ON_REQUEST_OUT_MESSAGE((short) 5724, "Sent as SIGN_OFF_TRADER_OUT"),

    /**
     * Sent as SIGN_ON_REQUEST_IN, SIGN_OFF_TRADER_IN
     */
    SIGN_ON_REQUEST_IN_MESSAGE_2300((short) 2300, "Sent as SIGN_ON_REQUEST_IN, SIGN_OFF_TRADER_IN"),

    /**
     * Sent as SIGN_ON_REQUEST_IN, SIGN_OFF_TRADER_IN
     */
    SIGN_ON_REQUEST_IN_MESSAGE_5723((short) 5723, "Sent as SIGN_ON_REQUEST_IN, SIGN_OFF_TRADER_IN"),

    /**
     * Sent as SIGN_ON_REQUEST_OUT
     */
    SIGN_ON_RESPONSE_MESSAGE((short) 2301, "Sent as SIGN_ON_REQUEST_OUT"),

    /**
     * Sent as SYSTEM_INFORMATION_OUT, PARTIAL_SYSTEM_INFORMATION
     */
    SYSTEM_INFORMATION_MESSAGE_1601((short) 1601, "Sent as SYSTEM_INFORMATION_OUT, PARTIAL_SYSTEM_INFORMATION"),

    /**
     * Sent as SYSTEM_INFORMATION_OUT, PARTIAL_SYSTEM_INFORMATION
     */
    SYSTEM_INFORMATION_MESSAGE_7321((short) 7321, "Sent as SYSTEM_INFORMATION_OUT, PARTIAL_SYSTEM_INFORMATION"),

    /**
     * Sent as TRADE_ERROR, TRADE_CANCEL_OUT
     */
    TRADE_INQUIRY_OUT_MESSAGE_2223((short) 2223, "Sent as TRADE_ERROR, TRADE_CANCEL_OUT"),

    /**
     * Sent as TRADE_ERROR, TRADE_CANCEL_OUT
     */
    TRADE_INQUIRY_OUT_MESSAGE_5441((short) 5441, "Sent as TRADE_ERROR, TRADE_CANCEL_OUT"),

    /**
     * Sent as TRADE_CANCEL_IN, TRADE_MOD_IN
     */
    TRADE_INQUIRY_IN_MESSAGE_5440((short) 5440, "Sent as TRADE_CANCEL_IN, TRADE_MOD_IN"),

    /**
     * Sent as TRADE_CANCEL_IN, TRADE_MOD_IN
     */
    TRADE_INQUIRY_IN_MESSAGE_5445((short) 5445, "Sent as TRADE_CANCEL_IN, TRADE_MOD_IN"),

    /**
     * Sent as UPDATE_LOCALDB_HEADER
     */
    UPDATE_LOCAL_DATABASE_HEADER_MESSAGE((short) 7307, "Sent as UPDATE_LOCALDB_HEADER"),

    /**
     * Sent as UPDATE_LOCALDB_TRAILER
     */
    UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE((short) 7308, "Sent as UPDATE_LOCALDB_TRAILER"),

    /**
     * Sent as UPDATE_LOCALDB_IN
     */
    UPDATE_LOCAL_DATABASE_REQUEST_MESSAGE((short) 7300, "Sent as UPDATE_LOCALDB_IN"),

    /**
     * Sent as TRD_MOD_CXL_STATUS_CHANGE _IN
     */
    TRADE_MODIFICATION_CANCELLATION_STATUS_REQUEST_MESSAGE((short) 5792, "Sent as TRD_MOD_CXL_STATUS_CHANGE _IN"),

    /**
     * Sent as USER_ADDR_UNLOCK_APPROVE_OUT, USER_ADDR_UNLOCK_REJECT_OUT
     */
    USER_UNLOCK_APPROVAL_REJECTION_MESSAGE_5575((short) 5575, "Sent as USER_ADDR_UNLOCK_APPROVE_OUT, USER_ADDR_UNLOCK_REJECT_OUT"),

    /**
     * Sent as USER_ADDR_UNLOCK_APPROVE_OUT, USER_ADDR_UNLOCK_REJECT_OUT
     */
    USER_UNLOCK_APPROVAL_REJECTION_MESSAGE_5579((short) 5579, "Sent as USER_ADDR_UNLOCK_APPROVE_OUT, USER_ADDR_UNLOCK_REJECT_OUT"),

    /**
     * Sent as USER_ADDR_UNLOCK_IN
     */
    USER_UNLOCK_REQUEST_MESSAGE((short) 5424, "Sent as USER_ADDR_UNLOCK_IN"),

    /**
     * Sent as USER_ADDR_UNLOCK_OUT
     */
    USER_UNLOCK_REQUESTED_RESPONSE_MESSAGE((short) 5425, "Sent as USER_ADDR_UNLOCK_OUT"),

    /**
     * Sent as USER_ORDER_LIMIT_UPDATE_OUT
     */
    USER_ORDER_VALUE_LIMIT_UPDATE_OUT_MESSAGE((short) 5720, "Sent as USER_ORDER_LIMIT_UPDATE_OUT"),

    /**
     * Sent as USER_ORDER_LIMIT_UPDATE_IN
     */
    USER_ORDER_VALUE_LIMIT_UPDATE_IN_MESSAGE((short) 5719, "Sent as USER_ORDER_LIMIT_UPDATE_IN"),

    /**
     * Sent as TRD_MOD_CXL_STATUS_CHANGE _OUT
     */
    TRADE_MODIFICATION_CANCELLATION_STATUS_RESPONSE_MESSAGE((short) 5793, "Sent as TRD_MOD_CXL_STATUS_CHANGE _OUT"),

    /**
     * Carries the message header and no body: SIGN_OFF_REQUEST_OUT
     */
    SIGN_OFF_CONFIRMATION_MESSAGE((short) 2321, "Carries the message header and no body: SIGN_OFF_REQUEST_OUT"),

    /**
     * Carries the message header and no body: HEADER_RECORD
     */
    HEADER_RECORD_MESSAGE((short) 7011, "Carries the message header and no body: HEADER_RECORD"),

    /**
     * Carries the message header and no body: MESSAGE_RECORD
     */
    MESSAGE_RECORD_MESSAGE((short) 7021, "Carries the message header and no body: MESSAGE_RECORD"),

    /**
     * Carries the message header and no body: TRAILER_RECORD
     */
    TRAILER_RECORD_MESSAGE((short) 7031, "Carries the message header and no body: TRAILER_RECORD"),

    /**
     * Carries the message header and no body: SYSTEM_INFORMATION_IN
     */
    SYSTEM_INFORMATION_REQUEST_MESSAGE((short) 1600, "Carries the message header and no body: SYSTEM_INFORMATION_IN"),

    /**
     * Carries the message header and no body: SECURE_BOX_REGISTRATION_RESPO
     */
    SECURE_BOX_REGISTRATION_RESPONSE_MESSAGE((short) 23009, "Carries the message header and no body: SECURE_BOX_REGISTRATION_RESPO"),

    /**
     * Carries one local database record wrapped in an inner header
     */
    UPDATE_LOCAL_DATABASE_DATA_MESSAGE((short) 7304, "Carries one local database record wrapped in an inner header"),

    /**
     * Carries the message header and no body: SIGN_OFF_REQUEST_IN
     */
    SIGN_OFF_REQUEST_MESSAGE((short) 2320, "Carries the message header and no body: SIGN_OFF_REQUEST_IN"),

    /**
     * Signals the start or end of an outage on one or all matching engine streams
     */
    CONTINGENCY_BROADCAST_MESSAGE((short) 5294, "Signals the start or end of an outage on one or all matching engine streams"),

    /**
     * Security bhav copy header, market statistics records or trailer
     */
    MARKET_STATISTICS_REPORT_MESSAGE((short) 18201, "Security bhav copy header, market statistics records or trailer"),

    /**
     * Index bhav copy header, index records or trailer
     */
    MARKET_INDEX_REPORT_MESSAGE((short) 1836, "Index bhav copy header, index records or trailer"),

    /**
     * Keeps the interactive connection alive, carrying only the message header
     */
    HEARTBEAT_MESSAGE((short) 23506, "Keeps the interactive connection alive, carrying only the message header");

    private final short wire;

    private final String description;

    TransactionCode(short wire, String description) {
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
    public static Optional<TransactionCode> fromWire(short wire) {
        return switch (wire) {
            case 20000 -> Optional.of(ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE_20000);
            case 20400 -> Optional.of(ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE_20400);
            case 20040 -> Optional.of(ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20040);
            case 20070 -> Optional.of(ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20070);
            case 20402 -> Optional.of(ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20402);
            case 20404 -> Optional.of(ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20404);
            case 20012 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20012);
            case 20042 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20042);
            case 20072 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20072);
            case 20073 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20073);
            case 20074 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20074);
            case 20075 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20075);
            case 20231 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20231);
            case 20222 -> Optional.of(TRADE_CONFIRMATION_TRIMMED_MESSAGE);
            case 20401 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20401);
            case 20403 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20403);
            case 20405 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20405);
            case 18017 -> Optional.of(AUCTION_INQUIRY_RESPONSE_MESSAGE);
            case 5717 -> Optional.of(BRANCH_ORDER_VALUE_LIMIT_UPDATE_OUT_MESSAGE);
            case 5716 -> Optional.of(BRANCH_ORDER_VALUE_LIMIT_UPDATE_IN_MESSAGE);
            case 5790 -> Optional.of(CANCEL_ON_LOGOUT_STATUS_REQUEST_MESSAGE);
            case 5791 -> Optional.of(CANCEL_ON_LOGOUT_STATUS_RESPONSE_MESSAGE);
            case 2302 -> Optional.of(ERROR_RESPONSE_MESSAGE);
            case 7000 -> Optional.of(MESSAGE_DOWNLOAD_REQUEST_MESSAGE);
            case 23008 -> Optional.of(SECURE_BOX_REGISTRATION_REQUEST_MESSAGE);
            case 18016 -> Optional.of(AUCTION_INQUIRY_REQUEST_MESSAGE);
            case 20322 -> Optional.of(BOX_SIGN_OFF_MESSAGE);
            case 23000 -> Optional.of(BOX_SIGN_ON_REQUEST_MESSAGE);
            case 23001 -> Optional.of(BOX_SIGN_ON_RESPONSE_MESSAGE);
            case 2400 -> Optional.of(GATEWAY_ROUTER_REQUEST_MESSAGE);
            case 2401 -> Optional.of(GATEWAY_ROUTER_RESPONSE_MESSAGE);
            case 5295 -> Optional.of(CONTROL_MESSAGE_TO_TRADER_MESSAGE);
            case 2212 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2212);
            case 2222 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2222);
            case 2282 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2282);
            case 2286 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2286);
            case 2287 -> Optional.of(TRADE_CONFIRMATION_MESSAGE_2287);
            case 2012 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2012);
            case 2042 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2042);
            case 2061 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2061);
            case 2072 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2072);
            case 2073 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2073);
            case 2074 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2074);
            case 2075 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2075);
            case 2170 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2170);
            case 2231 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_2231);
            case 9002 -> Optional.of(ORDER_ENTRY_OUT_MESSAGE_9002);
            case 2001 -> Optional.of(ORDER_ENTRY_SHORT_MESSAGE_2001);
            case 2071 -> Optional.of(ORDER_ENTRY_SHORT_MESSAGE_2071);
            case 2000 -> Optional.of(ORDER_ENTRY_IN_MESSAGE_2000);
            case 2040 -> Optional.of(ORDER_ENTRY_IN_MESSAGE_2040);
            case 2062 -> Optional.of(ORDER_ENTRY_IN_MESSAGE_2062);
            case 2070 -> Optional.of(ORDER_ENTRY_IN_MESSAGE_2070);
            case 5722 -> Optional.of(ORDER_LIMIT_UPDATE_OUT_MESSAGE);
            case 5721 -> Optional.of(ORDER_LIMIT_UPDATE_IN_MESSAGE);
            case 5739 -> Optional.of(PASSWORD_RESET_OUT_MESSAGE);
            case 5738 -> Optional.of(PASSWORD_RESET_IN_MESSAGE);
            case 18130 -> Optional.of(SECURITY_STATUS_CHANGE_MESSAGE_18130);
            case 18707 -> Optional.of(SECURITY_STATUS_CHANGE_MESSAGE_18707);
            case 18720 -> Optional.of(SECURITY_MASTER_CHANGE_MESSAGE);
            case 5724 -> Optional.of(SIGN_ON_REQUEST_OUT_MESSAGE);
            case 2300 -> Optional.of(SIGN_ON_REQUEST_IN_MESSAGE_2300);
            case 5723 -> Optional.of(SIGN_ON_REQUEST_IN_MESSAGE_5723);
            case 2301 -> Optional.of(SIGN_ON_RESPONSE_MESSAGE);
            case 1601 -> Optional.of(SYSTEM_INFORMATION_MESSAGE_1601);
            case 7321 -> Optional.of(SYSTEM_INFORMATION_MESSAGE_7321);
            case 2223 -> Optional.of(TRADE_INQUIRY_OUT_MESSAGE_2223);
            case 5441 -> Optional.of(TRADE_INQUIRY_OUT_MESSAGE_5441);
            case 5440 -> Optional.of(TRADE_INQUIRY_IN_MESSAGE_5440);
            case 5445 -> Optional.of(TRADE_INQUIRY_IN_MESSAGE_5445);
            case 7307 -> Optional.of(UPDATE_LOCAL_DATABASE_HEADER_MESSAGE);
            case 7308 -> Optional.of(UPDATE_LOCAL_DATABASE_TRAILER_MESSAGE);
            case 7300 -> Optional.of(UPDATE_LOCAL_DATABASE_REQUEST_MESSAGE);
            case 5792 -> Optional.of(TRADE_MODIFICATION_CANCELLATION_STATUS_REQUEST_MESSAGE);
            case 5575 -> Optional.of(USER_UNLOCK_APPROVAL_REJECTION_MESSAGE_5575);
            case 5579 -> Optional.of(USER_UNLOCK_APPROVAL_REJECTION_MESSAGE_5579);
            case 5424 -> Optional.of(USER_UNLOCK_REQUEST_MESSAGE);
            case 5425 -> Optional.of(USER_UNLOCK_REQUESTED_RESPONSE_MESSAGE);
            case 5720 -> Optional.of(USER_ORDER_VALUE_LIMIT_UPDATE_OUT_MESSAGE);
            case 5719 -> Optional.of(USER_ORDER_VALUE_LIMIT_UPDATE_IN_MESSAGE);
            case 5793 -> Optional.of(TRADE_MODIFICATION_CANCELLATION_STATUS_RESPONSE_MESSAGE);
            case 2321 -> Optional.of(SIGN_OFF_CONFIRMATION_MESSAGE);
            case 7011 -> Optional.of(HEADER_RECORD_MESSAGE);
            case 7021 -> Optional.of(MESSAGE_RECORD_MESSAGE);
            case 7031 -> Optional.of(TRAILER_RECORD_MESSAGE);
            case 1600 -> Optional.of(SYSTEM_INFORMATION_REQUEST_MESSAGE);
            case 23009 -> Optional.of(SECURE_BOX_REGISTRATION_RESPONSE_MESSAGE);
            case 7304 -> Optional.of(UPDATE_LOCAL_DATABASE_DATA_MESSAGE);
            case 2320 -> Optional.of(SIGN_OFF_REQUEST_MESSAGE);
            case 5294 -> Optional.of(CONTINGENCY_BROADCAST_MESSAGE);
            case 18201 -> Optional.of(MARKET_STATISTICS_REPORT_MESSAGE);
            case 1836 -> Optional.of(MARKET_INDEX_REPORT_MESSAGE);
            case 23506 -> Optional.of(HEARTBEAT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
