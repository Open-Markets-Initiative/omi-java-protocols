package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Reason for rejecting the given TCR
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TcrRejectionReason {

    /**
     * Not applicable
     */
    NA(1),

    /**
     * Exchange closed
     */
    EXCHANGE_CLOSED(2),

    /**
     * Invalid price increment
     */
    INVALID_PRICE_INCREMENT(18),

    /**
     * Other
     */
    OTHER(99),

    /**
     * Trading is not available for the instrument in its current phase
     */
    INSTRUMENT_PHASE_NO_TRADING(106),

    /**
     * Unknown instrument
     */
    UNKNOWN_INSTRUMENT(1001),

    /**
     * Invalid execution trader
     */
    INVALID_EXECUTION_TRADER(1005),

    /**
     * Invalid decision maker
     */
    INVALID_DECISION_MAKER(1006),

    /**
     * Invalid client
     */
    INVALID_CLIENT_ID(1007),

    /**
     * Invalid Party Role Qualifier for Client Id Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_CLIENT_ID(1008),

    /**
     * Invalid Party Role Qualifier for Executing Trader Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_EXECUTING_TRADER(1009),

    /**
     * Invalid Party Role Qualifier for Investment Decision Maker Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_INVESTMENT_DECISION_MAKER(1010),

    /**
     * The order quantity must be greater than the minimum quanity
     */
    ORDER_QUANTITY_MUST_BE_GREATER_THAN_MINIMUM_QUANTITY(1025),

    /**
     * The order quantity must be lower than the maximum quantity
     */
    ORDER_QUANTITY_MUST_BE_LOWER_THAN_MAXIMUM_QUANTITY(1026),

    /**
     * The order price must be greater than minimum price
     */
    ORDER_PRICE_MUST_BE_GREATER_THAN_MINIMUM_PRICE(1027),

    /**
     * The order price must be greater than maximum price
     */
    ORDER_PRICE_MUST_BE_LOWER_THAN_MAXIMUM_PRICE(1028),

    /**
     * The order price must be non-zero
     */
    ORDER_PRICE_MUST_BE_NONZERO(1029),

    /**
     * The order value must be greater than minimum value
     */
    ORDER_VALUE_MUST_BE_GREATER_THAN_MINIMUM_VALUE(1030),

    /**
     * The order value must be lower than maximum value
     */
    ORDER_VALUE_MUST_BE_LOWER_THAN_MAXIMUM_VALUE(1031),

    /**
     * The validation for collars has failed. The price is too low
     */
    PRICE_BELOW_LOW_COLLAR(1037),

    /**
     * The validation for collars has failed. The price is too high
     */
    PRICE_ABOVE_HIGH_COLLAR(1038),

    /**
     * Firm is not a Market Maker for this SecurityID (48)
     */
    FIRM_IS_NOT_A_MARKET_MAKER(1050),

    /**
     * Operation on redistributed instruments forbidden
     */
    OPERATION_ON_REDISTRIBUTED_INSTRUMENTS_FORBIDDEN(1056),

    /**
     * Firm has not been granted permission to buy and sell the selected instrument. Order entry/modification/cancellation is not possible
     */
    FIRM_NOT_AUTHORIZED_TO_BUY_AND_SELL_THE_INSTRUMENT(1057),

    /**
     * Firm has not been granted permission to buy the selected instrument (only selling is allowed). Order entry/modification/cancellation on the buy side is not possible
     */
    FIRM_NOT_AUTHORIZED_TO_BUY_THE_INSTRUMENT(1058),

    /**
     * Firm has not been granted permission to sell the selected instrument (only buying is allowed). Order entry/modification/cancellation on the sell side is not possible
     */
    FIRM_NOT_AUTHORIZED_TO_SELL_THE_INSTRUMENT(1059),

    /**
     * Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION(1061),

    /**
     * Invalid PartyID (448) for Client ID
     */
    INVALID_PARTY_ID_FOR_CLIENT_ID(1070),

    /**
     * Invalid PartyID (448) for Executing Trader
     */
    INVALID_PARTY_ID_FOR_EXECUTING_TRADER(1071),

    /**
     * Invalid PartyID (448) for Investment Decision Maker
     */
    INVALID_PARTY_ID_FOR_INVESTMENT_DECISION_MAKER(1072),

    /**
     * Invalid PartyRoleQualifier (2376) for PartyID (448)
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_PARTY_ID(1075),

    /**
     * Missing ClearingMemberCode
     */
    MISSING_CLEARING_MEMBER_CODE(1076),

    /**
     * Forbidden ClearingMemberCode
     */
    FORBIDDEN_CLEARING_MEMBER_CODE(1077),

    /**
     * Market Model not supported sponsored connection
     */
    MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION(1081),

    /**
     * Entry/modification/cancellation of orders and quotes by members, as well as block and cross trades submission is not allowed when an instrument remains in Early / Late Monitoring market phases
     */
    OPERATION_FORBIDDEN_DURING_EARLY_LATE_MONITORING(1084),

    /**
     * Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI
     */
    INVALID_CLEARING_MEMBER_CODE_LENGTH(1085),

    /**
     * Firm is not a Market Maker for this SecurityID (48)
     */
    NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT(1209),

    /**
     * Unknown trade report
     */
    UNKNOWN_TRADE_REPORT(2001),

    /**
     * Duplicate TradeReportId
     */
    DUPLICATE_TRADE_REPORT_ID(2002),

    /**
     * TradeReportType not compatible with TradeReportTransType
     */
    TRADE_REPORT_TYPE_NOT_COMPATIBLE_WITH_TRADE_REPORT_TRANS_TYPE(2005),

    /**
     * Invalid ExecType
     */
    INVALID_EXEC_TYPE(2008),

    /**
     * TradeReportRefId not allowed
     */
    TRADE_REPORT_REF_ID_NOT_ALLOWED(2009),

    /**
     * Settlement date cannot be earlier than minimum settlement date
     */
    SETTLEMENT_DATE_CANNOT_BE_EARLIER_THAN_MINIMUM_SETTLEMENT_DATE(2015),

    /**
     * Settlement date cannot be later than maximum settlement date
     */
    SETTLEMENT_DATE_CANNOT_BE_LATER_THAN_MAXIMUM_SETTLEMENT_DATE(2016),

    /**
     * In case settlement date provided does not follow settlement calendar
     */
    SETTLEMENT_DATE_MUST_BE_A_SETTLEMENT_DAY(2017),

    /**
     * Unknown contra firm
     */
    UNKNOWN_CONTRA_FIRM(2022),

    /**
     * Sent attribute does not match original value
     */
    SENT_ATTRIBUTE_DOES_NOT_MATCH_ORIGINAL_VALUE(2024),

    /**
     * Request not allowed for BLOCK instrument
     */
    REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT(2026),

    /**
     * Request not allowed for CLOB instrument
     */
    REQUEST_NOT_ALLOWED_FOR_CLOB_INSTRUMENT(2027),

    /**
     * Request not allowed for CROSS instrument
     */
    REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT(2028),

    /**
     * Cross not allowed outside of CLOB instrument spread
     */
    CROSS_NOT_ALLOWED_OUTSIDE_OF_CLOB_INSTRUMENT_SPREAD(2030),

    /**
     * Cross price not equal to the reference price
     */
    CROSS_PRICE_NOT_EQUAL_TO_THE_REFERENCE_PRICE(2031),

    /**
     * Cross not allowed during CLOB instrument Auction or Suspension
     */
    CROSS_NOT_ALLOWED_DURING_CLOB_INSTRUMENT_AUCTION_OR_SUSPENSION(2032),

    /**
     * Forbidden SecondaryTradeReportID
     */
    FORBIDDEN_SECONDARY_TRADEREPORT_ID(2033),

    /**
     * Unknown SecondaryTradeReportID
     */
    UNKNOWN_SECONDARY_TRADEREPORT_ID(2034),

    /**
     * Trading on BLOCK and CROSS instruments is not alllowed, because linked CLOB instrument has not been traded yet
     */
    NO_TRADE_FOR_CLOB_REFERENCE_INSTRUMENT(2035);

    private static final TcrRejectionReason[] VALUES = values();

    private final int wire;

    TcrRejectionReason(int wire) {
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
    public static TcrRejectionReason get(int wire) {
        for (TcrRejectionReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
