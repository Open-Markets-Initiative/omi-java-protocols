package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.enums;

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
     * 7321 MS_SYSTEM_INFO_DATA 106 I Confidential Currency Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MS_SYSTEM_INFO_DATA structure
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
     * 2074 MS_OE_REQUEST 316 I Confidential Currency Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MS_OE_REQUEST structure
     */
    ORDER_MOD_CONFIRMATION_MESSAGE((short) 2074),

    /**
     * 2075 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_CANCEL_CONFIRMATION_MESSAGE((short) 2075),

    /**
     * 2076 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    CANCEL_NEG_ORDER_MESSAGE((short) 2076),

    /**
     * 2170 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    FREEZE_TO_CONTROL_MESSAGE((short) 2170),

    /**
     * 2231 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    ORDER_ERROR_MESSAGE((short) 2231),

    /**
     * 9002 MS_OE_REQUEST 316 I, carried in the MS_OE_REQUEST structure
     */
    BATCH_ORDER_CANCEL_MESSAGE((short) 9002),

    /**
     * MS_OE_REQUEST 316 bytes, carried in the MS_OE_REQUEST structure
     */
    PRICE_CONFIRMATION_MESSAGE((short) 2012),

    /**
     * MS_OE_REQUEST 316 bytes, carried in the MS_OE_REQUEST structure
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
     * 2131 MS_SPD_OE_REQUEST 480 I ON, carried in the MS_SPD_OE_REQUEST structure
     */
    TWOL_ORDER_CXL_CONFIRMATI_MESSAGE((short) 2131),

    /**
     * 2132 MS_SPD_OE_REQUEST 480 I ON Confidential Currency Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MS_SPD_OE_REQUEST structure
     */
    THRL_ORDER_CXL_CONFIRMATI_MESSAGE((short) 2132),

    /**
     * 2133 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_MOD_REJ_OUT_MESSAGE((short) 2133),

    /**
     * 2136 MS_SPD_OE_REQUEST 480 I, carried in the MS_SPD_OE_REQUEST structure
     */
    SP_ORDER_MOD_CON_OUT_MESSAGE((short) 2136),

    /**
     * MS_SPD_OE_REQUEST 480 bytes, carried in the MS_SPD_OE_REQUEST structure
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
     * MS_SPD_OE_REQUEST 480 bytes, carried in the MS_SPD_OE_REQUEST structure
     */
    BATCH_SPREAD_CXL_OUT_MESSAGE((short) 9004),

    /**
     * 2212 MS_TRADE_CONFIRM 296 I, carried in the MS_TRADE_CONFIRM structure
     */
    ON_STOP_NOTIFICATION_MESSAGE((short) 2212),

    /**
     * 2222 MS_TRADE_CONFIRM 296 I, carried in the MS_TRADE_CONFIRM structure
     */
    TRADE_CONFIRMATION_MESSAGE((short) 2222),

    /**
     * 2282 MS_TRADE_CONFIRM 296 I, carried in the MS_TRADE_CONFIRM structure
     */
    TRADE_CANCEL_CONFIRM_MESSAGE((short) 2282),

    /**
     * 2286 MS_TRADE_CONFIRM 296 I, carried in the MS_TRADE_CONFIRM structure
     */
    TRADE_CANCEL_REJECT_MESSAGE((short) 2286),

    /**
     * 2288 MS_TRADE_CONFIRM 296 I, carried in the MS_TRADE_CONFIRM structure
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
     * 2287 MS_TRADE_MODIFY_CONFIRM 296 I, carried in the MS_TRADE_MODIFY_CONFIRM structure
     */
    TRADE_MODIFY_CONFIRM_MESSAGE((short) 2287),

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
     * MS_SIGNOFF 40 bytes, carried in the MS_SIGNOFF structure
     */
    SIGN_OFF_REQUEST_IN_MESSAGE((short) 2320),

    /**
     * 2321 SIGNOFF_OUT 190 I, carried in the SIGNOFF_OUT structure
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
     * 4506 GIVEUP_RESPONSE 122 I, carried in the GIVEUP_RESPONSE structure
     */
    GIVEUP_APP_CONFIRM_TM_MESSAGE((short) 4506),

    /**
     * 4507 GIVEUP_RESPONSE 122 I, carried in the GIVEUP_RESPONSE structure
     */
    GIVEUP_REJ_CONFIRM_TM_MESSAGE((short) 4507),

    /**
     * 5427 USER_ADDR_UNLOCK_REQ_FO 114 I, carried in the USER_ADDR_UNLOCK_REQ_FO structure
     */
    USER_ADDR_UNLOCK_IN_MESSAGE((short) 5427),

    /**
     * User Addr Unlock Confirm Out, carried in the USER_ADDR_UNLOCK_CONFIRM_FO structure
     */
    USER_ADDR_UNLOCK_CONFIRM_OUT_MESSAGE((short) 5428),

    /**
     * User Addr Unlock Approve Out, carried in the USER_ADDR_UNLOCK_APPROVE_FO structure
     */
    USER_ADDR_UNLOCK_APPROVE_OUT_MESSAGE((short) 5483),

    /**
     * 5484 USER_ADDR_UNLOCK_APPROVE 76 I, carried in the USER_ADDR_UNLOCK_APPROVE_FO structure
     */
    USER_ADDR_UNLOCK_REJECT_O_MESSAGE((short) 5484),

    /**
     * Branch Ord Val Limit Update In, carried in the BRANCH_ORD_VAL_LIMIT_UPDATE_REQ structure
     */
    BRANCH_ORD_VAL_LIMIT_UPDATE_IN_MESSAGE((short) 5716),

    /**
     * 5716 BRANCH_ORD_VAL_LIMIT_UPD 136 I, carried in the BRANCH_ORD_VAL_LIMIT_UPDATE_REQ structure
     */
    BRANCH_ORD_VAL_LIMIT_UPDA_MESSAGE((short) 5717),

    /**
     * User Ord Val Limit Update In, carried in the USER_ORD_VAL_LIMIT_UPDATE_REQ structure
     */
    USER_ORD_VAL_LIMIT_UPDATE_IN_MESSAGE((short) 5730),

    /**
     * User Order Limit Update Out, carried in the MS_ORDER_VAL_LIMIT_DATA structure
     */
    USER_ORDER_LIMIT_UPDATE_OUT_MESSAGE((short) 5731),

    /**
     * Normal Ord Limit Update In, carried in the NORMAL_ORD_LIMIT_UPDATE_REQ structure
     */
    NORMAL_ORD_LIMIT_UPDATE_IN_MESSAGE((short) 5732),

    /**
     * 5771 NORMAL_ORD_LIMIT_UPDATE_ 66 I REQ, carried in the NORMAL_ORD_LIMIT_UPDATE_REQ structure
     */
    SPREAD_ORD_LIMIT_UPDATE_IN_MESSAGE((short) 5771),

    /**
     * Dealer Limit Update Out, carried in the DEALER_ORD_LMT structure
     */
    DEALER_LIMIT_UPDATE_OUT_MESSAGE((short) 5733),

    /**
     * 5740 RESET_USER_PASSWORD_IN_F 58 I O, carried in the RESET_USER_PASSWORD_IN_FO structure
     */
    RESET_USER_PASSWORD_IN_MESSAGE((short) 5740),

    /**
     * 5741 RESET_USER_PASSWORD_IN_F 58 I O, carried in the RESET_USER_PASSWORD_IN_FO structure
     */
    RESET_USER_PASSWORD_OUT_MESSAGE((short) 5741),

    /**
     * 5744 COL_USER_STATUS_CHANGE_R 52 I EQ, carried in the COL_USER_STATUS_CHANGE_REQ structure
     */
    COL_USER_STATUS_CHANGE_IN_MESSAGE((short) 5744),

    /**
     * Col User Status Change Out, carried in the COL_USER_STATUS_CHANGE_RESP structure
     */
    COL_USER_STATUS_CHANGE_OUT_MESSAGE((short) 5745),

    /**
     * Spd Ord Limit Update Out, carried in the SPD_ORD_LMT structure
     */
    SPD_ORD_LIMIT_UPDATE_OUT_MESSAGE((short) 5772),

    /**
     * 5294 MS_BCAST_CONT_MESSAGE 244 B, carried in the MS_BCAST_CONT_MESSAGE structure
     */
    BCAST_CONT_MSG_MESSAGE((short) 5294),

    /**
     * 5295 MS_TRADER_INT_MSG 290 B, carried in the MS_TRADER_INT_MSG structure
     */
    CTRL_MSG_TO_TRADER_MESSAGE((short) 5295),

    /**
     * 5738 USER_TRD_MOD/CXL_STATUS_CHG_REQ 52 I, carried in the USER_TRD_MOD/CXL_STATUS_CHG_REQ structure
     */
    USER_TRD_MOD_CXL_STATUS_CHG_IN_MESSAGE((short) 5738),

    /**
     * 5739 USER_TRD_MOD/CXL_STATUS_CHG_RESP 46 I, carried in the USER_TRD_MOD/CXL_STATUS_CHG_RESP structure
     */
    USER_TRD_MOD_CXL_STATUS_CHG_OUT_MESSAGE((short) 5739),

    /**
     * MBA_USER_DEF_INQ_IN 64 bytes, carried in the MBA_USER_DEF_INQ_IN structure
     */
    CUST_MBA_QTY_INQ_IN_MESSAGE((short) 1684),

    /**
     * MBA_USER_DEF_INQ_IN 64 bytes, carried in the MBA_USER_DEF_INQ_IN structure
     */
    CUST_MBA_VALUE_INQ_IN_MESSAGE((short) 1686),

    /**
     * MBA_USER_DEF_INQ_IN 64 bytes, carried in the MBA_USER_DEF_INQ_IN structure
     */
    CUST_MBA_WAP_INQ_IN_MESSAGE((short) 1688),

    /**
     * MBA_USER_DEF_INQ_OUT 72 bytes, carried in the MBA_USER_DEF_INQ_OUT structure
     */
    CUST_MBA_QTY_INQ_OUT_MESSAGE((short) 1685),

    /**
     * MBA_USER_DEF_INQ_OUT 72 bytes, carried in the MBA_USER_DEF_INQ_OUT structure
     */
    CUST_MBA_VALUE_INQ_OUT_MESSAGE((short) 1687),

    /**
     * MBA_USER_DEF_INQ_OUT 72 bytes, carried in the MBA_USER_DEF_INQ_OUT structure
     */
    CUST_MBA_WAP_INQ_OUT_MESSAGE((short) 1689),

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
     * 7031 MESSAGE_HEADER 40 I, carried in the MESSAGE_HEADER structure
     */
    TRAILER_RECORD_MESSAGE((short) 7031),

    /**
     * 7300 MS_UPDATE_LOCAL_DATABASE 82 I, carried in the MS_UPDATE_LOCAL_DATABASE structure
     */
    UPDATE_LOCALDB_IN_MESSAGE((short) 7300),

    /**
     * 7307 UPDATE_LDB_HEADER 42 I, carried in the UPDATE_LDB_HEADER structure
     */
    UPDATE_LOCALDB_HEADER_MESSAGE((short) 7307),

    /**
     * 7308 UPDATE_LDB_HEADER 42 I, carried in the UPDATE_LOCALDB_TRAILER structure
     */
    UPDATE_LOCALDB_TRAILER_MESSAGE((short) 7308),

    /**
     * Bcast Asset Mstr Chg, carried in the MS_DOWNLOAD_ASSET structure
     */
    BCAST_ASSET_MSTR_CHG_MESSAGE((short) 7325),

    /**
     * 23000 MS_BOX_SIGN_ON_REQUEST_I 60 I N, carried in the MS_BOX_SIGN_ON_REQUEST_IN structure
     */
    BOX_SIGN_ON_REQUEST_IN_MESSAGE((short) 23000),

    /**
     * 23001 MS_BOX_SIGN_ON_REQUEST_O 54 I UT, carried in the MS_BOX_SIGN_ON_REQUEST_OUT structure
     */
    BOX_SIGN_ON_REQUEST_OUT_MESSAGE((short) 23001),

    /**
     * 20322 MS_BOX_SIGN_OFF 42 I, carried in the MS_BOX_SIGN_OFF structure
     */
    BOX_SIGN_OFF_MESSAGE((short) 20322),

    /**
     * 23008 MS_SECURE_BOX_REGISTRATI 42 I, carried in the MS_SECURE_BOX_REGISTRATION_REQUEST_IN structure
     */
    SECURE_BOX_REGISTRATION_RE_MESSAGE((short) 23008),

    /**
     * Secure Box Registration Response Out, carried in the MS_SECURE_BOX_REGISTRATION_RESPONSE_OUT structure
     */
    SECURE_BOX_REGISTRATION_RESPONSE_OUT_MESSAGE((short) 23009),

    /**
     * 29024 MS_BCAST_CONT_MESSAGE 244 B/I, carried in the MS_BCAST_CONT_MESSAGE structure
     */
    BCAST_FAILOVER_CONT_MSG_MESSAGE((short) 29024),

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
