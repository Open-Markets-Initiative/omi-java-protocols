package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

/**
 * Status code, referring to the Error Message Table.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum WideStatusCode {

    /**
     * Succeed
     */
    SUCCEED(0),

    /**
     * Trading Time Over
     */
    TRADING_TIME_OVER(1),

    /**
     * Order acceptance not yet started or trading halt or order not yet accepted during receiving order stage
     */
    ORDER_ACCEPTANCE_NOT_YET_STARTED_OR_TRADING_HALT(2),

    /**
     * Price Quote Not Yet Accepted
     */
    PRICE_QUOTE_NOT_YET_ACCEPTED(3),

    /**
     * In Processing No Order Accepted For The Time Being
     */
    IN_PROCESSING_NO_ORDER_ACCEPTED_FOR_THE_TIME_BEING(4),

    /**
     * No Such Order No
     */
    NO_SUCH_ORDER_NO(5),

    /**
     * Order Or Quote Filled
     */
    ORDER_OR_QUOTE_FILLED(6),

    /**
     * Order Or Quote Cancelled
     */
    ORDER_OR_QUOTE_CANCELLED(7),

    /**
     * Stop Order
     */
    STOP_ORDER(8),

    /**
     * Order Limit
     */
    ORDER_LIMIT(9),

    /**
     * Order not in the book; cancel or decrease or modify not allowed
     */
    ORDER_NOT_IN_THE_BOOK(10),

    /**
     * Exec Type Error
     */
    EXEC_TYPE_ERROR(11),

    /**
     * Broker Id Error
     */
    BROKER_ID_ERROR(12),

    /**
     * Branch No Error
     */
    BRANCH_NO_ERROR(13),

    /**
     * 1 Investor Acct No Error 2 The Investor Account Is Not Opened In Nbt
     */
    INVESTOR_ACCOUNT_ERROR(14),

    /**
     * Investor Id Code Error
     */
    INVESTOR_ID_CODE_ERROR(15),

    /**
     * Reject Delete Or Modify Order During Non Cancel Period
     */
    REJECT_DELETE_OR_MODIFY_ORDER_DURING_NON_CANCEL_PERIOD(16),

    /**
     * Duplicate Order No Or Quote No
     */
    DUPLICATE_ORDER_NO_OR_QUOTE_NO(17),

    /**
     * Order No Or Quote No Error
     */
    ORDER_NO_OR_QUOTE_NO_ERROR(18),

    /**
     * The Same Side Order Not Exist
     */
    THE_SAME_SIDE_ORDER_NOT_EXIST(19),

    /**
     * Product Id Error
     */
    PRODUCT_ID_ERROR(20),

    /**
     * Exceeding rise/fall limit
     */
    EXCEEDING_RISEFALL_LIMIT(21),

    /**
     * Order Quantity Error
     */
    ORDER_QUANTITY_ERROR(22),

    /**
     * Price inquiry not accepted yet, or price is at rise/fall limit, price inquiry not accepted
     */
    PRICE_INQUIRY_NOT_ACCEPTED_YET_OR_PRICE_IS_AT_RISEFALL_LIMIT_PRICE_INQUIRY_NOT_ACCEPTED(23),

    /**
     * Buy Sell Error
     */
    BUY_SELL_ERROR(24),

    /**
     * Ord Type Error
     */
    ORD_TYPE_ERROR(25),

    /**
     * Order Type And Price Not Matched
     */
    ORDER_TYPE_AND_PRICE_NOT_MATCHED(26),

    /**
     * Time In Force Error
     */
    TIME_IN_FORCE_ERROR(27),

    /**
     * Position Effect Error
     */
    POSITION_EFFECT_ERROR(28),

    /**
     * Price And Tick Size Not Matched
     */
    PRICE_AND_TICK_SIZE_NOT_MATCHED(29),

    /**
     * Product Expired
     */
    PRODUCT_EXPIRED(30),

    /**
     * Broker ID, product group, and market maker’s account No. inconsistent
     */
    BROKER_ID_PRODUCT_GROUP_AND_MARKET_MAKERS_ACCOUNT_NO_INCONSISTENT(31),

    /**
     * Decrease successful, but the change requested is greater than the unfilled part that can be decreased of the original order. This is a warning.
     */
    DECREASE_SUCCESSFUL_BUT_REQUESTED_MORE_THAN_THE_DECREASABLE_UNFILLED_PART(32),

    /**
     * Quoted bid/ask price may not exceed the spread limit of the product
     */
    QUOTED_BIDASK_PRICE_MAY_NOT_EXCEED_THE_SPREAD_LIMIT_OF_THE_PRODUCT(33),

    /**
     * Bid Price Exceeding Ask Price
     */
    BID_PRICE_EXCEEDING_ASK_PRICE(34),

    /**
     * The remaining quantity of the unmodified side is zero (single-side quote order modification)
     */
    REMAINING_QUANTITY_OF_THE_UNMODIFIED_SIDE_IS_ZERO(35),

    /**
     * The Unfilled Part Of The One Way Quote Is Less Than The Minimum Quantity Limit
     */
    THE_UNFILLED_PART_OF_THE_ONE_WAY_QUOTE_IS_LESS_THAN_THE_MINIMUM_QUANTITY_LIMIT(36),

    /**
     * Price inquiry already present; new inquiry not accepted
     */
    PRICE_INQUIRY_ALREADY_PRESENT(37),

    /**
     * Market order(and MWP) does not accept ROD
     */
    MARKET_ORDERAND_MWP_DOES_NOT_ACCEPT_ROD(38),

    /**
     * Decrease Quantity Error
     */
    DECREASE_QUANTITY_ERROR(39),

    /**
     * Price error (single-side quote order modification)
     */
    PRICE_ERROR_SINGLE_SIDE_QUOTE_ORDER_MODIFICATION(40),

    /**
     * Settlement Month Error
     */
    SETTLEMENT_MONTH_ERROR(41),

    /**
     * Strike Price Error
     */
    STRIKE_PRICE_ERROR(42),

    /**
     * Clearing Member Id Error
     */
    CLEARING_MEMBER_ID_ERROR(43),

    /**
     * order_source error
     */
    ORDER_SOURCE_ERROR(44),

    /**
     * info_source error
     */
    INFO_SOURCE_ERROR(45),

    /**
     * Disable Kill Switch Operation Error
     */
    DISABLE_KILL_SWITCH_OPERATION_ERROR(46),

    /**
     * Reject the leaves quantity due to the simulated matched price reached the upper (lower) limit of the dynamic price banding.
     */
    LEAVES_QUANTITY_REJECTED_AT_THE_DYNAMIC_PRICE_BANDING_LIMIT(47),

    /**
     * Status 48 means this report will disclose the upper or lower limit price of dynamic price banding when leaves quantity rejected due to the simulated matched price reached the upper (lower) limit of the dynamic price banding.
     */
    DYNAMIC_PRICE_BANDING_LIMIT_PRICE_DISCLOSURE(48),

    /**
     * Fok Not Filled And Deleted By System
     */
    FOK_NOT_FILLED_AND_DELETED_BY_SYSTEM(51),

    /**
     * Ioc Is Partially Filled
     */
    IOC_IS_PARTIALLY_FILLED(52),

    /**
     * Ioc Not Filled And Deleted By System
     */
    IOC_NOT_FILLED_AND_DELETED_BY_SYSTEM(53),

    /**
     * Delete The Order Because Of Cod
     */
    DELETE_THE_ORDER_BECAUSE_OF_COD(54),

    /**
     * Buy/sell code of cancel/decrease order not matching original order
     */
    BUYSELL_CODE_OF_CANCELDECREASE_ORDER_NOT_MATCHING_ORIGINAL_ORDER(61),

    /**
     * Product ID of cancel/decrease order not matching original order
     */
    PRODUCT_ID_OF_CANCELDECREASE_ORDER_NOT_MATCHING_ORIGINAL_ORDER(62),

    /**
     * Modify Price Of Ioc Order Not Allowed
     */
    MODIFY_PRICE_OF_IOC_ORDER_NOT_ALLOWED(63),

    /**
     * Order Partially Traded Modify To Market Fok Order Or Mwp Fok Order Is Not Allowed
     */
    ORDER_PARTIALLY_TRADED_MODIFY_TO_MARKET_FOK_ORDER_OR_MWP_FOK_ORDER_IS_NOT_ALLOWED(64),

    /**
     * Kill Switch In Operation The Order Execution Type Is Not Allowed
     */
    KILL_SWITCH_IN_OPERATION_THE_ORDER_EXECUTION_TYPE_IS_NOT_ALLOWED(65),

    /**
     * No Such Contract
     */
    NO_SUCH_CONTRACT(77),

    /**
     * Order Of This Contract Is Restricted For This Account Code
     */
    ORDER_OF_THIS_CONTRACT_IS_RESTRICTED_FOR_THIS_ACCOUNT_CODE(78),

    /**
     * Order Deleted Due To Trading Suspension Or Order Acceptance Before Collective Bidding
     */
    ORDER_DELETED_DUE_TO_TRADING_SUSPENSION_OR_ORDER_ACCEPTANCE_BEFORE_COLLECTIVE_BIDDING(79),

    /**
     * Fcm Is Not Yet Approved To Trade This Product Or Execute The Function
     */
    FCM_IS_NOT_YET_APPROVED_TO_TRADE_THIS_PRODUCT_OR_EXECUTE_THE_FUNCTION(80),

    /**
     * Too Many Errors
     */
    TOO_MANY_ERRORS(89),

    /**
     * Message Time Out
     */
    MESSAGE_TIME_OUT(91),

    /**
     * Message Length Error
     */
    MESSAGE_LENGTH_ERROR(92),

    /**
     * Message Format Error
     */
    MESSAGE_FORMAT_ERROR(93),

    /**
     * Major Error
     */
    MAJOR_ERROR(99),

    /**
     * Illegal File Code
     */
    ILLEGAL_FILE_CODE(110),

    /**
     * Wrong File Request Range
     */
    WRONG_FILE_REQUEST_RANGE(113),

    /**
     * File Is Not Ready
     */
    FILE_IS_NOT_READY(114),

    /**
     * File Is Ready But Empty
     */
    FILE_IS_READY_BUT_EMPTY(117),

    /**
     * File Not Found For Broker
     */
    FILE_NOT_FOUND_FOR_BROKER(120),

    /**
     * Illegal Time To Get File
     */
    ILLEGAL_TIME_TO_GET_FILE(121),

    /**
     * fcm_unique_id or serial no duplicate
     */
    FCM_UNIQUE_ID_OR_SERIAL_NO_DUPLICATE(150),

    /**
     * Product Can Not Block Trade
     */
    PRODUCT_CAN_NOT_BLOCK_TRADE(151),

    /**
     * Block Trade Order Quantity Error
     */
    BLOCK_TRADE_ORDER_QUANTITY_ERROR(152),

    /**
     * Invalid prod_count
     */
    INVALID_PROD_COUNT_IN_COMBINE_PRODUCT_BLOCK_TRADE(153),

    /**
     * prod_count is not match with the number of legs in a block trade order
     */
    PROD_COUNT_IS_NOT_MATCH_WITH_THE_NUMBER_OF_LEGS_IN_A_BLOCK_TRADE_ORDER(154),

    /**
     * invalid fcm_unique_id or serial no
     */
    INVALID_FCM_UNIQUE_ID_OR_SERIAL_NO(155),

    /**
     * Block Trade Id Duplicate
     */
    BLOCK_TRADE_ID_DUPLICATE(156),

    /**
     * Invalid Block Trade Id
     */
    INVALID_BLOCK_TRADE_ID(157),

    /**
     * Invalid participant_fcm_count
     */
    INVALID_PARTICIPANT_FCM_COUNT(158),

    /**
     * participant_fcm_count is not consistent with participant_fcm_id list
     */
    PARTICIPANT_FCM_COUNT_IS_NOT_CONSISTENT_WITH_PARTICIPANT_FCM_ID_LIST(159),

    /**
     * participant_fcm_id error
     */
    PARTICIPANT_FCM_ID_ERROR(160),

    /**
     * Invalid prod_count
     */
    INVALID_PROD_COUNT_OF_B21_XB_21(161),

    /**
     * Block Trade Id Does Not Exist
     */
    BLOCK_TRADE_ID_DOES_NOT_EXIST(162),

    /**
     * Negotiated Block Trade Success
     */
    NEGOTIATED_BLOCK_TRADE_SUCCESS(163),

    /**
     * Negotiated Block Trade Fail
     */
    NEGOTIATED_BLOCK_TRADE_FAIL(164),

    /**
     * Negotiated Block Trade Calcelled
     */
    NEGOTIATED_BLOCK_TRADE_CALCELLED(165),

    /**
     * Negotiated Block Trade Wait Fcm To Comfirm Order
     */
    NEGOTIATED_BLOCK_TRADE_WAIT_FCM_TO_COMFIRM_ORDER(166),

    /**
     * fcm_id not matching represent FCM
     */
    FCM_ID_NOT_MATCHING_REPRESENT_FCM(167),

    /**
     * symbol_type error
     */
    SYMBOL_TYPE_ERROR(168),

    /**
     * Invalid order_count of negotiated block trade confirm input
     */
    INVALID_ORDER_COUNT_OF_NEGOTIATED_BLOCK_TRADE_CONFIRM_INPUT(169),

    /**
     * number of orders in B31/XB31 is not consistent with order_count field
     */
    NUMBER_OF_ORDERS_IN_B31_XB_31_IS_NOT_CONSISTENT_WITH_ORDER_COUNT_FIELD(170),

    /**
     * Negotiated Block Trade Is Not In The Status Of Waiting For Confirm Input
     */
    NEGOTIATED_BLOCK_TRADE_IS_NOT_IN_THE_STATUS_OF_WAITING_FOR_CONFIRM_INPUT(171),

    /**
     * investor_acno duplicate in negotiated block trade confirm input
     */
    INVESTOR_ACNO_DUPLICATE_IN_NEGOTIATED_BLOCK_TRADE_CONFIRM_INPUT(172),

    /**
     * Negotiated Block Trade Timed Out
     */
    NEGOTIATED_BLOCK_TRADE_TIMED_OUT(175),

    /**
     * The confirm input data is not consistent with B21/XB21 registered data
     */
    THE_CONFIRM_INPUT_DATA_IS_NOT_CONSISTENT_WITH_B21_XB_21_REGISTERED_DATA(176),

    /**
     * Negotiated Block Trade Beyond The Position Limit
     */
    NEGOTIATED_BLOCK_TRADE_BEYOND_THE_POSITION_LIMIT(177),

    /**
     * Illegal Source Id
     */
    ILLEGAL_SOURCE_ID(186),

    /**
     * Significant system time error. This is a warning.
     */
    SIGNIFICANT_SYSTEM_TIME_ERROR(200),

    /**
     * “append_no” ERROR
     */
    APPEND_NO_ERROR(201),

    /**
     * “fcm_id” ERROR
     */
    FCM_ID_ERROR(202),

    /**
     * “ap_code” ERROR
     */
    AP_CODE_ERROR(203),

    /**
     * “key_value” ERROR
     */
    KEY_VALUE_ERROR(204),

    /**
     * “session_id” ERROR
     */
    SESSION_ID_ERROR(205),

    /**
     * “system_type” ERROR
     */
    SYSTEM_TYPE_ERROR(206),

    /**
     * “MsgSeqNum” ERROR
     */
    MSG_SEQ_NUM_ERROR(207),

    /**
     * “target_id” ERROR
     */
    TARGET_ID_ERROR(208),

    /**
     * flow_group_no ERROR
     */
    FLOW_GROUP_NO_ERROR(209),

    /**
     * Subscription Request Type Error
     */
    SUBSCRIPTION_REQUEST_TYPE_ERROR(210),

    /**
     * Msg Type Ext Error
     */
    MSG_TYPE_EXT_ERROR(220),

    /**
     * part_id ERROR
     */
    PART_ID_ERROR(221),

    /**
     * Session Exceeds The Flow Limit
     */
    SESSION_EXCEEDS_THE_FLOW_LIMIT(240),

    /**
     * a session exceeds flow limit continuously, system will lock this session for a period of time.
     */
    SESSION_EXCEEDS_FLOW_LIMIT_CONTINUOUSLY_AND_IS_LOCKED(241),

    /**
     * The difference between msg_time of R01/R31/RX01 and TAIFEX trading system's R01/R31/RX01 receiving time is larger than “cancel_order_sec” value. This order will be rejected. TAIFEX will not check status_code=242 when ExecType=4.
     */
    ORDER_OLDER_THAN_CANCEL_ORDER_SEC_AND_REJECTED(242),

    /**
     * session reach 80% of the flow limit. This is a warning.
     */
    SESSION_REACH_80_OF_THE_FLOW_LIMIT(248),

    /**
     * session reach 90% of the flow limit. This is a warning.
     */
    SESSION_REACH_90_OF_THE_FLOW_LIMIT(249),

    /**
     * The difference between msg_time of R01/R31/RX01 and TAIFEX trading system's R01/R31/RX01 receiving time is larger than 2 seconds. This is a warning.
     */
    ORDER_OLDER_THAN_TWO_SECONDS(250),

    /**
     * The Flex Contract Has Been Resubmitted
     */
    THE_FLEX_CONTRACT_HAS_BEEN_RESUBMITTED(300),

    /**
     * Due to undetermined OI for today, please submit the FLEX contract application after OI confirmation.
     */
    OPEN_INTEREST_FOR_TODAY_UNDETERMINED(301),

    /**
     * The Flex Contract Is Listed For Trading
     */
    THE_FLEX_CONTRACT_IS_LISTED_FOR_TRADING(302),

    /**
     * Incorrect Expiration Date For The Flex Contract
     */
    INCORRECT_EXPIRATION_DATE_FOR_THE_FLEX_CONTRACT(303),

    /**
     * Duplicate Unique Id Of A Security Definition Request For The Flex Contract
     */
    DUPLICATE_UNIQUE_ID_OF_A_SECURITY_DEFINITION_REQUEST_FOR_THE_FLEX_CONTRACT(304),

    /**
     * Exceeding The Flex Contract Limit
     */
    EXCEEDING_THE_FLEX_CONTRACT_LIMIT(305),

    /**
     * No Record Of Successful Flex Contract Application Was Found
     */
    NO_RECORD_OF_SUCCESSFUL_FLEX_CONTRACT_APPLICATION_WAS_FOUND(306),

    /**
     * Non Flexible Contract Application Period
     */
    NON_FLEXIBLE_CONTRACT_APPLICATION_PERIOD(310),

    /**
     * The Proprietary Trading Account Has Not Been Approved To Apply For Flex Contracts
     */
    THE_PROPRIETARY_TRADING_ACCOUNT_HAS_NOT_BEEN_APPROVED_TO_APPLY_FOR_FLEX_CONTRACTS(311),

    /**
     * The Fcm Account Has Not Been Approved To Apply For Flex Contracts
     */
    THE_FCM_ACCOUNT_HAS_NOT_BEEN_APPROVED_TO_APPLY_FOR_FLEX_CONTRACTS(312),

    /**
     * Incorrect Coverage Range For The Flex Contract
     */
    INCORRECT_COVERAGE_RANGE_FOR_THE_FLEX_CONTRACT(313),

    /**
     * Invalid strike_price for the FLEX contract.
     */
    INVALID_STRIKE_PRICE_FOR_THE_FLEX_CONTRACT(314),

    /**
     * Invalid Security Request Type For The Flex Contract
     */
    INVALID_SECURITY_REQUEST_TYPE_FOR_THE_FLEX_CONTRACT(315),

    /**
     * Invalid Application Type For The Flex Contract
     */
    INVALID_APPLICATION_TYPE_FOR_THE_FLEX_CONTRACT(316),

    /**
     * Invalid Type For The Flex Contract
     */
    INVALID_TYPE_FOR_THE_FLEX_CONTRACT(317),

    /**
     * “expiry_type” ERROR
     */
    EXPIRY_TYPE_ERROR(318),

    /**
     * “call_put_code” ERROR
     */
    CALL_PUT_CODE_ERROR(319);

    private static final WideStatusCode[] VALUES = values();

    private final int wire;

    WideStatusCode(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static WideStatusCode get(int wire) {
        for (WideStatusCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
