package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Status code, referring to the Error Message Table.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum WideStatusCode {

    /**
     * Succeed
     */
    SUCCEED(0, "Succeed"),

    /**
     * Trading Time Over
     */
    TRADING_TIME_OVER(1, "Trading Time Over"),

    /**
     * Order acceptance not yet started or trading halt or order not yet accepted during receiving order stage
     */
    ORDER_ACCEPTANCE_NOT_YET_STARTED_OR_TRADING_HALT(2, "Order acceptance not yet started or trading halt or order not yet accepted during receiving order stage"),

    /**
     * Price Quote Not Yet Accepted
     */
    PRICE_QUOTE_NOT_YET_ACCEPTED(3, "Price Quote Not Yet Accepted"),

    /**
     * In Processing No Order Accepted For The Time Being
     */
    IN_PROCESSING_NO_ORDER_ACCEPTED_FOR_THE_TIME_BEING(4, "In Processing No Order Accepted For The Time Being"),

    /**
     * No Such Order No
     */
    NO_SUCH_ORDER_NO(5, "No Such Order No"),

    /**
     * Order Or Quote Filled
     */
    ORDER_OR_QUOTE_FILLED(6, "Order Or Quote Filled"),

    /**
     * Order Or Quote Cancelled
     */
    ORDER_OR_QUOTE_CANCELLED(7, "Order Or Quote Cancelled"),

    /**
     * Stop Order
     */
    STOP_ORDER(8, "Stop Order"),

    /**
     * Order Limit
     */
    ORDER_LIMIT(9, "Order Limit"),

    /**
     * Order not in the book; cancel or decrease or modify not allowed
     */
    ORDER_NOT_IN_THE_BOOK(10, "Order not in the book; cancel or decrease or modify not allowed"),

    /**
     * Exec Type Error
     */
    EXEC_TYPE_ERROR(11, "Exec Type Error"),

    /**
     * Broker Id Error
     */
    BROKER_ID_ERROR(12, "Broker Id Error"),

    /**
     * Branch No Error
     */
    BRANCH_NO_ERROR(13, "Branch No Error"),

    /**
     * 1 Investor Acct No Error 2 The Investor Account Is Not Opened In Nbt
     */
    INVESTOR_ACCOUNT_ERROR(14, "1 Investor Acct No Error 2 The Investor Account Is Not Opened In Nbt"),

    /**
     * Investor Id Code Error
     */
    INVESTOR_ID_CODE_ERROR(15, "Investor Id Code Error"),

    /**
     * Reject Delete Or Modify Order During Non Cancel Period
     */
    REJECT_DELETE_OR_MODIFY_ORDER_DURING_NON_CANCEL_PERIOD(16, "Reject Delete Or Modify Order During Non Cancel Period"),

    /**
     * Duplicate Order No Or Quote No
     */
    DUPLICATE_ORDER_NO_OR_QUOTE_NO(17, "Duplicate Order No Or Quote No"),

    /**
     * Order No Or Quote No Error
     */
    ORDER_NO_OR_QUOTE_NO_ERROR(18, "Order No Or Quote No Error"),

    /**
     * The Same Side Order Not Exist
     */
    THE_SAME_SIDE_ORDER_NOT_EXIST(19, "The Same Side Order Not Exist"),

    /**
     * Product Id Error
     */
    PRODUCT_ID_ERROR(20, "Product Id Error"),

    /**
     * Exceeding rise/fall limit
     */
    EXCEEDING_RISEFALL_LIMIT(21, "Exceeding rise/fall limit"),

    /**
     * Order Quantity Error
     */
    ORDER_QUANTITY_ERROR(22, "Order Quantity Error"),

    /**
     * Price inquiry not accepted yet, or price is at rise/fall limit, price inquiry not accepted
     */
    PRICE_INQUIRY_NOT_ACCEPTED_YET_OR_PRICE_IS_AT_RISEFALL_LIMIT_PRICE_INQUIRY_NOT_ACCEPTED(23, "Price inquiry not accepted yet, or price is at rise/fall limit, price inquiry not accepted"),

    /**
     * Buy Sell Error
     */
    BUY_SELL_ERROR(24, "Buy Sell Error"),

    /**
     * Ord Type Error
     */
    ORD_TYPE_ERROR(25, "Ord Type Error"),

    /**
     * Order Type And Price Not Matched
     */
    ORDER_TYPE_AND_PRICE_NOT_MATCHED(26, "Order Type And Price Not Matched"),

    /**
     * Time In Force Error
     */
    TIME_IN_FORCE_ERROR(27, "Time In Force Error"),

    /**
     * Position Effect Error
     */
    POSITION_EFFECT_ERROR(28, "Position Effect Error"),

    /**
     * Price And Tick Size Not Matched
     */
    PRICE_AND_TICK_SIZE_NOT_MATCHED(29, "Price And Tick Size Not Matched"),

    /**
     * Product Expired
     */
    PRODUCT_EXPIRED(30, "Product Expired"),

    /**
     * Broker ID, product group, and market maker’s account No. inconsistent
     */
    BROKER_ID_PRODUCT_GROUP_AND_MARKET_MAKERS_ACCOUNT_NO_INCONSISTENT(31, "Broker ID, product group, and market maker\u2019s account No. inconsistent"),

    /**
     * Decrease successful, but the change requested is greater than the unfilled part that can be decreased of the original order. This is a warning.
     */
    DECREASE_SUCCESSFUL_BUT_REQUESTED_MORE_THAN_THE_DECREASABLE_UNFILLED_PART(32, "Decrease successful, but the change requested is greater than the unfilled part that can be decreased of the original order. This is a warning."),

    /**
     * Quoted bid/ask price may not exceed the spread limit of the product
     */
    QUOTED_BIDASK_PRICE_MAY_NOT_EXCEED_THE_SPREAD_LIMIT_OF_THE_PRODUCT(33, "Quoted bid/ask price may not exceed the spread limit of the product"),

    /**
     * Bid Price Exceeding Ask Price
     */
    BID_PRICE_EXCEEDING_ASK_PRICE(34, "Bid Price Exceeding Ask Price"),

    /**
     * The remaining quantity of the unmodified side is zero (single-side quote order modification)
     */
    REMAINING_QUANTITY_OF_THE_UNMODIFIED_SIDE_IS_ZERO(35, "The remaining quantity of the unmodified side is zero (single-side quote order modification)"),

    /**
     * The Unfilled Part Of The One Way Quote Is Less Than The Minimum Quantity Limit
     */
    THE_UNFILLED_PART_OF_THE_ONE_WAY_QUOTE_IS_LESS_THAN_THE_MINIMUM_QUANTITY_LIMIT(36, "The Unfilled Part Of The One Way Quote Is Less Than The Minimum Quantity Limit"),

    /**
     * Price inquiry already present; new inquiry not accepted
     */
    PRICE_INQUIRY_ALREADY_PRESENT(37, "Price inquiry already present; new inquiry not accepted"),

    /**
     * Market order(and MWP) does not accept ROD
     */
    MARKET_ORDERAND_MWP_DOES_NOT_ACCEPT_ROD(38, "Market order(and MWP) does not accept ROD"),

    /**
     * Decrease Quantity Error
     */
    DECREASE_QUANTITY_ERROR(39, "Decrease Quantity Error"),

    /**
     * Price error (single-side quote order modification)
     */
    PRICE_ERROR_SINGLE_SIDE_QUOTE_ORDER_MODIFICATION(40, "Price error (single-side quote order modification)"),

    /**
     * Settlement Month Error
     */
    SETTLEMENT_MONTH_ERROR(41, "Settlement Month Error"),

    /**
     * Strike Price Error
     */
    STRIKE_PRICE_ERROR(42, "Strike Price Error"),

    /**
     * Clearing Member Id Error
     */
    CLEARING_MEMBER_ID_ERROR(43, "Clearing Member Id Error"),

    /**
     * order_source error
     */
    ORDER_SOURCE_ERROR(44, "order_source error"),

    /**
     * info_source error
     */
    INFO_SOURCE_ERROR(45, "info_source error"),

    /**
     * Disable Kill Switch Operation Error
     */
    DISABLE_KILL_SWITCH_OPERATION_ERROR(46, "Disable Kill Switch Operation Error"),

    /**
     * Reject the leaves quantity due to the simulated matched price reached the upper (lower) limit of the dynamic price banding.
     */
    LEAVES_QUANTITY_REJECTED_AT_THE_DYNAMIC_PRICE_BANDING_LIMIT(47, "Reject the leaves quantity due to the simulated matched price reached the upper (lower) limit of the dynamic price banding."),

    /**
     * Status 48 means this report will disclose the upper or lower limit price of dynamic price banding when leaves quantity rejected due to the simulated matched price reached the upper (lower) limit of the dynamic price banding.
     */
    DYNAMIC_PRICE_BANDING_LIMIT_PRICE_DISCLOSURE(48, "Status 48 means this report will disclose the upper or lower limit price of dynamic price banding when leaves quantity rejected due to the simulated matched price reached the upper (lower) limit of the dynamic price banding."),

    /**
     * Fok Not Filled And Deleted By System
     */
    FOK_NOT_FILLED_AND_DELETED_BY_SYSTEM(51, "Fok Not Filled And Deleted By System"),

    /**
     * Ioc Is Partially Filled
     */
    IOC_IS_PARTIALLY_FILLED(52, "Ioc Is Partially Filled"),

    /**
     * Ioc Not Filled And Deleted By System
     */
    IOC_NOT_FILLED_AND_DELETED_BY_SYSTEM(53, "Ioc Not Filled And Deleted By System"),

    /**
     * Delete The Order Because Of Cod
     */
    DELETE_THE_ORDER_BECAUSE_OF_COD(54, "Delete The Order Because Of Cod"),

    /**
     * Buy/sell code of cancel/decrease order not matching original order
     */
    BUYSELL_CODE_OF_CANCELDECREASE_ORDER_NOT_MATCHING_ORIGINAL_ORDER(61, "Buy/sell code of cancel/decrease order not matching original order"),

    /**
     * Product ID of cancel/decrease order not matching original order
     */
    PRODUCT_ID_OF_CANCELDECREASE_ORDER_NOT_MATCHING_ORIGINAL_ORDER(62, "Product ID of cancel/decrease order not matching original order"),

    /**
     * Modify Price Of Ioc Order Not Allowed
     */
    MODIFY_PRICE_OF_IOC_ORDER_NOT_ALLOWED(63, "Modify Price Of Ioc Order Not Allowed"),

    /**
     * Order Partially Traded Modify To Market Fok Order Or Mwp Fok Order Is Not Allowed
     */
    ORDER_PARTIALLY_TRADED_MODIFY_TO_MARKET_FOK_ORDER_OR_MWP_FOK_ORDER_IS_NOT_ALLOWED(64, "Order Partially Traded Modify To Market Fok Order Or Mwp Fok Order Is Not Allowed"),

    /**
     * Kill Switch In Operation The Order Execution Type Is Not Allowed
     */
    KILL_SWITCH_IN_OPERATION_THE_ORDER_EXECUTION_TYPE_IS_NOT_ALLOWED(65, "Kill Switch In Operation The Order Execution Type Is Not Allowed"),

    /**
     * No Such Contract
     */
    NO_SUCH_CONTRACT(77, "No Such Contract"),

    /**
     * Order Of This Contract Is Restricted For This Account Code
     */
    ORDER_OF_THIS_CONTRACT_IS_RESTRICTED_FOR_THIS_ACCOUNT_CODE(78, "Order Of This Contract Is Restricted For This Account Code"),

    /**
     * Order Deleted Due To Trading Suspension Or Order Acceptance Before Collective Bidding
     */
    ORDER_DELETED_DUE_TO_TRADING_SUSPENSION_OR_ORDER_ACCEPTANCE_BEFORE_COLLECTIVE_BIDDING(79, "Order Deleted Due To Trading Suspension Or Order Acceptance Before Collective Bidding"),

    /**
     * Fcm Is Not Yet Approved To Trade This Product Or Execute The Function
     */
    FCM_IS_NOT_YET_APPROVED_TO_TRADE_THIS_PRODUCT_OR_EXECUTE_THE_FUNCTION(80, "Fcm Is Not Yet Approved To Trade This Product Or Execute The Function"),

    /**
     * Too Many Errors
     */
    TOO_MANY_ERRORS(89, "Too Many Errors"),

    /**
     * Message Time Out
     */
    MESSAGE_TIME_OUT(91, "Message Time Out"),

    /**
     * Message Length Error
     */
    MESSAGE_LENGTH_ERROR(92, "Message Length Error"),

    /**
     * Message Format Error
     */
    MESSAGE_FORMAT_ERROR(93, "Message Format Error"),

    /**
     * Major Error
     */
    MAJOR_ERROR(99, "Major Error"),

    /**
     * Illegal File Code
     */
    ILLEGAL_FILE_CODE(110, "Illegal File Code"),

    /**
     * Wrong File Request Range
     */
    WRONG_FILE_REQUEST_RANGE(113, "Wrong File Request Range"),

    /**
     * File Is Not Ready
     */
    FILE_IS_NOT_READY(114, "File Is Not Ready"),

    /**
     * File Is Ready But Empty
     */
    FILE_IS_READY_BUT_EMPTY(117, "File Is Ready But Empty"),

    /**
     * File Not Found For Broker
     */
    FILE_NOT_FOUND_FOR_BROKER(120, "File Not Found For Broker"),

    /**
     * Illegal Time To Get File
     */
    ILLEGAL_TIME_TO_GET_FILE(121, "Illegal Time To Get File"),

    /**
     * fcm_unique_id or serial no duplicate
     */
    FCM_UNIQUE_ID_OR_SERIAL_NO_DUPLICATE(150, "fcm_unique_id or serial no duplicate"),

    /**
     * Product Can Not Block Trade
     */
    PRODUCT_CAN_NOT_BLOCK_TRADE(151, "Product Can Not Block Trade"),

    /**
     * Block Trade Order Quantity Error
     */
    BLOCK_TRADE_ORDER_QUANTITY_ERROR(152, "Block Trade Order Quantity Error"),

    /**
     * Invalid prod_count
     */
    INVALID_PROD_COUNT_IN_COMBINE_PRODUCT_BLOCK_TRADE(153, "Invalid prod_count"),

    /**
     * prod_count is not match with the number of legs in a block trade order
     */
    PROD_COUNT_IS_NOT_MATCH_WITH_THE_NUMBER_OF_LEGS_IN_A_BLOCK_TRADE_ORDER(154, "prod_count is not match with the number of legs in a block trade order"),

    /**
     * invalid fcm_unique_id or serial no
     */
    INVALID_FCM_UNIQUE_ID_OR_SERIAL_NO(155, "invalid fcm_unique_id or serial no"),

    /**
     * Block Trade Id Duplicate
     */
    BLOCK_TRADE_ID_DUPLICATE(156, "Block Trade Id Duplicate"),

    /**
     * Invalid Block Trade Id
     */
    INVALID_BLOCK_TRADE_ID(157, "Invalid Block Trade Id"),

    /**
     * Invalid participant_fcm_count
     */
    INVALID_PARTICIPANT_FCM_COUNT(158, "Invalid participant_fcm_count"),

    /**
     * participant_fcm_count is not consistent with participant_fcm_id list
     */
    PARTICIPANT_FCM_COUNT_IS_NOT_CONSISTENT_WITH_PARTICIPANT_FCM_ID_LIST(159, "participant_fcm_count is not consistent with participant_fcm_id list"),

    /**
     * participant_fcm_id error
     */
    PARTICIPANT_FCM_ID_ERROR(160, "participant_fcm_id error"),

    /**
     * Invalid prod_count
     */
    INVALID_PROD_COUNT_OF_B21_XB_21(161, "Invalid prod_count"),

    /**
     * Block Trade Id Does Not Exist
     */
    BLOCK_TRADE_ID_DOES_NOT_EXIST(162, "Block Trade Id Does Not Exist"),

    /**
     * Negotiated Block Trade Success
     */
    NEGOTIATED_BLOCK_TRADE_SUCCESS(163, "Negotiated Block Trade Success"),

    /**
     * Negotiated Block Trade Fail
     */
    NEGOTIATED_BLOCK_TRADE_FAIL(164, "Negotiated Block Trade Fail"),

    /**
     * Negotiated Block Trade Calcelled
     */
    NEGOTIATED_BLOCK_TRADE_CALCELLED(165, "Negotiated Block Trade Calcelled"),

    /**
     * Negotiated Block Trade Wait Fcm To Comfirm Order
     */
    NEGOTIATED_BLOCK_TRADE_WAIT_FCM_TO_COMFIRM_ORDER(166, "Negotiated Block Trade Wait Fcm To Comfirm Order"),

    /**
     * fcm_id not matching represent FCM
     */
    FCM_ID_NOT_MATCHING_REPRESENT_FCM(167, "fcm_id not matching represent FCM"),

    /**
     * symbol_type error
     */
    SYMBOL_TYPE_ERROR(168, "symbol_type error"),

    /**
     * Invalid order_count of negotiated block trade confirm input
     */
    INVALID_ORDER_COUNT_OF_NEGOTIATED_BLOCK_TRADE_CONFIRM_INPUT(169, "Invalid order_count of negotiated block trade confirm input"),

    /**
     * number of orders in B31/XB31 is not consistent with order_count field
     */
    NUMBER_OF_ORDERS_IN_B31_XB_31_IS_NOT_CONSISTENT_WITH_ORDER_COUNT_FIELD(170, "number of orders in B31/XB31 is not consistent with order_count field"),

    /**
     * Negotiated Block Trade Is Not In The Status Of Waiting For Confirm Input
     */
    NEGOTIATED_BLOCK_TRADE_IS_NOT_IN_THE_STATUS_OF_WAITING_FOR_CONFIRM_INPUT(171, "Negotiated Block Trade Is Not In The Status Of Waiting For Confirm Input"),

    /**
     * investor_acno duplicate in negotiated block trade confirm input
     */
    INVESTOR_ACNO_DUPLICATE_IN_NEGOTIATED_BLOCK_TRADE_CONFIRM_INPUT(172, "investor_acno duplicate in negotiated block trade confirm input"),

    /**
     * Negotiated Block Trade Timed Out
     */
    NEGOTIATED_BLOCK_TRADE_TIMED_OUT(175, "Negotiated Block Trade Timed Out"),

    /**
     * The confirm input data is not consistent with B21/XB21 registered data
     */
    THE_CONFIRM_INPUT_DATA_IS_NOT_CONSISTENT_WITH_B21_XB_21_REGISTERED_DATA(176, "The confirm input data is not consistent with B21/XB21 registered data"),

    /**
     * Negotiated Block Trade Beyond The Position Limit
     */
    NEGOTIATED_BLOCK_TRADE_BEYOND_THE_POSITION_LIMIT(177, "Negotiated Block Trade Beyond The Position Limit"),

    /**
     * Illegal Source Id
     */
    ILLEGAL_SOURCE_ID(186, "Illegal Source Id"),

    /**
     * Significant system time error. This is a warning.
     */
    SIGNIFICANT_SYSTEM_TIME_ERROR(200, "Significant system time error. This is a warning."),

    /**
     * “append_no” ERROR
     */
    APPEND_NO_ERROR(201, "\u201Cappend_no\u201D ERROR"),

    /**
     * “fcm_id” ERROR
     */
    FCM_ID_ERROR(202, "\u201Cfcm_id\u201D ERROR"),

    /**
     * “ap_code” ERROR
     */
    AP_CODE_ERROR(203, "\u201Cap_code\u201D ERROR"),

    /**
     * “key_value” ERROR
     */
    KEY_VALUE_ERROR(204, "\u201Ckey_value\u201D ERROR"),

    /**
     * “session_id” ERROR
     */
    SESSION_ID_ERROR(205, "\u201Csession_id\u201D ERROR"),

    /**
     * “system_type” ERROR
     */
    SYSTEM_TYPE_ERROR(206, "\u201Csystem_type\u201D ERROR"),

    /**
     * “MsgSeqNum” ERROR
     */
    MSG_SEQ_NUM_ERROR(207, "\u201CMsgSeqNum\u201D ERROR"),

    /**
     * “target_id” ERROR
     */
    TARGET_ID_ERROR(208, "\u201Ctarget_id\u201D ERROR"),

    /**
     * flow_group_no ERROR
     */
    FLOW_GROUP_NO_ERROR(209, "flow_group_no ERROR"),

    /**
     * Subscription Request Type Error
     */
    SUBSCRIPTION_REQUEST_TYPE_ERROR(210, "Subscription Request Type Error"),

    /**
     * Msg Type Ext Error
     */
    MSG_TYPE_EXT_ERROR(220, "Msg Type Ext Error"),

    /**
     * part_id ERROR
     */
    PART_ID_ERROR(221, "part_id ERROR"),

    /**
     * Session Exceeds The Flow Limit
     */
    SESSION_EXCEEDS_THE_FLOW_LIMIT(240, "Session Exceeds The Flow Limit"),

    /**
     * a session exceeds flow limit continuously, system will lock this session for a period of time.
     */
    SESSION_EXCEEDS_FLOW_LIMIT_CONTINUOUSLY_AND_IS_LOCKED(241, "a session exceeds flow limit continuously, system will lock this session for a period of time."),

    /**
     * The difference between msg_time of R01/R31/RX01 and TAIFEX trading system's R01/R31/RX01 receiving time is larger than “cancel_order_sec” value. This order will be rejected. TAIFEX will not check status_code=242 when ExecType=4.
     */
    ORDER_OLDER_THAN_CANCEL_ORDER_SEC_AND_REJECTED(242, "The difference between msg_time of R01/R31/RX01 and TAIFEX trading system's R01/R31/RX01 receiving time is larger than \u201Ccancel_order_sec\u201D value. This order will be rejected. TAIFEX will not check status_code=242 when ExecType=4."),

    /**
     * session reach 80% of the flow limit. This is a warning.
     */
    SESSION_REACH_80_OF_THE_FLOW_LIMIT(248, "session reach 80% of the flow limit. This is a warning."),

    /**
     * session reach 90% of the flow limit. This is a warning.
     */
    SESSION_REACH_90_OF_THE_FLOW_LIMIT(249, "session reach 90% of the flow limit. This is a warning."),

    /**
     * The difference between msg_time of R01/R31/RX01 and TAIFEX trading system's R01/R31/RX01 receiving time is larger than 2 seconds. This is a warning.
     */
    ORDER_OLDER_THAN_TWO_SECONDS(250, "The difference between msg_time of R01/R31/RX01 and TAIFEX trading system's R01/R31/RX01 receiving time is larger than 2 seconds. This is a warning."),

    /**
     * The Flex Contract Has Been Resubmitted
     */
    THE_FLEX_CONTRACT_HAS_BEEN_RESUBMITTED(300, "The Flex Contract Has Been Resubmitted"),

    /**
     * Due to undetermined OI for today, please submit the FLEX contract application after OI confirmation.
     */
    OPEN_INTEREST_FOR_TODAY_UNDETERMINED(301, "Due to undetermined OI for today, please submit the FLEX contract application after OI confirmation."),

    /**
     * The Flex Contract Is Listed For Trading
     */
    THE_FLEX_CONTRACT_IS_LISTED_FOR_TRADING(302, "The Flex Contract Is Listed For Trading"),

    /**
     * Incorrect Expiration Date For The Flex Contract
     */
    INCORRECT_EXPIRATION_DATE_FOR_THE_FLEX_CONTRACT(303, "Incorrect Expiration Date For The Flex Contract"),

    /**
     * Duplicate Unique Id Of A Security Definition Request For The Flex Contract
     */
    DUPLICATE_UNIQUE_ID_OF_A_SECURITY_DEFINITION_REQUEST_FOR_THE_FLEX_CONTRACT(304, "Duplicate Unique Id Of A Security Definition Request For The Flex Contract"),

    /**
     * Exceeding The Flex Contract Limit
     */
    EXCEEDING_THE_FLEX_CONTRACT_LIMIT(305, "Exceeding The Flex Contract Limit"),

    /**
     * No Record Of Successful Flex Contract Application Was Found
     */
    NO_RECORD_OF_SUCCESSFUL_FLEX_CONTRACT_APPLICATION_WAS_FOUND(306, "No Record Of Successful Flex Contract Application Was Found"),

    /**
     * Non Flexible Contract Application Period
     */
    NON_FLEXIBLE_CONTRACT_APPLICATION_PERIOD(310, "Non Flexible Contract Application Period"),

    /**
     * The Proprietary Trading Account Has Not Been Approved To Apply For Flex Contracts
     */
    THE_PROPRIETARY_TRADING_ACCOUNT_HAS_NOT_BEEN_APPROVED_TO_APPLY_FOR_FLEX_CONTRACTS(311, "The Proprietary Trading Account Has Not Been Approved To Apply For Flex Contracts"),

    /**
     * The Fcm Account Has Not Been Approved To Apply For Flex Contracts
     */
    THE_FCM_ACCOUNT_HAS_NOT_BEEN_APPROVED_TO_APPLY_FOR_FLEX_CONTRACTS(312, "The Fcm Account Has Not Been Approved To Apply For Flex Contracts"),

    /**
     * Incorrect Coverage Range For The Flex Contract
     */
    INCORRECT_COVERAGE_RANGE_FOR_THE_FLEX_CONTRACT(313, "Incorrect Coverage Range For The Flex Contract"),

    /**
     * Invalid strike_price for the FLEX contract.
     */
    INVALID_STRIKE_PRICE_FOR_THE_FLEX_CONTRACT(314, "Invalid strike_price for the FLEX contract."),

    /**
     * Invalid Security Request Type For The Flex Contract
     */
    INVALID_SECURITY_REQUEST_TYPE_FOR_THE_FLEX_CONTRACT(315, "Invalid Security Request Type For The Flex Contract"),

    /**
     * Invalid Application Type For The Flex Contract
     */
    INVALID_APPLICATION_TYPE_FOR_THE_FLEX_CONTRACT(316, "Invalid Application Type For The Flex Contract"),

    /**
     * Invalid Type For The Flex Contract
     */
    INVALID_TYPE_FOR_THE_FLEX_CONTRACT(317, "Invalid Type For The Flex Contract"),

    /**
     * “expiry_type” ERROR
     */
    EXPIRY_TYPE_ERROR(318, "\u201Cexpiry_type\u201D ERROR"),

    /**
     * “call_put_code” ERROR
     */
    CALL_PUT_CODE_ERROR(319, "\u201Ccall_put_code\u201D ERROR");

    private final int wire;

    private final String description;

    WideStatusCode(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<WideStatusCode> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(SUCCEED);
            case 1 -> Optional.of(TRADING_TIME_OVER);
            case 2 -> Optional.of(ORDER_ACCEPTANCE_NOT_YET_STARTED_OR_TRADING_HALT);
            case 3 -> Optional.of(PRICE_QUOTE_NOT_YET_ACCEPTED);
            case 4 -> Optional.of(IN_PROCESSING_NO_ORDER_ACCEPTED_FOR_THE_TIME_BEING);
            case 5 -> Optional.of(NO_SUCH_ORDER_NO);
            case 6 -> Optional.of(ORDER_OR_QUOTE_FILLED);
            case 7 -> Optional.of(ORDER_OR_QUOTE_CANCELLED);
            case 8 -> Optional.of(STOP_ORDER);
            case 9 -> Optional.of(ORDER_LIMIT);
            case 10 -> Optional.of(ORDER_NOT_IN_THE_BOOK);
            case 11 -> Optional.of(EXEC_TYPE_ERROR);
            case 12 -> Optional.of(BROKER_ID_ERROR);
            case 13 -> Optional.of(BRANCH_NO_ERROR);
            case 14 -> Optional.of(INVESTOR_ACCOUNT_ERROR);
            case 15 -> Optional.of(INVESTOR_ID_CODE_ERROR);
            case 16 -> Optional.of(REJECT_DELETE_OR_MODIFY_ORDER_DURING_NON_CANCEL_PERIOD);
            case 17 -> Optional.of(DUPLICATE_ORDER_NO_OR_QUOTE_NO);
            case 18 -> Optional.of(ORDER_NO_OR_QUOTE_NO_ERROR);
            case 19 -> Optional.of(THE_SAME_SIDE_ORDER_NOT_EXIST);
            case 20 -> Optional.of(PRODUCT_ID_ERROR);
            case 21 -> Optional.of(EXCEEDING_RISEFALL_LIMIT);
            case 22 -> Optional.of(ORDER_QUANTITY_ERROR);
            case 23 -> Optional.of(PRICE_INQUIRY_NOT_ACCEPTED_YET_OR_PRICE_IS_AT_RISEFALL_LIMIT_PRICE_INQUIRY_NOT_ACCEPTED);
            case 24 -> Optional.of(BUY_SELL_ERROR);
            case 25 -> Optional.of(ORD_TYPE_ERROR);
            case 26 -> Optional.of(ORDER_TYPE_AND_PRICE_NOT_MATCHED);
            case 27 -> Optional.of(TIME_IN_FORCE_ERROR);
            case 28 -> Optional.of(POSITION_EFFECT_ERROR);
            case 29 -> Optional.of(PRICE_AND_TICK_SIZE_NOT_MATCHED);
            case 30 -> Optional.of(PRODUCT_EXPIRED);
            case 31 -> Optional.of(BROKER_ID_PRODUCT_GROUP_AND_MARKET_MAKERS_ACCOUNT_NO_INCONSISTENT);
            case 32 -> Optional.of(DECREASE_SUCCESSFUL_BUT_REQUESTED_MORE_THAN_THE_DECREASABLE_UNFILLED_PART);
            case 33 -> Optional.of(QUOTED_BIDASK_PRICE_MAY_NOT_EXCEED_THE_SPREAD_LIMIT_OF_THE_PRODUCT);
            case 34 -> Optional.of(BID_PRICE_EXCEEDING_ASK_PRICE);
            case 35 -> Optional.of(REMAINING_QUANTITY_OF_THE_UNMODIFIED_SIDE_IS_ZERO);
            case 36 -> Optional.of(THE_UNFILLED_PART_OF_THE_ONE_WAY_QUOTE_IS_LESS_THAN_THE_MINIMUM_QUANTITY_LIMIT);
            case 37 -> Optional.of(PRICE_INQUIRY_ALREADY_PRESENT);
            case 38 -> Optional.of(MARKET_ORDERAND_MWP_DOES_NOT_ACCEPT_ROD);
            case 39 -> Optional.of(DECREASE_QUANTITY_ERROR);
            case 40 -> Optional.of(PRICE_ERROR_SINGLE_SIDE_QUOTE_ORDER_MODIFICATION);
            case 41 -> Optional.of(SETTLEMENT_MONTH_ERROR);
            case 42 -> Optional.of(STRIKE_PRICE_ERROR);
            case 43 -> Optional.of(CLEARING_MEMBER_ID_ERROR);
            case 44 -> Optional.of(ORDER_SOURCE_ERROR);
            case 45 -> Optional.of(INFO_SOURCE_ERROR);
            case 46 -> Optional.of(DISABLE_KILL_SWITCH_OPERATION_ERROR);
            case 47 -> Optional.of(LEAVES_QUANTITY_REJECTED_AT_THE_DYNAMIC_PRICE_BANDING_LIMIT);
            case 48 -> Optional.of(DYNAMIC_PRICE_BANDING_LIMIT_PRICE_DISCLOSURE);
            case 51 -> Optional.of(FOK_NOT_FILLED_AND_DELETED_BY_SYSTEM);
            case 52 -> Optional.of(IOC_IS_PARTIALLY_FILLED);
            case 53 -> Optional.of(IOC_NOT_FILLED_AND_DELETED_BY_SYSTEM);
            case 54 -> Optional.of(DELETE_THE_ORDER_BECAUSE_OF_COD);
            case 61 -> Optional.of(BUYSELL_CODE_OF_CANCELDECREASE_ORDER_NOT_MATCHING_ORIGINAL_ORDER);
            case 62 -> Optional.of(PRODUCT_ID_OF_CANCELDECREASE_ORDER_NOT_MATCHING_ORIGINAL_ORDER);
            case 63 -> Optional.of(MODIFY_PRICE_OF_IOC_ORDER_NOT_ALLOWED);
            case 64 -> Optional.of(ORDER_PARTIALLY_TRADED_MODIFY_TO_MARKET_FOK_ORDER_OR_MWP_FOK_ORDER_IS_NOT_ALLOWED);
            case 65 -> Optional.of(KILL_SWITCH_IN_OPERATION_THE_ORDER_EXECUTION_TYPE_IS_NOT_ALLOWED);
            case 77 -> Optional.of(NO_SUCH_CONTRACT);
            case 78 -> Optional.of(ORDER_OF_THIS_CONTRACT_IS_RESTRICTED_FOR_THIS_ACCOUNT_CODE);
            case 79 -> Optional.of(ORDER_DELETED_DUE_TO_TRADING_SUSPENSION_OR_ORDER_ACCEPTANCE_BEFORE_COLLECTIVE_BIDDING);
            case 80 -> Optional.of(FCM_IS_NOT_YET_APPROVED_TO_TRADE_THIS_PRODUCT_OR_EXECUTE_THE_FUNCTION);
            case 89 -> Optional.of(TOO_MANY_ERRORS);
            case 91 -> Optional.of(MESSAGE_TIME_OUT);
            case 92 -> Optional.of(MESSAGE_LENGTH_ERROR);
            case 93 -> Optional.of(MESSAGE_FORMAT_ERROR);
            case 99 -> Optional.of(MAJOR_ERROR);
            case 110 -> Optional.of(ILLEGAL_FILE_CODE);
            case 113 -> Optional.of(WRONG_FILE_REQUEST_RANGE);
            case 114 -> Optional.of(FILE_IS_NOT_READY);
            case 117 -> Optional.of(FILE_IS_READY_BUT_EMPTY);
            case 120 -> Optional.of(FILE_NOT_FOUND_FOR_BROKER);
            case 121 -> Optional.of(ILLEGAL_TIME_TO_GET_FILE);
            case 150 -> Optional.of(FCM_UNIQUE_ID_OR_SERIAL_NO_DUPLICATE);
            case 151 -> Optional.of(PRODUCT_CAN_NOT_BLOCK_TRADE);
            case 152 -> Optional.of(BLOCK_TRADE_ORDER_QUANTITY_ERROR);
            case 153 -> Optional.of(INVALID_PROD_COUNT_IN_COMBINE_PRODUCT_BLOCK_TRADE);
            case 154 -> Optional.of(PROD_COUNT_IS_NOT_MATCH_WITH_THE_NUMBER_OF_LEGS_IN_A_BLOCK_TRADE_ORDER);
            case 155 -> Optional.of(INVALID_FCM_UNIQUE_ID_OR_SERIAL_NO);
            case 156 -> Optional.of(BLOCK_TRADE_ID_DUPLICATE);
            case 157 -> Optional.of(INVALID_BLOCK_TRADE_ID);
            case 158 -> Optional.of(INVALID_PARTICIPANT_FCM_COUNT);
            case 159 -> Optional.of(PARTICIPANT_FCM_COUNT_IS_NOT_CONSISTENT_WITH_PARTICIPANT_FCM_ID_LIST);
            case 160 -> Optional.of(PARTICIPANT_FCM_ID_ERROR);
            case 161 -> Optional.of(INVALID_PROD_COUNT_OF_B21_XB_21);
            case 162 -> Optional.of(BLOCK_TRADE_ID_DOES_NOT_EXIST);
            case 163 -> Optional.of(NEGOTIATED_BLOCK_TRADE_SUCCESS);
            case 164 -> Optional.of(NEGOTIATED_BLOCK_TRADE_FAIL);
            case 165 -> Optional.of(NEGOTIATED_BLOCK_TRADE_CALCELLED);
            case 166 -> Optional.of(NEGOTIATED_BLOCK_TRADE_WAIT_FCM_TO_COMFIRM_ORDER);
            case 167 -> Optional.of(FCM_ID_NOT_MATCHING_REPRESENT_FCM);
            case 168 -> Optional.of(SYMBOL_TYPE_ERROR);
            case 169 -> Optional.of(INVALID_ORDER_COUNT_OF_NEGOTIATED_BLOCK_TRADE_CONFIRM_INPUT);
            case 170 -> Optional.of(NUMBER_OF_ORDERS_IN_B31_XB_31_IS_NOT_CONSISTENT_WITH_ORDER_COUNT_FIELD);
            case 171 -> Optional.of(NEGOTIATED_BLOCK_TRADE_IS_NOT_IN_THE_STATUS_OF_WAITING_FOR_CONFIRM_INPUT);
            case 172 -> Optional.of(INVESTOR_ACNO_DUPLICATE_IN_NEGOTIATED_BLOCK_TRADE_CONFIRM_INPUT);
            case 175 -> Optional.of(NEGOTIATED_BLOCK_TRADE_TIMED_OUT);
            case 176 -> Optional.of(THE_CONFIRM_INPUT_DATA_IS_NOT_CONSISTENT_WITH_B21_XB_21_REGISTERED_DATA);
            case 177 -> Optional.of(NEGOTIATED_BLOCK_TRADE_BEYOND_THE_POSITION_LIMIT);
            case 186 -> Optional.of(ILLEGAL_SOURCE_ID);
            case 200 -> Optional.of(SIGNIFICANT_SYSTEM_TIME_ERROR);
            case 201 -> Optional.of(APPEND_NO_ERROR);
            case 202 -> Optional.of(FCM_ID_ERROR);
            case 203 -> Optional.of(AP_CODE_ERROR);
            case 204 -> Optional.of(KEY_VALUE_ERROR);
            case 205 -> Optional.of(SESSION_ID_ERROR);
            case 206 -> Optional.of(SYSTEM_TYPE_ERROR);
            case 207 -> Optional.of(MSG_SEQ_NUM_ERROR);
            case 208 -> Optional.of(TARGET_ID_ERROR);
            case 209 -> Optional.of(FLOW_GROUP_NO_ERROR);
            case 210 -> Optional.of(SUBSCRIPTION_REQUEST_TYPE_ERROR);
            case 220 -> Optional.of(MSG_TYPE_EXT_ERROR);
            case 221 -> Optional.of(PART_ID_ERROR);
            case 240 -> Optional.of(SESSION_EXCEEDS_THE_FLOW_LIMIT);
            case 241 -> Optional.of(SESSION_EXCEEDS_FLOW_LIMIT_CONTINUOUSLY_AND_IS_LOCKED);
            case 242 -> Optional.of(ORDER_OLDER_THAN_CANCEL_ORDER_SEC_AND_REJECTED);
            case 248 -> Optional.of(SESSION_REACH_80_OF_THE_FLOW_LIMIT);
            case 249 -> Optional.of(SESSION_REACH_90_OF_THE_FLOW_LIMIT);
            case 250 -> Optional.of(ORDER_OLDER_THAN_TWO_SECONDS);
            case 300 -> Optional.of(THE_FLEX_CONTRACT_HAS_BEEN_RESUBMITTED);
            case 301 -> Optional.of(OPEN_INTEREST_FOR_TODAY_UNDETERMINED);
            case 302 -> Optional.of(THE_FLEX_CONTRACT_IS_LISTED_FOR_TRADING);
            case 303 -> Optional.of(INCORRECT_EXPIRATION_DATE_FOR_THE_FLEX_CONTRACT);
            case 304 -> Optional.of(DUPLICATE_UNIQUE_ID_OF_A_SECURITY_DEFINITION_REQUEST_FOR_THE_FLEX_CONTRACT);
            case 305 -> Optional.of(EXCEEDING_THE_FLEX_CONTRACT_LIMIT);
            case 306 -> Optional.of(NO_RECORD_OF_SUCCESSFUL_FLEX_CONTRACT_APPLICATION_WAS_FOUND);
            case 310 -> Optional.of(NON_FLEXIBLE_CONTRACT_APPLICATION_PERIOD);
            case 311 -> Optional.of(THE_PROPRIETARY_TRADING_ACCOUNT_HAS_NOT_BEEN_APPROVED_TO_APPLY_FOR_FLEX_CONTRACTS);
            case 312 -> Optional.of(THE_FCM_ACCOUNT_HAS_NOT_BEEN_APPROVED_TO_APPLY_FOR_FLEX_CONTRACTS);
            case 313 -> Optional.of(INCORRECT_COVERAGE_RANGE_FOR_THE_FLEX_CONTRACT);
            case 314 -> Optional.of(INVALID_STRIKE_PRICE_FOR_THE_FLEX_CONTRACT);
            case 315 -> Optional.of(INVALID_SECURITY_REQUEST_TYPE_FOR_THE_FLEX_CONTRACT);
            case 316 -> Optional.of(INVALID_APPLICATION_TYPE_FOR_THE_FLEX_CONTRACT);
            case 317 -> Optional.of(INVALID_TYPE_FOR_THE_FLEX_CONTRACT);
            case 318 -> Optional.of(EXPIRY_TYPE_ERROR);
            case 319 -> Optional.of(CALL_PUT_CODE_ERROR);
            default -> Optional.empty();
        };
    }
}
