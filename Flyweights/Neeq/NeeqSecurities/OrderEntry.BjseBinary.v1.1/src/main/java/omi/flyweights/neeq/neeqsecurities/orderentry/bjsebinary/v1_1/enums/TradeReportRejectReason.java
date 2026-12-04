package omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.enums;

/**
 * Trade report reject reason code
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportRejectReason {

    /**
     * Invalid Account
     */
    INVALID_ACCOUNT(1),

    /**
     * Own Securities Account Format Invalid
     */
    OWN_SECURITIES_ACCOUNT_FORMAT_INVALID(101),

    /**
     * Counterparty Securities Account Format Invalid
     */
    COUNTERPARTY_SECURITIES_ACCOUNT_FORMAT_INVALID(102),

    /**
     * Trading Unit Short Sale
     */
    TRADING_UNIT_SHORT_SALE(3),

    /**
     * Shareholder Short Sale
     */
    SHAREHOLDER_SHORT_SALE(4),

    /**
     * Price Too High
     */
    PRICE_TOO_HIGH(6),

    /**
     * Price Above Upper Limit Regular Session
     */
    PRICE_ABOVE_UPPER_LIMIT_REGULAR_SESSION(601),

    /**
     * Price Above Upper Limit After Hours Session
     */
    PRICE_ABOVE_UPPER_LIMIT_AFTER_HOURS_SESSION(602),

    /**
     * Price Above Ceiling In Call Matching
     */
    PRICE_ABOVE_CEILING_IN_CALL_MATCHING(603),

    /**
     * Price Above Ceiling In Continuous Matching
     */
    PRICE_ABOVE_CEILING_IN_CONTINUOUS_MATCHING(605),

    /**
     * Price Too Low
     */
    PRICE_TOO_LOW(7),

    /**
     * Price Below Lower Limit Regular Session
     */
    PRICE_BELOW_LOWER_LIMIT_REGULAR_SESSION(701),

    /**
     * Price Below Lower Limit After Hours Session
     */
    PRICE_BELOW_LOWER_LIMIT_AFTER_HOURS_SESSION(702),

    /**
     * Price Below Floor In Call Matching
     */
    PRICE_BELOW_FLOOR_IN_CALL_MATCHING(705),

    /**
     * Price Below Floor In Continuous Matching
     */
    PRICE_BELOW_FLOOR_IN_CONTINUOUS_MATCHING(707),

    /**
     * Price Error
     */
    PRICE_ERROR(8),

    /**
     * Price Not A Multiple Of The Tick Size
     */
    PRICE_NOT_A_MULTIPLE_OF_THE_TICK_SIZE(801),

    /**
     * Price Value Invalid Must Be Zero On A Cancel And Nonzero Otherwise
     */
    PRICE_VALUE_INVALID_MUST_BE_ZERO_ON_A_CANCEL_AND_NONZERO_OTHERWISE(804),

    /**
     * Stop Price Value Invalid
     */
    STOP_PRICE_VALUE_INVALID(807),

    /**
     * Quantity Invalid
     */
    QUANTITY_INVALID(9),

    /**
     * Quantity Above Maximum Regular Session
     */
    QUANTITY_ABOVE_MAXIMUM_REGULAR_SESSION(901),

    /**
     * Quantity Below Minimum Regular Session
     */
    QUANTITY_BELOW_MINIMUM_REGULAR_SESSION(902),

    /**
     * Quantity Not A Multiple Of The Buy Or Sell Unit
     */
    QUANTITY_NOT_A_MULTIPLE_OF_THE_BUY_OR_SELL_UNIT(906),

    /**
     * Quantity Value Invalid Must Be Zero On A Cancel And Nonzero Otherwise
     */
    QUANTITY_VALUE_INVALID_MUST_BE_ZERO_ON_A_CANCEL_AND_NONZERO_OTHERWISE(909),

    /**
     * Minimum Trade Quantity Value Invalid
     */
    MINIMUM_TRADE_QUANTITY_VALUE_INVALID(912),

    /**
     * Account Invalid
     */
    ACCOUNT_INVALID(12),

    /**
     * Securities Account Does Not Exist
     */
    SECURITIES_ACCOUNT_DOES_NOT_EXIST(1201),

    /**
     * Securities Account Deactivated
     */
    SECURITIES_ACCOUNT_DEACTIVATED(1202),

    /**
     * Account Restricted
     */
    ACCOUNT_RESTRICTED(13),

    /**
     * Account Type Restricted For Trading Unit
     */
    ACCOUNT_TYPE_RESTRICTED_FOR_TRADING_UNIT(1301),

    /**
     * Account Type Restricted For Trading Unit Type
     */
    ACCOUNT_TYPE_RESTRICTED_FOR_TRADING_UNIT_TYPE(1302),

    /**
     * Securities Account Restricted For Trading Unit
     */
    SECURITIES_ACCOUNT_RESTRICTED_FOR_TRADING_UNIT(1306),

    /**
     * Securities Account Restricted For Trading Unit Type
     */
    SECURITIES_ACCOUNT_RESTRICTED_FOR_TRADING_UNIT_TYPE(1307),

    /**
     * Securities Account Not Allowed This Business
     */
    SECURITIES_ACCOUNT_NOT_ALLOWED_THIS_BUSINESS(1310),

    /**
     * Credit Account May Not Buy Non Collateral Securities
     */
    CREDIT_ACCOUNT_MAY_NOT_BUY_NON_COLLATERAL_SECURITIES(1315),

    /**
     * Credit Account Margin Trading Allows Limit Orders Only
     */
    CREDIT_ACCOUNT_MARGIN_TRADING_ALLOWS_LIMIT_ORDERS_ONLY(1316),

    /**
     * Negotiated Trade Pairing Failed
     */
    NEGOTIATED_TRADE_PAIRING_FAILED(1909),

    /**
     * Agreement Number Error
     */
    AGREEMENT_NUMBER_ERROR(22),

    /**
     * Agreement Number Duplicate
     */
    AGREEMENT_NUMBER_DUPLICATE(2201),

    /**
     * Agreement Number Format Invalid
     */
    AGREEMENT_NUMBER_FORMAT_INVALID(2203),

    /**
     * Invalid Trading Unit
     */
    INVALID_TRADING_UNIT(23),

    /**
     * Trading Unit Does Not Exist
     */
    TRADING_UNIT_DOES_NOT_EXIST(2301),

    /**
     * Trading Unit Deactivated
     */
    TRADING_UNIT_DEACTIVATED(2302),

    /**
     * Trading Unit Closed
     */
    TRADING_UNIT_CLOSED(2317),

    /**
     * Trading Unit Value Invalid
     */
    TRADING_UNIT_VALUE_INVALID(2320),

    /**
     * Forced Liquidation From A Non Margin Trading Unit
     */
    FORCED_LIQUIDATION_FROM_A_NON_MARGIN_TRADING_UNIT(2323),

    /**
     * Margin Trading From A Non Margin Trading Unit
     */
    MARGIN_TRADING_FROM_A_NON_MARGIN_TRADING_UNIT(2324),

    /**
     * Own Trading Unit Value Invalid
     */
    OWN_TRADING_UNIT_VALUE_INVALID(2326),

    /**
     * Submitting Trading Unit Value Invalid
     */
    SUBMITTING_TRADING_UNIT_VALUE_INVALID(2327),

    /**
     * Counterparty Trading Unit Value Invalid
     */
    COUNTERPARTY_TRADING_UNIT_VALUE_INVALID(2328),

    /**
     * Trading Unit Restricted
     */
    TRADING_UNIT_RESTRICTED(26),

    /**
     * Trading Unit Restricted For Security Code
     */
    TRADING_UNIT_RESTRICTED_FOR_SECURITY_CODE(2601),

    /**
     * Trading Unit Restricted For Security Type
     */
    TRADING_UNIT_RESTRICTED_FOR_SECURITY_TYPE(2602),

    /**
     * Trading Unit Not Allowed This Business Type
     */
    TRADING_UNIT_NOT_ALLOWED_THIS_BUSINESS_TYPE(2605),

    /**
     * Custodian Mode Qfii Account Does Not Match Trading Unit
     */
    CUSTODIAN_MODE_QFII_ACCOUNT_DOES_NOT_MATCH_TRADING_UNIT(2609),

    /**
     * Invalid Business
     */
    INVALID_BUSINESS(44),

    /**
     * Margin Trading Business Not Supported
     */
    MARGIN_TRADING_BUSINESS_NOT_SUPPORTED(4402),

    /**
     * Credit Flag Value Error
     */
    CREDIT_FLAG_VALUE_ERROR(4404),

    /**
     * Odd Lot Sale Prohibited
     */
    ODD_LOT_SALE_PROHIBITED(45),

    /**
     * Odd Lot Remainder Must Be Sold At Once
     */
    ODD_LOT_REMAINDER_MUST_BE_SOLD_AT_ONCE(4501),

    /**
     * Business Type Error
     */
    BUSINESS_TYPE_ERROR(51),

    /**
     * Security Type Not Allowed This Business Type
     */
    SECURITY_TYPE_NOT_ALLOWED_THIS_BUSINESS_TYPE(5101),

    /**
     * Security Code Not Allowed This Business Type
     */
    SECURITY_CODE_NOT_ALLOWED_THIS_BUSINESS_TYPE(5102),

    /**
     * Security Code Has No Security Type
     */
    SECURITY_CODE_HAS_NO_SECURITY_TYPE(5105),

    /**
     * Business Type Incorrect
     */
    BUSINESS_TYPE_INCORRECT(5107),

    /**
     * Side Value Error
     */
    SIDE_VALUE_ERROR(5108),

    /**
     * Order Type Value Error
     */
    ORDER_TYPE_VALUE_ERROR(5109),

    /**
     * Trade Report Transaction Type Value Error
     */
    TRADE_REPORT_TRANSACTION_TYPE_VALUE_ERROR(5110),

    /**
     * Trade Report Business Type Value Error
     */
    TRADE_REPORT_BUSINESS_TYPE_VALUE_ERROR(5111),

    /**
     * Trade Report Business Sub Type Value Error
     */
    TRADE_REPORT_BUSINESS_SUB_TYPE_VALUE_ERROR(5112),

    /**
     * Trade Report Type Value Error
     */
    TRADE_REPORT_TYPE_VALUE_ERROR(5113),

    /**
     * Trade Report Mode Value Error
     */
    TRADE_REPORT_MODE_VALUE_ERROR(5114),

    /**
     * Message Type Value Error
     */
    MESSAGE_TYPE_VALUE_ERROR(5115),

    /**
     * Business Prohibited
     */
    BUSINESS_PROHIBITED(52),

    /**
     * Security Suspended
     */
    SECURITY_SUSPENDED(5201),

    /**
     * No Cancel During Call Matching
     */
    NO_CANCEL_DURING_CALL_MATCHING(5202),

    /**
     * No Submission While Closed
     */
    NO_SUBMISSION_WHILE_CLOSED(5203),

    /**
     * Business Type Not Allowed For Security In This Period
     */
    BUSINESS_TYPE_NOT_ALLOWED_FOR_SECURITY_IN_THIS_PERIOD(5204),

    /**
     * No Order To Cancel
     */
    NO_ORDER_TO_CANCEL(53),

    /**
     * No Regular Order To Cancel
     */
    NO_REGULAR_ORDER_TO_CANCEL(5301),

    /**
     * Cancel Security Code Differs From Original Order
     */
    CANCEL_SECURITY_CODE_DIFFERS_FROM_ORIGINAL_ORDER(5303),

    /**
     * Cancel Securities Account Differs From Original Order
     */
    CANCEL_SECURITIES_ACCOUNT_DIFFERS_FROM_ORIGINAL_ORDER(5304),

    /**
     * Original Order Of Cancel Is Not A Buy Or Sell Order
     */
    ORIGINAL_ORDER_OF_CANCEL_IS_NOT_A_BUY_OR_SELL_ORDER(5305),

    /**
     * Invalid Dealer
     */
    INVALID_DEALER(59),

    /**
     * Own Dealer Code Not Enabled
     */
    OWN_DEALER_CODE_NOT_ENABLED(5901),

    /**
     * Counterparty Dealer Code Not Enabled
     */
    COUNTERPARTY_DEALER_CODE_NOT_ENABLED(5902),

    /**
     * Own Dealer Code Value Invalid
     */
    OWN_DEALER_CODE_VALUE_INVALID(5903),

    /**
     * Counterparty Dealer Code Value Invalid
     */
    COUNTERPARTY_DEALER_CODE_VALUE_INVALID(5904),

    /**
     * Invalid Trader
     */
    INVALID_TRADER(60),

    /**
     * Own Trader Code Not Enabled
     */
    OWN_TRADER_CODE_NOT_ENABLED(6001),

    /**
     * Counterparty Trader Code Not Enabled
     */
    COUNTERPARTY_TRADER_CODE_NOT_ENABLED(6002),

    /**
     * Own Trader Code Value Invalid
     */
    OWN_TRADER_CODE_VALUE_INVALID(6003),

    /**
     * Counterparty Trader Code Value Invalid
     */
    COUNTERPARTY_TRADER_CODE_VALUE_INVALID(6004),

    /**
     * Application Identifier Value Invalid
     */
    APPLICATION_IDENTIFIER_VALUE_INVALID(61),

    /**
     * Own Branch Identification Code Value Invalid
     */
    OWN_BRANCH_IDENTIFICATION_CODE_VALUE_INVALID(62),

    /**
     * Counterparty Branch Identification Code Value Invalid
     */
    COUNTERPARTY_BRANCH_IDENTIFICATION_CODE_VALUE_INVALID(6201),

    /**
     * Settlement Method Value Invalid
     */
    SETTLEMENT_METHOD_VALUE_INVALID(63),

    /**
     * Settlement Period Value Invalid
     */
    SETTLEMENT_PERIOD_VALUE_INVALID(64),

    /**
     * Time In Force Type Value Invalid
     */
    TIME_IN_FORCE_TYPE_VALUE_INVALID(65),

    /**
     * Security Code Source Value Invalid
     */
    SECURITY_CODE_SOURCE_VALUE_INVALID(66),

    /**
     * Maximum Price Levels Value Invalid
     */
    MAXIMUM_PRICE_LEVELS_VALUE_INVALID(67),

    /**
     * Clearing Firm Code Value Invalid
     */
    CLEARING_FIRM_CODE_VALUE_INVALID(68),

    /**
     * Order Restrictions Value Invalid
     */
    ORDER_RESTRICTIONS_VALUE_INVALID(69),

    /**
     * Order Owner Type Value Invalid
     */
    ORDER_OWNER_TYPE_VALUE_INVALID(70),

    /**
     * Securities Holding Accounts Above Limit
     */
    SECURITIES_HOLDING_ACCOUNTS_ABOVE_LIMIT(71),

    /**
     * Invalid Code
     */
    INVALID_CODE(95),

    /**
     * Security Code Does Not Exist
     */
    SECURITY_CODE_DOES_NOT_EXIST(9501),

    /**
     * Security Code Value Invalid
     */
    SECURITY_CODE_VALUE_INVALID(9502),

    /**
     * Security Code Format Invalid
     */
    SECURITY_CODE_FORMAT_INVALID(9503),

    /**
     * Order Time Format Invalid
     */
    ORDER_TIME_FORMAT_INVALID(96),

    /**
     * Order Number Invalid
     */
    ORDER_NUMBER_INVALID(98),

    /**
     * Client Order Or Trade Report Number Format Invalid
     */
    CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_FORMAT_INVALID(9801),

    /**
     * Original Client Order Or Trade Report Number Format Invalid
     */
    ORIGINAL_CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_FORMAT_INVALID(9802),

    /**
     * Client Order Or Trade Report Number Duplicate
     */
    CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_DUPLICATE(9803),

    /**
     * Other Error
     */
    OTHER_ERROR(99),

    /**
     * Order Validation Method Does Not Exist
     */
    ORDER_VALIDATION_METHOD_DOES_NOT_EXIST(9902),

    /**
     * Order Exception Inconsistent With Message Definition
     */
    ORDER_EXCEPTION_INCONSISTENT_WITH_MESSAGE_DEFINITION(9903),

    /**
     * Platform Closed
     */
    PLATFORM_CLOSED(20065),

    /**
     * Application Identifier Error
     */
    APPLICATION_IDENTIFIER_ERROR(20101),

    /**
     * Security Does Not Support The Business
     */
    SECURITY_DOES_NOT_SUPPORT_THE_BUSINESS(20102),

    /**
     * Unpacking Failed
     */
    UNPACKING_FAILED(20103),

    /**
     * Platform Not Open
     */
    PLATFORM_NOT_OPEN(20104),

    /**
     * Gateway Has No Permission For Trading Unit
     */
    GATEWAY_HAS_NO_PERMISSION_FOR_TRADING_UNIT(20105),

    /**
     * Field Value Error
     */
    FIELD_VALUE_ERROR(20106),

    /**
     * Message Type Not Supported
     */
    MESSAGE_TYPE_NOT_SUPPORTED(20107),

    /**
     * Order Platform Error
     */
    ORDER_PLATFORM_ERROR(20108),

    /**
     * Gateway Has No Order Submission Permission
     */
    GATEWAY_HAS_NO_ORDER_SUBMISSION_PERMISSION(20112),

    /**
     * Other Error 29999
     */
    OTHER_ERROR_29999(29999);

    private static final TradeReportRejectReason[] VALUES = values();

    private final int wire;

    TradeReportRejectReason(int wire) {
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
    public static TradeReportRejectReason get(int wire) {
        for (TradeReportRejectReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
