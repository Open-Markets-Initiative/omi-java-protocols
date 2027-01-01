package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

import java.util.Optional;

/**
 * Error code of the record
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
     * Invalid Box/User sign-on. Please try again.
     */
    E_INVALID_SIGNON((short) 16006, "Invalid Box/User sign-on. Please try again."),

    /**
     * Signing onto the trading system is restricted. Please try later on.
     */
    E_SIGNON_NOT_POSSIBLE((short) 16007, "Signing onto the trading system is restricted. Please try later on."),

    /**
     * Invalid Symbol.
     */
    ERR_INVALID_SYMBOL((short) 16012, "Invalid Symbol."),

    /**
     * Invalid order number
     */
    ERR_INVALID_ORDER_NUMBER((short) 16013, "Invalid order number"),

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
     * Order price is outside the revised nge price range
     */
    E_ORDER_PRICE_OUT_OF_REVISED_PRICE_RA((short) 16020, "Order price is outside the revised nge price range"),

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
     * Function Not Available When Preopen trade cancel request is rejected
     */
    ERR_FUNCTION_NOT_AVAILABLE((short) 16052, "Function Not Available When Preopen trade cancel request is rejected"),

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
     * The system could not complete your transaction - Admin notified.
     */
    OE_SYSTEM_ERROR((short) 16104, "The system could not complete your transaction - Admin notified."),

    /**
     * This Dealer is disabled. Please call the Exchange
     */
    ERR_USER_DISABLED((short) 16134, "This Dealer is disabled. Please call the Exchange"),

    /**
     * Security is not eligible to trade in Preopen.
     */
    OE_INVALID_STOCK_STATUS((short) 16145, "Security is not eligible to trade in Preopen."),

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
     * GTC or GTD orders are not allowed during Post Close.
     */
    E_GTC_GTD_ORD_NOT_ALLOWED_PCLOSE((short) 16229, "GTC or GTD orders are not allowed during Post Close."),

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
     * “Invalid Price”
     */
    ERROR_INVALID_PRICE((short) 16247, "\u201CInvalid Price\u201D"),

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
     * The contract has not yet been admitted for trading.
     */
    OE_SECURITY_NOT_ADMITTED((short) 16279, "The contract has not yet been admitted for trading."),

    /**
     * The contract has matured.
     */
    OE_SECURITY_MATURED((short) 16280, "The contract has matured."),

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
     * The order price is out of the day’s price range.
     */
    OE_PRICE_EXCEEDS_DAY_MIN_MAX((short) 16284, "The order price is out of the day\u2019s price range."),

    /**
     * The broker is not active.
     */
    OE_IS_NOT_ACTIVE((short) 16285, "The broker is not active."),

    /**
     * The system is in a wrong state to make the requested change.
     */
    E_SYSTEM_WRONG_STATE((short) 16300, "The system is in a wrong state to make the requested change."),

    /**
     * The auction is pending.
     */
    OE_AUCTION_PENDING((short) 16303, "The auction is pending."),

    /**
     * The order has been cancelled due to quantity freeze.
     */
    OE_QTY_FREEZE_CAN((short) 16307, "The order has been cancelled due to quantity freeze."),

    /**
     * The order has been cancelled due to price freeze.
     */
    OE_PRICE_FREEZE_CAN((short) 16308, "The order has been cancelled due to price freeze."),

    /**
     * The Solicitor period for the Auction is over.
     */
    OE_SOL_PERIOD_OVER((short) 16311, "The Solicitor period for the Auction is over."),

    /**
     * The Competitor period for the Auction is over.
     */
    OE_COMP_PERIOD_OVER((short) 16312, "The Competitor period for the Auction is over."),

    /**
     * The auction period will cross market close time.
     */
    OE_AUC_PERIOD_GREATER((short) 16313, "The auction period will cross market close time."),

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
     * MF quantity is greater than disclosed quantity.
     */
    OE_MF_GREATER_DISC((short) 16321, "MF quantity is greater than disclosed quantity."),

    /**
     * MF quantity is not a multiple of regular lot.
     */
    OE_MF_NOT_MULT((short) 16322, "MF quantity is not a multiple of regular lot."),

    /**
     * MF quantity is greater than Original quantity.
     */
    OE_MF_GREATER_ORIGINAL((short) 16323, "MF quantity is greater than Original quantity."),

    /**
     * Disclosed quantity is greater than original quantity.
     */
    OE_DISC_GREATER_ORIGINAL((short) 16324, "Disclosed quantity is greater than original quantity."),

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
     * Trading member not permitted in the market.
     */
    OE_BROKER_NOT_PERMITTED((short) 16329, "Trading member not permitted in the market."),

    /**
     * Security is suspended.
     */
    OE_IS_SUSPENDED((short) 16330, "Security is suspended."),

    /**
     * Branch order value limit has been exceeded.
     */
    OE_BRANCH_LI_MIT_EXCEEDED((short) 16333, "Branch order value limit has been exceeded."),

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
     * Order entry not allowed for the user as it is of inquiry type.
     */
    OE_INQ_NOT_ALLOWED((short) 16372, "Order entry not allowed for the user as it is of inquiry type."),

    /**
     * Contract not allowed to trader in.
     */
    OE_SECURITY_INELIGIBLE((short) 16387, "Contract not allowed to trader in."),

    /**
     * “Order Cancelled By System” When Preopen unmatched orders are cancelled by the system after preopen session ends. When normal market unmatched orders are cancelled by the system if order collection phase is planned after circuit hit. When IOC unmatched orders are cancelled by the system.
     */
    E_FOK_ORDER_CANCELLED((short) 16388, "\u201COrder Cancelled By System\u201D When Preopen unmatched orders are cancelled by the system after preopen session ends. When normal market unmatched orders are cancelled by the system if order collection phase is planned after circuit hit. When IOC unmatched orders are cancelled by the system."),

    /**
     * Turnover limit not provided. Please contact Exchange.
     */
    TURNOVER_LIMIT_NOT_PROVIDED((short) 16392, "Turnover limit not provided. Please contact Exchange."),

    /**
     * Cannot modify Auction orders
     */
    ERR_CANNOT_MOD_AUC_ORDER((short) 16397, "Cannot modify Auction orders"),

    /**
     * DQ is less than minimum quantity allowed.
     */
    OE_MAX_DQ_ALLOWED((short) 16400, "DQ is less than minimum quantity allowed."),

    /**
     * Order has been cancelled due to freeze admin suspension.
     */
    OE_ADMIN_SUSP_CAN((short) 16404, "Order has been cancelled due to freeze admin suspension."),

    /**
     * BUY – SELL type entered is invalid.
     */
    E_INVALID_BUY_SELL_TYPE((short) 16405, "BUY \u2013 SELL type entered is invalid."),

    /**
     * BOOK type entered is invalid.
     */
    E_INVALID_BOOK_TYPE((short) 16406, "BOOK type entered is invalid."),

    /**
     * trigger_price entered has invalid characters.
     */
    E_INVALID_TRIGGER_PRICE((short) 16408, "trigger_price entered has invalid characters."),

    /**
     * Pro/Client should be either 1 (client) or 2 (broker).
     */
    E_INVALID_PRO_CLIENT((short) 16414, "Pro/Client should be either 1 (client) or 2 (broker)."),

    /**
     * Invalid combination of book type and instructions (order_type).
     */
    E_INVALID_INSTRUCTIONS((short) 16415, "Invalid combination of book type and instructions (order_type)."),

    /**
     * Invalid Order Parameters.
     */
    E_INVALID_ORDER_PARAMETERS((short) 16416, "Invalid Order Parameters."),

    /**
     * Number of NNF requests exceeded.
     */
    E_NNF_REQ_EXCEEDED((short) 16418, "Number of NNF requests exceeded."),

    /**
     * This error code will be returned for invalid data in the order packet.
     */
    INVALID_ORDER((short) 16419, "This error code will be returned for invalid data in the order packet."),

    /**
     * Box Rate has been exceeded by the Member at Millisecond level
     */
    ERR_BOX_RATE_EXCEEDED_AT_MILLISECOND_LEVEL((short) 16420, "Box Rate has been exceeded by the Member at Millisecond level"),

    /**
     * GTD is greater than Maturity date.
     */
    E_GTD_GT_MATURITY((short) 16440, "GTD is greater than Maturity date."),

    /**
     * DQ Orders are not allowed in preopen.
     */
    DQ_NOT_ALLOWED_IN_PREOPEN((short) 16441, "DQ Orders are not allowed in preopen."),

    /**
     * ST orders are not allowed in preopen.
     */
    ST_ORD_NOT_ALLOWED_POPEN((short) 16442, "ST orders are not allowed in preopen."),

    /**
     * Order value exceeds the order limit value.
     */
    E_ORD_LIM_EXCEEDS_ORD_VAL_LIM((short) 16443, "Order value exceeds the order limit value."),

    /**
     * User Order value limit exceeded.
     */
    ERR_USR_ORD_VALUE_LIMIT_EXCEEDED((short) 16444, "User Order value limit exceeded."),

    /**
     * Stop Loss (SL) orders are not allowed.
     */
    SL_NOT_ALLOWED((short) 16445, "Stop Loss (SL) orders are not allowed."),

    /**
     * Market If Touched (MIT) orders are not allowed.
     */
    MIT_NOT_ALLOWED((short) 16446, "Market If Touched (MIT) orders are not allowed."),

    /**
     * Order entry not allowed in Pre-open.
     */
    E_ORD_NOT_ALLOWED_IN_PREOPEN((short) 16447, "Order entry not allowed in Pre-open."),

    /**
     * Difference between limit price and trigger price is beyond permissible range
     */
    ERROR_SL_LMT_RSNBLTY_CHECK((short) 16448, "Difference between limit price and trigger price is beyond permissible range"),

    /**
     * Not modifiable.
     */
    E_NOT_MODIFIABLE((short) 16514, "Not modifiable."),

    /**
     * Clearing member, trading member link not found.
     */
    E_TM_CM_DOES_NOT_EXIST((short) 16518, "Clearing member, trading member link not found."),

    /**
     * Not a clearing member.
     */
    E_NOT_CLG_MEM((short) 16521, "Not a clearing member."),

    /**
     * The user in not a corporate manager.
     */
    E_USER_NOT_CORP_MGR((short) 16523, "The user in not a corporate manager."),

    /**
     * Clearing member participant link not found.
     */
    E_PM_CM_INVALID((short) 16532, "Clearing member participant link not found."),

    /**
     * Enter either Trading Member or participant.
     */
    E_CORP_MGR_VU_MOD((short) 16533, "Enter either Trading Member or participant."),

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
     * Trading member not permitted in futures.
     */
    E_BROKER_NOT_PERMITTED_IN_FUT((short) 16554, "Trading member not permitted in futures."),

    /**
     * Trading member not permitted in options.
     */
    E_BROKER_NOT_PERMITTED_IN_OPT((short) 16555, "Trading member not permitted in options."),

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
     * Negotiated orders not allowed.
     */
    E_NT_ORDERS_NOT_ALLOWED((short) 16561, "Negotiated orders not allowed."),

    /**
     * Negotiated trade not allowed.
     */
    E_NT_TRADE_NOT_ALLOWED((short) 16562, "Negotiated trade not allowed."),

    /**
     * User does not belong to broker or branch.
     */
    E_INCONSISTENT_BROKER_BRANCH((short) 16566, "User does not belong to broker or branch."),

    /**
     * The market is in post-close.
     */
    M_POST_CLOSE_START((short) 16570, "The market is in post-close."),

    /**
     * The closing session has ended.
     */
    M_POST_CLOSE_ENDED((short) 16571, "The closing session has ended."),

    /**
     * Closing session trades have been generated.
     */
    M_POST_CLOSE_TRADES((short) 16572, "Closing session trades have been generated."),

    /**
     * Message length is invalid.
     */
    E_INVALID_MSG_LENGTH((short) 16573, "Message length is invalid."),

    /**
     * Open - Close type entered is invalid.
     */
    E_INVALID_OPEN_CLOSE_TYPE((short) 16574, "Open - Close type entered is invalid."),

    /**
     * No. of NNF inquiry requests exceeded.
     */
    E_NNF_INQ_REQ_EXCEEDED((short) 16576, "No. of NNF inquiry requests exceeded."),

    /**
     * Both participant and volume changed.
     */
    E_PARTICIPANT_AND_VOLUME_CHANGED((short) 16577, "Both participant and volume changed."),

    /**
     * Cover - Uncover type entered is invalid.
     */
    E_INVALID_COVER_UNCOVER_TYPE((short) 16578, "Cover - Uncover type entered is invalid."),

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
     * Participant order entry not allowed.
     */
    E_ALLOW_NO_PARTICIPANT_ORDER((short) 16586, "Participant order entry not allowed."),

    /**
     * All continuous session orders are being deleted now.
     */
    M_DELETE_ALL_ORDERS((short) 16589, "All continuous session orders are being deleted now."),

    /**
     * Branch limit should be d greater than sum of user limits.
     */
    E_CUM_UR_ORD_VAL_LIMIT_EXCEEDE((short) 16597, "Branch limit should be d greater than sum of user limits."),

    /**
     * Branch limit should be greater than used limit.
     */
    E_BRANCH_ORD_VAL_LIMIT_EXCEEDED((short) 16598, "Branch limit should be greater than used limit."),

    /**
     * The order value has exceeded maximum permissible limit.
     */
    ERR_ORD_VAL_EXCEEDED((short) 16600, "The order value has exceeded maximum permissible limit."),

    /**
     * Request Rejected by the exchange
     */
    ERR_PREOPEN_ORDER_REJECT((short) 16601, "Request Rejected by the exchange"),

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
     * Spread allowed only when stock is open.
     */
    E_SPREAD_ALLOWED_IF_STOCK_OPEN((short) 16609, "Spread allowed only when stock is open."),

    /**
     * Both legs should have same quantity.
     */
    E_QTY_SHOULD_BE_SAME((short) 16610, "Both legs should have same quantity."),

    /**
     * Modified order quantity freeze not allowed.
     */
    E_ORD_MOD_QTY_FRZ_NOT_ALLOWED((short) 16611, "Modified order quantity freeze not allowed."),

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
     * Branch manager cannot cancel corporate manager’s order.
     */
    E_BM_CANNOT_CANCEL_CM_ORDERS((short) 16628, "Branch manager cannot cancel corporate manager\u2019s order."),

    /**
     * Branch manager cannot cancel other branch manager’s order.
     */
    E_BM_CANNOT_CANCEL_BM_ORDERS((short) 16629, "Branch manager cannot cancel other branch manager\u2019s order."),

    /**
     * Corporate manager cannot cancel other corporate manager’s order.
     */
    E_CM_CANNOT_CANCEL_CM_ORDERS((short) 16630, "Corporate manager cannot cancel other corporate manager\u2019s order."),

    /**
     * Spread not allowed for different underlying.
     */
    E_SPREAD_IN_DIFFERENT_UNDERLYING((short) 16631, "Spread not allowed for different underlying."),

    /**
     * Cli A/c number cannot be modified as trading member ID.
     */
    E_INVALID_CLI_AC((short) 16632, "Cli A/c number cannot be modified as trading member ID."),

    /**
     * Futures buy branch order value limit has been exceeded.
     */
    E_BR_ORD_LIMIT_FUT_BUY_EXCEEDED((short) 16636, "Futures buy branch order value limit has been exceeded."),

    /**
     * Futures sell branch order value limit has been exceeded.
     */
    E_BR_ORD_LIMIT_FUT_SELL_EXCEEDED((short) 16637, "Futures sell branch order value limit has been exceeded."),

    /**
     * Options buy branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_OPT_BUY_EXCEEDED((short) 16638, "Options buy branch Order Value Limit has been exceeded."),

    /**
     * Options sell branch order value limit has been exceeded.
     */
    E_BR_ORD_LIMIT_OPT_SELL_EXCEEDED((short) 16639, "Options sell branch order value limit has been exceeded."),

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
     * Cannot approve. Bhavcopy generated.
     */
    E_CANT_APPR_BHAV_COPY_GENERATED((short) 16645, "Cannot approve. Bhavcopy generated."),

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
     * GTC GTD orders not allowed.
     */
    E_GTCGTD_NOT_ALLOWED((short) 16667, "GTC GTD orders not allowed."),

    /**
     * User has already signed off.
     */
    ERR_USER_ALREADY_SIGNED_OFF((short) 16683, "User has already signed off."),

    /**
     * User has no authority to request for change of mentioned User in actual packet.
     */
    ERR_NO_PRIVILEGE((short) 16684, "User has no authority to request for change of mentioned User in actual packet."),

    /**
     * This error code will be returned if Close out order rejected by the system.
     */
    CLOSEOUT_ORDER_REJECT((short) 16686, "This error code will be returned if Close out order rejected by the system."),

    /**
     * This error code will be returned if the close out order entered is going into freeze. (Since freeze is not allowed for close out orders)
     */
    CLOSEOUT_FRZ_REJECT((short) 16687, "This error code will be returned if the close out order entered is going into freeze. (Since freeze is not allowed for close out orders)"),

    /**
     * This error code will be returned if the close out order is not allowed in the system.
     */
    CLOSEOUT_NOT_ALLOWED((short) 16688, "This error code will be returned if the close out order is not allowed in the system."),

    /**
     * This error code will be returned when a Trade MOD request is placed by a broker in Close-out.
     */
    CLOSEOUT_TRDMOD_REJECT((short) 16690, "This error code will be returned when a Trade MOD request is placed by a broker in Close-out."),

    /**
     * Cancelled by the system.
     */
    PARTIAL_ORDER_REJECT((short) 16706, "Cancelled by the system."),

    /**
     * System Error. Orders not completely cancelled by the system. Please request quick CXL again.
     */
    PARTIAL_QUICK_ORDER_CXL_REJ((short) 16708, "System Error. Orders not completely cancelled by the system. Please request quick CXL again."),

    /**
     * Spread order entered has invalid combination
     */
    ERROR_INVALID_SPRD_COMBINATION((short) 16711, "Spread order entered has invalid combination"),

    /**
     * Price difference is beyond operating range.
     */
    E_PRICE_DIFF_OUT_OF_RANGE((short) 16713, "Price difference is beyond operating range."),

    /**
     * Order entry / Modification rejected by the Exchange.
     */
    RMS_REJECTED_IN_PREOPEN((short) 16725, "Order entry / Modification rejected by the Exchange."),

    /**
     * NNF id &amp; Algo id mismatch - Algo ID entered is 0 in order request.
     */
    ERROR_ALGOID_NNFID_MISMATCH_1((short) 16730, "NNF id & Algo id mismatch - Algo ID entered is 0 in order request."),

    /**
     * NNF id &amp; Algo id mismatch - For Non- Algo orders Algo id should be 0 (zero) in order request.
     */
    ERROR_ALGOID_NNFID_MISMATCH_2((short) 16731, "NNF id & Algo id mismatch - For Non- Algo orders Algo id should be 0 (zero) in order request."),

    /**
     * Market order not allowed for Algo order.
     */
    ERROR_ALGO_MKT_NOT_ALLOWED((short) 16732, "Market order not allowed for Algo order."),

    /**
     * 13th digit of NNF id is invalid
     */
    ERROR_INVALID_NNF_ID((short) 16733, "13th digit of NNF id is invalid"),

    /**
     * Mismatch in combination of first 12 digits and 13th digit of NNF id
     */
    ERROR_13_DIGIT_OF_NNFID_INVALID((short) 16735, "Mismatch in combination of first 12 digits and 13th digit of NNF id"),

    /**
     * NNF id &amp; Algo id mismatch - NNF ID &amp; Algo ID Combination is incorrect
     */
    ERROR_ALGOID_NNFID_MISMATCH_3((short) 16736, "NNF id & Algo id mismatch - NNF ID & Algo ID Combination is incorrect"),

    /**
     * Modification / Cancellation of ATO orders are currently not allowed.
     */
    ERROR_PREOPN_ATO_MOD_CAN_REJ((short) 16749, "Modification / Cancellation of ATO orders are currently not allowed."),

    /**
     * ATO orders are currently not allowed in preopen.
     */
    ERROR_PREOPN_ATO_NOT_ALLOWED((short) 16752, "ATO orders are currently not allowed in preopen."),

    /**
     * User is not NNF user
     */
    ERR_USR_NOT_FOUND_IN_NNF_FILE((short) 16778, "User is not NNF user"),

    /**
     * Order entered has invalid data.
     */
    E_VC_ORDER_REJECTED((short) 16793, "Order entered has invalid data."),

    /**
     * Order entered has invalid data.
     */
    E_SSD_ORDER_REJECTED((short) 16794, "Order entered has invalid data."),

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
     * Bulk order rejected due to price freeze.
     */
    E_BO_PRICE_OUT_OF_RANGE((short) 16803, "Bulk order rejected due to price freeze."),

    /**
     * Bulk order rejected due to quantity Freeze.
     */
    E_BO_EXCESS_QUANTITY((short) 16804, "Bulk order rejected due to quantity Freeze."),

    /**
     * Trader not eligible for bulk order.
     */
    E_USER_INELIGIBLE_FOR_BULK_ORDERS((short) 16805, "Trader not eligible for bulk order."),

    /**
     * Trader allowed to enter only bulk order.
     */
    E_USER_NOT_ALLOWED_FOR_REGULAR((short) 16806, "Trader allowed to enter only bulk order."),

    /**
     * The account is disabled from trading as per directions of SEBI/Statutory Authority.
     */
    E_ACCOUNT_DEBARRED((short) 16807, "The account is disabled from trading as per directions of SEBI/Statutory Authority."),

    /**
     * Account is disabled for trading in the scrip during the Trading Window closure period (SEBI PIT Reg). Please contact the company for more details.
     */
    E_ACCOUNT_DEBARRED_BY_PIT((short) 16816, "Account is disabled for trading in the scrip during the Trading Window closure period (SEBI PIT Reg). Please contact the company for more details."),

    /**
     * User is already unlocked.
     */
    ERR_USR_ALREADY_UNLCKED((short) 16810, "User is already unlocked."),

    /**
     * User unlock request is already present for requested user.
     */
    ERR_DUPLICATE_UNLCK_ALRT((short) 16811, "User unlock request is already present for requested user."),

    /**
     * Active number of users in branch exceeded
     */
    ERR_ACTV_NUM_OF_USRS_IN_BRNCH_EXCEEDED((short) 17022, "Active number of users in branch exceeded"),

    /**
     * Client code/Participant modification not allowed
     */
    EC_TRD_MOD_REJ_CLI_CP_MOD_NOT_ALLOWED((short) 17039, "Client code/Participant modification not allowed"),

    /**
     * Order quantity exceeds quantity value limit for the user.
     */
    ERROR_QUANTITY_LIM_EXCEEDS_QTY_VAL_LIM((short) 17045, "Order quantity exceeds quantity value limit for the user."),

    /**
     * Trade modification not allowed for the user.
     */
    USER_TRD_MOD_DISABLED((short) 17046, "Trade modification not allowed for the user."),

    /**
     * Trade executed during pre-open session not allowed to cancel.
     */
    PREOPEN_TRADE_CANCELLATION_NOT_ALLOWED((short) 16055, "Trade executed during pre-open session not allowed to cancel."),

    /**
     * Dependent session is not active
     */
    ERR_DEPNDENT_SESSN_NOT_ACTIVE((short) 17063, "Dependent session is not active"),

    /**
     * The Price is out of the current execution LPP range e$trd_price_out_of_stock_lpp
     */
    E_TRD_PRICE_OUT_OF_STOCK_TPP((short) 17070, "The Price is out of the current execution LPP range e$trd_price_out_of_stock_lpp"),

    /**
     * The order could have resulted in self trade
     */
    E_ORDER_CANCELLED_FOR_SELF_TRADE((short) 17071, "The order could have resulted in self trade"),

    /**
     * The packet has invalid data
     */
    E_INVALID_PACKET((short) 17101, "The packet has invalid data"),

    /**
     * Heartbeat not received
     */
    SSSSSSE_HEARBEAT_NOT_RECEIVED((short) 17102, "Heartbeat not received"),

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
     * Heart beat rate exceeded by the member
     */
    ERROR_HB_RATE_EXCEEDED((short) 17107, "Heart beat rate exceeded by the member"),

    /**
     * Maximum user login allowed per box has been exceeded
     */
    E_MAX_USER_COUNT_EXCEEDED((short) 17142, "Maximum user login allowed per box has been exceeded"),

    /**
     * Login from invalid IP
     */
    E_INVALID_BOX_IP_COMBINATION((short) 16403, "Login from invalid IP"),

    /**
     * Invalid PAN Id
     */
    ERR_INVALID_PAN_ID((short) 17177, "Invalid PAN Id"),

    /**
     * Invalid Algo Id
     */
    ERR_INVALID_ALGO_ID((short) 17179, "Invalid Algo Id"),

    /**
     * Invalid value in the Reserved Field
     */
    ERR_INVALID_VALUE_IN_RESERVED((short) 17180, "Invalid value in the Reserved Field"),

    /**
     * Order rejected as Algo ID is disabled by the Exchange
     */
    ERR_ALGO_ID_DISABLED((short) 17185, "Order rejected as Algo ID is disabled by the Exchange"),

    /**
     * Order cancelled as Algo ID is disabled by the Exchange
     */
    ERR_ORDER_CANCELLED_ALGOID_DISABLED((short) 17186, "Order cancelled as Algo ID is disabled by the Exchange"),

    /**
     * Checksum verification failed at Gateway Router
     */
    ERR_CHECKSUM_FAILED_GR((short) 19028, "Checksum verification failed at Gateway Router"),

    /**
     * Multiple GR_QUERY request received
     */
    ERR_MULTIPLE_GR_QUERY_RCV((short) 19029, "Multiple GR_QUERY request received"),

    /**
     * Contract not traded. Market order not allowed
     */
    ERR_MKT_ORDER_NOT_ALLOWED((short) 17181, "Contract not traded. Market order not allowed"),

    /**
     * Order could have resulted in trade beyond mark-up price
     */
    ERR_TRADE_BEYOND_MARKUP_PRICE((short) 17182, "Order could have resulted in trade beyond mark-up price"),

    /**
     * Encryption Flag Mismatch
     */
    ERR_ENCRYPTION_FLAG_MISMATCH((short) 19030, "Encryption Flag Mismatch"),

    /**
     * MD5 Checksum Failed
     */
    ERR_MD_5_CHECKSUM_FAILURE((short) 19031, "MD5 Checksum Failed"),

    /**
     * Order Rejected as user has NO trading rights
     */
    ERR_USER_HAVING_NULL_RIGHTS((short) 17184, "Order Rejected as user has NO trading rights"),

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
            case 16012 -> Optional.of(ERR_INVALID_SYMBOL);
            case 16013 -> Optional.of(ERR_INVALID_ORDER_NUMBER);
            case 16014 -> Optional.of(E_NOT_YOUR_ORDER);
            case 16015 -> Optional.of(E_NOT_YOUR_FILL);
            case 16016 -> Optional.of(E_INVALID_FILL_NUMBER);
            case 16019 -> Optional.of(E_STOCK_NOT_FOUND);
            case 16020 -> Optional.of(E_ORDER_PRICE_OUT_OF_REVISED_PRICE_RA);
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
            case 16063 -> Optional.of(ERR_INVALID_STATUS);
            case 16070 -> Optional.of(ERR_DATA_NOT_CHANGED);
            case 16086 -> Optional.of(E_DUP_TRD_CXL_REQUEST);
            case 16098 -> Optional.of(ERR_INVALID_BUYER_USER_ID);
            case 16099 -> Optional.of(ERR_INVALID_SELLER_USER_ID);
            case 16100 -> Optional.of(E_INVALID_VERSION);
            case 16104 -> Optional.of(OE_SYSTEM_ERROR);
            case 16134 -> Optional.of(ERR_USER_DISABLED);
            case 16145 -> Optional.of(OE_INVALID_STOCK_STATUS);
            case 16148 -> Optional.of(ERR_INVALID_USER_ID);
            case 16154 -> Optional.of(ERR_INVALID_TRADER_ID);
            case 16169 -> Optional.of(OE_ATO_IN_OPEN);
            case 16198 -> Optional.of(E_DUP_REQUEST);
            case 16227 -> Optional.of(E_ONLY_CP_ALLOWED);
            case 16228 -> Optional.of(E_SL_MIT_NT_NOT_ALLOWED_PCLOSE);
            case 16229 -> Optional.of(E_GTC_GTD_ORD_NOT_ALLOWED_PCLOSE);
            case 16230 -> Optional.of(OE_CONT_MOD_NOT_ALLOWED);
            case 16231 -> Optional.of(TRD_CONT_MOD_NOT_ALLOWED);
            case 16233 -> Optional.of(STR_PRO_PARTIVIPANT_INVALID);
            case 16247 -> Optional.of(ERROR_INVALID_PRICE);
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
            case 16333 -> Optional.of(OE_BRANCH_LI_MIT_EXCEEDED);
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
            case 16388 -> Optional.of(E_FOK_ORDER_CANCELLED);
            case 16392 -> Optional.of(TURNOVER_LIMIT_NOT_PROVIDED);
            case 16397 -> Optional.of(ERR_CANNOT_MOD_AUC_ORDER);
            case 16400 -> Optional.of(OE_MAX_DQ_ALLOWED);
            case 16404 -> Optional.of(OE_ADMIN_SUSP_CAN);
            case 16405 -> Optional.of(E_INVALID_BUY_SELL_TYPE);
            case 16406 -> Optional.of(E_INVALID_BOOK_TYPE);
            case 16408 -> Optional.of(E_INVALID_TRIGGER_PRICE);
            case 16414 -> Optional.of(E_INVALID_PRO_CLIENT);
            case 16415 -> Optional.of(E_INVALID_INSTRUCTIONS);
            case 16416 -> Optional.of(E_INVALID_ORDER_PARAMETERS);
            case 16418 -> Optional.of(E_NNF_REQ_EXCEEDED);
            case 16419 -> Optional.of(INVALID_ORDER);
            case 16420 -> Optional.of(ERR_BOX_RATE_EXCEEDED_AT_MILLISECOND_LEVEL);
            case 16440 -> Optional.of(E_GTD_GT_MATURITY);
            case 16441 -> Optional.of(DQ_NOT_ALLOWED_IN_PREOPEN);
            case 16442 -> Optional.of(ST_ORD_NOT_ALLOWED_POPEN);
            case 16443 -> Optional.of(E_ORD_LIM_EXCEEDS_ORD_VAL_LIM);
            case 16444 -> Optional.of(ERR_USR_ORD_VALUE_LIMIT_EXCEEDED);
            case 16445 -> Optional.of(SL_NOT_ALLOWED);
            case 16446 -> Optional.of(MIT_NOT_ALLOWED);
            case 16447 -> Optional.of(E_ORD_NOT_ALLOWED_IN_PREOPEN);
            case 16448 -> Optional.of(ERROR_SL_LMT_RSNBLTY_CHECK);
            case 16514 -> Optional.of(E_NOT_MODIFIABLE);
            case 16518 -> Optional.of(E_TM_CM_DOES_NOT_EXIST);
            case 16521 -> Optional.of(E_NOT_CLG_MEM);
            case 16523 -> Optional.of(E_USER_NOT_CORP_MGR);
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
            case 16580 -> Optional.of(E_ILLEGAL_PARTICIPANT);
            case 16581 -> Optional.of(E_INVALID_FILL_PRICE);
            case 16583 -> Optional.of(E_PRO_NO_PARTICIPANT);
            case 16585 -> Optional.of(E_INVALID_ACCOUNT_NO);
            case 16586 -> Optional.of(E_ALLOW_NO_PARTICIPANT_ORDER);
            case 16589 -> Optional.of(M_DELETE_ALL_ORDERS);
            case 16597 -> Optional.of(E_CUM_UR_ORD_VAL_LIMIT_EXCEEDE);
            case 16598 -> Optional.of(E_BRANCH_ORD_VAL_LIMIT_EXCEEDED);
            case 16600 -> Optional.of(ERR_ORD_VAL_EXCEEDED);
            case 16601 -> Optional.of(ERR_PREOPEN_ORDER_REJECT);
            case 16602 -> Optional.of(E_DEALER_VALUE_LIMIT_EXCEEDS);
            case 16604 -> Optional.of(E_PARTICIPANT_NOT_FOUND);
            case 16605 -> Optional.of(E_EITHER_LEG_FAILED);
            case 16606 -> Optional.of(E_QTY_GREATER_THAN_FREEZE_QTY);
            case 16607 -> Optional.of(E_SPREAD_NOT_ALLOWED);
            case 16609 -> Optional.of(E_SPREAD_ALLOWED_IF_STOCK_OPEN);
            case 16610 -> Optional.of(E_QTY_SHOULD_BE_SAME);
            case 16611 -> Optional.of(E_ORD_MOD_QTY_FRZ_NOT_ALLOWED);
            case 16612 -> Optional.of(E_TRADE_REC_MODIFIED);
            case 16615 -> Optional.of(E_TM_ORDER_CANT_BE_MODIFIED);
            case 16616 -> Optional.of(E_TM_ORDER_CANT_BE_CANCELLED);
            case 16617 -> Optional.of(E_TM_TRADE_CANT_BE_MANIPULATED);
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
            case 16683 -> Optional.of(ERR_USER_ALREADY_SIGNED_OFF);
            case 16684 -> Optional.of(ERR_NO_PRIVILEGE);
            case 16686 -> Optional.of(CLOSEOUT_ORDER_REJECT);
            case 16687 -> Optional.of(CLOSEOUT_FRZ_REJECT);
            case 16688 -> Optional.of(CLOSEOUT_NOT_ALLOWED);
            case 16690 -> Optional.of(CLOSEOUT_TRDMOD_REJECT);
            case 16706 -> Optional.of(PARTIAL_ORDER_REJECT);
            case 16708 -> Optional.of(PARTIAL_QUICK_ORDER_CXL_REJ);
            case 16711 -> Optional.of(ERROR_INVALID_SPRD_COMBINATION);
            case 16713 -> Optional.of(E_PRICE_DIFF_OUT_OF_RANGE);
            case 16725 -> Optional.of(RMS_REJECTED_IN_PREOPEN);
            case 16730 -> Optional.of(ERROR_ALGOID_NNFID_MISMATCH_1);
            case 16731 -> Optional.of(ERROR_ALGOID_NNFID_MISMATCH_2);
            case 16732 -> Optional.of(ERROR_ALGO_MKT_NOT_ALLOWED);
            case 16733 -> Optional.of(ERROR_INVALID_NNF_ID);
            case 16735 -> Optional.of(ERROR_13_DIGIT_OF_NNFID_INVALID);
            case 16736 -> Optional.of(ERROR_ALGOID_NNFID_MISMATCH_3);
            case 16749 -> Optional.of(ERROR_PREOPN_ATO_MOD_CAN_REJ);
            case 16752 -> Optional.of(ERROR_PREOPN_ATO_NOT_ALLOWED);
            case 16778 -> Optional.of(ERR_USR_NOT_FOUND_IN_NNF_FILE);
            case 16793 -> Optional.of(E_VC_ORDER_REJECTED);
            case 16794 -> Optional.of(E_SSD_ORDER_REJECTED);
            case 16795 -> Optional.of(E_ORDER_CANCELLED_FOR_VC);
            case 16796 -> Optional.of(E_ORDER_CANCELLED_FOR_SSD);
            case 16797 -> Optional.of(MSG_CODE_VOLUNTARY_CLOSE_OUT_STATUS);
            case 16798 -> Optional.of(MSG_CODE_SUSPENDED_STATUS);
            case 16803 -> Optional.of(E_BO_PRICE_OUT_OF_RANGE);
            case 16804 -> Optional.of(E_BO_EXCESS_QUANTITY);
            case 16805 -> Optional.of(E_USER_INELIGIBLE_FOR_BULK_ORDERS);
            case 16806 -> Optional.of(E_USER_NOT_ALLOWED_FOR_REGULAR);
            case 16807 -> Optional.of(E_ACCOUNT_DEBARRED);
            case 16816 -> Optional.of(E_ACCOUNT_DEBARRED_BY_PIT);
            case 16810 -> Optional.of(ERR_USR_ALREADY_UNLCKED);
            case 16811 -> Optional.of(ERR_DUPLICATE_UNLCK_ALRT);
            case 17022 -> Optional.of(ERR_ACTV_NUM_OF_USRS_IN_BRNCH_EXCEEDED);
            case 17039 -> Optional.of(EC_TRD_MOD_REJ_CLI_CP_MOD_NOT_ALLOWED);
            case 17045 -> Optional.of(ERROR_QUANTITY_LIM_EXCEEDS_QTY_VAL_LIM);
            case 17046 -> Optional.of(USER_TRD_MOD_DISABLED);
            case 16055 -> Optional.of(PREOPEN_TRADE_CANCELLATION_NOT_ALLOWED);
            case 17063 -> Optional.of(ERR_DEPNDENT_SESSN_NOT_ACTIVE);
            case 17070 -> Optional.of(E_TRD_PRICE_OUT_OF_STOCK_TPP);
            case 17071 -> Optional.of(E_ORDER_CANCELLED_FOR_SELF_TRADE);
            case 17101 -> Optional.of(E_INVALID_PACKET);
            case 17102 -> Optional.of(SSSSSSE_HEARBEAT_NOT_RECEIVED);
            case 17104 -> Optional.of(E_INVALID_BOX_ID);
            case 17105 -> Optional.of(E_SEQ_NO_MISMATCH);
            case 17106 -> Optional.of(E_BOX_RATE_EXCEEDED);
            case 17107 -> Optional.of(ERROR_HB_RATE_EXCEEDED);
            case 17142 -> Optional.of(E_MAX_USER_COUNT_EXCEEDED);
            case 16403 -> Optional.of(E_INVALID_BOX_IP_COMBINATION);
            case 17177 -> Optional.of(ERR_INVALID_PAN_ID);
            case 17179 -> Optional.of(ERR_INVALID_ALGO_ID);
            case 17180 -> Optional.of(ERR_INVALID_VALUE_IN_RESERVED);
            case 17185 -> Optional.of(ERR_ALGO_ID_DISABLED);
            case 17186 -> Optional.of(ERR_ORDER_CANCELLED_ALGOID_DISABLED);
            case 19028 -> Optional.of(ERR_CHECKSUM_FAILED_GR);
            case 19029 -> Optional.of(ERR_MULTIPLE_GR_QUERY_RCV);
            case 17181 -> Optional.of(ERR_MKT_ORDER_NOT_ALLOWED);
            case 17182 -> Optional.of(ERR_TRADE_BEYOND_MARKUP_PRICE);
            case 19030 -> Optional.of(ERR_ENCRYPTION_FLAG_MISMATCH);
            case 19031 -> Optional.of(ERR_MD_5_CHECKSUM_FAILURE);
            case 17184 -> Optional.of(ERR_USER_HAVING_NULL_RIGHTS);
            case 0 -> Optional.of(NO_ERROR);
            default -> Optional.empty();
        };
    }
}
