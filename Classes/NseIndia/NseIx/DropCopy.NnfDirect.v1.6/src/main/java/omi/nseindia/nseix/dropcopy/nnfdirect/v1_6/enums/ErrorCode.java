package omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums;

import java.util.Optional;

/**
 * Zero when the request succeeded, otherwise an Error Response follows
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorCode {

    /**
     * Invalid User Type
     */
    ERR_INVALID_USER_TYPE((short) 16001, "Invalid User Type"),

    /**
     * User already signed on.
     */
    ERR_USER_ALREADY_SIGNED_ON((short) 16004, "User already signed on."),

    /**
     * Invalid sign-on, Please try again.
     */
    ERR_INVALID_SIGNON((short) 16006, "Invalid sign-on, Please try again."),

    /**
     * Signing on to the trading system is restricted. Please try later on.
     */
    ERR_SIGNON_NOT_POSSIBLE((short) 16007, "Signing on to the trading system is restricted. Please try later on."),

    /**
     * Trading Member does not exist in the system.
     */
    ERR_INVALID_BROKER_OR_BRANCH((short) 16041, "Trading Member does not exist in the system."),

    /**
     * Dealer does not exist in the system.
     */
    ERR_USER_NOT_FOUND((short) 16042, "Dealer does not exist in the system."),

    /**
     * Program error.
     */
    ERR_PROGRAM_ERROR((short) 16056, "Program error."),

    /**
     * System could not complete your transaction - ADMIN notified.
     */
    ERR_SYSTEM_ERROR((short) 16104, "System could not complete your transaction - ADMIN notified."),

    /**
     * System not able to complete your request. Please try again.
     */
    ERR_CANT_COMPLETE_YOUR_REQUEST((short) 16123, "System not able to complete your request. Please try again."),

    /**
     * This Dealer is disabled. Please call the Exchange.
     */
    ERR_USER_IS_DISABLED((short) 16134, "This Dealer is disabled. Please call the Exchange."),

    /**
     * Invalid Dealer ID entered.
     */
    ERR_INVALID_USER_ID((short) 16148, "Invalid Dealer ID entered."),

    /**
     * Invalid Trader ID entered.
     */
    ERR_INVALID_TRADER_ID((short) 16154, "Invalid Trader ID entered."),

    /**
     * The broker is not active.
     */
    ERR_BROKER_NOT_ACTIVE((short) 16285, "The broker is not active."),

    /**
     * This order is not yours.
     */
    E_NOT_YOUR_ORDER((short) 16014, "This order is not yours."),

    /**
     * This trade is not yours.
     */
    E_NOT_YOUR_FILL((short) 16015, "This trade is not yours."),

    /**
     * Invalid trade number.
     */
    E_INVALID_FILL_NUMBER((short) 16016, "Invalid trade number."),

    /**
     * Stock not found.
     */
    E_STOCK_NOT_FOUND((short) 16019, "Stock not found."),

    /**
     * Security is unavailable for trading at this time. Please try later.
     */
    SECURITY_NOT_AVAILABLE((short) 16035, "Security is unavailable for trading at this time. Please try later."),

    /**
     * This record already exists on the NEAT system.
     */
    DUPLICATE_RECORD((short) 16043, "This record already exists on the NEAT system."),

    /**
     * Order has been modified. Please try again.
     */
    E_ORDER_MODIFIED((short) 16044, "Order has been modified. Please try again."),

    /**
     * Stock is suspended.
     */
    STOCK_SUSPENDED((short) 16049, "Stock is suspended."),

    /**
     * Function Not Available
     */
    ERR_FUNCTION_NOT_AVAILABLE((short) 16052, "Function Not Available"),

    /**
     * Your password has expired, must be changed.
     */
    E_CHANGE_PASSWORD((short) 16053, "Your password has expired, must be changed."),

    /**
     * Invalid branch for trading member.
     */
    ERR_INVALID_BRANCH((short) 16054, "Invalid branch for trading member."),

    /**
     * Requested user status is active.
     */
    ERR_INVALID_STATUS((short) 16063, "Requested user status is active."),

    /**
     * If Data in the incoming packet is same as the existing data.
     */
    ERR_DATA_NOT_CHANGED((short) 16070, "If Data in the incoming packet is same as the existing data."),

    /**
     * Duplicate trade cancel request.
     */
    E_DUP_TRD_CXL_REQUEST((short) 16086, "Duplicate trade cancel request."),

    /**
     * Invalid trader ID for buyer.
     */
    ERR_INVALID_BUYER_USER_ID((short) 16098, "Invalid trader ID for buyer."),

    /**
     * Invalid trader ID for buyer.
     */
    ERR_INVALID_SELLER_USER_ID((short) 16099, "Invalid trader ID for buyer."),

    /**
     * Your system version has not been updated.
     */
    E_INVALID_VERSION((short) 16100, "Your system version has not been updated."),

    /**
     * Order priced ATO cannot be entered when a Security is open.
     */
    OE_ATO_IN_OPEN((short) 16169, "Order priced ATO cannot be entered when a Security is open."),

    /**
     * Order Entry or Modification or Cancellation not allowed in preopen.
     */
    ORD_NOT_ALLOWED_IN_PREOPEN((short) 16196, "Order Entry or Modification or Cancellation not allowed in preopen."),

    /**
     * Order Entry or Modification or Cancellation not allowed in preclose.
     */
    ORD_NOT_ALLOWED_IN_PRECLOSE((short) 16197, "Order Entry or Modification or Cancellation not allowed in preclose."),

    /**
     * Duplicate modification or cancellation request for the same trade has been encountered.
     */
    E_DUP_REQUEST((short) 16198, "Duplicate modification or cancellation request for the same trade has been encountered."),

    /**
     * Only market orders are allowed in postclose.
     */
    E_ONLY_CP_ALLOWED((short) 16227, "Only market orders are allowed in postclose."),

    /**
     * SL, MIT or NT orders are not allowed during Post Close.
     */
    E_SL_MIT_NT_NOT_ALLOWED_PCLOSE((short) 16228, "SL, MIT or NT orders are not allowed during Post Close."),

    /**
     * GTC GTD or Days orders are Not Allowed during Post Close.
     */
    E_GTC_GTD_ORD_NOT_ALLOWED_PCLOSE((short) 16229, "GTC GTD or Days orders are Not Allowed during Post Close."),

    /**
     * Continuous session orders cannot be modified.
     */
    OE_CONT_MOD_NOT_ALLOWED((short) 16230, "Continuous session orders cannot be modified."),

    /**
     * Continuous session trades cannot be changed.
     */
    TRD_CONT_MOD_NOT_ALLOWED((short) 16231, "Continuous session trades cannot be changed."),

    /**
     * Proprietary requests cannot be made for participant.
     */
    STR_PRO_PARTIVIPANT_INVALID((short) 16233, "Proprietary requests cannot be made for participant."),

    /**
     * Trade modification with different quantities is received.
     */
    OE_DIFF_TRD_MOD_VOL((short) 16251, "Trade modification with different quantities is received."),

    /**
     * User does not exists in system
     */
    ERROR_USER_NOT_EXISTS_IN_SYSTEM((short) 16260, "User does not exists in system"),

    /**
     * User or Branch is deleted.
     */
    ERR_ALREADY_DELETED((short) 16264, "User or Branch is deleted."),

    /**
     * Record does not exist.
     */
    RECORD_NOT_FOUND((short) 16273, "Record does not exist."),

    /**
     * The markets have not been opened for trading.
     */
    OE_MARKETS_CLOSED((short) 16278, "The markets have not been opened for trading."),

    /**
     * The security has not yet been admitted for trading.
     */
    OE_SECURITY_NOT_ADMITTED((short) 16279, "The security has not yet been admitted for trading."),

    /**
     * The security has matured.
     */
    OE_SECURITY_MATURED((short) 16280, "The security has matured."),

    /**
     * The security has been expelled.
     */
    OE_SECURITY_EXPELLED((short) 16281, "The security has been expelled."),

    /**
     * The order quantity is greater than the issued capital.
     */
    OE_ISSUED_CAP_EXCEEDS((short) 16282, "The order quantity is greater than the issued capital."),

    /**
     * The order price is not multiple of the tick size.
     */
    OE_PRICE_NOT_MULT((short) 16283, "The order price is not multiple of the tick size."),

    /**
     * The order price is out of the day's price range.
     */
    OE_PRICE_EXCEEDS_DAY_MIN_MAX((short) 16284, "The order price is out of the day's price range."),

    /**
     * System is in a wrong state to make the requested change.
     */
    E_SYSTEM_WRONG_STATE((short) 16300, "System is in a wrong state to make the requested change."),

    /**
     * The auction is pending.
     */
    OE_AUCTION_PENDING((short) 16303, "The auction is pending."),

    /**
     * The order has been canceled due to quantity freeze.
     */
    OE_QTY_FREEZE_CAN((short) 16307, "The order has been canceled due to quantity freeze."),

    /**
     * The order has been canceled due to price freeze.
     */
    OE_PRICE_FREEZE_CAN((short) 16308, "The order has been canceled due to price freeze."),

    /**
     * The Solicitor period for the Auction is over.
     */
    OE_SOL_PERIOD_OVER((short) 16311, "The Solicitor period for the Auction is over."),

    /**
     * The Competitor period for the Auction is over.
     */
    OE_COMP_PERIOD_OVER((short) 16312, "The Competitor period for the Auction is over."),

    /**
     * The Auction period will cross market close time.
     */
    OE_AUC_PERIOD_GREATER((short) 16313, "The Auction period will cross market close time."),

    /**
     * The limit price is worse than the trigger price.
     */
    OE_LIMIT_TRIGGER((short) 16315, "The limit price is worse than the trigger price."),

    /**
     * The trigger price is not a multiple of tick size.
     */
    OE_TRIGGER_PRICE_NOT_MULT((short) 16316, "The trigger price is not a multiple of tick size."),

    /**
     * AON attribute not allowed.
     */
    OE_NO_AON_ATTRIB((short) 16317, "AON attribute not allowed."),

    /**
     * MF attribute not allowed.
     */
    OE_NO_MF_ATTRIB((short) 16318, "MF attribute not allowed."),

    /**
     * AON attribute not allowed at Security level.
     */
    OE_NO_AON_IN_ATTRIB_1((short) 16319, "AON attribute not allowed at Security level."),

    /**
     * MF attribute not allowed at Security level.
     */
    OE_NO_MF_ATTRIB_1((short) 16320, "MF attribute not allowed at Security level."),

    /**
     * MF quantity is greater than disclosed quantity
     */
    OE_MF_GREATER_DISC((short) 16321, "MF quantity is greater than disclosed quantity"),

    /**
     * MF quantity is not a multiple of regular lot.
     */
    OE_MF_NOT_MULT((short) 16322, "MF quantity is not a multiple of regular lot."),

    /**
     * MF quantity is greater than Original quantity.
     */
    OE_MF_GREATER_ORIGINAL((short) 16323, "MF quantity is greater than Original quantity."),

    /**
     * Disclosed quantity is greater than Original quantity.
     */
    OE_DISC_GREATER_ORIGINAL((short) 16324, "Disclosed quantity is greater than Original quantity."),

    /**
     * Disclosed quantity is not a multiple of regular lot.
     */
    OE_DISC_NOT_MULT((short) 16325, "Disclosed quantity is not a multiple of regular lot."),

    /**
     * GTD is greater than that specified at the trading system.
     */
    OE_GTD_GREATER((short) 16326, "GTD is greater than that specified at the trading system."),

    /**
     * Odd lot quantity cannot be greater than or equal to regular lot size.
     */
    OE_QUANTITY_GERATER_RL((short) 16327, "Odd lot quantity cannot be greater than or equal to regular lot size."),

    /**
     * Quantity is not a multiple of regular lot.
     */
    OE_QUANTITY_NOT_MULT_RL((short) 16328, "Quantity is not a multiple of regular lot."),

    /**
     * Trading Member not permitted in the market.
     */
    OE_BROKER_NOT_PERMITTED((short) 16329, "Trading Member not permitted in the market."),

    /**
     * Security is suspended.
     */
    OE_IS_SUSPENDED((short) 16330, "Security is suspended."),

    /**
     * Branch Order Value Limit has been exceeded.
     */
    OE_BRANCH_LIMIT_EXCEEDED((short) 16333, "Branch Order Value Limit has been exceeded."),

    /**
     * The order to be cancelled has changed.
     */
    OE_ORD_CAN_CHANGED((short) 16343, "The order to be cancelled has changed."),

    /**
     * The order cannot be cancelled.
     */
    OE_ORD_CANNOT_CANCEL((short) 16344, "The order cannot be cancelled."),

    /**
     * Initiator order cannot be cancelled.
     */
    OE_INIT_ORD_CANCEL((short) 16345, "Initiator order cannot be cancelled."),

    /**
     * Order cannot be modified.
     */
    OE_ORD_CANNOT_MODIFY((short) 16346, "Order cannot be modified."),

    /**
     * Trading is not allowed in this market.
     */
    ERR_TRADING_NOT_ALLOWED((short) 16348, "Trading is not allowed in this market."),

    /**
     * Control has rejected the Negotiated Trade.
     */
    OE_NT_REJECTED((short) 16357, "Control has rejected the Negotiated Trade."),

    /**
     * Status is in the required state.
     */
    CHG_ST_EXISTS((short) 16363, "Status is in the required state."),

    /**
     * Security is in preopen.
     */
    OE_SECURITY_IN_PREOPEN((short) 16369, "Security is in preopen."),

    /**
     * Order entry not allowed for user as it is of inquiry type.
     */
    OE_INQ_NOT_ALLOWED((short) 16372, "Order entry not allowed for user as it is of inquiry type."),

    /**
     * Security not allowed to trader in.
     */
    OE_SECURITY_INELIGIBLE((short) 16387, "Security not allowed to trader in."),

    /**
     * When Preopen/ preclose unmatched orders are cancelled by the system after preopen session ends.
     */
    ERR_FOK_ORDER_CANCELLED((short) 16388, "When Preopen/ preclose unmatched orders are cancelled by the system after preopen session ends."),

    /**
     * Turnover limit not provided. Please contact Exchange.
     */
    TURNOVER_LIMIT_NOT_PROVIDED((short) 16392, "Turnover limit not provided. Please contact Exchange."),

    /**
     * DQ is less than minimum quantity allowed.
     */
    OE_MAX_DQ_ALLOWED((short) 16400, "DQ is less than minimum quantity allowed."),

    /**
     * Order has been cancelled due to freeze admin suspension.
     */
    OE_ADMIN_SUSP_CAN((short) 16404, "Order has been cancelled due to freeze admin suspension."),

    /**
     * BUY - SELL type entered is invalid.
     */
    E_INVALID_BUY_SELL_TYPE((short) 16405, "BUY - SELL type entered is invalid."),

    /**
     * Pro Cli field is invalid (something other than Pro - 2 or Cli - 1)
     */
    E_INVALID_PRO_CLIENT((short) 16414, "Pro Cli field is invalid (something other than Pro - 2 or Cli - 1)"),

    /**
     * Invalid combination of book type and instructions (order_type).
     */
    E_INVALID_INSTRUCTIONS((short) 16415, "Invalid combination of book type and instructions (order_type)."),

    /**
     * Invalid combination of mf/aon/disclosed volume.
     */
    E_INVALID_ORDER_PARAMETERS((short) 16416, "Invalid combination of mf/aon/disclosed volume."),

    /**
     * Number of NNF requests exceeded.
     */
    E_NNF_REQ_EXCEEDED((short) 16418, "Number of NNF requests exceeded."),

    /**
     * This error code will be returned for invalid data in the order packet.
     */
    INVALID_ORDER((short) 16419, "This error code will be returned for invalid data in the order packet."),

    /**
     * Orders attribute are not allowed in preopen/preclose.
     */
    ORD_ATTRIBUTE_NOT_ALLOWED_IN_PREOPEN_PRECLOSE((short) 16438, "Orders attribute are not allowed in preopen/preclose."),

    /**
     * GTD is greater than Maturity date.
     */
    E_GTD_GT_MATURITY((short) 16440, "GTD is greater than Maturity date."),

    /**
     * DQ orders are not allowed in preopen.
     */
    E_DQ_ORD_NOT_ALLOWED_POPEN((short) 16441, "DQ orders are not allowed in preopen."),

    /**
     * ST orders are not allowed in preopen.
     */
    E_ST_ORD_NOT_ALLOWED_POPEN((short) 16442, "ST orders are not allowed in preopen."),

    /**
     * Order value exceeds the order limit value.
     */
    E_ORD_LIM_EXCEEDS_ORD_VAL_LIM((short) 16443, "Order value exceeds the order limit value."),

    /**
     * User Order value limit exceeded.
     */
    ERR_USR_ORD_VALUE_LIMIT_EXCEEDED((short) 16444, "User Order value limit exceeded."),

    /**
     * Stop Loss orders are not allowed.
     */
    SL_NOT_ALLOWED((short) 16445, "Stop Loss orders are not allowed."),

    /**
     * Market If Touched orders are not allowed.
     */
    MIT_NOT_ALLOWED((short) 16446, "Market If Touched orders are not allowed."),

    /**
     * Order entry not allowed in Pre-open.
     */
    E_ORD_NOT_ALLOWED_IN_PREOPEN((short) 16447, "Order entry not allowed in Pre-open."),

    /**
     * Difference between limit price and trigger price is beyond permissible range
     */
    ERROR_SL_LMT_RSNBLTY_CHECK((short) 16448, "Difference between limit price and trigger price is beyond permissible range"),

    /**
     * Ex/Pl not allowed.
     */
    E_NOT_ALLOWED((short) 16500, "Ex/Pl not allowed."),

    /**
     * Invalid ExPl flag value.
     */
    E_INVALID_EX_PL_CHAR((short) 16501, "Invalid ExPl flag value."),

    /**
     * Ex/Pl rejection not allowed.
     */
    E_REJECTION_NOT_ALLOWED((short) 16513, "Ex/Pl rejection not allowed."),

    /**
     * Not modifiable.
     */
    E_NOT_MODIFIABLE((short) 16514, "Not modifiable."),

    /**
     * Clearing member, Trading Member link not found.
     */
    E_TM_CM_DOES_NOT_EXIST((short) 16518, "Clearing member, Trading Member link not found."),

    /**
     * Not a clearing member.
     */
    E_NOT_CLG_MEM((short) 16521, "Not a clearing member."),

    /**
     * User in not a corporate manager.
     */
    E_USER_NOT_CORP_MGR((short) 16523, "User in not a corporate manager."),

    /**
     * Not a valid derivative security.
     */
    E_NOT_VALID_FO_SECURITY((short) 16529, "Not a valid derivative security."),

    /**
     * Clearing member Participant link not found.
     */
    E_PM_CM_INVALID((short) 16532, "Clearing member Participant link not found."),

    /**
     * Enter either TM or Participant.
     */
    E_CORP_MGR_VU_MOD((short) 16533, "Enter either TM or Participant."),

    /**
     * Participant is invalid.
     */
    E_INVALID_PARTICIPANT((short) 16541, "Participant is invalid."),

    /**
     * Trade cannot be modified /cancelled. It has already been approved by CM.
     */
    E_TRADE_APPROVED_BY_CM((short) 16550, "Trade cannot be modified /cancelled. It has already been approved by CM."),

    /**
     * Stock has been suspended.
     */
    E_CM_STOCK_SUSPENDED((short) 16552, "Stock has been suspended."),

    /**
     * Trading Member not permitted in Futures.
     */
    E_BROKER_NOT_PERMITTED_IN_FUT((short) 16554, "Trading Member not permitted in Futures."),

    /**
     * Trading Member not permitted in Options.
     */
    E_BROKER_NOT_PERMITTED_IN_OPT((short) 16555, "Trading Member not permitted in Options."),

    /**
     * Quantity less than the minimum lot size.
     */
    E_QTY_LESS_THAN_MIN_LOT((short) 16556, "Quantity less than the minimum lot size."),

    /**
     * Disclose quantity less than the minimum lot size.
     */
    E_DISC_QTY_LESS_THAN_MIN_LOT((short) 16557, "Disclose quantity less than the minimum lot size."),

    /**
     * Minimum fill is less than the minimum lot size.
     */
    E_MF_QTY_LESS_THAN_MIN_LOT((short) 16558, "Minimum fill is less than the minimum lot size."),

    /**
     * The give up trade has already been rejected.
     */
    E_ALREADY_REJECTED((short) 16560, "The give up trade has already been rejected."),

    /**
     * Cli A/c number cannot be modified as trading member ID.
     */
    E_INVALID_CLI_AC((short) 16632, "Cli A/c number cannot be modified as trading member ID."),

    /**
     * Futures buy branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_FUT_BUY_EXCEEDED((short) 16636, "Futures buy branch Order Value Limit has been exceeded."),

    /**
     * Futures sell branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_FUT_SELL_EXCEEDED((short) 16637, "Futures sell branch Order Value Limit has been exceeded."),

    /**
     * Options buy branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_OPT_BUY_EXCEEDED((short) 16638, "Options buy branch Order Value Limit has been exceeded."),

    /**
     * Options sell branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_OPT_SELL_EXCEEDED((short) 16639, "Options sell branch Order Value Limit has been exceeded."),

    /**
     * Futures buy used limit exceeded the user limit.
     */
    E_UR_ORD_LIMIT_FUT_BUY_EXCEEDED((short) 16640, "Futures buy used limit exceeded the user limit."),

    /**
     * Futures sell used limit exceeded the user limit.
     */
    E_UR_ORD_LIMIT_FUT_SELL_EXCEEDED((short) 16641, "Futures sell used limit exceeded the user limit."),

    /**
     * Options buy used limit exceeded the user limit.
     */
    E_UR_ORD_LIMIT_OPT_BUY_EXCEEDED((short) 16642, "Options buy used limit exceeded the user limit."),

    /**
     * Options sell used limit exceeded the user limit.
     */
    E_UR_ORD_LIMIT_OPT_SELL_EXCEEDED((short) 16643, "Options sell used limit exceeded the user limit."),

    /**
     * Market order not allowed for Algo order.
     */
    ERROR_ALGO_MKT_NOT_ALLOWED((short) 16732, "Market order not allowed for Algo order."),

    /**
     * Invalid NNF Id
     */
    ERROR_INVALID_NNFID_REJECTION((short) 16733, "Invalid NNF Id"),

    /**
     * Order Entered has invalid data.
     */
    E_VC_ORDER_REJECTED((short) 16793, "Order Entered has invalid data."),

    /**
     * Order Entered has invalid data.
     */
    E_SSD_ORDER_REJECTED((short) 16794, "Order Entered has invalid data."),

    /**
     * Order cancelled due to voluntary close out.
     */
    E_ORDER_CANCELLED_FOR_VC((short) 16795, "Order cancelled due to voluntary close out."),

    /**
     * Order cancelled due to OI violation.
     */
    E_ORDER_CANCELLED_FOR_SSD((short) 16796, "Order cancelled due to OI violation."),

    /**
     * Broker is in Voluntary Closeout.
     */
    MSG_CODE_VOLUNTARY_CLOSE_OUT_STATUS((short) 16797, "Broker is in Voluntary Closeout."),

    /**
     * Broker is Suspended.
     */
    MSG_CODE_SUSPENDED_STATUS((short) 16798, "Broker is Suspended."),

    /**
     * The account is debarred from trading.
     */
    E_ACCOUNT_DEBARRED((short) 16807, "The account is debarred from trading."),

    /**
     * Order Rejected as user has no trading rights
     */
    ERR_USER_HAVING_NULL_RIGHTS((short) 17184, "Order Rejected as user has no trading rights"),

    /**
     * No Error
     */
    NO_ERROR((short) 0, "No Error");

    private final short wire;

    private final String description;

    ErrorCode(short wire, String description) {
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
    public static Optional<ErrorCode> fromWire(short wire) {
        return switch (wire) {
            case 16001 -> Optional.of(ERR_INVALID_USER_TYPE);
            case 16004 -> Optional.of(ERR_USER_ALREADY_SIGNED_ON);
            case 16006 -> Optional.of(ERR_INVALID_SIGNON);
            case 16007 -> Optional.of(ERR_SIGNON_NOT_POSSIBLE);
            case 16041 -> Optional.of(ERR_INVALID_BROKER_OR_BRANCH);
            case 16042 -> Optional.of(ERR_USER_NOT_FOUND);
            case 16056 -> Optional.of(ERR_PROGRAM_ERROR);
            case 16104 -> Optional.of(ERR_SYSTEM_ERROR);
            case 16123 -> Optional.of(ERR_CANT_COMPLETE_YOUR_REQUEST);
            case 16134 -> Optional.of(ERR_USER_IS_DISABLED);
            case 16148 -> Optional.of(ERR_INVALID_USER_ID);
            case 16154 -> Optional.of(ERR_INVALID_TRADER_ID);
            case 16285 -> Optional.of(ERR_BROKER_NOT_ACTIVE);
            case 16014 -> Optional.of(E_NOT_YOUR_ORDER);
            case 16015 -> Optional.of(E_NOT_YOUR_FILL);
            case 16016 -> Optional.of(E_INVALID_FILL_NUMBER);
            case 16019 -> Optional.of(E_STOCK_NOT_FOUND);
            case 16035 -> Optional.of(SECURITY_NOT_AVAILABLE);
            case 16043 -> Optional.of(DUPLICATE_RECORD);
            case 16044 -> Optional.of(E_ORDER_MODIFIED);
            case 16049 -> Optional.of(STOCK_SUSPENDED);
            case 16052 -> Optional.of(ERR_FUNCTION_NOT_AVAILABLE);
            case 16053 -> Optional.of(E_CHANGE_PASSWORD);
            case 16054 -> Optional.of(ERR_INVALID_BRANCH);
            case 16063 -> Optional.of(ERR_INVALID_STATUS);
            case 16070 -> Optional.of(ERR_DATA_NOT_CHANGED);
            case 16086 -> Optional.of(E_DUP_TRD_CXL_REQUEST);
            case 16098 -> Optional.of(ERR_INVALID_BUYER_USER_ID);
            case 16099 -> Optional.of(ERR_INVALID_SELLER_USER_ID);
            case 16100 -> Optional.of(E_INVALID_VERSION);
            case 16169 -> Optional.of(OE_ATO_IN_OPEN);
            case 16196 -> Optional.of(ORD_NOT_ALLOWED_IN_PREOPEN);
            case 16197 -> Optional.of(ORD_NOT_ALLOWED_IN_PRECLOSE);
            case 16198 -> Optional.of(E_DUP_REQUEST);
            case 16227 -> Optional.of(E_ONLY_CP_ALLOWED);
            case 16228 -> Optional.of(E_SL_MIT_NT_NOT_ALLOWED_PCLOSE);
            case 16229 -> Optional.of(E_GTC_GTD_ORD_NOT_ALLOWED_PCLOSE);
            case 16230 -> Optional.of(OE_CONT_MOD_NOT_ALLOWED);
            case 16231 -> Optional.of(TRD_CONT_MOD_NOT_ALLOWED);
            case 16233 -> Optional.of(STR_PRO_PARTIVIPANT_INVALID);
            case 16251 -> Optional.of(OE_DIFF_TRD_MOD_VOL);
            case 16260 -> Optional.of(ERROR_USER_NOT_EXISTS_IN_SYSTEM);
            case 16264 -> Optional.of(ERR_ALREADY_DELETED);
            case 16273 -> Optional.of(RECORD_NOT_FOUND);
            case 16278 -> Optional.of(OE_MARKETS_CLOSED);
            case 16279 -> Optional.of(OE_SECURITY_NOT_ADMITTED);
            case 16280 -> Optional.of(OE_SECURITY_MATURED);
            case 16281 -> Optional.of(OE_SECURITY_EXPELLED);
            case 16282 -> Optional.of(OE_ISSUED_CAP_EXCEEDS);
            case 16283 -> Optional.of(OE_PRICE_NOT_MULT);
            case 16284 -> Optional.of(OE_PRICE_EXCEEDS_DAY_MIN_MAX);
            case 16300 -> Optional.of(E_SYSTEM_WRONG_STATE);
            case 16303 -> Optional.of(OE_AUCTION_PENDING);
            case 16307 -> Optional.of(OE_QTY_FREEZE_CAN);
            case 16308 -> Optional.of(OE_PRICE_FREEZE_CAN);
            case 16311 -> Optional.of(OE_SOL_PERIOD_OVER);
            case 16312 -> Optional.of(OE_COMP_PERIOD_OVER);
            case 16313 -> Optional.of(OE_AUC_PERIOD_GREATER);
            case 16315 -> Optional.of(OE_LIMIT_TRIGGER);
            case 16316 -> Optional.of(OE_TRIGGER_PRICE_NOT_MULT);
            case 16317 -> Optional.of(OE_NO_AON_ATTRIB);
            case 16318 -> Optional.of(OE_NO_MF_ATTRIB);
            case 16319 -> Optional.of(OE_NO_AON_IN_ATTRIB_1);
            case 16320 -> Optional.of(OE_NO_MF_ATTRIB_1);
            case 16321 -> Optional.of(OE_MF_GREATER_DISC);
            case 16322 -> Optional.of(OE_MF_NOT_MULT);
            case 16323 -> Optional.of(OE_MF_GREATER_ORIGINAL);
            case 16324 -> Optional.of(OE_DISC_GREATER_ORIGINAL);
            case 16325 -> Optional.of(OE_DISC_NOT_MULT);
            case 16326 -> Optional.of(OE_GTD_GREATER);
            case 16327 -> Optional.of(OE_QUANTITY_GERATER_RL);
            case 16328 -> Optional.of(OE_QUANTITY_NOT_MULT_RL);
            case 16329 -> Optional.of(OE_BROKER_NOT_PERMITTED);
            case 16330 -> Optional.of(OE_IS_SUSPENDED);
            case 16333 -> Optional.of(OE_BRANCH_LIMIT_EXCEEDED);
            case 16343 -> Optional.of(OE_ORD_CAN_CHANGED);
            case 16344 -> Optional.of(OE_ORD_CANNOT_CANCEL);
            case 16345 -> Optional.of(OE_INIT_ORD_CANCEL);
            case 16346 -> Optional.of(OE_ORD_CANNOT_MODIFY);
            case 16348 -> Optional.of(ERR_TRADING_NOT_ALLOWED);
            case 16357 -> Optional.of(OE_NT_REJECTED);
            case 16363 -> Optional.of(CHG_ST_EXISTS);
            case 16369 -> Optional.of(OE_SECURITY_IN_PREOPEN);
            case 16372 -> Optional.of(OE_INQ_NOT_ALLOWED);
            case 16387 -> Optional.of(OE_SECURITY_INELIGIBLE);
            case 16388 -> Optional.of(ERR_FOK_ORDER_CANCELLED);
            case 16392 -> Optional.of(TURNOVER_LIMIT_NOT_PROVIDED);
            case 16400 -> Optional.of(OE_MAX_DQ_ALLOWED);
            case 16404 -> Optional.of(OE_ADMIN_SUSP_CAN);
            case 16405 -> Optional.of(E_INVALID_BUY_SELL_TYPE);
            case 16414 -> Optional.of(E_INVALID_PRO_CLIENT);
            case 16415 -> Optional.of(E_INVALID_INSTRUCTIONS);
            case 16416 -> Optional.of(E_INVALID_ORDER_PARAMETERS);
            case 16418 -> Optional.of(E_NNF_REQ_EXCEEDED);
            case 16419 -> Optional.of(INVALID_ORDER);
            case 16438 -> Optional.of(ORD_ATTRIBUTE_NOT_ALLOWED_IN_PREOPEN_PRECLOSE);
            case 16440 -> Optional.of(E_GTD_GT_MATURITY);
            case 16441 -> Optional.of(E_DQ_ORD_NOT_ALLOWED_POPEN);
            case 16442 -> Optional.of(E_ST_ORD_NOT_ALLOWED_POPEN);
            case 16443 -> Optional.of(E_ORD_LIM_EXCEEDS_ORD_VAL_LIM);
            case 16444 -> Optional.of(ERR_USR_ORD_VALUE_LIMIT_EXCEEDED);
            case 16445 -> Optional.of(SL_NOT_ALLOWED);
            case 16446 -> Optional.of(MIT_NOT_ALLOWED);
            case 16447 -> Optional.of(E_ORD_NOT_ALLOWED_IN_PREOPEN);
            case 16448 -> Optional.of(ERROR_SL_LMT_RSNBLTY_CHECK);
            case 16500 -> Optional.of(E_NOT_ALLOWED);
            case 16501 -> Optional.of(E_INVALID_EX_PL_CHAR);
            case 16513 -> Optional.of(E_REJECTION_NOT_ALLOWED);
            case 16514 -> Optional.of(E_NOT_MODIFIABLE);
            case 16518 -> Optional.of(E_TM_CM_DOES_NOT_EXIST);
            case 16521 -> Optional.of(E_NOT_CLG_MEM);
            case 16523 -> Optional.of(E_USER_NOT_CORP_MGR);
            case 16529 -> Optional.of(E_NOT_VALID_FO_SECURITY);
            case 16532 -> Optional.of(E_PM_CM_INVALID);
            case 16533 -> Optional.of(E_CORP_MGR_VU_MOD);
            case 16541 -> Optional.of(E_INVALID_PARTICIPANT);
            case 16550 -> Optional.of(E_TRADE_APPROVED_BY_CM);
            case 16552 -> Optional.of(E_CM_STOCK_SUSPENDED);
            case 16554 -> Optional.of(E_BROKER_NOT_PERMITTED_IN_FUT);
            case 16555 -> Optional.of(E_BROKER_NOT_PERMITTED_IN_OPT);
            case 16556 -> Optional.of(E_QTY_LESS_THAN_MIN_LOT);
            case 16557 -> Optional.of(E_DISC_QTY_LESS_THAN_MIN_LOT);
            case 16558 -> Optional.of(E_MF_QTY_LESS_THAN_MIN_LOT);
            case 16560 -> Optional.of(E_ALREADY_REJECTED);
            case 16632 -> Optional.of(E_INVALID_CLI_AC);
            case 16636 -> Optional.of(E_BR_ORD_LIMIT_FUT_BUY_EXCEEDED);
            case 16637 -> Optional.of(E_BR_ORD_LIMIT_FUT_SELL_EXCEEDED);
            case 16638 -> Optional.of(E_BR_ORD_LIMIT_OPT_BUY_EXCEEDED);
            case 16639 -> Optional.of(E_BR_ORD_LIMIT_OPT_SELL_EXCEEDED);
            case 16640 -> Optional.of(E_UR_ORD_LIMIT_FUT_BUY_EXCEEDED);
            case 16641 -> Optional.of(E_UR_ORD_LIMIT_FUT_SELL_EXCEEDED);
            case 16642 -> Optional.of(E_UR_ORD_LIMIT_OPT_BUY_EXCEEDED);
            case 16643 -> Optional.of(E_UR_ORD_LIMIT_OPT_SELL_EXCEEDED);
            case 16732 -> Optional.of(ERROR_ALGO_MKT_NOT_ALLOWED);
            case 16733 -> Optional.of(ERROR_INVALID_NNFID_REJECTION);
            case 16793 -> Optional.of(E_VC_ORDER_REJECTED);
            case 16794 -> Optional.of(E_SSD_ORDER_REJECTED);
            case 16795 -> Optional.of(E_ORDER_CANCELLED_FOR_VC);
            case 16796 -> Optional.of(E_ORDER_CANCELLED_FOR_SSD);
            case 16797 -> Optional.of(MSG_CODE_VOLUNTARY_CLOSE_OUT_STATUS);
            case 16798 -> Optional.of(MSG_CODE_SUSPENDED_STATUS);
            case 16807 -> Optional.of(E_ACCOUNT_DEBARRED);
            case 17184 -> Optional.of(ERR_USER_HAVING_NULL_RIGHTS);
            case 0 -> Optional.of(NO_ERROR);
            default -> Optional.empty();
        };
    }
}
