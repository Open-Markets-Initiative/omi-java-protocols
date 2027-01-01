package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

/**
 * Error code of the record
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorCode {

    /**
     * Invalid instrument type.
     */
    INVALID_INSTRUMENT_TYPE((short) 293),

    /**
     * Order does not exist.
     */
    ORDER_NUMBER_INVALID((short) 509),

    /**
     * Initiator is not allowed to cancel auction order.
     */
    ORD_CXL_INITIATOR_AUC_NOT_ALLOWED((short) 8049),

    /**
     * Auction number does not exist
     */
    AUCTION_NUMBER_INVALID((short) 8485),

    /**
     * The trading system is not available for trading.
     */
    MARKET_CLOSED((short) 16000),

    /**
     * Header user ID is not equal to user ID in the order packet.
     */
    E_INVALID_USER((short) 16001),

    /**
     * Invalid Transcode
     */
    ERROR_BAD_TRANS_CODE((short) 16003),

    /**
     * The user is already signed on.
     */
    E_USER_ALREADY_SIGNED_ON((short) 16004),

    /**
     * System error while trying to sign-off. Please call the Exchange.
     */
    E_INVALID_SIGNOFF((short) 16005),

    /**
     * Invalid Box/User sign-on. Please try again.
     */
    E_INVALID_SIGNON((short) 16006),

    /**
     * Signing onto the trading system is restricted. Please try later on.
     */
    E_SIGNON_NOT_POSSIBLE((short) 16007),

    /**
     * Invalid Symbol.
     */
    ERR_INVALID_SYMBOL((short) 16012),

    /**
     * Invalid order number
     */
    ERR_INVALID_ORDER_NUMBER((short) 16013),

    /**
     * This order is not yours.
     */
    E_NOT_YOUR_ORDER((short) 16014),

    /**
     * This trade is not yours.
     */
    E_NOT_YOUR_FILL((short) 16015),

    /**
     * Invalid trade number.
     */
    E_INVALID_FILL_NUMBER((short) 16016),

    /**
     * Stock not found.
     */
    E_STOCK_NOT_FOUND((short) 16019),

    /**
     * Order price is outside the revised nge price range
     */
    E_ORDER_PRICE_OUT_OF_REVISED_PRICE_RA((short) 16020),

    /**
     * Security is unavailable for trading at this time. Please try later.
     */
    SECURITY_NOT_AVAILABLE((short) 16035),

    /**
     * Trading member does not exist in the system.
     */
    BROKER_NOT_FOUND((short) 16041),

    /**
     * Dealer does not exist in the system.
     */
    USER_NOT_FOUND((short) 16042),

    /**
     * This record already exists on the NEAT system.
     */
    DUPLICATE_RECORD((short) 16043),

    /**
     * Order has been modified. Please try again.
     */
    E_ORDER_MODIFIED((short) 16044),

    /**
     * Stock is suspended.
     */
    STOCK_SUSPENDED((short) 16049),

    /**
     * Function Not Available When Preopen trade cancel request is rejected
     */
    ERR_FUNCTION_NOT_AVAILABLE((short) 16052),

    /**
     * Your password has expired, must be changed.
     */
    E_CHANGE_PASSWORD((short) 16053),

    /**
     * Invalid branch for trading member.
     */
    ERR_INVALID_BRANCH((short) 16054),

    /**
     * Program error.
     */
    OE_PROGRAM_ERROR((short) 16056),

    /**
     * Requested user status is active.
     */
    ERR_INVALID_STATUS((short) 16063),

    /**
     * If Data in the incoming packet is same as the existing data.
     */
    ERR_DATA_NOT_CHANGED((short) 16070),

    /**
     * Duplicate trade cancel request.
     */
    E_DUP_TRD_CXL_REQUEST((short) 16086),

    /**
     * Invalid trader ID for buyer.
     */
    ERR_INVALID_BUYER_USER_ID((short) 16098),

    /**
     * Invalid trader ID for buyer.
     */
    ERR_INVALID_SELLER_USER_ID((short) 16099),

    /**
     * Your system version has not been updated.
     */
    E_INVALID_VERSION((short) 16100),

    /**
     * The system could not complete your transaction - Admin notified.
     */
    OE_SYSTEM_ERROR((short) 16104),

    /**
     * This Dealer is disabled. Please call the Exchange
     */
    ERR_USER_DISABLED((short) 16134),

    /**
     * Security is not eligible to trade in Preopen.
     */
    OE_INVALID_STOCK_STATUS((short) 16145),

    /**
     * Invalid Dealer ID entered.
     */
    ERR_INVALID_USER_ID((short) 16148),

    /**
     * Invalid Trader ID entered.
     */
    ERR_INVALID_TRADER_ID((short) 16154),

    /**
     * Order priced ATO cannot be entered when a security is open.
     */
    OE_ATO_IN_OPEN((short) 16169),

    /**
     * Duplicate modification or cancellation request for the same trade has been encountered.
     */
    E_DUP_REQUEST((short) 16198),

    /**
     * Only market orders are allowed in postclose.
     */
    E_ONLY_CP_ALLOWED((short) 16227),

    /**
     * SL, MIT or NT orders are not allowed during Post Close.
     */
    E_SL_MIT_NT_NOT_ALLOWED_PCLOSE((short) 16228),

    /**
     * GTC or GTD orders are not allowed during Post Close.
     */
    E_GTC_GTD_ORD_NOT_ALLOWED_PCLOSE((short) 16229),

    /**
     * Continuous session orders cannot be modified.
     */
    OE_CONT_MOD_NOT_ALLOWED((short) 16230),

    /**
     * Continuous session trades cannot be changed.
     */
    TRD_CONT_MOD_NOT_ALLOWED((short) 16231),

    /**
     * Proprietary requests cannot be made for participant.
     */
    STR_PRO_PARTIVIPANT_INVALID((short) 16233),

    /**
     * “Invalid Price”
     */
    ERROR_INVALID_PRICE((short) 16247),

    /**
     * Trade modification with different quantities is received.
     */
    OE_DIFF_TRD_MOD_VOL((short) 16251),

    /**
     * User does not exists in system
     */
    ERROR_USER_NOT_EXISTS_IN_SYSTEM((short) 16260),

    /**
     * User or Branch is deleted.
     */
    ERR_ALREADY_DELETED((short) 16264),

    /**
     * Record does not exist.
     */
    RECORD_NOT_FOUND((short) 16273),

    /**
     * The markets have not been opened for trading.
     */
    OE_MARKETS_CLOSED((short) 16278),

    /**
     * The contract has not yet been admitted for trading.
     */
    OE_SECURITY_NOT_ADMITTED((short) 16279),

    /**
     * The contract has matured.
     */
    OE_SECURITY_MATURED((short) 16280),

    /**
     * The security has been expelled.
     */
    OE_SECURITY_EXPELLED((short) 16281),

    /**
     * The order quantity is greater than the issued capital.
     */
    OE_ISSUED_CAP_EXCEEDS((short) 16282),

    /**
     * The order price is not multiple of the tick size.
     */
    OE_PRICE_NOT_MULT((short) 16283),

    /**
     * The order price is out of the day’s price range.
     */
    OE_PRICE_EXCEEDS_DAY_MIN_MAX((short) 16284),

    /**
     * The broker is not active.
     */
    OE_IS_NOT_ACTIVE((short) 16285),

    /**
     * The system is in a wrong state to make the requested change.
     */
    E_SYSTEM_WRONG_STATE((short) 16300),

    /**
     * The auction is pending.
     */
    OE_AUCTION_PENDING((short) 16303),

    /**
     * The order has been cancelled due to quantity freeze.
     */
    OE_QTY_FREEZE_CAN((short) 16307),

    /**
     * The order has been cancelled due to price freeze.
     */
    OE_PRICE_FREEZE_CAN((short) 16308),

    /**
     * The Solicitor period for the Auction is over.
     */
    OE_SOL_PERIOD_OVER((short) 16311),

    /**
     * The Competitor period for the Auction is over.
     */
    OE_COMP_PERIOD_OVER((short) 16312),

    /**
     * The auction period will cross market close time.
     */
    OE_AUC_PERIOD_GREATER((short) 16313),

    /**
     * The limit price is worse than the trigger price.
     */
    OE_LIMIT_TRIGGER((short) 16315),

    /**
     * The trigger price is not a multiple of tick size.
     */
    OE_TRIGGER_PRICE_NOT_MULT((short) 16316),

    /**
     * AON attribute not allowed.
     */
    OE_NO_AON_ATTRIB((short) 16317),

    /**
     * MF attribute not allowed.
     */
    OE_NO_MF_ATTRIB((short) 16318),

    /**
     * AON attribute not allowed at Security level.
     */
    OE_NO_AON_IN_ATTRIB_1((short) 16319),

    /**
     * MF attribute not allowed at security level.
     */
    OE_NO_MF_ATTRIB_1((short) 16320),

    /**
     * MF quantity is greater than disclosed quantity.
     */
    OE_MF_GREATER_DISC((short) 16321),

    /**
     * MF quantity is not a multiple of regular lot.
     */
    OE_MF_NOT_MULT((short) 16322),

    /**
     * MF quantity is greater than Original quantity.
     */
    OE_MF_GREATER_ORIGINAL((short) 16323),

    /**
     * Disclosed quantity is greater than original quantity.
     */
    OE_DISC_GREATER_ORIGINAL((short) 16324),

    /**
     * Disclosed quantity is not a multiple of regular lot.
     */
    OE_DISC_NOT_MULT((short) 16325),

    /**
     * GTD is greater than that specified at the trading system.
     */
    OE_GTD_GREATER((short) 16326),

    /**
     * Odd lot quantity cannot be greater than or equal to regular lot size.
     */
    OE_QUANTITY_GERATER_RL((short) 16327),

    /**
     * Quantity is not a multiple of regular lot.
     */
    OE_QUANTITY_NOT_MULT_RL((short) 16328),

    /**
     * Trading member not permitted in the market.
     */
    OE_BROKER_NOT_PERMITTED((short) 16329),

    /**
     * Security is suspended.
     */
    OE_IS_SUSPENDED((short) 16330),

    /**
     * Branch order value limit has been exceeded.
     */
    OE_BRANCH_LI_MIT_EXCEEDED((short) 16333),

    /**
     * The order to be cancelled has changed.
     */
    OE_ORD_CAN_CHANGED((short) 16343),

    /**
     * The order cannot be cancelled.
     */
    OE_ORD_CANNOT_CANCEL((short) 16344),

    /**
     * Initiator order cannot be cancelled.
     */
    OE_INIT_ORD_CANCEL((short) 16345),

    /**
     * Order cannot be modified.
     */
    OE_ORD_CANNOT_MODIFY((short) 16346),

    /**
     * Trading is not allowed in this market.
     */
    ERR_TRADING_NOT_ALLOWED((short) 16348),

    /**
     * Control has rejected the Negotiated Trade.
     */
    OE_NT_REJECTED((short) 16357),

    /**
     * Status is in the required state.
     */
    CHG_ST_EXISTS((short) 16363),

    /**
     * Contract is in preopen.
     */
    OE_SECURITY_IN_PREOPEN((short) 16369),

    /**
     * Order entry not allowed for the user as it is of inquiry type.
     */
    OE_INQ_NOT_ALLOWED((short) 16372),

    /**
     * Contract not allowed to trader in.
     */
    OE_SECURITY_INELIGIBLE((short) 16387),

    /**
     * “Order Cancelled By System” When Preopen unmatched orders are cancelled by the system after preopen session ends. When normal market unmatched orders are cancelled by the system if order collection phase is planned after circuit hit. When IOC unmatched orders are cancelled by the system.
     */
    E_FOK_ORDER_CANCELLED((short) 16388),

    /**
     * Turnover limit not provided. Please contact Exchange.
     */
    TURNOVER_LIMIT_NOT_PROVIDED((short) 16392),

    /**
     * Cannot modify Auction orders
     */
    ERR_CANNOT_MOD_AUC_ORDER((short) 16397),

    /**
     * DQ is less than minimum quantity allowed.
     */
    OE_MAX_DQ_ALLOWED((short) 16400),

    /**
     * Order has been cancelled due to freeze admin suspension.
     */
    OE_ADMIN_SUSP_CAN((short) 16404),

    /**
     * BUY – SELL type entered is invalid.
     */
    E_INVALID_BUY_SELL_TYPE((short) 16405),

    /**
     * BOOK type entered is invalid.
     */
    E_INVALID_BOOK_TYPE((short) 16406),

    /**
     * trigger_price entered has invalid characters.
     */
    E_INVALID_TRIGGER_PRICE((short) 16408),

    /**
     * Pro/Client should be either 1 (client) or 2 (broker).
     */
    E_INVALID_PRO_CLIENT((short) 16414),

    /**
     * Invalid combination of book type and instructions (order_type).
     */
    E_INVALID_INSTRUCTIONS((short) 16415),

    /**
     * Invalid Order Parameters.
     */
    E_INVALID_ORDER_PARAMETERS((short) 16416),

    /**
     * Number of NNF requests exceeded.
     */
    E_NNF_REQ_EXCEEDED((short) 16418),

    /**
     * This error code will be returned for invalid data in the order packet.
     */
    INVALID_ORDER((short) 16419),

    /**
     * Box Rate has been exceeded by the Member at Millisecond level
     */
    ERR_BOX_RATE_EXCEEDED_AT_MILLISECOND_LEVEL((short) 16420),

    /**
     * GTD is greater than Maturity date.
     */
    E_GTD_GT_MATURITY((short) 16440),

    /**
     * DQ Orders are not allowed in preopen.
     */
    DQ_NOT_ALLOWED_IN_PREOPEN((short) 16441),

    /**
     * ST orders are not allowed in preopen.
     */
    ST_ORD_NOT_ALLOWED_POPEN((short) 16442),

    /**
     * Order value exceeds the order limit value.
     */
    E_ORD_LIM_EXCEEDS_ORD_VAL_LIM((short) 16443),

    /**
     * User Order value limit exceeded.
     */
    ERR_USR_ORD_VALUE_LIMIT_EXCEEDED((short) 16444),

    /**
     * Stop Loss (SL) orders are not allowed.
     */
    SL_NOT_ALLOWED((short) 16445),

    /**
     * Market If Touched (MIT) orders are not allowed.
     */
    MIT_NOT_ALLOWED((short) 16446),

    /**
     * Order entry not allowed in Pre-open.
     */
    E_ORD_NOT_ALLOWED_IN_PREOPEN((short) 16447),

    /**
     * Difference between limit price and trigger price is beyond permissible range
     */
    ERROR_SL_LMT_RSNBLTY_CHECK((short) 16448),

    /**
     * Not modifiable.
     */
    E_NOT_MODIFIABLE((short) 16514),

    /**
     * Clearing member, trading member link not found.
     */
    E_TM_CM_DOES_NOT_EXIST((short) 16518),

    /**
     * Not a clearing member.
     */
    E_NOT_CLG_MEM((short) 16521),

    /**
     * The user in not a corporate manager.
     */
    E_USER_NOT_CORP_MGR((short) 16523),

    /**
     * Clearing member participant link not found.
     */
    E_PM_CM_INVALID((short) 16532),

    /**
     * Enter either Trading Member or participant.
     */
    E_CORP_MGR_VU_MOD((short) 16533),

    /**
     * Participant is invalid.
     */
    E_INVALID_PARTICIPANT((short) 16541),

    /**
     * Trade cannot be modified /cancelled. It has already been approved by CM.
     */
    E_TRADE_APPROVED_BY_CM((short) 16550),

    /**
     * Stock has been suspended.
     */
    E_CM_STOCK_SUSPENDED((short) 16552),

    /**
     * Trading member not permitted in futures.
     */
    E_BROKER_NOT_PERMITTED_IN_FUT((short) 16554),

    /**
     * Trading member not permitted in options.
     */
    E_BROKER_NOT_PERMITTED_IN_OPT((short) 16555),

    /**
     * Quantity less than the minimum lot size.
     */
    E_QTY_LESS_THAN_MIN_LOT((short) 16556),

    /**
     * Disclose quantity less than the minimum lot size.
     */
    E_DISC_QTY_LESS_THAN_MIN_LOT((short) 16557),

    /**
     * Minimum fill is less than the minimum lot size.
     */
    E_MF_QTY_LESS_THAN_MIN_LOT((short) 16558),

    /**
     * The give up trade has already been rejected.
     */
    E_ALREADY_REJECTED((short) 16560),

    /**
     * Negotiated orders not allowed.
     */
    E_NT_ORDERS_NOT_ALLOWED((short) 16561),

    /**
     * Negotiated trade not allowed.
     */
    E_NT_TRADE_NOT_ALLOWED((short) 16562),

    /**
     * User does not belong to broker or branch.
     */
    E_INCONSISTENT_BROKER_BRANCH((short) 16566),

    /**
     * The market is in post-close.
     */
    M_POST_CLOSE_START((short) 16570),

    /**
     * The closing session has ended.
     */
    M_POST_CLOSE_ENDED((short) 16571),

    /**
     * Closing session trades have been generated.
     */
    M_POST_CLOSE_TRADES((short) 16572),

    /**
     * Message length is invalid.
     */
    E_INVALID_MSG_LENGTH((short) 16573),

    /**
     * Open - Close type entered is invalid.
     */
    E_INVALID_OPEN_CLOSE_TYPE((short) 16574),

    /**
     * No. of NNF inquiry requests exceeded.
     */
    E_NNF_INQ_REQ_EXCEEDED((short) 16576),

    /**
     * Both participant and volume changed.
     */
    E_PARTICIPANT_AND_VOLUME_CHANGED((short) 16577),

    /**
     * Cover - Uncover type entered is invalid.
     */
    E_INVALID_COVER_UNCOVER_TYPE((short) 16578),

    /**
     * Order does not belong to the given participant.
     */
    E_ILLEGAL_PARTICIPANT((short) 16580),

    /**
     * Invalid trade price.
     */
    E_INVALID_FILL_PRICE((short) 16581),

    /**
     * For Pro order participant entry not allowed.
     */
    E_PRO_NO_PARTICIPANT((short) 16583),

    /**
     * Not a valid account number.
     */
    E_INVALID_ACCOUNT_NO((short) 16585),

    /**
     * Participant order entry not allowed.
     */
    E_ALLOW_NO_PARTICIPANT_ORDER((short) 16586),

    /**
     * All continuous session orders are being deleted now.
     */
    M_DELETE_ALL_ORDERS((short) 16589),

    /**
     * Branch limit should be d greater than sum of user limits.
     */
    E_CUM_UR_ORD_VAL_LIMIT_EXCEEDE((short) 16597),

    /**
     * Branch limit should be greater than used limit.
     */
    E_BRANCH_ORD_VAL_LIMIT_EXCEEDED((short) 16598),

    /**
     * The order value has exceeded maximum permissible limit.
     */
    ERR_ORD_VAL_EXCEEDED((short) 16600),

    /**
     * Request Rejected by the exchange
     */
    ERR_PREOPEN_ORDER_REJECT((short) 16601),

    /**
     * Dealer value limit exceeds the set limit.
     */
    E_DEALER_VALUE_LIMIT_EXCEEDS((short) 16602),

    /**
     * Participant not found.
     */
    E_PARTICIPANT_NOT_FOUND((short) 16604),

    /**
     * One leg of spread/2L failed.
     */
    E_EITHER_LEG_FAILED((short) 16605),

    /**
     * Quantity greater than Freeze quantity.
     */
    E_QTY_GREATER_THAN_FREEZE_QTY((short) 16606),

    /**
     * Spread not allowed.
     */
    E_SPREAD_NOT_ALLOWED((short) 16607),

    /**
     * Spread allowed only when stock is open.
     */
    E_SPREAD_ALLOWED_IF_STOCK_OPEN((short) 16609),

    /**
     * Both legs should have same quantity.
     */
    E_QTY_SHOULD_BE_SAME((short) 16610),

    /**
     * Modified order quantity freeze not allowed.
     */
    E_ORD_MOD_QTY_FRZ_NOT_ALLOWED((short) 16611),

    /**
     * The trade record has been modified.
     */
    E_TRADE_REC_MODIFIED((short) 16612),

    /**
     * Order cannot be modified.
     */
    E_TM_ORDER_CANT_BE_MODIFIED((short) 16615),

    /**
     * Order cannot be cancelled.
     */
    E_TM_ORDER_CANT_BE_CANCELLED((short) 16616),

    /**
     * Trade cannot be manipulated.
     */
    E_TM_TRADE_CANT_BE_MANIPULATED((short) 16617),

    /**
     * Clearing member is suspended.
     */
    E_CM_OF_TM_SUSPENDED((short) 16625),

    /**
     * Expiry date not in ascending order.
     */
    E_EXPDATE_NOT_IN_ASCENDING_ORD((short) 16626),

    /**
     * Invalid contract combination.
     */
    E_INVALID_CONTRACT_COMB((short) 16627),

    /**
     * Branch manager cannot cancel corporate manager’s order.
     */
    E_BM_CANNOT_CANCEL_CM_ORDERS((short) 16628),

    /**
     * Branch manager cannot cancel other branch manager’s order.
     */
    E_BM_CANNOT_CANCEL_BM_ORDERS((short) 16629),

    /**
     * Corporate manager cannot cancel other corporate manager’s order.
     */
    E_CM_CANNOT_CANCEL_CM_ORDERS((short) 16630),

    /**
     * Spread not allowed for different underlying.
     */
    E_SPREAD_IN_DIFFERENT_UNDERLYING((short) 16631),

    /**
     * Cli A/c number cannot be modified as trading member ID.
     */
    E_INVALID_CLI_AC((short) 16632),

    /**
     * Futures buy branch order value limit has been exceeded.
     */
    E_BR_ORD_LIMIT_FUT_BUY_EXCEEDED((short) 16636),

    /**
     * Futures sell branch order value limit has been exceeded.
     */
    E_BR_ORD_LIMIT_FUT_SELL_EXCEEDED((short) 16637),

    /**
     * Options buy branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_OPT_BUY_EXCEEDED((short) 16638),

    /**
     * Options sell branch order value limit has been exceeded.
     */
    E_BR_ORD_LIMIT_OPT_SELL_EXCEEDED((short) 16639),

    /**
     * Futures buy used limit exceeded the user limit.
     */
    E_UR_ORD_LIMIT_FUT_BUY_EXCEEDED((short) 16640),

    /**
     * Futures sell used limit exceeded the user limit.
     */
    E_UR_ORD_LIMIT_FUT_SELL_EXCEEDED((short) 16641),

    /**
     * Options buy used limit exceeded the user limit.
     */
    E_UR_ORD_LIMIT_OPT_BUY_EXCEEDED((short) 16642),

    /**
     * Options sell used limit exceeded the user limit.
     */
    E_UR_ORD_LIMIT_OPT_SELL_EXCEEDED((short) 16643),

    /**
     * Cannot approve. Bhavcopy generated.
     */
    E_CANT_APPR_BHAV_COPY_GENERATED((short) 16645),

    /**
     * Cannot modify.
     */
    E_COLLATERAL_LMT_CHK((short) 16646),

    /**
     * No address in the database.
     */
    E_ADDRESS_NOT_FOUND((short) 16656),

    /**
     * Contract is opening. Please wait for the contract to open.
     */
    E_STK_IN_POPEN((short) 16662),

    /**
     * Invalid NNF field.
     */
    E_INVALID_NNF_FIELD((short) 16666),

    /**
     * GTC GTD orders not allowed.
     */
    E_GTCGTD_NOT_ALLOWED((short) 16667),

    /**
     * User has already signed off.
     */
    ERR_USER_ALREADY_SIGNED_OFF((short) 16683),

    /**
     * User has no authority to request for change of mentioned User in actual packet.
     */
    ERR_NO_PRIVILEGE((short) 16684),

    /**
     * This error code will be returned if Close out order rejected by the system.
     */
    CLOSEOUT_ORDER_REJECT((short) 16686),

    /**
     * This error code will be returned if the close out order entered is going into freeze. (Since freeze is not allowed for close out orders)
     */
    CLOSEOUT_FRZ_REJECT((short) 16687),

    /**
     * This error code will be returned if the close out order is not allowed in the system.
     */
    CLOSEOUT_NOT_ALLOWED((short) 16688),

    /**
     * This error code will be returned when a Trade MOD request is placed by a broker in Close-out.
     */
    CLOSEOUT_TRDMOD_REJECT((short) 16690),

    /**
     * Cancelled by the system.
     */
    PARTIAL_ORDER_REJECT((short) 16706),

    /**
     * System Error. Orders not completely cancelled by the system. Please request quick CXL again.
     */
    PARTIAL_QUICK_ORDER_CXL_REJ((short) 16708),

    /**
     * Spread order entered has invalid combination
     */
    ERROR_INVALID_SPRD_COMBINATION((short) 16711),

    /**
     * Price difference is beyond operating range.
     */
    E_PRICE_DIFF_OUT_OF_RANGE((short) 16713),

    /**
     * Order entry / Modification rejected by the Exchange.
     */
    RMS_REJECTED_IN_PREOPEN((short) 16725),

    /**
     * NNF id &amp; Algo id mismatch - Algo ID entered is 0 in order request.
     */
    ERROR_ALGOID_NNFID_MISMATCH_1((short) 16730),

    /**
     * NNF id &amp; Algo id mismatch - For Non- Algo orders Algo id should be 0 (zero) in order request.
     */
    ERROR_ALGOID_NNFID_MISMATCH_2((short) 16731),

    /**
     * Market order not allowed for Algo order.
     */
    ERROR_ALGO_MKT_NOT_ALLOWED((short) 16732),

    /**
     * 13th digit of NNF id is invalid
     */
    ERROR_INVALID_NNF_ID((short) 16733),

    /**
     * Mismatch in combination of first 12 digits and 13th digit of NNF id
     */
    ERROR_13_DIGIT_OF_NNFID_INVALID((short) 16735),

    /**
     * NNF id &amp; Algo id mismatch - NNF ID &amp; Algo ID Combination is incorrect
     */
    ERROR_ALGOID_NNFID_MISMATCH_3((short) 16736),

    /**
     * Modification / Cancellation of ATO orders are currently not allowed.
     */
    ERROR_PREOPN_ATO_MOD_CAN_REJ((short) 16749),

    /**
     * ATO orders are currently not allowed in preopen.
     */
    ERROR_PREOPN_ATO_NOT_ALLOWED((short) 16752),

    /**
     * User is not NNF user
     */
    ERR_USR_NOT_FOUND_IN_NNF_FILE((short) 16778),

    /**
     * Order entered has invalid data.
     */
    E_VC_ORDER_REJECTED((short) 16793),

    /**
     * Order entered has invalid data.
     */
    E_SSD_ORDER_REJECTED((short) 16794),

    /**
     * Order cancelled due to voluntary close out.
     */
    E_ORDER_CANCELLED_FOR_VC((short) 16795),

    /**
     * Order cancelled due to OI violation.
     */
    E_ORDER_CANCELLED_FOR_SSD((short) 16796),

    /**
     * Broker is in Voluntary Closeout.
     */
    MSG_CODE_VOLUNTARY_CLOSE_OUT_STATUS((short) 16797),

    /**
     * Broker is Suspended.
     */
    MSG_CODE_SUSPENDED_STATUS((short) 16798),

    /**
     * Bulk order rejected due to price freeze.
     */
    E_BO_PRICE_OUT_OF_RANGE((short) 16803),

    /**
     * Bulk order rejected due to quantity Freeze.
     */
    E_BO_EXCESS_QUANTITY((short) 16804),

    /**
     * Trader not eligible for bulk order.
     */
    E_USER_INELIGIBLE_FOR_BULK_ORDERS((short) 16805),

    /**
     * Trader allowed to enter only bulk order.
     */
    E_USER_NOT_ALLOWED_FOR_REGULAR((short) 16806),

    /**
     * The account is disabled from trading as per directions of SEBI/Statutory Authority.
     */
    E_ACCOUNT_DEBARRED((short) 16807),

    /**
     * Account is disabled for trading in the scrip during the Trading Window closure period (SEBI PIT Reg). Please contact the company for more details.
     */
    E_ACCOUNT_DEBARRED_BY_PIT((short) 16816),

    /**
     * User is already unlocked.
     */
    ERR_USR_ALREADY_UNLCKED((short) 16810),

    /**
     * User unlock request is already present for requested user.
     */
    ERR_DUPLICATE_UNLCK_ALRT((short) 16811),

    /**
     * Active number of users in branch exceeded
     */
    ERR_ACTV_NUM_OF_USRS_IN_BRNCH_EXCEEDED((short) 17022),

    /**
     * Client code/Participant modification not allowed
     */
    EC_TRD_MOD_REJ_CLI_CP_MOD_NOT_ALLOWED((short) 17039),

    /**
     * Order quantity exceeds quantity value limit for the user.
     */
    ERROR_QUANTITY_LIM_EXCEEDS_QTY_VAL_LIM((short) 17045),

    /**
     * Trade modification not allowed for the user.
     */
    USER_TRD_MOD_DISABLED((short) 17046),

    /**
     * Trade executed during pre-open session not allowed to cancel.
     */
    PREOPEN_TRADE_CANCELLATION_NOT_ALLOWED((short) 16055),

    /**
     * Dependent session is not active
     */
    ERR_DEPNDENT_SESSN_NOT_ACTIVE((short) 17063),

    /**
     * The Price is out of the current execution LPP range e$trd_price_out_of_stock_lpp
     */
    E_TRD_PRICE_OUT_OF_STOCK_TPP((short) 17070),

    /**
     * The order could have resulted in self trade
     */
    E_ORDER_CANCELLED_FOR_SELF_TRADE((short) 17071),

    /**
     * The packet has invalid data
     */
    E_INVALID_PACKET((short) 17101),

    /**
     * Heartbeat not received
     */
    SSSSSSE_HEARBEAT_NOT_RECEIVED((short) 17102),

    /**
     * Invalid box id
     */
    E_INVALID_BOX_ID((short) 17104),

    /**
     * Sequence number mismatch
     */
    E_SEQ_NO_MISMATCH((short) 17105),

    /**
     * Box Rate has been exceeded by the Member
     */
    E_BOX_RATE_EXCEEDED((short) 17106),

    /**
     * Heart beat rate exceeded by the member
     */
    ERROR_HB_RATE_EXCEEDED((short) 17107),

    /**
     * Maximum user login allowed per box has been exceeded
     */
    E_MAX_USER_COUNT_EXCEEDED((short) 17142),

    /**
     * Login from invalid IP
     */
    E_INVALID_BOX_IP_COMBINATION((short) 16403),

    /**
     * Invalid PAN Id
     */
    ERR_INVALID_PAN_ID((short) 17177),

    /**
     * Invalid Algo Id
     */
    ERR_INVALID_ALGO_ID((short) 17179),

    /**
     * Invalid value in the Reserved Field
     */
    ERR_INVALID_VALUE_IN_RESERVED((short) 17180),

    /**
     * Order rejected as Algo ID is disabled by the Exchange
     */
    ERR_ALGO_ID_DISABLED((short) 17185),

    /**
     * Order cancelled as Algo ID is disabled by the Exchange
     */
    ERR_ORDER_CANCELLED_ALGOID_DISABLED((short) 17186),

    /**
     * Checksum verification failed at Gateway Router
     */
    ERR_CHECKSUM_FAILED_GR((short) 19028),

    /**
     * Multiple GR_QUERY request received
     */
    ERR_MULTIPLE_GR_QUERY_RCV((short) 19029),

    /**
     * Contract not traded. Market order not allowed
     */
    ERR_MKT_ORDER_NOT_ALLOWED((short) 17181),

    /**
     * Order could have resulted in trade beyond mark-up price
     */
    ERR_TRADE_BEYOND_MARKUP_PRICE((short) 17182),

    /**
     * Encryption Flag Mismatch
     */
    ERR_ENCRYPTION_FLAG_MISMATCH((short) 19030),

    /**
     * MD5 Checksum Failed
     */
    ERR_MD_5_CHECKSUM_FAILURE((short) 19031),

    /**
     * Order Rejected as user has NO trading rights
     */
    ERR_USER_HAVING_NULL_RIGHTS((short) 17184),

    /**
     * No Error
     */
    NO_ERROR((short) 0);

    private static final ErrorCode[] VALUES = values();

    private final short wire;

    ErrorCode(short wire) {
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
    public static ErrorCode get(short wire) {
        for (ErrorCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
