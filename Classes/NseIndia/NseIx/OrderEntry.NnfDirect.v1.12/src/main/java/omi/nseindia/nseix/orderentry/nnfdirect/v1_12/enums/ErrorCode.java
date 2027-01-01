package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Zero when the request succeeded, otherwise an Error Response follows
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorCode {

    /**
     * Invalid instrument type.
     */
    INVALID_INSTRUMENT_TYPE((short) 293, "Invalid instrument type."),

    /**
     * Order does not exist.
     */
    ORDER_NUMBER_INVALID((short) 509, "Order does not exist."),

    /**
     * Initiator is not allowed to cancel auction order.
     */
    ORD_CXL_INITIATOR_AUC_NOT_ALLOWED((short) 8049, "Initiator is not allowed to cancel auction order."),

    /**
     * Auction number does not exist
     */
    AUCTION_NUMBER_INVALID((short) 8485, "Auction number does not exist"),

    /**
     * The trading system is not available for trading.
     */
    MARKET_CLOSED((short) 16000, "The trading system is not available for trading."),

    /**
     * Header user ID is not equal to user ID in the order packet.
     */
    E_INVALID_USER((short) 16001, "Header user ID is not equal to user ID in the order packet."),

    /**
     * Invalid Transcode
     */
    ERROR_BAD_TRANS_CODE((short) 16003, "Invalid Transcode"),

    /**
     * The user is already signed on.
     */
    E_USER_ALREADY_SIGNED_ON((short) 16004, "The user is already signed on."),

    /**
     * System error while trying to sign-off. Please call the Exchange.
     */
    E_INVALID_SIGNOFF((short) 16005, "System error while trying to sign-off. Please call the Exchange."),

    /**
     * Invalid sign-on. Please try again.
     */
    E_INVALID_SIGNON((short) 16006, "Invalid sign-on. Please try again."),

    /**
     * Signing onto the trading system is restricted. Please try later on.
     */
    E_SIGNON_NOT_POSSIBLE((short) 16007, "Signing onto the trading system is restricted. Please try later on."),

    /**
     * This report has already been requested.
     */
    E_DUPLICATE_REPORT_REQUEST((short) 16011, "This report has already been requested."),

    /**
     * Invalid contract descriptor
     */
    ERR_INVALID_SYMBOL((short) 16012, "Invalid contract descriptor"),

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
     * Trading member does not exist in the system.
     */
    BROKER_NOT_FOUND((short) 16041, "Trading member does not exist in the system."),

    /**
     * Dealer does not exist in the system.
     */
    USER_NOT_FOUND((short) 16042, "Dealer does not exist in the system."),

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
     * Program error.
     */
    OE_PROGRAM_ERROR((short) 16056, "Program error."),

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
     * System could not complete your transaction - Admin notified.
     */
    OE_SYSTEM_ERROR((short) 16104, "System could not complete your transaction - Admin notified."),

    /**
     * This Dealer is disabled. Please call the Exchange
     */
    ERR_USER_DISABLED((short) 16134, "This Dealer is disabled. Please call the Exchange"),

    /**
     * Invalid Dealer ID entered.
     */
    ERR_INVALID_USER_ID((short) 16148, "Invalid Dealer ID entered."),

    /**
     * Invalid Trader ID entered.
     */
    ERR_INVALID_TRADER_ID((short) 16154, "Invalid Trader ID entered."),

    /**
     * Order priced ATO cannot be entered when a security is open.
     */
    OE_ATO_IN_OPEN((short) 16169, "Order priced ATO cannot be entered when a security is open."),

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
     * Invalid price received
     */
    ERROR_INVALID_PRICE((short) 16247, "Invalid price received"),

    /**
     * Trade modification with different quantities is received.
     */
    OE_DIFF_TRD_MOD_VOL((short) 16251, "Trade modification with different quantities is received."),

    /**
     * Record does not exist.
     */
    RECORD_NOT_FOUND((short) 16273, "Record does not exist."),

    /**
     * The markets have not been opened for trading.
     */
    OE_MARKETS_CLOSED((short) 16278, "The markets have not been opened for trading."),

    /**
     * The contract has not yet been admitted for trading.
     */
    OE_SECURITY_NOT_ADMITTED((short) 16279, "The contract has not yet been admitted for trading."),

    /**
     * The Contract has matured.
     */
    OE_SECURITY_MATURED((short) 16280, "The Contract has matured."),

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
     * The broker is not active.
     */
    OE_IS_NOT_ACTIVE((short) 16285, "The broker is not active."),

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
     * MF attribute not allowed at security level.
     */
    OE_NO_MF_ATTRIB_1((short) 16320, "MF attribute not allowed at security level."),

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
     * Contract is in preopen.
     */
    OE_SECURITY_IN_PREOPEN((short) 16369, "Contract is in preopen."),

    /**
     * Order entry not allowed for user as it is of inquiry type.
     */
    OE_INQ_NOT_ALLOWED((short) 16372, "Order entry not allowed for user as it is of inquiry type."),

    /**
     * Contract not allowed to trader in.
     */
    OE_SECURITY_INELIGIBLE((short) 16387, "Contract not allowed to trader in."),

    /**
     * When IOC orders are cancelled if not matched or Preopen/ preclose unmatched orders are cancelled by the system after preopen session ends.
     */
    ERR_FOK_ORDER_CANCELLED((short) 16388, "When IOC orders are cancelled if not matched or Preopen/ preclose unmatched orders are cancelled by the system after preopen session ends."),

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
     * Not a valid derivative contract.
     */
    E_NOT_VALID_FO_CONTRACT((short) 16529, "Not a valid derivative contract."),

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
     * Negotiated Orders not allowed.
     */
    E_NT_ORDERS_NOT_ALLOWED((short) 16561, "Negotiated Orders not allowed."),

    /**
     * Negotiated Trade not allowed.
     */
    E_NT_TRADE_NOT_ALLOWED((short) 16562, "Negotiated Trade not allowed."),

    /**
     * User does not belong to Broker or Branch.
     */
    E_INCONSISTENT_BROKER_BRANCH((short) 16566, "User does not belong to Broker or Branch."),

    /**
     * The market is in post-close.
     */
    M_POST_CLOSE_START((short) 16570, "The market is in post-close."),

    /**
     * The Closing Session has ended.
     */
    M_POST_CLOSE_ENDED((short) 16571, "The Closing Session has ended."),

    /**
     * Closing Session trades have been generated.
     */
    M_POST_CLOSE_TRADES((short) 16572, "Closing Session trades have been generated."),

    /**
     * Message length is invalid.
     */
    E_INVALID_MSG_LENGTH((short) 16573, "Message length is invalid."),

    /**
     * Open - Close type entered is invalid.
     */
    E_INVALID_OPEN_CLOSE_TYPE((short) 16574, "Open - Close type entered is invalid."),

    /**
     * No. of nnf inquiry requests exceeded.
     */
    E_NNF_INQ_REQ_EXCEEDED((short) 16576, "No. of nnf inquiry requests exceeded."),

    /**
     * Both participant and volume changed.
     */
    E_PARTICIPANT_AND_VOLUME_CHANGED((short) 16577, "Both participant and volume changed."),

    /**
     * Cover - Uncover type entered is invalid.
     */
    E_INVALID_COVER_UNCOVER_TYPE((short) 16578, "Cover - Uncover type entered is invalid."),

    /**
     * Giveup requested for wrong CM ID.
     */
    E_ILLEGAL_CM_ID((short) 16579, "Giveup requested for wrong CM ID."),

    /**
     * Order does not belong to the given participant.
     */
    E_ILLEGAL_PARTICIPANT((short) 16580, "Order does not belong to the given participant."),

    /**
     * Invalid trade price.
     */
    E_INVALID_FILL_PRICE((short) 16581, "Invalid trade price."),

    /**
     * For Pro order participant entry not allowed.
     */
    E_PRO_NO_PARTICIPANT((short) 16583, "For Pro order participant entry not allowed."),

    /**
     * Not a valid account number.
     */
    E_INVALID_ACCOUNT_NO((short) 16585, "Not a valid account number."),

    /**
     * Participant Order Entry Not Allowed.
     */
    E_ALLOW_NO_PARTICIPANT_ORDER((short) 16586, "Participant Order Entry Not Allowed."),

    /**
     * All continuous session orders are being deleted now.
     */
    M_DELETE_ALL_ORDERS((short) 16589, "All continuous session orders are being deleted now."),

    /**
     * After giveup approve/reject, trade quantity cannot be modified.
     */
    TRADE_QTY_NOT_MOD_AFTER_GIVEUP((short) 16594, "After giveup approve/reject, trade quantity cannot be modified."),

    /**
     * Trading member cannot put Ex/Pl request for Participant.
     */
    E_TMID_CANT_EXERCISE_FOR_PTCPNT((short) 16596, "Trading member cannot put Ex/Pl request for Participant."),

    /**
     * Branch limit should be greater than sum of user limits.
     */
    E_CUM_UR_ORD_VAL_LIMIT_EXCEEDED((short) 16597, "Branch limit should be greater than sum of user limits."),

    /**
     * Branch limit should be greater than used limit.
     */
    E_BRANCH_ORD_VAL_LIMIT_EXCEEDED((short) 16598, "Branch limit should be greater than used limit."),

    /**
     * Order has been rejected due to system error at exchange
     */
    ORDER_REJECTED_WITH_SYSTEM_ERROR((short) 16601, "Order has been rejected due to system error at exchange"),

    /**
     * Dealer value limit exceeds the set limit.
     */
    E_DEALER_VALUE_LIMIT_EXCEEDS((short) 16602, "Dealer value limit exceeds the set limit."),

    /**
     * Participant not found.
     */
    E_PARTICIPANT_NOT_FOUND((short) 16604, "Participant not found."),

    /**
     * One leg of spread/2L failed.
     */
    E_EITHER_LEG_FAILED((short) 16605, "One leg of spread/2L failed."),

    /**
     * Quantity greater than Freeze quantity.
     */
    E_QTY_GREATER_THAN_FREEZE_QTY((short) 16606, "Quantity greater than Freeze quantity."),

    /**
     * Spread not allowed.
     */
    E_SPREAD_NOT_ALLOWED((short) 16607, "Spread not allowed."),

    /**
     * Spread allowed only when market is open.
     */
    E_SPREAD_ALLOWED_ONLY_IN_OPEN((short) 16608, "Spread allowed only when market is open."),

    /**
     * Spread allowed only when stock is open.
     */
    E_SPREAD_ALLOWED_IF_STOCK_OPEN((short) 16609, "Spread allowed only when stock is open."),

    /**
     * Both legs should have same quantity.
     */
    E_QTY_SHOULD_BE_SAME((short) 16610, "Both legs should have same quantity."),

    /**
     * Modified order qty freeze not allowed.
     */
    E_ORD_MOD_QTY_FRZ_NOT_ALLOWED((short) 16611, "Modified order qty freeze not allowed."),

    /**
     * The trade record has been modified.
     */
    E_TRADE_REC_MODIFIED((short) 16612, "The trade record has been modified."),

    /**
     * Order cannot be modified.
     */
    E_TM_ORDER_CANT_BE_MODIFIED((short) 16615, "Order cannot be modified."),

    /**
     * Order cannot be cancelled.
     */
    E_TM_ORDER_CANT_BE_CANCELLED((short) 16616, "Order cannot be cancelled."),

    /**
     * Trade cannot be manipulated.
     */
    E_TM_TRADE_CANT_BE_MANIPULATED((short) 16617, "Trade cannot be manipulated."),

    /**
     * PCM cannot ex_pl for himself.
     */
    E_PCM_CANT_EX_PL_FOR_HIMSELF((short) 16619, "PCM cannot ex_pl for himself."),

    /**
     * Ex/Pl by clearing member for TM not allowed.
     */
    E_CLEARING_MEMBER_CANT_EXPL((short) 16620, "Ex/Pl by clearing member for TM not allowed."),

    /**
     * Clearing member cannot change the Ex/Pl requests placed by Trading Member.
     */
    E_CANT_MANIPULATE_EXPL_OF_TM((short) 16621, "Clearing member cannot change the Ex/Pl requests placed by Trading Member."),

    /**
     * Clearing member is suspended.
     */
    E_CM_OF_TM_SUSPENDED((short) 16625, "Clearing member is suspended."),

    /**
     * Expiry date not in ascending order.
     */
    E_EXPDATE_NOT_IN_ASCENDING_ORD((short) 16626, "Expiry date not in ascending order."),

    /**
     * Invalid contract combination.
     */
    E_INVALID_CONTRACT_COMB((short) 16627, "Invalid contract combination."),

    /**
     * Branch manager cannot cancel corporate manager's order.
     */
    E_BM_CANNOT_CANCEL_CM_ORDERS((short) 16628, "Branch manager cannot cancel corporate manager's order."),

    /**
     * Branch manager cannot cancel other branch manager's order.
     */
    E_BM_CANNOT_CANCEL_BM_ORDERS((short) 16629, "Branch manager cannot cancel other branch manager's order."),

    /**
     * Corporate manager cannot cancel other corporate manager's order.
     */
    E_CM_CANNOT_CANCEL_CM_ORDERS((short) 16630, "Corporate manager cannot cancel other corporate manager's order."),

    /**
     * Spread not allowed for different underlying.
     */
    E_SPREAD_IN_DIFFERENT_UNDERLYING((short) 16631, "Spread not allowed for different underlying."),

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
     * Cannot approve. Bhav Copy generated.
     */
    E_CANT_APPR_BHAV_COPY_GENERATED((short) 16645, "Cannot approve. Bhav Copy generated."),

    /**
     * Cannot modify.
     */
    E_COLLATERAL_LMT_CHK((short) 16646, "Cannot modify."),

    /**
     * No address in the database.
     */
    E_ADDRESS_NOT_FOUND((short) 16656, "No address in the database."),

    /**
     * Contract is opening. Please wait for the contract to open.
     */
    E_STK_IN_POPEN((short) 16662, "Contract is opening. Please wait for the contract to open."),

    /**
     * Invalid NNF field.
     */
    E_INVALID_NNF_FIELD((short) 16666, "Invalid NNF field."),

    /**
     * GTC GTD Orders not allowed.
     */
    E_GTCGTD_NOT_ALLOWED((short) 16667, "GTC GTD Orders not allowed."),

    /**
     * This error code will be returned if Close out order rejected by the system.
     */
    CLOSEOUT_ORDER_REJECT((short) 16686, "This error code will be returned if Close out order rejected by the system."),

    /**
     * This error code will be returned if the close out order entered is going into freeze. (Since Freeze is not allowed for close out orders)
     */
    CLOSEOUT_FRZ_REJECT((short) 16687, "This error code will be returned if the close out order entered is going into freeze. (Since Freeze is not allowed for close out orders)"),

    /**
     * This error code will be returned if the close out order is not allowed in the system.
     */
    CLOSEOUT_NOT_ALLOWED((short) 16688, "This error code will be returned if the close out order is not allowed in the system."),

    /**
     * This error code will be returned when a Trade MOD request is placed by a broker in Close-out.
     */
    CLOSEOUT_TRDMOD_REJECT((short) 16690, "This error code will be returned when a Trade MOD request is placed by a broker in Close-out."),

    /**
     * Cancelled by the System
     */
    PARTIAL_ORDER_REJECT((short) 16706, "Cancelled by the System"),

    /**
     * System Error. Orders not completely cancelled by the system. Please request Quick CXL again
     */
    PARTIAL_QUICK_ORDER_CXL_REJ((short) 16708, "System Error. Orders not completely cancelled by the system. Please request Quick CXL again"),

    /**
     * Spread order price difference is out of range.
     */
    E_PRICE_DIFF_OUT_OF_RANGE((short) 16713, "Spread order price difference is out of range."),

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
     * The account is debarred from trading.
     */
    E_ACCOUNT_DEBARRED((short) 16807, "The account is debarred from trading."),

    /**
     * MBA inquiry is not allowed for this contract
     */
    E_MBA_INQ_NOT_ALLOWED((short) 17036, "MBA inquiry is not allowed for this contract"),

    /**
     * insufficient record for MBA inquiry
     */
    E_MBA_INSUFF_RECORD((short) 17037, "insufficient record for MBA inquiry"),

    /**
     * Order is outstanding.
     */
    E_OUTSTANDING_ORDER_PRESENT((short) 17038, "Order is outstanding."),

    /**
     * Pro Cli Modification not allowed for the Order.
     */
    E_PRO_CLI_MOD_NOT_ALLOWED((short) 17039, "Pro Cli Modification not allowed for the Order."),

    /**
     * Order Quantity Exceeds Quantity Value Limit for User.
     */
    E_ORD_QTY_EXCEEDS_QTY_VAL_LIM((short) 17045, "Order Quantity Exceeds Quantity Value Limit for User."),

    /**
     * Trade Modification Not Allowed for User Type.
     */
    E_USER_TYPE_TRD_MOD_DISABLED((short) 17046, "Trade Modification Not Allowed for User Type."),

    /**
     * Trade Modification not Allowed for Broker.
     */
    E_TM_TRADE_MOD_NOT_ALLOWED((short) 17047, "Trade Modification not Allowed for Broker."),

    /**
     * Trade Modification Not Allowed for User.
     */
    E_USER_TRD_MOD_DISABLED((short) 17048, "Trade Modification Not Allowed for User."),

    /**
     * The Price is out of the current execution range
     */
    E_TRD_PRICE_OUT_OF_STOCK_TPP((short) 17070, "The Price is out of the current execution range"),

    /**
     * The order could have resulted in self trade
     */
    E_ORDER_CANCELLED_FOR_SELF_TRADE((short) 17071, "The order could have resulted in self trade"),

    /**
     * The packet has invalid data
     */
    E_INVALID_PACKET((short) 17101, "The packet has invalid data"),

    /**
     * Heart Beat not received
     */
    E_HEARBEAT_NOT_RECEIVED((short) 17102, "Heart Beat not received"),

    /**
     * One user login allowed per box for direct connection
     */
    E_SINGLE_USER_LOGIN_ALLOWED((short) 17103, "One user login allowed per box for direct connection"),

    /**
     * Invalid box id
     */
    E_INVALID_BOX_ID((short) 17104, "Invalid box id"),

    /**
     * Sequence number mismatch
     */
    E_SEQ_NO_MISMATCH((short) 17105, "Sequence number mismatch"),

    /**
     * Box Rate has been exceeded by the Member
     */
    E_BOX_RATE_EXCEEDED((short) 17106, "Box Rate has been exceeded by the Member"),

    /**
     * Login from invalid IP
     */
    E_INVALID_BOX_IP_COMBINATION((short) 16403, "Login from invalid IP"),

    /**
     * Invalid Algo Id
     */
    ERR_INVALID_ALGO_ID((short) 17179, "Invalid Algo Id"),

    /**
     * Order Rejected as user has no trading rights
     */
    ERR_USER_HAVING_NULL_RIGHTS((short) 17184, "Order Rejected as user has no trading rights"),

    /**
     * Checksum verification failed at Gateway Router
     */
    ERR_CHECKSUM_FAILED_GR((short) 19028, "Checksum verification failed at Gateway Router"),

    /**
     * Multiple GR_QUERY request received
     */
    ERR_MULTIPLE_GR_QUERY_RCV((short) 19029, "Multiple GR_QUERY request received"),

    /**
     * Encryption Flag Mismatch
     */
    ERR_ENCRYPTION_FLAG_MISMATCH((short) 19030, "Encryption Flag Mismatch"),

    /**
     * MD5 Checksum Failed
     */
    ERR_MD_5_CHECKSUM_FAILURE((short) 19031, "MD5 Checksum Failed"),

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
            case 293 -> Optional.of(INVALID_INSTRUMENT_TYPE);
            case 509 -> Optional.of(ORDER_NUMBER_INVALID);
            case 8049 -> Optional.of(ORD_CXL_INITIATOR_AUC_NOT_ALLOWED);
            case 8485 -> Optional.of(AUCTION_NUMBER_INVALID);
            case 16000 -> Optional.of(MARKET_CLOSED);
            case 16001 -> Optional.of(E_INVALID_USER);
            case 16003 -> Optional.of(ERROR_BAD_TRANS_CODE);
            case 16004 -> Optional.of(E_USER_ALREADY_SIGNED_ON);
            case 16005 -> Optional.of(E_INVALID_SIGNOFF);
            case 16006 -> Optional.of(E_INVALID_SIGNON);
            case 16007 -> Optional.of(E_SIGNON_NOT_POSSIBLE);
            case 16011 -> Optional.of(E_DUPLICATE_REPORT_REQUEST);
            case 16012 -> Optional.of(ERR_INVALID_SYMBOL);
            case 16014 -> Optional.of(E_NOT_YOUR_ORDER);
            case 16015 -> Optional.of(E_NOT_YOUR_FILL);
            case 16016 -> Optional.of(E_INVALID_FILL_NUMBER);
            case 16019 -> Optional.of(E_STOCK_NOT_FOUND);
            case 16035 -> Optional.of(SECURITY_NOT_AVAILABLE);
            case 16041 -> Optional.of(BROKER_NOT_FOUND);
            case 16042 -> Optional.of(USER_NOT_FOUND);
            case 16043 -> Optional.of(DUPLICATE_RECORD);
            case 16044 -> Optional.of(E_ORDER_MODIFIED);
            case 16049 -> Optional.of(STOCK_SUSPENDED);
            case 16052 -> Optional.of(ERR_FUNCTION_NOT_AVAILABLE);
            case 16053 -> Optional.of(E_CHANGE_PASSWORD);
            case 16054 -> Optional.of(ERR_INVALID_BRANCH);
            case 16056 -> Optional.of(OE_PROGRAM_ERROR);
            case 16086 -> Optional.of(E_DUP_TRD_CXL_REQUEST);
            case 16098 -> Optional.of(ERR_INVALID_BUYER_USER_ID);
            case 16099 -> Optional.of(ERR_INVALID_SELLER_USER_ID);
            case 16100 -> Optional.of(E_INVALID_VERSION);
            case 16104 -> Optional.of(OE_SYSTEM_ERROR);
            case 16134 -> Optional.of(ERR_USER_DISABLED);
            case 16148 -> Optional.of(ERR_INVALID_USER_ID);
            case 16154 -> Optional.of(ERR_INVALID_TRADER_ID);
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
            case 16247 -> Optional.of(ERROR_INVALID_PRICE);
            case 16251 -> Optional.of(OE_DIFF_TRD_MOD_VOL);
            case 16273 -> Optional.of(RECORD_NOT_FOUND);
            case 16278 -> Optional.of(OE_MARKETS_CLOSED);
            case 16279 -> Optional.of(OE_SECURITY_NOT_ADMITTED);
            case 16280 -> Optional.of(OE_SECURITY_MATURED);
            case 16281 -> Optional.of(OE_SECURITY_EXPELLED);
            case 16282 -> Optional.of(OE_ISSUED_CAP_EXCEEDS);
            case 16283 -> Optional.of(OE_PRICE_NOT_MULT);
            case 16284 -> Optional.of(OE_PRICE_EXCEEDS_DAY_MIN_MAX);
            case 16285 -> Optional.of(OE_IS_NOT_ACTIVE);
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
            case 16529 -> Optional.of(E_NOT_VALID_FO_CONTRACT);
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
            case 16561 -> Optional.of(E_NT_ORDERS_NOT_ALLOWED);
            case 16562 -> Optional.of(E_NT_TRADE_NOT_ALLOWED);
            case 16566 -> Optional.of(E_INCONSISTENT_BROKER_BRANCH);
            case 16570 -> Optional.of(M_POST_CLOSE_START);
            case 16571 -> Optional.of(M_POST_CLOSE_ENDED);
            case 16572 -> Optional.of(M_POST_CLOSE_TRADES);
            case 16573 -> Optional.of(E_INVALID_MSG_LENGTH);
            case 16574 -> Optional.of(E_INVALID_OPEN_CLOSE_TYPE);
            case 16576 -> Optional.of(E_NNF_INQ_REQ_EXCEEDED);
            case 16577 -> Optional.of(E_PARTICIPANT_AND_VOLUME_CHANGED);
            case 16578 -> Optional.of(E_INVALID_COVER_UNCOVER_TYPE);
            case 16579 -> Optional.of(E_ILLEGAL_CM_ID);
            case 16580 -> Optional.of(E_ILLEGAL_PARTICIPANT);
            case 16581 -> Optional.of(E_INVALID_FILL_PRICE);
            case 16583 -> Optional.of(E_PRO_NO_PARTICIPANT);
            case 16585 -> Optional.of(E_INVALID_ACCOUNT_NO);
            case 16586 -> Optional.of(E_ALLOW_NO_PARTICIPANT_ORDER);
            case 16589 -> Optional.of(M_DELETE_ALL_ORDERS);
            case 16594 -> Optional.of(TRADE_QTY_NOT_MOD_AFTER_GIVEUP);
            case 16596 -> Optional.of(E_TMID_CANT_EXERCISE_FOR_PTCPNT);
            case 16597 -> Optional.of(E_CUM_UR_ORD_VAL_LIMIT_EXCEEDED);
            case 16598 -> Optional.of(E_BRANCH_ORD_VAL_LIMIT_EXCEEDED);
            case 16601 -> Optional.of(ORDER_REJECTED_WITH_SYSTEM_ERROR);
            case 16602 -> Optional.of(E_DEALER_VALUE_LIMIT_EXCEEDS);
            case 16604 -> Optional.of(E_PARTICIPANT_NOT_FOUND);
            case 16605 -> Optional.of(E_EITHER_LEG_FAILED);
            case 16606 -> Optional.of(E_QTY_GREATER_THAN_FREEZE_QTY);
            case 16607 -> Optional.of(E_SPREAD_NOT_ALLOWED);
            case 16608 -> Optional.of(E_SPREAD_ALLOWED_ONLY_IN_OPEN);
            case 16609 -> Optional.of(E_SPREAD_ALLOWED_IF_STOCK_OPEN);
            case 16610 -> Optional.of(E_QTY_SHOULD_BE_SAME);
            case 16611 -> Optional.of(E_ORD_MOD_QTY_FRZ_NOT_ALLOWED);
            case 16612 -> Optional.of(E_TRADE_REC_MODIFIED);
            case 16615 -> Optional.of(E_TM_ORDER_CANT_BE_MODIFIED);
            case 16616 -> Optional.of(E_TM_ORDER_CANT_BE_CANCELLED);
            case 16617 -> Optional.of(E_TM_TRADE_CANT_BE_MANIPULATED);
            case 16619 -> Optional.of(E_PCM_CANT_EX_PL_FOR_HIMSELF);
            case 16620 -> Optional.of(E_CLEARING_MEMBER_CANT_EXPL);
            case 16621 -> Optional.of(E_CANT_MANIPULATE_EXPL_OF_TM);
            case 16625 -> Optional.of(E_CM_OF_TM_SUSPENDED);
            case 16626 -> Optional.of(E_EXPDATE_NOT_IN_ASCENDING_ORD);
            case 16627 -> Optional.of(E_INVALID_CONTRACT_COMB);
            case 16628 -> Optional.of(E_BM_CANNOT_CANCEL_CM_ORDERS);
            case 16629 -> Optional.of(E_BM_CANNOT_CANCEL_BM_ORDERS);
            case 16630 -> Optional.of(E_CM_CANNOT_CANCEL_CM_ORDERS);
            case 16631 -> Optional.of(E_SPREAD_IN_DIFFERENT_UNDERLYING);
            case 16632 -> Optional.of(E_INVALID_CLI_AC);
            case 16636 -> Optional.of(E_BR_ORD_LIMIT_FUT_BUY_EXCEEDED);
            case 16637 -> Optional.of(E_BR_ORD_LIMIT_FUT_SELL_EXCEEDED);
            case 16638 -> Optional.of(E_BR_ORD_LIMIT_OPT_BUY_EXCEEDED);
            case 16639 -> Optional.of(E_BR_ORD_LIMIT_OPT_SELL_EXCEEDED);
            case 16640 -> Optional.of(E_UR_ORD_LIMIT_FUT_BUY_EXCEEDED);
            case 16641 -> Optional.of(E_UR_ORD_LIMIT_FUT_SELL_EXCEEDED);
            case 16642 -> Optional.of(E_UR_ORD_LIMIT_OPT_BUY_EXCEEDED);
            case 16643 -> Optional.of(E_UR_ORD_LIMIT_OPT_SELL_EXCEEDED);
            case 16645 -> Optional.of(E_CANT_APPR_BHAV_COPY_GENERATED);
            case 16646 -> Optional.of(E_COLLATERAL_LMT_CHK);
            case 16656 -> Optional.of(E_ADDRESS_NOT_FOUND);
            case 16662 -> Optional.of(E_STK_IN_POPEN);
            case 16666 -> Optional.of(E_INVALID_NNF_FIELD);
            case 16667 -> Optional.of(E_GTCGTD_NOT_ALLOWED);
            case 16686 -> Optional.of(CLOSEOUT_ORDER_REJECT);
            case 16687 -> Optional.of(CLOSEOUT_FRZ_REJECT);
            case 16688 -> Optional.of(CLOSEOUT_NOT_ALLOWED);
            case 16690 -> Optional.of(CLOSEOUT_TRDMOD_REJECT);
            case 16706 -> Optional.of(PARTIAL_ORDER_REJECT);
            case 16708 -> Optional.of(PARTIAL_QUICK_ORDER_CXL_REJ);
            case 16713 -> Optional.of(E_PRICE_DIFF_OUT_OF_RANGE);
            case 16732 -> Optional.of(ERROR_ALGO_MKT_NOT_ALLOWED);
            case 16733 -> Optional.of(ERROR_INVALID_NNFID_REJECTION);
            case 16793 -> Optional.of(E_VC_ORDER_REJECTED);
            case 16794 -> Optional.of(E_SSD_ORDER_REJECTED);
            case 16795 -> Optional.of(E_ORDER_CANCELLED_FOR_VC);
            case 16796 -> Optional.of(E_ORDER_CANCELLED_FOR_SSD);
            case 16807 -> Optional.of(E_ACCOUNT_DEBARRED);
            case 17036 -> Optional.of(E_MBA_INQ_NOT_ALLOWED);
            case 17037 -> Optional.of(E_MBA_INSUFF_RECORD);
            case 17038 -> Optional.of(E_OUTSTANDING_ORDER_PRESENT);
            case 17039 -> Optional.of(E_PRO_CLI_MOD_NOT_ALLOWED);
            case 17045 -> Optional.of(E_ORD_QTY_EXCEEDS_QTY_VAL_LIM);
            case 17046 -> Optional.of(E_USER_TYPE_TRD_MOD_DISABLED);
            case 17047 -> Optional.of(E_TM_TRADE_MOD_NOT_ALLOWED);
            case 17048 -> Optional.of(E_USER_TRD_MOD_DISABLED);
            case 17070 -> Optional.of(E_TRD_PRICE_OUT_OF_STOCK_TPP);
            case 17071 -> Optional.of(E_ORDER_CANCELLED_FOR_SELF_TRADE);
            case 17101 -> Optional.of(E_INVALID_PACKET);
            case 17102 -> Optional.of(E_HEARBEAT_NOT_RECEIVED);
            case 17103 -> Optional.of(E_SINGLE_USER_LOGIN_ALLOWED);
            case 17104 -> Optional.of(E_INVALID_BOX_ID);
            case 17105 -> Optional.of(E_SEQ_NO_MISMATCH);
            case 17106 -> Optional.of(E_BOX_RATE_EXCEEDED);
            case 16403 -> Optional.of(E_INVALID_BOX_IP_COMBINATION);
            case 17179 -> Optional.of(ERR_INVALID_ALGO_ID);
            case 17184 -> Optional.of(ERR_USER_HAVING_NULL_RIGHTS);
            case 19028 -> Optional.of(ERR_CHECKSUM_FAILED_GR);
            case 19029 -> Optional.of(ERR_MULTIPLE_GR_QUERY_RCV);
            case 19030 -> Optional.of(ERR_ENCRYPTION_FLAG_MISMATCH);
            case 19031 -> Optional.of(ERR_MD_5_CHECKSUM_FAILURE);
            case 0 -> Optional.of(NO_ERROR);
            default -> Optional.empty();
        };
    }
}
