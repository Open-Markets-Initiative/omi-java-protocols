package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums;

/**
 * Zero when the request succeeded, otherwise an Error Response follows
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorCode {

    /**
     * Invalid User Type
     */
    ERR_INVALID_USER_TYPE((short) 16001),

    /**
     * User already signed on.
     */
    ERR_USER_ALREADY_SIGNED_ON((short) 16004),

    /**
     * Invalid sign-on, Please try again.
     */
    ERR_INVALID_SIGNON((short) 16006),

    /**
     * Signing on to the trading system is restricted. Please try later on.
     */
    ERR_SIGNON_NOT_POSSIBLE((short) 16007),

    /**
     * Trading Member does not exist in the system.
     */
    ERR_INVALID_BROKER_OR_BRANCH((short) 16041),

    /**
     * Dealer does not exist in the system.
     */
    ERR_USER_NOT_FOUND((short) 16042),

    /**
     * Program error.
     */
    ERR_PROGRAM_ERROR((short) 16056),

    /**
     * System could not complete your transaction - ADMIN notified.
     */
    ERR_SYSTEM_ERROR((short) 16104),

    /**
     * System not able to complete your request. Please try again.
     */
    ERR_CANT_COMPLETE_YOUR_REQUEST((short) 16123),

    /**
     * This Dealer is disabled. Please call the Exchange.
     */
    ERR_USER_IS_DISABLED((short) 16134),

    /**
     * Invalid Dealer ID entered.
     */
    ERR_INVALID_USER_ID((short) 16148),

    /**
     * Invalid Trader ID entered.
     */
    ERR_INVALID_TRADER_ID((short) 16154),

    /**
     * The broker is not active.
     */
    ERR_BROKER_NOT_ACTIVE((short) 16285),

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
     * Security is unavailable for trading at this time. Please try later.
     */
    SECURITY_NOT_AVAILABLE((short) 16035),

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
     * Function Not Available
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
     * Order priced ATO cannot be entered when a Security is open.
     */
    OE_ATO_IN_OPEN((short) 16169),

    /**
     * Order Entry or Modification or Cancellation not allowed in preopen.
     */
    ORD_NOT_ALLOWED_IN_PREOPEN((short) 16196),

    /**
     * Order Entry or Modification or Cancellation not allowed in preclose.
     */
    ORD_NOT_ALLOWED_IN_PRECLOSE((short) 16197),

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
     * GTC GTD or Days orders are Not Allowed during Post Close.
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
     * The security has not yet been admitted for trading.
     */
    OE_SECURITY_NOT_ADMITTED((short) 16279),

    /**
     * The security has matured.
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
     * The order price is out of the day's price range.
     */
    OE_PRICE_EXCEEDS_DAY_MIN_MAX((short) 16284),

    /**
     * System is in a wrong state to make the requested change.
     */
    E_SYSTEM_WRONG_STATE((short) 16300),

    /**
     * The auction is pending.
     */
    OE_AUCTION_PENDING((short) 16303),

    /**
     * The order has been canceled due to quantity freeze.
     */
    OE_QTY_FREEZE_CAN((short) 16307),

    /**
     * The order has been canceled due to price freeze.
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
     * The Auction period will cross market close time.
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
     * MF attribute not allowed at Security level.
     */
    OE_NO_MF_ATTRIB_1((short) 16320),

    /**
     * MF quantity is greater than disclosed quantity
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
     * Disclosed quantity is greater than Original quantity.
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
     * Trading Member not permitted in the market.
     */
    OE_BROKER_NOT_PERMITTED((short) 16329),

    /**
     * Security is suspended.
     */
    OE_IS_SUSPENDED((short) 16330),

    /**
     * Branch Order Value Limit has been exceeded.
     */
    OE_BRANCH_LIMIT_EXCEEDED((short) 16333),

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
     * Security is in preopen.
     */
    OE_SECURITY_IN_PREOPEN((short) 16369),

    /**
     * Order entry not allowed for user as it is of inquiry type.
     */
    OE_INQ_NOT_ALLOWED((short) 16372),

    /**
     * Security not allowed to trader in.
     */
    OE_SECURITY_INELIGIBLE((short) 16387),

    /**
     * When Preopen/ preclose unmatched orders are cancelled by the system after preopen session ends.
     */
    ERR_FOK_ORDER_CANCELLED((short) 16388),

    /**
     * Turnover limit not provided. Please contact Exchange.
     */
    TURNOVER_LIMIT_NOT_PROVIDED((short) 16392),

    /**
     * DQ is less than minimum quantity allowed.
     */
    OE_MAX_DQ_ALLOWED((short) 16400),

    /**
     * Order has been cancelled due to freeze admin suspension.
     */
    OE_ADMIN_SUSP_CAN((short) 16404),

    /**
     * BUY - SELL type entered is invalid.
     */
    E_INVALID_BUY_SELL_TYPE((short) 16405),

    /**
     * Pro Cli field is invalid (something other than Pro - 2 or Cli - 1)
     */
    E_INVALID_PRO_CLIENT((short) 16414),

    /**
     * Invalid combination of book type and instructions (order_type).
     */
    E_INVALID_INSTRUCTIONS((short) 16415),

    /**
     * Invalid combination of mf/aon/disclosed volume.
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
     * Orders attribute are not allowed in preopen/preclose.
     */
    ORD_ATTRIBUTE_NOT_ALLOWED_IN_PREOPEN_PRECLOSE((short) 16438),

    /**
     * GTD is greater than Maturity date.
     */
    E_GTD_GT_MATURITY((short) 16440),

    /**
     * DQ orders are not allowed in preopen.
     */
    E_DQ_ORD_NOT_ALLOWED_POPEN((short) 16441),

    /**
     * ST orders are not allowed in preopen.
     */
    E_ST_ORD_NOT_ALLOWED_POPEN((short) 16442),

    /**
     * Order value exceeds the order limit value.
     */
    E_ORD_LIM_EXCEEDS_ORD_VAL_LIM((short) 16443),

    /**
     * User Order value limit exceeded.
     */
    ERR_USR_ORD_VALUE_LIMIT_EXCEEDED((short) 16444),

    /**
     * Stop Loss orders are not allowed.
     */
    SL_NOT_ALLOWED((short) 16445),

    /**
     * Market If Touched orders are not allowed.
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
     * Ex/Pl not allowed.
     */
    E_NOT_ALLOWED((short) 16500),

    /**
     * Invalid ExPl flag value.
     */
    E_INVALID_EX_PL_CHAR((short) 16501),

    /**
     * Ex/Pl rejection not allowed.
     */
    E_REJECTION_NOT_ALLOWED((short) 16513),

    /**
     * Not modifiable.
     */
    E_NOT_MODIFIABLE((short) 16514),

    /**
     * Clearing member, Trading Member link not found.
     */
    E_TM_CM_DOES_NOT_EXIST((short) 16518),

    /**
     * Not a clearing member.
     */
    E_NOT_CLG_MEM((short) 16521),

    /**
     * User in not a corporate manager.
     */
    E_USER_NOT_CORP_MGR((short) 16523),

    /**
     * Not a valid derivative security.
     */
    E_NOT_VALID_FO_SECURITY((short) 16529),

    /**
     * Clearing member Participant link not found.
     */
    E_PM_CM_INVALID((short) 16532),

    /**
     * Enter either TM or Participant.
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
     * Trading Member not permitted in Futures.
     */
    E_BROKER_NOT_PERMITTED_IN_FUT((short) 16554),

    /**
     * Trading Member not permitted in Options.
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
     * Cli A/c number cannot be modified as trading member ID.
     */
    E_INVALID_CLI_AC((short) 16632),

    /**
     * Futures buy branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_FUT_BUY_EXCEEDED((short) 16636),

    /**
     * Futures sell branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_FUT_SELL_EXCEEDED((short) 16637),

    /**
     * Options buy branch Order Value Limit has been exceeded.
     */
    E_BR_ORD_LIMIT_OPT_BUY_EXCEEDED((short) 16638),

    /**
     * Options sell branch Order Value Limit has been exceeded.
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
     * Market order not allowed for Algo order.
     */
    ERROR_ALGO_MKT_NOT_ALLOWED((short) 16732),

    /**
     * Invalid NNF Id
     */
    ERROR_INVALID_NNFID_REJECTION((short) 16733),

    /**
     * Order Entered has invalid data.
     */
    E_VC_ORDER_REJECTED((short) 16793),

    /**
     * Order Entered has invalid data.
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
     * The account is debarred from trading.
     */
    E_ACCOUNT_DEBARRED((short) 16807),

    /**
     * Order Rejected as user has no trading rights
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
