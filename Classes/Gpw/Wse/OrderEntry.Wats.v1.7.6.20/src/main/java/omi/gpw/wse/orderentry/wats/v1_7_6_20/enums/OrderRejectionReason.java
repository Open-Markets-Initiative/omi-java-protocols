package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Reason for rejecting the given order
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectionReason {

    /**
     * Not applicable
     */
    NA(0, "Not applicable"),

    /**
     * Order id not recognized by the system
     */
    UNKNOWN_ORDER(1, "Order id not recognized by the system"),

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
     * Cannot modify MiFID flags
     */
    CANNOT_MODIFY_MIFID_FLAGS(1012, "Cannot modify MiFID flags"),

    /**
     * The display quantity (displayQty) cannot exceed the order quantity
     */
    WRONG_DISPLAY_QTY_VALUE(1013, "The display quantity (displayQty) cannot exceed the order quantity"),

    /**
     * The Display quantity (displayQty) not allowed for specified order type - only for Iceberg
     */
    INVALID_DISPLAY_QTY(1014, "The Display quantity (displayQty) not allowed for specified order type - only for Iceberg"),

    /**
     * The value of the iceberg order is less than the required
     */
    ICEBERG_ORDER_VALUE_LESS_THAN_REQUIRED(1015, "The value of the iceberg order is less than the required"),

    /**
     * Attempt to submit an order with ExecInst = CancelOnConnectionLoss, while CoD being disabled for the ConnectionID used
     */
    COD_DISABLED_FOR_THE_CONNECTION_ID(1019, "Attempt to submit an order with ExecInst = CancelOnConnectionLoss, while CoD being disabled for the ConnectionID used"),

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
     * Invalid OrdType for selected market model
     */
    INVALID_ORD_TYPE_FOR_SELECTED_MARKET_MODEL(1032, "Invalid OrdType for selected market model"),

    /**
     * The remaining quantity (LeavesQty) must be greater than 0 after the modification
     */
    LEAVES_QUANTITY_MUST_BE_GREATER_THAN_ZERO_AFTER_MODIFICATION(1034, "The remaining quantity (LeavesQty) must be greater than 0 after the modification"),

    /**
     * The price is not allowed for a market order. In the binary protocol, the price field should have a value of 0
     */
    PRICE_NOT_ALLOWED(1035, "The price is not allowed for a market order. In the binary protocol, the price field should have a value of 0"),

    /**
     * Invalid TimeInForce for specified OrderType
     */
    INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE(1039, "Invalid TimeInForce for specified OrderType"),

    /**
     * Invalid TimeInForce for current market phase
     */
    INVALID_TIME_IN_FORCE_FOR_CURRENT_MARKET_PHASE(1040, "Invalid TimeInForce for current market phase"),

    /**
     * Invalid TimeInForce for selected market model
     */
    INVALID_TIME_IN_FORCE_FOR_SELECTED_MARKET_MODEL(1041, "Invalid TimeInForce for selected market model"),

    /**
     * Time In Force vs. Order Type combination restriction per Market Segment imposed by Market Operator
     */
    FORBIDDEN_ORD_TYPE_AND_TIME_IN_FORCE_COMBINATION_FOR_MARKET_SEGMENT(1042, "Time In Force vs. Order Type combination restriction per Market Segment imposed by Market Operator"),

    /**
     * ExpireTime (126) cannot be modified
     */
    EXPIRE_TIME_CANNOT_BE_MODIFIED(1043, "ExpireTime (126) cannot be modified"),

    /**
     * ExpireDate (432) not allowed for selected TimeInForce (59)
     */
    OBSOLETE_EXPIRE_DATE(1044, "ExpireDate (432) not allowed for selected TimeInForce (59)"),

    /**
     * The expiration date is earlier than the current date
     */
    EXPIRE_DATE_IN_PAST(1045, "The expiration date is earlier than the current date"),

    /**
     * ExpireTime (126) not allowed for selected TimeInForce (59)
     */
    OBSOLETE_EXPIRE_TIME(1046, "ExpireTime (126) not allowed for selected TimeInForce (59)"),

    /**
     * The expiration time is earlier than the current time
     */
    EXPIRE_TIME_IN_PAST(1047, "The expiration time is earlier than the current time"),

    /**
     * Please provide either a time or a date, but not both
     */
    AMBIGOUS_EXPIRE(1048, "Please provide either a time or a date, but not both"),

    /**
     * The expiration date exceeds the allowed limit
     */
    EXPIRE_DATE_EXCEEDS_LIMIT(1049, "The expiration date exceeds the allowed limit"),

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
     * Missing OrderOrigination for sponsored access connection
     */
    MISSING_ORDER_ORIGINATION_FOR_SPONSORED_ACCESS_CONNECTION(1055, "Missing OrderOrigination for sponsored access connection"),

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
     * Entry/modification/cancellation of orders and quotes is not possible when an instrument is being uncrossed
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_UNCROSSING(1060, "Entry/modification/cancellation of orders and quotes is not possible when an instrument is being uncrossed"),

    /**
     * Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION(1061, "Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended"),

    /**
     * Operations on orders and quotes forbidden due to Drop Copy disconnection
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DUE_TO_DROP_COPY_DISCONNECTION(1062, "Operations on orders and quotes forbidden due to Drop Copy disconnection"),

    /**
     * The trigger price not allowed for a specified order type
     */
    TRIGGER_PRICE_NOT_ALLOWED(1063, "The trigger price not allowed for a specified order type"),

    /**
     * The trigger price is not higher than the last trade price
     */
    TRIGGER_PRICE_NOT_HIGHER_THAN_LTP(1064, "The trigger price is not higher than the last trade price"),

    /**
     * The trigger price is not lower than the last trade price
     */
    TRIGGER_PRICE_NOT_LOWER_THAN_LTP(1065, "The trigger price is not lower than the last trade price"),

    /**
     * The trigger price is lower than the limit price
     */
    TRIGGER_PRICE_LOWER_THAN_PRICE(1066, "The trigger price is lower than the limit price"),

    /**
     * The trigger price is higher than the limit price
     */
    TRIGGER_PRICE_HIGHER_THAN_PRICE(1067, "The trigger price is higher than the limit price"),

    /**
     * The trigger price has been modified for the activated order
     */
    TRIGGER_PRICE_MODIFIED_FOR_ACTIVATED_ORDER(1068, "The trigger price has been modified for the activated order"),

    /**
     * TriggerPrice (1102) must be greater than 0
     */
    TRIGGER_PRICE_MUST_BE_GREATER_THAN_ZERO(1069, "TriggerPrice (1102) must be greater than 0"),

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
     * Invalid Client ID for sponsored connection
     */
    INVALID_CLIENT_ID_FOR_SPONSORED_CONNECTION(1078, "Invalid Client ID for sponsored connection"),

    /**
     * Invalid OrdType for sponsored connection
     */
    INVALID_ORD_TYPE_FOR_SPONSORED_CONNECTION(1079, "Invalid OrdType for sponsored connection"),

    /**
     * Forbidden OrderCapacity value for sponsored connection
     */
    FORBIDDEN_ORDER_CAPACITY_VALUE_FOR_SPONSORED_CONNECTION(1080, "Forbidden OrderCapacity value for sponsored connection"),

    /**
     * Market Model not supported sponsored connection
     */
    MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION(1081, "Market Model not supported sponsored connection"),

    /**
     * Invalid TimeInForce for sponsored connection
     */
    INVALID_TIME_IN_FORCE_FOR_SPONSORED_CONNECTION(1083, "Invalid TimeInForce for sponsored connection"),

    /**
     * Entry/modification/cancellation of orders and quotes by members, as well as block and cross trades submission is not allowed when an instrument remains in Early / Late Monitoring market phases
     */
    OPERATION_FORBIDDEN_DURING_EARLY_LATE_MONITORING(1084, "Entry/modification/cancellation of orders and quotes by members, as well as block and cross trades submission is not allowed when an instrument remains in Early / Late Monitoring market phases"),

    /**
     * Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI
     */
    INVALID_CLEARING_MEMBER_CODE_LENGTH(1085, "Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI"),

    /**
     * Operation could not be completed successfully due to a temporary lock. Resending the request is advised
     */
    OPERATION_UNSUCCESSFUL_RETRY_NEEDED(1086, "Operation could not be completed successfully due to a temporary lock. Resending the request is advised"),

    /**
     * Mass Quote not allowed for selected Market Model
     */
    MASS_QUOTE_NOT_ALLOWED_FOR_SELECTED_MARKET_MODEL(1201, "Mass Quote not allowed for selected Market Model"),

    /**
     * Instrument closed for trading
     */
    INSTRUMENT_CLOSED(1203, "Instrument closed for trading"),

    /**
     * OfferPx (133) must be greater than BidPx (132)
     */
    INVALID_BID_ASK_SPREAD(1208, "OfferPx (133) must be greater than BidPx (132)"),

    /**
     * Firm is not a Market Maker for this SecurityID (48)
     */
    NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT(1209, "Firm is not a Market Maker for this SecurityID (48)"),

    /**
     * Buy orders from participants are not allowed in BuyOnly phase
     */
    BUY_ORDER_NOT_ALLOWED(1301, "Buy orders from participants are not allowed in BuyOnly phase"),

    /**
     * Stop Orders not allowed when no opposite LP quote available
     */
    STOP_ORDERS_NOT_ALLOWED(1307, "Stop Orders not allowed when no opposite LP quote available"),

    /**
     * TriggerPrice (1102) must be higher than LP sell quote for buy Stop Order
     */
    TRIGGER_PRICE_MUST_BE_HIGHER_THAN_LP_SELL_QUOTE(1308, "TriggerPrice (1102) must be higher than LP sell quote for buy Stop Order"),

    /**
     * TriggerPrice (1102) must be lower than LP buy quote for sell Stop Order
     */
    TRIGGER_PRICE_MUST_BE_LOWER_THAN_LP_BUY_QUOTE(1309, "TriggerPrice (1102) must be lower than LP buy quote for sell Stop Order"),

    /**
     * Market Making in Hybrid market model is only possible using Mass Quote message
     */
    MARKET_MAKING_VIA_MASS_QUOTE_ONLY_ON_HYBRID_MARKET(1310, "Market Making in Hybrid market model is only possible using Mass Quote message"),

    /**
     * During BuyOnly state in Hybrid market model sell quotes are not accepted
     */
    SELL_QUOTES_NOT_ALLOWED_DURING_BUY_ONLY_STATE(1311, "During BuyOnly state in Hybrid market model sell quotes are not accepted"),

    /**
     * As soon as the instrument's knock-out barrier is reached by the underlying, any orders/quotes are no longer accepted into the order book
     */
    INSTRUMENT_KNOCKED_OUT(1312, "As soon as the instrument's knock-out barrier is reached by the underlying, any orders/quotes are no longer accepted into the order book"),

    /**
     * Only one sell order is allowed for IPO instrument
     */
    ONLY_ONE_SELL_ORDER_IS_ALLOWED_FOR_IPO(1401, "Only one sell order is allowed for IPO instrument"),

    /**
     * Only one buy order is allowed for Tender instrument
     */
    ONLY_ONE_BUY_ORDER_IS_ALLOWED_FOR_TENDER(1402, "Only one buy order is allowed for Tender instrument"),

    /**
     * Request not allowed for BLOCK instrument
     */
    REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT(2026, "Request not allowed for BLOCK instrument"),

    /**
     * Request not allowed for CROSS instrument
     */
    REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT(2028, "Request not allowed for CROSS instrument"),

    /**
     * The risk limit has not been defined
     */
    RISK_LIMIT_NOT_DEFINED(7000, "The risk limit has not been defined"),

    /**
     * The maximum order volume for the risk limit has been exceeded
     */
    RISK_MAXIMUM_ORDER_VOLUME_EXCEEDED(7001, "The maximum order volume for the risk limit has been exceeded"),

    /**
     * The maximum order value for the risk limit has been exceeded
     */
    RISK_MAXIMUM_ORDER_VALUE_EXCEEDED(7002, "The maximum order value for the risk limit has been exceeded"),

    /**
     * The order price has exceeded the risk limit
     */
    RISK_ORDER_PRICE_COLLAR_EXCEEDED(7003, "The order price has exceeded the risk limit"),

    /**
     * Dynamic Order Price Collar not defined
     */
    DYNAMIC_ORDER_PRICE_COLLAR_NOT_DEFINED(7004, "Dynamic Order Price Collar not defined"),

    /**
     * Static Order Price Collar not defined
     */
    STATIC_ORDER_PRICE_COLLAR_NOT_DEFINED(7005, "Static Order Price Collar not defined"),

    /**
     * Total traded value has exceeded the risk limit
     */
    TOTAL_TRADED_VALUE_EXCEEDED(7011, "Total traded value has exceeded the risk limit"),

    /**
     * Total traded buy value has exceeded the risk limit
     */
    TOTAL_TRADED_BUY_VALUE_EXCEEDED(7012, "Total traded buy value has exceeded the risk limit"),

    /**
     * Total traded sell value has exceeded the risk limit
     */
    TOTAL_TRADED_SELL_VALUE_EXCEEDED(7013, "Total traded sell value has exceeded the risk limit"),

    /**
     * Total open value has exceeded the risk limit
     */
    TOTAL_OPEN_VALUE_EXCEEDED(7014, "Total open value has exceeded the risk limit"),

    /**
     * Total open buy value has exceeded the risk limit
     */
    TOTAL_OPEN_BUY_VALUE_EXCEEDED(7015, "Total open buy value has exceeded the risk limit"),

    /**
     * Total open sell value has exceeded the risk limit
     */
    TOTAL_OPEN_SELL_VALUE_EXCEEDED(7016, "Total open sell value has exceeded the risk limit"),

    /**
     * Total risk value has exceeded the risk limit
     */
    TOTAL_RISK_VALUE_EXCEEDED(7017, "Total risk value has exceeded the risk limit"),

    /**
     * Total buy risk value has exceeded the risk limit
     */
    TOTAL_BUY_RISK_VALUE_EXCEEDED(7018, "Total buy risk value has exceeded the risk limit"),

    /**
     * Total sell risk value has exceeded the risk limit
     */
    TOTAL_SELL_RISK_VALUE_EXCEEDED(7019, "Total sell risk value has exceeded the risk limit"),

    /**
     * Total net risk value has exceeded the risk limit
     */
    TOTAL_NET_RISK_VALUE_EXCEEDED(7020, "Total net risk value has exceeded the risk limit"),

    /**
     * Maximum order count has exceeded the risk limit
     */
    MAX_ORDER_COUNT_EXCEEDED(7021, "Maximum order count has exceeded the risk limit"),

    /**
     * Rejected due to kill switch activation
     */
    REJECTED_DUE_TO_KILL_SWITCH_ACTIVATION(7022, "Rejected due to kill switch activation");

    private final int wire;

    private final String description;

    OrderRejectionReason(int wire, String description) {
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
    public static Optional<OrderRejectionReason> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(NA);
            case 1 -> Optional.of(UNKNOWN_ORDER);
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
            case 1012 -> Optional.of(CANNOT_MODIFY_MIFID_FLAGS);
            case 1013 -> Optional.of(WRONG_DISPLAY_QTY_VALUE);
            case 1014 -> Optional.of(INVALID_DISPLAY_QTY);
            case 1015 -> Optional.of(ICEBERG_ORDER_VALUE_LESS_THAN_REQUIRED);
            case 1019 -> Optional.of(COD_DISABLED_FOR_THE_CONNECTION_ID);
            case 1025 -> Optional.of(ORDER_QUANTITY_MUST_BE_GREATER_THAN_MINIMUM_QUANTITY);
            case 1026 -> Optional.of(ORDER_QUANTITY_MUST_BE_LOWER_THAN_MAXIMUM_QUANTITY);
            case 1027 -> Optional.of(ORDER_PRICE_MUST_BE_GREATER_THAN_MINIMUM_PRICE);
            case 1028 -> Optional.of(ORDER_PRICE_MUST_BE_LOWER_THAN_MAXIMUM_PRICE);
            case 1029 -> Optional.of(ORDER_PRICE_MUST_BE_NONZERO);
            case 1030 -> Optional.of(ORDER_VALUE_MUST_BE_GREATER_THAN_MINIMUM_VALUE);
            case 1031 -> Optional.of(ORDER_VALUE_MUST_BE_LOWER_THAN_MAXIMUM_VALUE);
            case 1032 -> Optional.of(INVALID_ORD_TYPE_FOR_SELECTED_MARKET_MODEL);
            case 1034 -> Optional.of(LEAVES_QUANTITY_MUST_BE_GREATER_THAN_ZERO_AFTER_MODIFICATION);
            case 1035 -> Optional.of(PRICE_NOT_ALLOWED);
            case 1039 -> Optional.of(INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE);
            case 1040 -> Optional.of(INVALID_TIME_IN_FORCE_FOR_CURRENT_MARKET_PHASE);
            case 1041 -> Optional.of(INVALID_TIME_IN_FORCE_FOR_SELECTED_MARKET_MODEL);
            case 1042 -> Optional.of(FORBIDDEN_ORD_TYPE_AND_TIME_IN_FORCE_COMBINATION_FOR_MARKET_SEGMENT);
            case 1043 -> Optional.of(EXPIRE_TIME_CANNOT_BE_MODIFIED);
            case 1044 -> Optional.of(OBSOLETE_EXPIRE_DATE);
            case 1045 -> Optional.of(EXPIRE_DATE_IN_PAST);
            case 1046 -> Optional.of(OBSOLETE_EXPIRE_TIME);
            case 1047 -> Optional.of(EXPIRE_TIME_IN_PAST);
            case 1048 -> Optional.of(AMBIGOUS_EXPIRE);
            case 1049 -> Optional.of(EXPIRE_DATE_EXCEEDS_LIMIT);
            case 1037 -> Optional.of(PRICE_BELOW_LOW_COLLAR);
            case 1038 -> Optional.of(PRICE_ABOVE_HIGH_COLLAR);
            case 1050 -> Optional.of(FIRM_IS_NOT_A_MARKET_MAKER);
            case 1055 -> Optional.of(MISSING_ORDER_ORIGINATION_FOR_SPONSORED_ACCESS_CONNECTION);
            case 1056 -> Optional.of(OPERATION_ON_REDISTRIBUTED_INSTRUMENTS_FORBIDDEN);
            case 1057 -> Optional.of(FIRM_NOT_AUTHORIZED_TO_BUY_AND_SELL_THE_INSTRUMENT);
            case 1058 -> Optional.of(FIRM_NOT_AUTHORIZED_TO_BUY_THE_INSTRUMENT);
            case 1059 -> Optional.of(FIRM_NOT_AUTHORIZED_TO_SELL_THE_INSTRUMENT);
            case 1060 -> Optional.of(OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_UNCROSSING);
            case 1061 -> Optional.of(OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION);
            case 1062 -> Optional.of(OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DUE_TO_DROP_COPY_DISCONNECTION);
            case 1063 -> Optional.of(TRIGGER_PRICE_NOT_ALLOWED);
            case 1064 -> Optional.of(TRIGGER_PRICE_NOT_HIGHER_THAN_LTP);
            case 1065 -> Optional.of(TRIGGER_PRICE_NOT_LOWER_THAN_LTP);
            case 1066 -> Optional.of(TRIGGER_PRICE_LOWER_THAN_PRICE);
            case 1067 -> Optional.of(TRIGGER_PRICE_HIGHER_THAN_PRICE);
            case 1068 -> Optional.of(TRIGGER_PRICE_MODIFIED_FOR_ACTIVATED_ORDER);
            case 1069 -> Optional.of(TRIGGER_PRICE_MUST_BE_GREATER_THAN_ZERO);
            case 1070 -> Optional.of(INVALID_PARTY_ID_FOR_CLIENT_ID);
            case 1071 -> Optional.of(INVALID_PARTY_ID_FOR_EXECUTING_TRADER);
            case 1072 -> Optional.of(INVALID_PARTY_ID_FOR_INVESTMENT_DECISION_MAKER);
            case 1075 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_PARTY_ID);
            case 1076 -> Optional.of(MISSING_CLEARING_MEMBER_CODE);
            case 1077 -> Optional.of(FORBIDDEN_CLEARING_MEMBER_CODE);
            case 1078 -> Optional.of(INVALID_CLIENT_ID_FOR_SPONSORED_CONNECTION);
            case 1079 -> Optional.of(INVALID_ORD_TYPE_FOR_SPONSORED_CONNECTION);
            case 1080 -> Optional.of(FORBIDDEN_ORDER_CAPACITY_VALUE_FOR_SPONSORED_CONNECTION);
            case 1081 -> Optional.of(MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION);
            case 1083 -> Optional.of(INVALID_TIME_IN_FORCE_FOR_SPONSORED_CONNECTION);
            case 1084 -> Optional.of(OPERATION_FORBIDDEN_DURING_EARLY_LATE_MONITORING);
            case 1085 -> Optional.of(INVALID_CLEARING_MEMBER_CODE_LENGTH);
            case 1086 -> Optional.of(OPERATION_UNSUCCESSFUL_RETRY_NEEDED);
            case 1201 -> Optional.of(MASS_QUOTE_NOT_ALLOWED_FOR_SELECTED_MARKET_MODEL);
            case 1203 -> Optional.of(INSTRUMENT_CLOSED);
            case 1208 -> Optional.of(INVALID_BID_ASK_SPREAD);
            case 1209 -> Optional.of(NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT);
            case 1301 -> Optional.of(BUY_ORDER_NOT_ALLOWED);
            case 1307 -> Optional.of(STOP_ORDERS_NOT_ALLOWED);
            case 1308 -> Optional.of(TRIGGER_PRICE_MUST_BE_HIGHER_THAN_LP_SELL_QUOTE);
            case 1309 -> Optional.of(TRIGGER_PRICE_MUST_BE_LOWER_THAN_LP_BUY_QUOTE);
            case 1310 -> Optional.of(MARKET_MAKING_VIA_MASS_QUOTE_ONLY_ON_HYBRID_MARKET);
            case 1311 -> Optional.of(SELL_QUOTES_NOT_ALLOWED_DURING_BUY_ONLY_STATE);
            case 1312 -> Optional.of(INSTRUMENT_KNOCKED_OUT);
            case 1401 -> Optional.of(ONLY_ONE_SELL_ORDER_IS_ALLOWED_FOR_IPO);
            case 1402 -> Optional.of(ONLY_ONE_BUY_ORDER_IS_ALLOWED_FOR_TENDER);
            case 2026 -> Optional.of(REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT);
            case 2028 -> Optional.of(REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT);
            case 7000 -> Optional.of(RISK_LIMIT_NOT_DEFINED);
            case 7001 -> Optional.of(RISK_MAXIMUM_ORDER_VOLUME_EXCEEDED);
            case 7002 -> Optional.of(RISK_MAXIMUM_ORDER_VALUE_EXCEEDED);
            case 7003 -> Optional.of(RISK_ORDER_PRICE_COLLAR_EXCEEDED);
            case 7004 -> Optional.of(DYNAMIC_ORDER_PRICE_COLLAR_NOT_DEFINED);
            case 7005 -> Optional.of(STATIC_ORDER_PRICE_COLLAR_NOT_DEFINED);
            case 7011 -> Optional.of(TOTAL_TRADED_VALUE_EXCEEDED);
            case 7012 -> Optional.of(TOTAL_TRADED_BUY_VALUE_EXCEEDED);
            case 7013 -> Optional.of(TOTAL_TRADED_SELL_VALUE_EXCEEDED);
            case 7014 -> Optional.of(TOTAL_OPEN_VALUE_EXCEEDED);
            case 7015 -> Optional.of(TOTAL_OPEN_BUY_VALUE_EXCEEDED);
            case 7016 -> Optional.of(TOTAL_OPEN_SELL_VALUE_EXCEEDED);
            case 7017 -> Optional.of(TOTAL_RISK_VALUE_EXCEEDED);
            case 7018 -> Optional.of(TOTAL_BUY_RISK_VALUE_EXCEEDED);
            case 7019 -> Optional.of(TOTAL_SELL_RISK_VALUE_EXCEEDED);
            case 7020 -> Optional.of(TOTAL_NET_RISK_VALUE_EXCEEDED);
            case 7021 -> Optional.of(MAX_ORDER_COUNT_EXCEEDED);
            case 7022 -> Optional.of(REJECTED_DUE_TO_KILL_SWITCH_ACTIVATION);
            default -> Optional.empty();
        };
    }
}
