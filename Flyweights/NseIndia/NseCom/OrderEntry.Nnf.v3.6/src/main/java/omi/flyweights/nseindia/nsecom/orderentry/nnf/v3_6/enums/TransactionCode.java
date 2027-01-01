package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.enums;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * 1600 MS_SYSTEM_INFO_REQ 44 I, carried in the MS_SYSTEM_INFO_REQ structure
     */
    SYSTEM_INFORMATION_IN_MESSAGE((short) 1600),

    /**
     * 1601 MS_SYSTEM_INFO_DATA 106 I, carried in the MS_SYSTEM_INFO_DATA structure
     */
    SYSTEM_INFORMATION_OUT_MESSAGE((short) 1601),

    /**
     * 7321 MS_SYSTEM_INFO_DATA 106 I, carried in the MS_SYSTEM_INFO_DATA structure
     */
    PARTIAL_SYSTEM_INFORMATION_MESSAGE((short) 7321),

    /**
     * 1821 MS_RP_HDR 108 I, carried in the MS_RP_HDR structure
     */
    OPEN_ORDER_REPORT_MESSAGE((short) 1821),

    /**
     * 1992 MS_RP_HDR 108 I, carried in the MS_RP_HDR structure
     */
    SPREAD_ORDER_LOG_REPORT_MESSAGE((short) 1992),

    /**
     * 1993 MS_RP_HDR 108 I, carried in the MS_RP_HDR structure
     */
    SPREAD_TRADE_REPORT_MESSAGE((short) 1993),

    /**
     * 2000 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    BOARD_LOT_IN_MESSAGE((short) 2000),

    /**
     * 2001 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    BOARD_LOT_OUT_MESSAGE((short) 2001),

    /**
     * 2008 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    NEG_ORDER_TO_BL_MESSAGE((short) 2008),

    /**
     * 2009 MS_OE_REQUEST 316 B, carried in the MS_OE_REQUEST structure
     */
    NEG_ORDER_BY_CPID_MESSAGE((short) 2009),

    /**
     * Sent when a market order is requested while the market is in the Open state, priced at the prevailing price
     */
    PRICE_CONFIRMATION_MESSAGE((short) 2012),

    /**
     * 2040 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_MOD_IN_MESSAGE((short) 2040),

    /**
     * 2041 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_MOD_OUT_MESSAGE((short) 2041),

    /**
     * 2042 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_MOD_REJECT_MESSAGE((short) 2042),

    /**
     * 2070 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_CANCEL_IN_MESSAGE((short) 2070),

    /**
     * 2071 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_CANCEL_OUT_MESSAGE((short) 2071),

    /**
     * 2072 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 2072),

    /**
     * 2073 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_CONFIRMATION_MESSAGE((short) 2073),

    /**
     * 2074 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_MOD_CONFIRMATION_MESSAGE((short) 2074),

    /**
     * 2075 MS_OE_REQUEST 316 I Confidential Commodity Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MS_OE_REQUEST structure
     */
    ORDER_CANCEL_CONFIRMATION_MESSAGE((short) 2075),

    /**
     * 2076 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    CANCEL_NEG_ORDER_MESSAGE((short) 2076),

    /**
     * 2170 MS_OE_REQUEST 316 I Confidential Commodity Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MS_OE_REQUEST structure
     */
    FREEZE_TO_CONTROL_MESSAGE((short) 2170),

    /**
     * 2231 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_ERROR_MESSAGE((short) 2231),

    /**
     * 9002 MS_OE_REQUEST 316 I Confidential Commodity Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MS_OE_REQUEST structure
     */
    BATCH_ORDER_CANCEL_MESSAGE((short) 9002),

    /**
     * Requests cancellation of every type of order of the given user
     */
    KILL_SWITCH_IN_MESSAGE((short) 2062),

    /**
     * 2013 PRICE_MOD 106 I, carried in the PRICE_MOD structure
     */
    PRICE_MOD_IN_MESSAGE((short) 2013),

    /**
     * 2100 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_BOARD_LOT_IN_MESSAGE((short) 2100),

    /**
     * 2101 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_BOARD_LOT_OUT_MESSAGE((short) 2101),

    /**
     * 2102 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    TWOL_BOARD_LOT_IN_MESSAGE((short) 2102),

    /**
     * 2103 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    TWOL_BOARD_LOT_OUT_MESSAGE((short) 2103),

    /**
     * 2104 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    THRL_BOARD_LOT_IN_MESSAGE((short) 2104),

    /**
     * 2105 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    THRL_BOARD_LOT_OUT_MESSAGE((short) 2105),

    /**
     * 2106 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_CANCEL_IN_MESSAGE((short) 2106),

    /**
     * 2107 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_CANCEL_OUT_MESSAGE((short) 2107),

    /**
     * 2118 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_MOD_IN_MESSAGE((short) 2118),

    /**
     * 2119 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_MOD_OUT_MESSAGE((short) 2119),

    /**
     * 2124 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_CONFIRMATION_MESSAGE((short) 2124),

    /**
     * 2125 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    TWOL_ORDER_CONFIRMATION_MESSAGE((short) 2125),

    /**
     * 2126 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    THRL_ORDER_CONFIRMATION_MESSAGE((short) 2126),

    /**
     * 2127 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_CXL_REJ_OUT_MESSAGE((short) 2127),

    /**
     * 2130 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2130),

    /**
     * 2131 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    TWOL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2131),

    /**
     * 2132 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    THRL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2132),

    /**
     * 2133 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_MOD_REJ_OUT_MESSAGE((short) 2133),

    /**
     * 2136 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_MOD_CON_OUT_MESSAGE((short) 2136),

    /**
     * Sent when the entered spread order is rejected by the trading system
     */
    SP_ORDER_ERROR_MESSAGE((short) 2154),

    /**
     * 2155 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    TWOL_ORDER_ERROR_MESSAGE((short) 2155),

    /**
     * 2156 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    THRL_ORDER_ERROR_MESSAGE((short) 2156),

    /**
     * Spread order cancellation due to broker suspension or batch order cancellation
     */
    BATCH_SPREAD_CXL_OUT_MESSAGE((short) 9004),

    /**
     * 2212 MS_TRADE_CONFIRM 234 I, carried in the MS_TRADE_CONFIRM structure
     */
    ON_STOP_NOTIFICATION_MESSAGE((short) 2212),

    /**
     * 2222 MS_TRADE_INQ_DATA 296 I, carried in the MS_TRADE_CONFIRM structure
     */
    TRADE_CONFIRMATION_MESSAGE((short) 2222),

    /**
     * 2282 MS_TRADE_CONFIRM 234 I, carried in the MS_TRADE_CONFIRM structure
     */
    TRADE_CANCEL_CONFIRM_MESSAGE((short) 2282),

    /**
     * 2286 MS_TRADE_CONFIRM 234 I, carried in the MS_TRADE_CONFIRM structure
     */
    TRADE_CANCEL_REJECT_MESSAGE((short) 2286),

    /**
     * 2288 MS_TRADE_CONFIRM 234 I, carried in the MS_TRADE_CONFIRM structure
     */
    TRADE_MODIFY_REJECT_MESSAGE((short) 2288),

    /**
     * 2223 MS_TRADE_INQ_DATA 234 I, carried in the MS_TRADE_INQ_DATA structure
     */
    TRADE_ERROR_MESSAGE((short) 2223),

    /**
     * 5440 MS_TRADE_INQ_DATA 234 I, carried in the MS_TRADE_INQ_DATA structure
     */
    TRADE_CANCEL_IN_MESSAGE((short) 5440),

    /**
     * 5441 MS_TRADE_INQ_DATA 234 I, carried in the MS_TRADE_INQ_DATA structure
     */
    TRADE_CANCEL_OUT_MESSAGE((short) 5441),

    /**
     * 5445 MS_TRADE_INQ_DATA 234 I, carried in the MS_TRADE_INQ_DATA structure
     */
    TRADE_MOD_IN_MESSAGE((short) 5445),

    /**
     * 2287 MS_TRADE_MODIFY_CONFIR 234 I M, carried in the MS_TRADE_MODIFY_CONFIRM structure
     */
    TRADE_MODIFY_CONFIRM_MESSAGE((short) 2287),

    /**
     * Signals the start or end of an outage on one or all streams
     */
    BCAST_CONT_MSG_MESSAGE((short) 5294),

    /**
     * Member specific message sent to a trader from NSEIL-Control
     */
    CTRL_MSG_TO_TRADER_MESSAGE((short) 5295),

    /**
     * Requests the market by aggregate details for a user defined quantity
     */
    CUST_MBA_QTY_INQ_IN_MESSAGE((short) 1684),

    /**
     * Market by aggregate details for a user defined quantity
     */
    CUST_MBA_QTY_INQ_OUT_MESSAGE((short) 1685),

    /**
     * Requests the market by aggregate details for a user defined total value
     */
    CUST_MBA_VALUE_INQ_IN_MESSAGE((short) 1686),

    /**
     * Market by aggregate details for a user defined total value
     */
    CUST_MBA_VALUE_INQ_OUT_MESSAGE((short) 1687),

    /**
     * Requests the market by aggregate details for a user defined weighted average price
     */
    CUST_MBA_WAP_INQ_IN_MESSAGE((short) 1688),

    /**
     * Market by aggregate details for a user defined weighted average price
     */
    CUST_MBA_WAP_INQ_OUT_MESSAGE((short) 1689),

    /**
     * 2300 MS_SIGNON 278 I, carried in the MS_SIGNON structure
     */
    SIGN_ON_REQUEST_IN_MESSAGE((short) 2300),

    /**
     * 2301 MS_SIGNON 278 I, carried in the MS_SIGNON structure
     */
    SIGN_ON_REQUEST_OUT_MESSAGE((short) 2301),

    /**
     * 5584 MS_SIGNON 278 I, carried in the MS_SIGNON structure
     */
    SIGN_OFF_TRADER_IN_MESSAGE((short) 5584),

    /**
     * 5585 MS_SIGNON 278 I, carried in the MS_SIGNON structure
     */
    SIGN_OFF_TRADER_OUT_MESSAGE((short) 5585),

    /**
     * Logoff request, the message header alone
     */
    SIGN_OFF_REQUEST_IN_MESSAGE((short) 2320),

    /**
     * Sent when the user logs on again, with the details of the last user log off
     */
    SIGN_OFF_REQUEST_OUT_MESSAGE((short) 2321),

    /**
     * 2302 MS_ERROR_RESPONSE 182 I, carried in the MS_ERROR_RESPONSE structure
     */
    ERROR_RESPONSE_OUT_MESSAGE((short) 2302),

    /**
     * 2400 MS_GR_REQUEST 48 I, carried in the MS_GR_REQUEST structure
     */
    GR_REQUEST_MESSAGE((short) 2400),

    /**
     * 2401 MS_GR_RESPONSE 124 I, carried in the MS_GR_RESPONSE structure
     */
    GR_RESPONSE_MESSAGE((short) 2401),

    /**
     * 5427 USER_ADDR_UNLOCK_REQ_F 114 I O, carried in the USER_ADDR_UNLOCK_REQ_FO structure
     */
    USER_ADDR_UNLOCK_IN_MESSAGE((short) 5427),

    /**
     * 5428 USER_ADDR_UNLOCK_CONFIR 322 I M_FO, carried in the USER_ADDR_UNLOCK_CONFIRM_FO structure
     */
    USER_ADDR_UNLOCK_CONFIRM_OUT_MESSAGE((short) 5428),

    /**
     * 5483 USER_ADDR_UNLOCK_APPRO 76 I VE_FO, carried in the USER_ADDR_UNLOCK_APPROVE_FO structure
     */
    USER_ADDR_UNLOCK_APPROVE_OUT_MESSAGE((short) 5483),

    /**
     * 5484 USER_ADDR_UNLOCK_APPRO 76 I VE_FO, carried in the USER_ADDR_UNLOCK_APPROVE_FO structure
     */
    USER_ADDR_UNLOCK_REJECT_OUT_MESSAGE((short) 5484),

    /**
     * 5716 BRANCH_ORD_VAL_LIMIT_UP 136 I DATE_REQ, carried in the BRANCH_ORD_VAL_LIMIT_UPDATE_REQ structure
     */
    BRANCH_ORD_VAL_LIMIT_UPDATE_IN_MESSAGE((short) 5716),

    /**
     * Branch Ord Val Limit Update Ou, carried in the BRANCH_ORD_VAL_LIMIT_UPDATE_REQ structure
     */
    BRANCH_ORD_VAL_LIMIT_UPDATE_OU_MESSAGE((short) 5717),

    /**
     * 5730 USER_ORD_VAL_LIMIT_UPDA 208 I TE_REQ, carried in the USER_ORD_VAL_LIMIT_UPDATE_REQ structure
     */
    USER_ORD_VAL_LIMIT_UPDATE_IN_MESSAGE((short) 5730),

    /**
     * User Order Limit Update Out, carried in the MS_ORDER_VAL_LIMIT_DATA structure
     */
    USER_ORDER_LIMIT_UPDATE_OUT_MESSAGE((short) 5731),

    /**
     * 5732 NORMAL_ORD_LIMIT_UPDAT 66 I E_REQ Confidential Commodity Derivatives Trading System - Protocol for Non-Neat Front End, carried in the NORMAL_ORD_LIMIT_UPDATE_REQ structure
     */
    NORMAL_ORD_LIMIT_UPDATE_IN_MESSAGE((short) 5732),

    /**
     * 5771 NORMAL_ORD_LIMIT_UPDAT 66 I E_REQ, carried in the NORMAL_ORD_LIMIT_UPDATE_REQ structure
     */
    SPREAD_ORD_LIMIT_UPDATE_IN_MESSAGE((short) 5771),

    /**
     * Dealer Limit Update Out, carried in the DEALER_ORD_LMT structure
     */
    DEALER_LIMIT_UPDATE_OUT_MESSAGE((short) 5733),

    /**
     * 5740 RESET_USER_PASSWORD_IN_ 58 I FO, carried in the RESET_USER_PASSWORD_IN_FO structure
     */
    RESET_USER_PASSWORD_IN_MESSAGE((short) 5740),

    /**
     * 5741 RESET_USER_PASSWORD_IN_ 58 I FO, carried in the RESET_USER_PASSWORD_IN_FO structure
     */
    RESET_USER_PASSWORD_OUT_MESSAGE((short) 5741),

    /**
     * 5744 COL_USER_STATUS_CHANGE_ 52 I REQ, carried in the COL_USER_STATUS_CHANGE_REQ structure
     */
    COL_USER_STATUS_CHANGE_IN_MESSAGE((short) 5744),

    /**
     * 5745 COL_USER_STATUS_CHANGE_ 46 I RESP, carried in the COL_USER_STATUS_CHANGE_RESP structure
     */
    COL_USER_STATUS_CHANGE_OUT_MESSAGE((short) 5745),

    /**
     * Sets the trade modification or cancellation status of a user
     */
    USER_TRD_MOD_CXL_STATUS_CHG_IN_MESSAGE((short) 5738),

    /**
     * Response to a user trade modification or cancellation status update
     */
    USER_TRD_MOD_CXL_STATUS_CHG_OUT_MESSAGE((short) 5739),

    /**
     * Spd Ord Limit Update Out, carried in the SPD_ORD_LMT structure
     */
    SPD_ORD_LIMIT_UPDATE_OUT_MESSAGE((short) 5772),

    /**
     * 7000 MS_MESSAGE_DOWNLOAD 48 I, carried in the MS_MESSAGE_DOWNLOAD structure
     */
    DOWNLOAD_REQUEST_MESSAGE((short) 7000),

    /**
     * 7011 MESSAGE_HEADER 40 I, carried in the MESSAGE_HEADER structure
     */
    HEADER_RECORD_MESSAGE((short) 7011),

    /**
     * 7021 MESSAGE_HEADER 40 I, carried in the MESSAGE_HEADER structure
     */
    MESSAGE_RECORD_MESSAGE((short) 7021),

    /**
     * 7031 MESSAGE_HEADER 40 I Confidential Commodity Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MESSAGE_HEADER structure
     */
    TRAILER_RECORD_MESSAGE((short) 7031),

    /**
     * 7300 MS_UPDATE_LOCAL_DATABA 82 I SE, carried in the MS_UPDATE_LOCAL_DATABASE structure
     */
    UPDATE_LOCALDB_IN_MESSAGE((short) 7300),

    /**
     * 7307 UPDATE_LDB_HEADER 42 I, carried in the UPDATE_LDB_HEADER structure
     */
    UPDATE_LOCALDB_HEADER_MESSAGE((short) 7307),

    /**
     * 7308 UPDATE_LDB_HEADER 42 I, carried in the UPDATE_LOCAL_DB_TRAILER structure
     */
    UPDATE_LOCALDB_TRAILER_MESSAGE((short) 7308),

    /**
     * Bcast Asset Mstr Chg, carried in the MS_DOWNLOAD_ASSET structure
     */
    BCAST_ASSET_MSTR_CHG_MESSAGE((short) 7325),

    /**
     * 23000 MS_BOX_SIGN_ON_REQUEST 60 I _IN Confidential Commodity Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MS_BOX_SIGN_ON_REQUEST_IN structure
     */
    BOX_SIGN_ON_REQUEST_IN_MESSAGE((short) 23000),

    /**
     * 23001 MS_BOX_SIGN_ON_REQUEST 54 I _OUT, carried in the MS_BOX_SIGN_ON_REQUEST_OUT structure
     */
    BOX_SIGN_ON_REQUEST_OUT_MESSAGE((short) 23001),

    /**
     * Secure Box Registration Request In, carried in the MS_SECURE_BOX_REGISTRATION_REQUEST_IN structure
     */
    SECURE_BOX_REGISTRATION_REQUEST_IN_MESSAGE((short) 23008),

    /**
     * Secure Box Registration Response Out, carried in the MS_SECURE_BOX_REGISTRATION_RESPONSE_OUT structure
     */
    SECURE_BOX_REGISTRATION_RESPONSE_OUT_MESSAGE((short) 23009),

    /**
     * 20322 MS_BOX_SIGN_OFF 42 I * I/B - Interactive/Broadcast List of Transaction Codes Containing Timestamp in Nanoseconds The trascation codes that will contain timestamp in nanoseconds from 01-Jan-1980 00:00:00 are listed in following table, carried in the MS_BOX_SIGN_OFF structure
     */
    BOX_SIGN_OFF_MESSAGE((short) 20322),

    /**
     * GIVEUP_APP_CONFIRM_TM (4506), sent to the trading member who put the participant order when its give up is approved, in the GIVEUP_RESPONSE structure (Chapter 11, Table 100)
     */
    GIVEUP_APP_CONFIRM_TM_MESSAGE((short) 4506),

    /**
     * GIVEUP_REJ_CONFIRM_TM (4507), sent to the trading member who put the participant order when its give up is rejected, in the GIVEUP_RESPONSE structure (Chapter 11)
     */
    GIVEUP_REJ_CONFIRM_TM_MESSAGE((short) 4507),

    /**
     * Keeps the interactive connection alive, carrying only the message header
     */
    HEARTBEAT_MESSAGE((short) 23506);

    private static final TransactionCode[] VALUES = values();

    private final short wire;

    TransactionCode(short wire) {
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
    public static TransactionCode get(short wire) {
        for (TransactionCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
