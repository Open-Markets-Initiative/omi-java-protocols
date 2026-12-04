package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Trade report reject reason code
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportRejectReason {

    /**
     * Invalid Account
     */
    INVALID_ACCOUNT(1, "Invalid Account"),

    /**
     * Own Securities Account Format Invalid
     */
    OWN_SECURITIES_ACCOUNT_FORMAT_INVALID(101, "Own Securities Account Format Invalid"),

    /**
     * Counterparty Securities Account Format Invalid
     */
    COUNTERPARTY_SECURITIES_ACCOUNT_FORMAT_INVALID(102, "Counterparty Securities Account Format Invalid"),

    /**
     * Trading Unit Short Sale
     */
    TRADING_UNIT_SHORT_SALE(3, "Trading Unit Short Sale"),

    /**
     * Shareholder Short Sale
     */
    SHAREHOLDER_SHORT_SALE(4, "Shareholder Short Sale"),

    /**
     * Price Too High
     */
    PRICE_TOO_HIGH(6, "Price Too High"),

    /**
     * Price Above Upper Limit Regular Session
     */
    PRICE_ABOVE_UPPER_LIMIT_REGULAR_SESSION(601, "Price Above Upper Limit Regular Session"),

    /**
     * Price Above Upper Limit After Hours Session
     */
    PRICE_ABOVE_UPPER_LIMIT_AFTER_HOURS_SESSION(602, "Price Above Upper Limit After Hours Session"),

    /**
     * Price Above Ceiling In Call Matching
     */
    PRICE_ABOVE_CEILING_IN_CALL_MATCHING(603, "Price Above Ceiling In Call Matching"),

    /**
     * Price Above Ceiling In Continuous Matching
     */
    PRICE_ABOVE_CEILING_IN_CONTINUOUS_MATCHING(605, "Price Above Ceiling In Continuous Matching"),

    /**
     * Price Too Low
     */
    PRICE_TOO_LOW(7, "Price Too Low"),

    /**
     * Price Below Lower Limit Regular Session
     */
    PRICE_BELOW_LOWER_LIMIT_REGULAR_SESSION(701, "Price Below Lower Limit Regular Session"),

    /**
     * Price Below Lower Limit After Hours Session
     */
    PRICE_BELOW_LOWER_LIMIT_AFTER_HOURS_SESSION(702, "Price Below Lower Limit After Hours Session"),

    /**
     * Price Below Floor In Call Matching
     */
    PRICE_BELOW_FLOOR_IN_CALL_MATCHING(705, "Price Below Floor In Call Matching"),

    /**
     * Price Below Floor In Continuous Matching
     */
    PRICE_BELOW_FLOOR_IN_CONTINUOUS_MATCHING(707, "Price Below Floor In Continuous Matching"),

    /**
     * Price Error
     */
    PRICE_ERROR(8, "Price Error"),

    /**
     * Price Not A Multiple Of The Tick Size
     */
    PRICE_NOT_A_MULTIPLE_OF_THE_TICK_SIZE(801, "Price Not A Multiple Of The Tick Size"),

    /**
     * Price Value Invalid Must Be Zero On A Cancel And Nonzero Otherwise
     */
    PRICE_VALUE_INVALID_MUST_BE_ZERO_ON_A_CANCEL_AND_NONZERO_OTHERWISE(804, "Price Value Invalid Must Be Zero On A Cancel And Nonzero Otherwise"),

    /**
     * Stop Price Value Invalid
     */
    STOP_PRICE_VALUE_INVALID(807, "Stop Price Value Invalid"),

    /**
     * Quantity Invalid
     */
    QUANTITY_INVALID(9, "Quantity Invalid"),

    /**
     * Quantity Above Maximum Regular Session
     */
    QUANTITY_ABOVE_MAXIMUM_REGULAR_SESSION(901, "Quantity Above Maximum Regular Session"),

    /**
     * Quantity Below Minimum Regular Session
     */
    QUANTITY_BELOW_MINIMUM_REGULAR_SESSION(902, "Quantity Below Minimum Regular Session"),

    /**
     * Quantity Not A Multiple Of The Buy Or Sell Unit
     */
    QUANTITY_NOT_A_MULTIPLE_OF_THE_BUY_OR_SELL_UNIT(906, "Quantity Not A Multiple Of The Buy Or Sell Unit"),

    /**
     * Quantity Value Invalid Must Be Zero On A Cancel And Nonzero Otherwise
     */
    QUANTITY_VALUE_INVALID_MUST_BE_ZERO_ON_A_CANCEL_AND_NONZERO_OTHERWISE(909, "Quantity Value Invalid Must Be Zero On A Cancel And Nonzero Otherwise"),

    /**
     * Minimum Trade Quantity Value Invalid
     */
    MINIMUM_TRADE_QUANTITY_VALUE_INVALID(912, "Minimum Trade Quantity Value Invalid"),

    /**
     * Account Invalid
     */
    ACCOUNT_INVALID(12, "Account Invalid"),

    /**
     * Securities Account Does Not Exist
     */
    SECURITIES_ACCOUNT_DOES_NOT_EXIST(1201, "Securities Account Does Not Exist"),

    /**
     * Securities Account Deactivated
     */
    SECURITIES_ACCOUNT_DEACTIVATED(1202, "Securities Account Deactivated"),

    /**
     * Account Restricted
     */
    ACCOUNT_RESTRICTED(13, "Account Restricted"),

    /**
     * Account Type Restricted For Trading Unit
     */
    ACCOUNT_TYPE_RESTRICTED_FOR_TRADING_UNIT(1301, "Account Type Restricted For Trading Unit"),

    /**
     * Account Type Restricted For Trading Unit Type
     */
    ACCOUNT_TYPE_RESTRICTED_FOR_TRADING_UNIT_TYPE(1302, "Account Type Restricted For Trading Unit Type"),

    /**
     * Securities Account Restricted For Trading Unit
     */
    SECURITIES_ACCOUNT_RESTRICTED_FOR_TRADING_UNIT(1306, "Securities Account Restricted For Trading Unit"),

    /**
     * Securities Account Restricted For Trading Unit Type
     */
    SECURITIES_ACCOUNT_RESTRICTED_FOR_TRADING_UNIT_TYPE(1307, "Securities Account Restricted For Trading Unit Type"),

    /**
     * Securities Account Not Allowed This Business
     */
    SECURITIES_ACCOUNT_NOT_ALLOWED_THIS_BUSINESS(1310, "Securities Account Not Allowed This Business"),

    /**
     * Credit Account May Not Buy Non Collateral Securities
     */
    CREDIT_ACCOUNT_MAY_NOT_BUY_NON_COLLATERAL_SECURITIES(1315, "Credit Account May Not Buy Non Collateral Securities"),

    /**
     * Credit Account Margin Trading Allows Limit Orders Only
     */
    CREDIT_ACCOUNT_MARGIN_TRADING_ALLOWS_LIMIT_ORDERS_ONLY(1316, "Credit Account Margin Trading Allows Limit Orders Only"),

    /**
     * Negotiated Trade Pairing Failed
     */
    NEGOTIATED_TRADE_PAIRING_FAILED(1909, "Negotiated Trade Pairing Failed"),

    /**
     * Agreement Number Error
     */
    AGREEMENT_NUMBER_ERROR(22, "Agreement Number Error"),

    /**
     * Agreement Number Duplicate
     */
    AGREEMENT_NUMBER_DUPLICATE(2201, "Agreement Number Duplicate"),

    /**
     * Agreement Number Format Invalid
     */
    AGREEMENT_NUMBER_FORMAT_INVALID(2203, "Agreement Number Format Invalid"),

    /**
     * Invalid Trading Unit
     */
    INVALID_TRADING_UNIT(23, "Invalid Trading Unit"),

    /**
     * Trading Unit Does Not Exist
     */
    TRADING_UNIT_DOES_NOT_EXIST(2301, "Trading Unit Does Not Exist"),

    /**
     * Trading Unit Deactivated
     */
    TRADING_UNIT_DEACTIVATED(2302, "Trading Unit Deactivated"),

    /**
     * Trading Unit Closed
     */
    TRADING_UNIT_CLOSED(2317, "Trading Unit Closed"),

    /**
     * Trading Unit Value Invalid
     */
    TRADING_UNIT_VALUE_INVALID(2320, "Trading Unit Value Invalid"),

    /**
     * Forced Liquidation From A Non Margin Trading Unit
     */
    FORCED_LIQUIDATION_FROM_A_NON_MARGIN_TRADING_UNIT(2323, "Forced Liquidation From A Non Margin Trading Unit"),

    /**
     * Margin Trading From A Non Margin Trading Unit
     */
    MARGIN_TRADING_FROM_A_NON_MARGIN_TRADING_UNIT(2324, "Margin Trading From A Non Margin Trading Unit"),

    /**
     * Own Trading Unit Value Invalid
     */
    OWN_TRADING_UNIT_VALUE_INVALID(2326, "Own Trading Unit Value Invalid"),

    /**
     * Submitting Trading Unit Value Invalid
     */
    SUBMITTING_TRADING_UNIT_VALUE_INVALID(2327, "Submitting Trading Unit Value Invalid"),

    /**
     * Counterparty Trading Unit Value Invalid
     */
    COUNTERPARTY_TRADING_UNIT_VALUE_INVALID(2328, "Counterparty Trading Unit Value Invalid"),

    /**
     * Trading Unit Restricted
     */
    TRADING_UNIT_RESTRICTED(26, "Trading Unit Restricted"),

    /**
     * Trading Unit Restricted For Security Code
     */
    TRADING_UNIT_RESTRICTED_FOR_SECURITY_CODE(2601, "Trading Unit Restricted For Security Code"),

    /**
     * Trading Unit Restricted For Security Type
     */
    TRADING_UNIT_RESTRICTED_FOR_SECURITY_TYPE(2602, "Trading Unit Restricted For Security Type"),

    /**
     * Trading Unit Not Allowed This Business Type
     */
    TRADING_UNIT_NOT_ALLOWED_THIS_BUSINESS_TYPE(2605, "Trading Unit Not Allowed This Business Type"),

    /**
     * Custodian Mode Qfii Account Does Not Match Trading Unit
     */
    CUSTODIAN_MODE_QFII_ACCOUNT_DOES_NOT_MATCH_TRADING_UNIT(2609, "Custodian Mode Qfii Account Does Not Match Trading Unit"),

    /**
     * Invalid Business
     */
    INVALID_BUSINESS(44, "Invalid Business"),

    /**
     * Margin Trading Business Not Supported
     */
    MARGIN_TRADING_BUSINESS_NOT_SUPPORTED(4402, "Margin Trading Business Not Supported"),

    /**
     * Credit Flag Value Error
     */
    CREDIT_FLAG_VALUE_ERROR(4404, "Credit Flag Value Error"),

    /**
     * Odd Lot Sale Prohibited
     */
    ODD_LOT_SALE_PROHIBITED(45, "Odd Lot Sale Prohibited"),

    /**
     * Odd Lot Remainder Must Be Sold At Once
     */
    ODD_LOT_REMAINDER_MUST_BE_SOLD_AT_ONCE(4501, "Odd Lot Remainder Must Be Sold At Once"),

    /**
     * Business Type Error
     */
    BUSINESS_TYPE_ERROR(51, "Business Type Error"),

    /**
     * Security Type Not Allowed This Business Type
     */
    SECURITY_TYPE_NOT_ALLOWED_THIS_BUSINESS_TYPE(5101, "Security Type Not Allowed This Business Type"),

    /**
     * Security Code Not Allowed This Business Type
     */
    SECURITY_CODE_NOT_ALLOWED_THIS_BUSINESS_TYPE(5102, "Security Code Not Allowed This Business Type"),

    /**
     * Security Code Has No Security Type
     */
    SECURITY_CODE_HAS_NO_SECURITY_TYPE(5105, "Security Code Has No Security Type"),

    /**
     * Business Type Incorrect
     */
    BUSINESS_TYPE_INCORRECT(5107, "Business Type Incorrect"),

    /**
     * Side Value Error
     */
    SIDE_VALUE_ERROR(5108, "Side Value Error"),

    /**
     * Order Type Value Error
     */
    ORDER_TYPE_VALUE_ERROR(5109, "Order Type Value Error"),

    /**
     * Trade Report Transaction Type Value Error
     */
    TRADE_REPORT_TRANSACTION_TYPE_VALUE_ERROR(5110, "Trade Report Transaction Type Value Error"),

    /**
     * Trade Report Business Type Value Error
     */
    TRADE_REPORT_BUSINESS_TYPE_VALUE_ERROR(5111, "Trade Report Business Type Value Error"),

    /**
     * Trade Report Business Sub Type Value Error
     */
    TRADE_REPORT_BUSINESS_SUB_TYPE_VALUE_ERROR(5112, "Trade Report Business Sub Type Value Error"),

    /**
     * Trade Report Type Value Error
     */
    TRADE_REPORT_TYPE_VALUE_ERROR(5113, "Trade Report Type Value Error"),

    /**
     * Trade Report Mode Value Error
     */
    TRADE_REPORT_MODE_VALUE_ERROR(5114, "Trade Report Mode Value Error"),

    /**
     * Message Type Value Error
     */
    MESSAGE_TYPE_VALUE_ERROR(5115, "Message Type Value Error"),

    /**
     * Business Prohibited
     */
    BUSINESS_PROHIBITED(52, "Business Prohibited"),

    /**
     * Security Suspended
     */
    SECURITY_SUSPENDED(5201, "Security Suspended"),

    /**
     * No Cancel During Call Matching
     */
    NO_CANCEL_DURING_CALL_MATCHING(5202, "No Cancel During Call Matching"),

    /**
     * No Submission While Closed
     */
    NO_SUBMISSION_WHILE_CLOSED(5203, "No Submission While Closed"),

    /**
     * Business Type Not Allowed For Security In This Period
     */
    BUSINESS_TYPE_NOT_ALLOWED_FOR_SECURITY_IN_THIS_PERIOD(5204, "Business Type Not Allowed For Security In This Period"),

    /**
     * No Order To Cancel
     */
    NO_ORDER_TO_CANCEL(53, "No Order To Cancel"),

    /**
     * No Regular Order To Cancel
     */
    NO_REGULAR_ORDER_TO_CANCEL(5301, "No Regular Order To Cancel"),

    /**
     * Cancel Security Code Differs From Original Order
     */
    CANCEL_SECURITY_CODE_DIFFERS_FROM_ORIGINAL_ORDER(5303, "Cancel Security Code Differs From Original Order"),

    /**
     * Cancel Securities Account Differs From Original Order
     */
    CANCEL_SECURITIES_ACCOUNT_DIFFERS_FROM_ORIGINAL_ORDER(5304, "Cancel Securities Account Differs From Original Order"),

    /**
     * Original Order Of Cancel Is Not A Buy Or Sell Order
     */
    ORIGINAL_ORDER_OF_CANCEL_IS_NOT_A_BUY_OR_SELL_ORDER(5305, "Original Order Of Cancel Is Not A Buy Or Sell Order"),

    /**
     * Invalid Dealer
     */
    INVALID_DEALER(59, "Invalid Dealer"),

    /**
     * Own Dealer Code Not Enabled
     */
    OWN_DEALER_CODE_NOT_ENABLED(5901, "Own Dealer Code Not Enabled"),

    /**
     * Counterparty Dealer Code Not Enabled
     */
    COUNTERPARTY_DEALER_CODE_NOT_ENABLED(5902, "Counterparty Dealer Code Not Enabled"),

    /**
     * Own Dealer Code Value Invalid
     */
    OWN_DEALER_CODE_VALUE_INVALID(5903, "Own Dealer Code Value Invalid"),

    /**
     * Counterparty Dealer Code Value Invalid
     */
    COUNTERPARTY_DEALER_CODE_VALUE_INVALID(5904, "Counterparty Dealer Code Value Invalid"),

    /**
     * Invalid Trader
     */
    INVALID_TRADER(60, "Invalid Trader"),

    /**
     * Own Trader Code Not Enabled
     */
    OWN_TRADER_CODE_NOT_ENABLED(6001, "Own Trader Code Not Enabled"),

    /**
     * Counterparty Trader Code Not Enabled
     */
    COUNTERPARTY_TRADER_CODE_NOT_ENABLED(6002, "Counterparty Trader Code Not Enabled"),

    /**
     * Own Trader Code Value Invalid
     */
    OWN_TRADER_CODE_VALUE_INVALID(6003, "Own Trader Code Value Invalid"),

    /**
     * Counterparty Trader Code Value Invalid
     */
    COUNTERPARTY_TRADER_CODE_VALUE_INVALID(6004, "Counterparty Trader Code Value Invalid"),

    /**
     * Application Identifier Value Invalid
     */
    APPLICATION_IDENTIFIER_VALUE_INVALID(61, "Application Identifier Value Invalid"),

    /**
     * Own Branch Identification Code Value Invalid
     */
    OWN_BRANCH_IDENTIFICATION_CODE_VALUE_INVALID(62, "Own Branch Identification Code Value Invalid"),

    /**
     * Counterparty Branch Identification Code Value Invalid
     */
    COUNTERPARTY_BRANCH_IDENTIFICATION_CODE_VALUE_INVALID(6201, "Counterparty Branch Identification Code Value Invalid"),

    /**
     * Settlement Method Value Invalid
     */
    SETTLEMENT_METHOD_VALUE_INVALID(63, "Settlement Method Value Invalid"),

    /**
     * Settlement Period Value Invalid
     */
    SETTLEMENT_PERIOD_VALUE_INVALID(64, "Settlement Period Value Invalid"),

    /**
     * Time In Force Type Value Invalid
     */
    TIME_IN_FORCE_TYPE_VALUE_INVALID(65, "Time In Force Type Value Invalid"),

    /**
     * Security Code Source Value Invalid
     */
    SECURITY_CODE_SOURCE_VALUE_INVALID(66, "Security Code Source Value Invalid"),

    /**
     * Maximum Price Levels Value Invalid
     */
    MAXIMUM_PRICE_LEVELS_VALUE_INVALID(67, "Maximum Price Levels Value Invalid"),

    /**
     * Clearing Firm Code Value Invalid
     */
    CLEARING_FIRM_CODE_VALUE_INVALID(68, "Clearing Firm Code Value Invalid"),

    /**
     * Order Restrictions Value Invalid
     */
    ORDER_RESTRICTIONS_VALUE_INVALID(69, "Order Restrictions Value Invalid"),

    /**
     * Order Owner Type Value Invalid
     */
    ORDER_OWNER_TYPE_VALUE_INVALID(70, "Order Owner Type Value Invalid"),

    /**
     * Securities Holding Accounts Above Limit
     */
    SECURITIES_HOLDING_ACCOUNTS_ABOVE_LIMIT(71, "Securities Holding Accounts Above Limit"),

    /**
     * Invalid Code
     */
    INVALID_CODE(95, "Invalid Code"),

    /**
     * Security Code Does Not Exist
     */
    SECURITY_CODE_DOES_NOT_EXIST(9501, "Security Code Does Not Exist"),

    /**
     * Security Code Value Invalid
     */
    SECURITY_CODE_VALUE_INVALID(9502, "Security Code Value Invalid"),

    /**
     * Security Code Format Invalid
     */
    SECURITY_CODE_FORMAT_INVALID(9503, "Security Code Format Invalid"),

    /**
     * Order Time Format Invalid
     */
    ORDER_TIME_FORMAT_INVALID(96, "Order Time Format Invalid"),

    /**
     * Order Number Invalid
     */
    ORDER_NUMBER_INVALID(98, "Order Number Invalid"),

    /**
     * Client Order Or Trade Report Number Format Invalid
     */
    CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_FORMAT_INVALID(9801, "Client Order Or Trade Report Number Format Invalid"),

    /**
     * Original Client Order Or Trade Report Number Format Invalid
     */
    ORIGINAL_CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_FORMAT_INVALID(9802, "Original Client Order Or Trade Report Number Format Invalid"),

    /**
     * Client Order Or Trade Report Number Duplicate
     */
    CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_DUPLICATE(9803, "Client Order Or Trade Report Number Duplicate"),

    /**
     * Other Error
     */
    OTHER_ERROR(99, "Other Error"),

    /**
     * Order Validation Method Does Not Exist
     */
    ORDER_VALIDATION_METHOD_DOES_NOT_EXIST(9902, "Order Validation Method Does Not Exist"),

    /**
     * Order Exception Inconsistent With Message Definition
     */
    ORDER_EXCEPTION_INCONSISTENT_WITH_MESSAGE_DEFINITION(9903, "Order Exception Inconsistent With Message Definition"),

    /**
     * Platform Closed
     */
    PLATFORM_CLOSED(20065, "Platform Closed"),

    /**
     * Application Identifier Error
     */
    APPLICATION_IDENTIFIER_ERROR(20101, "Application Identifier Error"),

    /**
     * Security Does Not Support The Business
     */
    SECURITY_DOES_NOT_SUPPORT_THE_BUSINESS(20102, "Security Does Not Support The Business"),

    /**
     * Unpacking Failed
     */
    UNPACKING_FAILED(20103, "Unpacking Failed"),

    /**
     * Platform Not Open
     */
    PLATFORM_NOT_OPEN(20104, "Platform Not Open"),

    /**
     * Gateway Has No Permission For Trading Unit
     */
    GATEWAY_HAS_NO_PERMISSION_FOR_TRADING_UNIT(20105, "Gateway Has No Permission For Trading Unit"),

    /**
     * Field Value Error
     */
    FIELD_VALUE_ERROR(20106, "Field Value Error"),

    /**
     * Message Type Not Supported
     */
    MESSAGE_TYPE_NOT_SUPPORTED(20107, "Message Type Not Supported"),

    /**
     * Order Platform Error
     */
    ORDER_PLATFORM_ERROR(20108, "Order Platform Error"),

    /**
     * Gateway Has No Order Submission Permission
     */
    GATEWAY_HAS_NO_ORDER_SUBMISSION_PERMISSION(20112, "Gateway Has No Order Submission Permission"),

    /**
     * Other Error 29999
     */
    OTHER_ERROR_29999(29999, "Other Error 29999");

    private final int wire;

    private final String description;

    TradeReportRejectReason(int wire, String description) {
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
    public static Optional<TradeReportRejectReason> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(INVALID_ACCOUNT);
            case 101 -> Optional.of(OWN_SECURITIES_ACCOUNT_FORMAT_INVALID);
            case 102 -> Optional.of(COUNTERPARTY_SECURITIES_ACCOUNT_FORMAT_INVALID);
            case 3 -> Optional.of(TRADING_UNIT_SHORT_SALE);
            case 4 -> Optional.of(SHAREHOLDER_SHORT_SALE);
            case 6 -> Optional.of(PRICE_TOO_HIGH);
            case 601 -> Optional.of(PRICE_ABOVE_UPPER_LIMIT_REGULAR_SESSION);
            case 602 -> Optional.of(PRICE_ABOVE_UPPER_LIMIT_AFTER_HOURS_SESSION);
            case 603 -> Optional.of(PRICE_ABOVE_CEILING_IN_CALL_MATCHING);
            case 605 -> Optional.of(PRICE_ABOVE_CEILING_IN_CONTINUOUS_MATCHING);
            case 7 -> Optional.of(PRICE_TOO_LOW);
            case 701 -> Optional.of(PRICE_BELOW_LOWER_LIMIT_REGULAR_SESSION);
            case 702 -> Optional.of(PRICE_BELOW_LOWER_LIMIT_AFTER_HOURS_SESSION);
            case 705 -> Optional.of(PRICE_BELOW_FLOOR_IN_CALL_MATCHING);
            case 707 -> Optional.of(PRICE_BELOW_FLOOR_IN_CONTINUOUS_MATCHING);
            case 8 -> Optional.of(PRICE_ERROR);
            case 801 -> Optional.of(PRICE_NOT_A_MULTIPLE_OF_THE_TICK_SIZE);
            case 804 -> Optional.of(PRICE_VALUE_INVALID_MUST_BE_ZERO_ON_A_CANCEL_AND_NONZERO_OTHERWISE);
            case 807 -> Optional.of(STOP_PRICE_VALUE_INVALID);
            case 9 -> Optional.of(QUANTITY_INVALID);
            case 901 -> Optional.of(QUANTITY_ABOVE_MAXIMUM_REGULAR_SESSION);
            case 902 -> Optional.of(QUANTITY_BELOW_MINIMUM_REGULAR_SESSION);
            case 906 -> Optional.of(QUANTITY_NOT_A_MULTIPLE_OF_THE_BUY_OR_SELL_UNIT);
            case 909 -> Optional.of(QUANTITY_VALUE_INVALID_MUST_BE_ZERO_ON_A_CANCEL_AND_NONZERO_OTHERWISE);
            case 912 -> Optional.of(MINIMUM_TRADE_QUANTITY_VALUE_INVALID);
            case 12 -> Optional.of(ACCOUNT_INVALID);
            case 1201 -> Optional.of(SECURITIES_ACCOUNT_DOES_NOT_EXIST);
            case 1202 -> Optional.of(SECURITIES_ACCOUNT_DEACTIVATED);
            case 13 -> Optional.of(ACCOUNT_RESTRICTED);
            case 1301 -> Optional.of(ACCOUNT_TYPE_RESTRICTED_FOR_TRADING_UNIT);
            case 1302 -> Optional.of(ACCOUNT_TYPE_RESTRICTED_FOR_TRADING_UNIT_TYPE);
            case 1306 -> Optional.of(SECURITIES_ACCOUNT_RESTRICTED_FOR_TRADING_UNIT);
            case 1307 -> Optional.of(SECURITIES_ACCOUNT_RESTRICTED_FOR_TRADING_UNIT_TYPE);
            case 1310 -> Optional.of(SECURITIES_ACCOUNT_NOT_ALLOWED_THIS_BUSINESS);
            case 1315 -> Optional.of(CREDIT_ACCOUNT_MAY_NOT_BUY_NON_COLLATERAL_SECURITIES);
            case 1316 -> Optional.of(CREDIT_ACCOUNT_MARGIN_TRADING_ALLOWS_LIMIT_ORDERS_ONLY);
            case 1909 -> Optional.of(NEGOTIATED_TRADE_PAIRING_FAILED);
            case 22 -> Optional.of(AGREEMENT_NUMBER_ERROR);
            case 2201 -> Optional.of(AGREEMENT_NUMBER_DUPLICATE);
            case 2203 -> Optional.of(AGREEMENT_NUMBER_FORMAT_INVALID);
            case 23 -> Optional.of(INVALID_TRADING_UNIT);
            case 2301 -> Optional.of(TRADING_UNIT_DOES_NOT_EXIST);
            case 2302 -> Optional.of(TRADING_UNIT_DEACTIVATED);
            case 2317 -> Optional.of(TRADING_UNIT_CLOSED);
            case 2320 -> Optional.of(TRADING_UNIT_VALUE_INVALID);
            case 2323 -> Optional.of(FORCED_LIQUIDATION_FROM_A_NON_MARGIN_TRADING_UNIT);
            case 2324 -> Optional.of(MARGIN_TRADING_FROM_A_NON_MARGIN_TRADING_UNIT);
            case 2326 -> Optional.of(OWN_TRADING_UNIT_VALUE_INVALID);
            case 2327 -> Optional.of(SUBMITTING_TRADING_UNIT_VALUE_INVALID);
            case 2328 -> Optional.of(COUNTERPARTY_TRADING_UNIT_VALUE_INVALID);
            case 26 -> Optional.of(TRADING_UNIT_RESTRICTED);
            case 2601 -> Optional.of(TRADING_UNIT_RESTRICTED_FOR_SECURITY_CODE);
            case 2602 -> Optional.of(TRADING_UNIT_RESTRICTED_FOR_SECURITY_TYPE);
            case 2605 -> Optional.of(TRADING_UNIT_NOT_ALLOWED_THIS_BUSINESS_TYPE);
            case 2609 -> Optional.of(CUSTODIAN_MODE_QFII_ACCOUNT_DOES_NOT_MATCH_TRADING_UNIT);
            case 44 -> Optional.of(INVALID_BUSINESS);
            case 4402 -> Optional.of(MARGIN_TRADING_BUSINESS_NOT_SUPPORTED);
            case 4404 -> Optional.of(CREDIT_FLAG_VALUE_ERROR);
            case 45 -> Optional.of(ODD_LOT_SALE_PROHIBITED);
            case 4501 -> Optional.of(ODD_LOT_REMAINDER_MUST_BE_SOLD_AT_ONCE);
            case 51 -> Optional.of(BUSINESS_TYPE_ERROR);
            case 5101 -> Optional.of(SECURITY_TYPE_NOT_ALLOWED_THIS_BUSINESS_TYPE);
            case 5102 -> Optional.of(SECURITY_CODE_NOT_ALLOWED_THIS_BUSINESS_TYPE);
            case 5105 -> Optional.of(SECURITY_CODE_HAS_NO_SECURITY_TYPE);
            case 5107 -> Optional.of(BUSINESS_TYPE_INCORRECT);
            case 5108 -> Optional.of(SIDE_VALUE_ERROR);
            case 5109 -> Optional.of(ORDER_TYPE_VALUE_ERROR);
            case 5110 -> Optional.of(TRADE_REPORT_TRANSACTION_TYPE_VALUE_ERROR);
            case 5111 -> Optional.of(TRADE_REPORT_BUSINESS_TYPE_VALUE_ERROR);
            case 5112 -> Optional.of(TRADE_REPORT_BUSINESS_SUB_TYPE_VALUE_ERROR);
            case 5113 -> Optional.of(TRADE_REPORT_TYPE_VALUE_ERROR);
            case 5114 -> Optional.of(TRADE_REPORT_MODE_VALUE_ERROR);
            case 5115 -> Optional.of(MESSAGE_TYPE_VALUE_ERROR);
            case 52 -> Optional.of(BUSINESS_PROHIBITED);
            case 5201 -> Optional.of(SECURITY_SUSPENDED);
            case 5202 -> Optional.of(NO_CANCEL_DURING_CALL_MATCHING);
            case 5203 -> Optional.of(NO_SUBMISSION_WHILE_CLOSED);
            case 5204 -> Optional.of(BUSINESS_TYPE_NOT_ALLOWED_FOR_SECURITY_IN_THIS_PERIOD);
            case 53 -> Optional.of(NO_ORDER_TO_CANCEL);
            case 5301 -> Optional.of(NO_REGULAR_ORDER_TO_CANCEL);
            case 5303 -> Optional.of(CANCEL_SECURITY_CODE_DIFFERS_FROM_ORIGINAL_ORDER);
            case 5304 -> Optional.of(CANCEL_SECURITIES_ACCOUNT_DIFFERS_FROM_ORIGINAL_ORDER);
            case 5305 -> Optional.of(ORIGINAL_ORDER_OF_CANCEL_IS_NOT_A_BUY_OR_SELL_ORDER);
            case 59 -> Optional.of(INVALID_DEALER);
            case 5901 -> Optional.of(OWN_DEALER_CODE_NOT_ENABLED);
            case 5902 -> Optional.of(COUNTERPARTY_DEALER_CODE_NOT_ENABLED);
            case 5903 -> Optional.of(OWN_DEALER_CODE_VALUE_INVALID);
            case 5904 -> Optional.of(COUNTERPARTY_DEALER_CODE_VALUE_INVALID);
            case 60 -> Optional.of(INVALID_TRADER);
            case 6001 -> Optional.of(OWN_TRADER_CODE_NOT_ENABLED);
            case 6002 -> Optional.of(COUNTERPARTY_TRADER_CODE_NOT_ENABLED);
            case 6003 -> Optional.of(OWN_TRADER_CODE_VALUE_INVALID);
            case 6004 -> Optional.of(COUNTERPARTY_TRADER_CODE_VALUE_INVALID);
            case 61 -> Optional.of(APPLICATION_IDENTIFIER_VALUE_INVALID);
            case 62 -> Optional.of(OWN_BRANCH_IDENTIFICATION_CODE_VALUE_INVALID);
            case 6201 -> Optional.of(COUNTERPARTY_BRANCH_IDENTIFICATION_CODE_VALUE_INVALID);
            case 63 -> Optional.of(SETTLEMENT_METHOD_VALUE_INVALID);
            case 64 -> Optional.of(SETTLEMENT_PERIOD_VALUE_INVALID);
            case 65 -> Optional.of(TIME_IN_FORCE_TYPE_VALUE_INVALID);
            case 66 -> Optional.of(SECURITY_CODE_SOURCE_VALUE_INVALID);
            case 67 -> Optional.of(MAXIMUM_PRICE_LEVELS_VALUE_INVALID);
            case 68 -> Optional.of(CLEARING_FIRM_CODE_VALUE_INVALID);
            case 69 -> Optional.of(ORDER_RESTRICTIONS_VALUE_INVALID);
            case 70 -> Optional.of(ORDER_OWNER_TYPE_VALUE_INVALID);
            case 71 -> Optional.of(SECURITIES_HOLDING_ACCOUNTS_ABOVE_LIMIT);
            case 95 -> Optional.of(INVALID_CODE);
            case 9501 -> Optional.of(SECURITY_CODE_DOES_NOT_EXIST);
            case 9502 -> Optional.of(SECURITY_CODE_VALUE_INVALID);
            case 9503 -> Optional.of(SECURITY_CODE_FORMAT_INVALID);
            case 96 -> Optional.of(ORDER_TIME_FORMAT_INVALID);
            case 98 -> Optional.of(ORDER_NUMBER_INVALID);
            case 9801 -> Optional.of(CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_FORMAT_INVALID);
            case 9802 -> Optional.of(ORIGINAL_CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_FORMAT_INVALID);
            case 9803 -> Optional.of(CLIENT_ORDER_OR_TRADE_REPORT_NUMBER_DUPLICATE);
            case 99 -> Optional.of(OTHER_ERROR);
            case 9902 -> Optional.of(ORDER_VALIDATION_METHOD_DOES_NOT_EXIST);
            case 9903 -> Optional.of(ORDER_EXCEPTION_INCONSISTENT_WITH_MESSAGE_DEFINITION);
            case 20065 -> Optional.of(PLATFORM_CLOSED);
            case 20101 -> Optional.of(APPLICATION_IDENTIFIER_ERROR);
            case 20102 -> Optional.of(SECURITY_DOES_NOT_SUPPORT_THE_BUSINESS);
            case 20103 -> Optional.of(UNPACKING_FAILED);
            case 20104 -> Optional.of(PLATFORM_NOT_OPEN);
            case 20105 -> Optional.of(GATEWAY_HAS_NO_PERMISSION_FOR_TRADING_UNIT);
            case 20106 -> Optional.of(FIELD_VALUE_ERROR);
            case 20107 -> Optional.of(MESSAGE_TYPE_NOT_SUPPORTED);
            case 20108 -> Optional.of(ORDER_PLATFORM_ERROR);
            case 20112 -> Optional.of(GATEWAY_HAS_NO_ORDER_SUBMISSION_PERMISSION);
            case 29999 -> Optional.of(OTHER_ERROR_29999);
            default -> Optional.empty();
        };
    }
}
