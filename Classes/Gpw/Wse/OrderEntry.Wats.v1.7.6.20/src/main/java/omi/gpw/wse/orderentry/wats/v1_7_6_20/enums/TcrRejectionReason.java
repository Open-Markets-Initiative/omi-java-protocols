package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Reason for rejecting the given TCR
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TcrRejectionReason {

    /**
     * Not applicable
     */
    NA(1, "Not applicable"),

    /**
     * Exchange closed
     */
    EXCHANGE_CLOSED(2, "Exchange closed"),

    /**
     * Invalid price increment
     */
    INVALID_PRICE_INCREMENT(18, "Invalid price increment"),

    /**
     * Other
     */
    OTHER(99, "Other"),

    /**
     * Trading is not available for the instrument in its current phase
     */
    INSTRUMENT_PHASE_NO_TRADING(106, "Trading is not available for the instrument in its current phase"),

    /**
     * Unknown instrument
     */
    UNKNOWN_INSTRUMENT(1001, "Unknown instrument"),

    /**
     * Invalid execution trader
     */
    INVALID_EXECUTION_TRADER(1005, "Invalid execution trader"),

    /**
     * Invalid decision maker
     */
    INVALID_DECISION_MAKER(1006, "Invalid decision maker"),

    /**
     * Invalid client
     */
    INVALID_CLIENT_ID(1007, "Invalid client"),

    /**
     * Invalid Party Role Qualifier for Client Id Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_CLIENT_ID(1008, "Invalid Party Role Qualifier for Client Id Party group"),

    /**
     * Invalid Party Role Qualifier for Executing Trader Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_EXECUTING_TRADER(1009, "Invalid Party Role Qualifier for Executing Trader Party group"),

    /**
     * Invalid Party Role Qualifier for Investment Decision Maker Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_INVESTMENT_DECISION_MAKER(1010, "Invalid Party Role Qualifier for Investment Decision Maker Party group"),

    /**
     * The order quantity must be greater than the minimum quanity
     */
    ORDER_QUANTITY_MUST_BE_GREATER_THAN_MINIMUM_QUANTITY(1025, "The order quantity must be greater than the minimum quanity"),

    /**
     * The order quantity must be lower than the maximum quantity
     */
    ORDER_QUANTITY_MUST_BE_LOWER_THAN_MAXIMUM_QUANTITY(1026, "The order quantity must be lower than the maximum quantity"),

    /**
     * The order price must be greater than minimum price
     */
    ORDER_PRICE_MUST_BE_GREATER_THAN_MINIMUM_PRICE(1027, "The order price must be greater than minimum price"),

    /**
     * The order price must be greater than maximum price
     */
    ORDER_PRICE_MUST_BE_LOWER_THAN_MAXIMUM_PRICE(1028, "The order price must be greater than maximum price"),

    /**
     * The order price must be non-zero
     */
    ORDER_PRICE_MUST_BE_NONZERO(1029, "The order price must be non-zero"),

    /**
     * The order value must be greater than minimum value
     */
    ORDER_VALUE_MUST_BE_GREATER_THAN_MINIMUM_VALUE(1030, "The order value must be greater than minimum value"),

    /**
     * The order value must be lower than maximum value
     */
    ORDER_VALUE_MUST_BE_LOWER_THAN_MAXIMUM_VALUE(1031, "The order value must be lower than maximum value"),

    /**
     * The validation for collars has failed. The price is too low
     */
    PRICE_BELOW_LOW_COLLAR(1037, "The validation for collars has failed. The price is too low"),

    /**
     * The validation for collars has failed. The price is too high
     */
    PRICE_ABOVE_HIGH_COLLAR(1038, "The validation for collars has failed. The price is too high"),

    /**
     * Firm is not a Market Maker for this SecurityID (48)
     */
    FIRM_IS_NOT_A_MARKET_MAKER(1050, "Firm is not a Market Maker for this SecurityID (48)"),

    /**
     * Operation on redistributed instruments forbidden
     */
    OPERATION_ON_REDISTRIBUTED_INSTRUMENTS_FORBIDDEN(1056, "Operation on redistributed instruments forbidden"),

    /**
     * Firm has not been granted permission to buy and sell the selected instrument. Order entry/modification/cancellation is not possible
     */
    FIRM_NOT_AUTHORIZED_TO_BUY_AND_SELL_THE_INSTRUMENT(1057, "Firm has not been granted permission to buy and sell the selected instrument. Order entry/modification/cancellation is not possible"),

    /**
     * Firm has not been granted permission to buy the selected instrument (only selling is allowed). Order entry/modification/cancellation on the buy side is not possible
     */
    FIRM_NOT_AUTHORIZED_TO_BUY_THE_INSTRUMENT(1058, "Firm has not been granted permission to buy the selected instrument (only selling is allowed). Order entry/modification/cancellation on the buy side is not possible"),

    /**
     * Firm has not been granted permission to sell the selected instrument (only buying is allowed). Order entry/modification/cancellation on the sell side is not possible
     */
    FIRM_NOT_AUTHORIZED_TO_SELL_THE_INSTRUMENT(1059, "Firm has not been granted permission to sell the selected instrument (only buying is allowed). Order entry/modification/cancellation on the sell side is not possible"),

    /**
     * Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION(1061, "Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended"),

    /**
     * Invalid PartyID (448) for Client ID
     */
    INVALID_PARTY_ID_FOR_CLIENT_ID(1070, "Invalid PartyID (448) for Client ID"),

    /**
     * Invalid PartyID (448) for Executing Trader
     */
    INVALID_PARTY_ID_FOR_EXECUTING_TRADER(1071, "Invalid PartyID (448) for Executing Trader"),

    /**
     * Invalid PartyID (448) for Investment Decision Maker
     */
    INVALID_PARTY_ID_FOR_INVESTMENT_DECISION_MAKER(1072, "Invalid PartyID (448) for Investment Decision Maker"),

    /**
     * Invalid PartyRoleQualifier (2376) for PartyID (448)
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_PARTY_ID(1075, "Invalid PartyRoleQualifier (2376) for PartyID (448)"),

    /**
     * Missing ClearingMemberCode
     */
    MISSING_CLEARING_MEMBER_CODE(1076, "Missing ClearingMemberCode"),

    /**
     * Forbidden ClearingMemberCode
     */
    FORBIDDEN_CLEARING_MEMBER_CODE(1077, "Forbidden ClearingMemberCode"),

    /**
     * Market Model not supported sponsored connection
     */
    MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION(1081, "Market Model not supported sponsored connection"),

    /**
     * Entry/modification/cancellation of orders and quotes by members, as well as block and cross trades submission is not allowed when an instrument remains in Early / Late Monitoring market phases
     */
    OPERATION_FORBIDDEN_DURING_EARLY_LATE_MONITORING(1084, "Entry/modification/cancellation of orders and quotes by members, as well as block and cross trades submission is not allowed when an instrument remains in Early / Late Monitoring market phases"),

    /**
     * Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI
     */
    INVALID_CLEARING_MEMBER_CODE_LENGTH(1085, "Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI"),

    /**
     * Firm is not a Market Maker for this SecurityID (48)
     */
    NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT(1209, "Firm is not a Market Maker for this SecurityID (48)"),

    /**
     * Unknown trade report
     */
    UNKNOWN_TRADE_REPORT(2001, "Unknown trade report"),

    /**
     * Duplicate TradeReportId
     */
    DUPLICATE_TRADE_REPORT_ID(2002, "Duplicate TradeReportId"),

    /**
     * TradeReportType not compatible with TradeReportTransType
     */
    TRADE_REPORT_TYPE_NOT_COMPATIBLE_WITH_TRADE_REPORT_TRANS_TYPE(2005, "TradeReportType not compatible with TradeReportTransType"),

    /**
     * Invalid ExecType
     */
    INVALID_EXEC_TYPE(2008, "Invalid ExecType"),

    /**
     * TradeReportRefId not allowed
     */
    TRADE_REPORT_REF_ID_NOT_ALLOWED(2009, "TradeReportRefId not allowed"),

    /**
     * Settlement date cannot be earlier than minimum settlement date
     */
    SETTLEMENT_DATE_CANNOT_BE_EARLIER_THAN_MINIMUM_SETTLEMENT_DATE(2015, "Settlement date cannot be earlier than minimum settlement date"),

    /**
     * Settlement date cannot be later than maximum settlement date
     */
    SETTLEMENT_DATE_CANNOT_BE_LATER_THAN_MAXIMUM_SETTLEMENT_DATE(2016, "Settlement date cannot be later than maximum settlement date"),

    /**
     * In case settlement date provided does not follow settlement calendar
     */
    SETTLEMENT_DATE_MUST_BE_A_SETTLEMENT_DAY(2017, "In case settlement date provided does not follow settlement calendar"),

    /**
     * Unknown contra firm
     */
    UNKNOWN_CONTRA_FIRM(2022, "Unknown contra firm"),

    /**
     * Sent attribute does not match original value
     */
    SENT_ATTRIBUTE_DOES_NOT_MATCH_ORIGINAL_VALUE(2024, "Sent attribute does not match original value"),

    /**
     * Request not allowed for BLOCK instrument
     */
    REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT(2026, "Request not allowed for BLOCK instrument"),

    /**
     * Request not allowed for CLOB instrument
     */
    REQUEST_NOT_ALLOWED_FOR_CLOB_INSTRUMENT(2027, "Request not allowed for CLOB instrument"),

    /**
     * Request not allowed for CROSS instrument
     */
    REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT(2028, "Request not allowed for CROSS instrument"),

    /**
     * Cross not allowed outside of CLOB instrument spread
     */
    CROSS_NOT_ALLOWED_OUTSIDE_OF_CLOB_INSTRUMENT_SPREAD(2030, "Cross not allowed outside of CLOB instrument spread"),

    /**
     * Cross price not equal to the reference price
     */
    CROSS_PRICE_NOT_EQUAL_TO_THE_REFERENCE_PRICE(2031, "Cross price not equal to the reference price"),

    /**
     * Cross not allowed during CLOB instrument Auction or Suspension
     */
    CROSS_NOT_ALLOWED_DURING_CLOB_INSTRUMENT_AUCTION_OR_SUSPENSION(2032, "Cross not allowed during CLOB instrument Auction or Suspension"),

    /**
     * Forbidden SecondaryTradeReportID
     */
    FORBIDDEN_SECONDARY_TRADEREPORT_ID(2033, "Forbidden SecondaryTradeReportID"),

    /**
     * Unknown SecondaryTradeReportID
     */
    UNKNOWN_SECONDARY_TRADEREPORT_ID(2034, "Unknown SecondaryTradeReportID"),

    /**
     * Trading on BLOCK and CROSS instruments is not alllowed, because linked CLOB instrument has not been traded yet
     */
    NO_TRADE_FOR_CLOB_REFERENCE_INSTRUMENT(2035, "Trading on BLOCK and CROSS instruments is not alllowed, because linked CLOB instrument has not been traded yet");

    private final int wire;

    private final String description;

    TcrRejectionReason(int wire, String description) {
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
    public static Optional<TcrRejectionReason> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(NA);
            case 2 -> Optional.of(EXCHANGE_CLOSED);
            case 18 -> Optional.of(INVALID_PRICE_INCREMENT);
            case 99 -> Optional.of(OTHER);
            case 106 -> Optional.of(INSTRUMENT_PHASE_NO_TRADING);
            case 1001 -> Optional.of(UNKNOWN_INSTRUMENT);
            case 1005 -> Optional.of(INVALID_EXECUTION_TRADER);
            case 1006 -> Optional.of(INVALID_DECISION_MAKER);
            case 1007 -> Optional.of(INVALID_CLIENT_ID);
            case 1008 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_CLIENT_ID);
            case 1009 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_EXECUTING_TRADER);
            case 1010 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_INVESTMENT_DECISION_MAKER);
            case 1025 -> Optional.of(ORDER_QUANTITY_MUST_BE_GREATER_THAN_MINIMUM_QUANTITY);
            case 1026 -> Optional.of(ORDER_QUANTITY_MUST_BE_LOWER_THAN_MAXIMUM_QUANTITY);
            case 1027 -> Optional.of(ORDER_PRICE_MUST_BE_GREATER_THAN_MINIMUM_PRICE);
            case 1028 -> Optional.of(ORDER_PRICE_MUST_BE_LOWER_THAN_MAXIMUM_PRICE);
            case 1029 -> Optional.of(ORDER_PRICE_MUST_BE_NONZERO);
            case 1030 -> Optional.of(ORDER_VALUE_MUST_BE_GREATER_THAN_MINIMUM_VALUE);
            case 1031 -> Optional.of(ORDER_VALUE_MUST_BE_LOWER_THAN_MAXIMUM_VALUE);
            case 1037 -> Optional.of(PRICE_BELOW_LOW_COLLAR);
            case 1038 -> Optional.of(PRICE_ABOVE_HIGH_COLLAR);
            case 1050 -> Optional.of(FIRM_IS_NOT_A_MARKET_MAKER);
            case 1056 -> Optional.of(OPERATION_ON_REDISTRIBUTED_INSTRUMENTS_FORBIDDEN);
            case 1057 -> Optional.of(FIRM_NOT_AUTHORIZED_TO_BUY_AND_SELL_THE_INSTRUMENT);
            case 1058 -> Optional.of(FIRM_NOT_AUTHORIZED_TO_BUY_THE_INSTRUMENT);
            case 1059 -> Optional.of(FIRM_NOT_AUTHORIZED_TO_SELL_THE_INSTRUMENT);
            case 1061 -> Optional.of(OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION);
            case 1070 -> Optional.of(INVALID_PARTY_ID_FOR_CLIENT_ID);
            case 1071 -> Optional.of(INVALID_PARTY_ID_FOR_EXECUTING_TRADER);
            case 1072 -> Optional.of(INVALID_PARTY_ID_FOR_INVESTMENT_DECISION_MAKER);
            case 1075 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_PARTY_ID);
            case 1076 -> Optional.of(MISSING_CLEARING_MEMBER_CODE);
            case 1077 -> Optional.of(FORBIDDEN_CLEARING_MEMBER_CODE);
            case 1081 -> Optional.of(MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION);
            case 1084 -> Optional.of(OPERATION_FORBIDDEN_DURING_EARLY_LATE_MONITORING);
            case 1085 -> Optional.of(INVALID_CLEARING_MEMBER_CODE_LENGTH);
            case 1209 -> Optional.of(NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT);
            case 2001 -> Optional.of(UNKNOWN_TRADE_REPORT);
            case 2002 -> Optional.of(DUPLICATE_TRADE_REPORT_ID);
            case 2005 -> Optional.of(TRADE_REPORT_TYPE_NOT_COMPATIBLE_WITH_TRADE_REPORT_TRANS_TYPE);
            case 2008 -> Optional.of(INVALID_EXEC_TYPE);
            case 2009 -> Optional.of(TRADE_REPORT_REF_ID_NOT_ALLOWED);
            case 2015 -> Optional.of(SETTLEMENT_DATE_CANNOT_BE_EARLIER_THAN_MINIMUM_SETTLEMENT_DATE);
            case 2016 -> Optional.of(SETTLEMENT_DATE_CANNOT_BE_LATER_THAN_MAXIMUM_SETTLEMENT_DATE);
            case 2017 -> Optional.of(SETTLEMENT_DATE_MUST_BE_A_SETTLEMENT_DAY);
            case 2022 -> Optional.of(UNKNOWN_CONTRA_FIRM);
            case 2024 -> Optional.of(SENT_ATTRIBUTE_DOES_NOT_MATCH_ORIGINAL_VALUE);
            case 2026 -> Optional.of(REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT);
            case 2027 -> Optional.of(REQUEST_NOT_ALLOWED_FOR_CLOB_INSTRUMENT);
            case 2028 -> Optional.of(REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT);
            case 2030 -> Optional.of(CROSS_NOT_ALLOWED_OUTSIDE_OF_CLOB_INSTRUMENT_SPREAD);
            case 2031 -> Optional.of(CROSS_PRICE_NOT_EQUAL_TO_THE_REFERENCE_PRICE);
            case 2032 -> Optional.of(CROSS_NOT_ALLOWED_DURING_CLOB_INSTRUMENT_AUCTION_OR_SUSPENSION);
            case 2033 -> Optional.of(FORBIDDEN_SECONDARY_TRADEREPORT_ID);
            case 2034 -> Optional.of(UNKNOWN_SECONDARY_TRADEREPORT_ID);
            case 2035 -> Optional.of(NO_TRADE_FOR_CLOB_REFERENCE_INSTRUMENT);
            default -> Optional.empty();
        };
    }
}
