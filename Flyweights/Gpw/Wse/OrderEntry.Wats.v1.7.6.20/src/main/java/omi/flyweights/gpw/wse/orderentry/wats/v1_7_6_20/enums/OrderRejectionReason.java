package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Reason for rejecting the given order
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectionReason {

    /**
     * Not applicable
     */
    NA(0),

    /**
     * Order id not recognized by the system
     */
    UNKNOWN_ORDER(1),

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
     * Cannot modify MiFID flags
     */
    CANNOT_MODIFY_MIFID_FLAGS(1012),

    /**
     * The display quantity (displayQty) cannot exceed the order quantity
     */
    WRONG_DISPLAY_QTY_VALUE(1013),

    /**
     * The Display quantity (displayQty) not allowed for specified order type - only for Iceberg
     */
    INVALID_DISPLAY_QTY(1014),

    /**
     * The value of the iceberg order is less than the required
     */
    ICEBERG_ORDER_VALUE_LESS_THAN_REQUIRED(1015),

    /**
     * Attempt to submit an order with ExecInst = CancelOnConnectionLoss, while CoD being disabled for the ConnectionID used
     */
    COD_DISABLED_FOR_THE_CONNECTION_ID(1019),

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
     * Invalid OrdType for selected market model
     */
    INVALID_ORD_TYPE_FOR_SELECTED_MARKET_MODEL(1032),

    /**
     * The remaining quantity (LeavesQty) must be greater than 0 after the modification
     */
    LEAVES_QUANTITY_MUST_BE_GREATER_THAN_ZERO_AFTER_MODIFICATION(1034),

    /**
     * The price is not allowed for a market order. In the binary protocol, the price field should have a value of 0
     */
    PRICE_NOT_ALLOWED(1035),

    /**
     * Invalid TimeInForce for specified OrderType
     */
    INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE(1039),

    /**
     * Invalid TimeInForce for current market phase
     */
    INVALID_TIME_IN_FORCE_FOR_CURRENT_MARKET_PHASE(1040),

    /**
     * Invalid TimeInForce for selected market model
     */
    INVALID_TIME_IN_FORCE_FOR_SELECTED_MARKET_MODEL(1041),

    /**
     * Time In Force vs. Order Type combination restriction per Market Segment imposed by Market Operator
     */
    FORBIDDEN_ORD_TYPE_AND_TIME_IN_FORCE_COMBINATION_FOR_MARKET_SEGMENT(1042),

    /**
     * ExpireTime (126) cannot be modified
     */
    EXPIRE_TIME_CANNOT_BE_MODIFIED(1043),

    /**
     * ExpireDate (432) not allowed for selected TimeInForce (59)
     */
    OBSOLETE_EXPIRE_DATE(1044),

    /**
     * The expiration date is earlier than the current date
     */
    EXPIRE_DATE_IN_PAST(1045),

    /**
     * ExpireTime (126) not allowed for selected TimeInForce (59)
     */
    OBSOLETE_EXPIRE_TIME(1046),

    /**
     * The expiration time is earlier than the current time
     */
    EXPIRE_TIME_IN_PAST(1047),

    /**
     * Please provide either a time or a date, but not both
     */
    AMBIGOUS_EXPIRE(1048),

    /**
     * The expiration date exceeds the allowed limit
     */
    EXPIRE_DATE_EXCEEDS_LIMIT(1049),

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
     * Missing OrderOrigination for sponsored access connection
     */
    MISSING_ORDER_ORIGINATION_FOR_SPONSORED_ACCESS_CONNECTION(1055),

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
     * Entry/modification/cancellation of orders and quotes is not possible when an instrument is being uncrossed
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_UNCROSSING(1060),

    /**
     * Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION(1061),

    /**
     * Operations on orders and quotes forbidden due to Drop Copy disconnection
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DUE_TO_DROP_COPY_DISCONNECTION(1062),

    /**
     * The trigger price not allowed for a specified order type
     */
    TRIGGER_PRICE_NOT_ALLOWED(1063),

    /**
     * The trigger price is not higher than the last trade price
     */
    TRIGGER_PRICE_NOT_HIGHER_THAN_LTP(1064),

    /**
     * The trigger price is not lower than the last trade price
     */
    TRIGGER_PRICE_NOT_LOWER_THAN_LTP(1065),

    /**
     * The trigger price is lower than the limit price
     */
    TRIGGER_PRICE_LOWER_THAN_PRICE(1066),

    /**
     * The trigger price is higher than the limit price
     */
    TRIGGER_PRICE_HIGHER_THAN_PRICE(1067),

    /**
     * The trigger price has been modified for the activated order
     */
    TRIGGER_PRICE_MODIFIED_FOR_ACTIVATED_ORDER(1068),

    /**
     * TriggerPrice (1102) must be greater than 0
     */
    TRIGGER_PRICE_MUST_BE_GREATER_THAN_ZERO(1069),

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
     * Invalid Client ID for sponsored connection
     */
    INVALID_CLIENT_ID_FOR_SPONSORED_CONNECTION(1078),

    /**
     * Invalid OrdType for sponsored connection
     */
    INVALID_ORD_TYPE_FOR_SPONSORED_CONNECTION(1079),

    /**
     * Forbidden OrderCapacity value for sponsored connection
     */
    FORBIDDEN_ORDER_CAPACITY_VALUE_FOR_SPONSORED_CONNECTION(1080),

    /**
     * Market Model not supported sponsored connection
     */
    MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION(1081),

    /**
     * Invalid TimeInForce for sponsored connection
     */
    INVALID_TIME_IN_FORCE_FOR_SPONSORED_CONNECTION(1083),

    /**
     * Entry/modification/cancellation of orders and quotes by members, as well as block and cross trades submission is not allowed when an instrument remains in Early / Late Monitoring market phases
     */
    OPERATION_FORBIDDEN_DURING_EARLY_LATE_MONITORING(1084),

    /**
     * Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI
     */
    INVALID_CLEARING_MEMBER_CODE_LENGTH(1085),

    /**
     * Operation could not be completed successfully due to a temporary lock. Resending the request is advised
     */
    OPERATION_UNSUCCESSFUL_RETRY_NEEDED(1086),

    /**
     * Mass Quote not allowed for selected Market Model
     */
    MASS_QUOTE_NOT_ALLOWED_FOR_SELECTED_MARKET_MODEL(1201),

    /**
     * Instrument closed for trading
     */
    INSTRUMENT_CLOSED(1203),

    /**
     * OfferPx (133) must be greater than BidPx (132)
     */
    INVALID_BID_ASK_SPREAD(1208),

    /**
     * Firm is not a Market Maker for this SecurityID (48)
     */
    NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT(1209),

    /**
     * Buy orders from participants are not allowed in BuyOnly phase
     */
    BUY_ORDER_NOT_ALLOWED(1301),

    /**
     * Stop Orders not allowed when no opposite LP quote available
     */
    STOP_ORDERS_NOT_ALLOWED(1307),

    /**
     * TriggerPrice (1102) must be higher than LP sell quote for buy Stop Order
     */
    TRIGGER_PRICE_MUST_BE_HIGHER_THAN_LP_SELL_QUOTE(1308),

    /**
     * TriggerPrice (1102) must be lower than LP buy quote for sell Stop Order
     */
    TRIGGER_PRICE_MUST_BE_LOWER_THAN_LP_BUY_QUOTE(1309),

    /**
     * Market Making in Hybrid market model is only possible using Mass Quote message
     */
    MARKET_MAKING_VIA_MASS_QUOTE_ONLY_ON_HYBRID_MARKET(1310),

    /**
     * During BuyOnly state in Hybrid market model sell quotes are not accepted
     */
    SELL_QUOTES_NOT_ALLOWED_DURING_BUY_ONLY_STATE(1311),

    /**
     * As soon as the instrument's knock-out barrier is reached by the underlying, any orders/quotes are no longer accepted into the order book
     */
    INSTRUMENT_KNOCKED_OUT(1312),

    /**
     * Only one sell order is allowed for IPO instrument
     */
    ONLY_ONE_SELL_ORDER_IS_ALLOWED_FOR_IPO(1401),

    /**
     * Only one buy order is allowed for Tender instrument
     */
    ONLY_ONE_BUY_ORDER_IS_ALLOWED_FOR_TENDER(1402),

    /**
     * Request not allowed for BLOCK instrument
     */
    REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT(2026),

    /**
     * Request not allowed for CROSS instrument
     */
    REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT(2028),

    /**
     * The risk limit has not been defined
     */
    RISK_LIMIT_NOT_DEFINED(7000),

    /**
     * The maximum order volume for the risk limit has been exceeded
     */
    RISK_MAXIMUM_ORDER_VOLUME_EXCEEDED(7001),

    /**
     * The maximum order value for the risk limit has been exceeded
     */
    RISK_MAXIMUM_ORDER_VALUE_EXCEEDED(7002),

    /**
     * The order price has exceeded the risk limit
     */
    RISK_ORDER_PRICE_COLLAR_EXCEEDED(7003),

    /**
     * Dynamic Order Price Collar not defined
     */
    DYNAMIC_ORDER_PRICE_COLLAR_NOT_DEFINED(7004),

    /**
     * Static Order Price Collar not defined
     */
    STATIC_ORDER_PRICE_COLLAR_NOT_DEFINED(7005),

    /**
     * Total traded value has exceeded the risk limit
     */
    TOTAL_TRADED_VALUE_EXCEEDED(7011),

    /**
     * Total traded buy value has exceeded the risk limit
     */
    TOTAL_TRADED_BUY_VALUE_EXCEEDED(7012),

    /**
     * Total traded sell value has exceeded the risk limit
     */
    TOTAL_TRADED_SELL_VALUE_EXCEEDED(7013),

    /**
     * Total open value has exceeded the risk limit
     */
    TOTAL_OPEN_VALUE_EXCEEDED(7014),

    /**
     * Total open buy value has exceeded the risk limit
     */
    TOTAL_OPEN_BUY_VALUE_EXCEEDED(7015),

    /**
     * Total open sell value has exceeded the risk limit
     */
    TOTAL_OPEN_SELL_VALUE_EXCEEDED(7016),

    /**
     * Total risk value has exceeded the risk limit
     */
    TOTAL_RISK_VALUE_EXCEEDED(7017),

    /**
     * Total buy risk value has exceeded the risk limit
     */
    TOTAL_BUY_RISK_VALUE_EXCEEDED(7018),

    /**
     * Total sell risk value has exceeded the risk limit
     */
    TOTAL_SELL_RISK_VALUE_EXCEEDED(7019),

    /**
     * Total net risk value has exceeded the risk limit
     */
    TOTAL_NET_RISK_VALUE_EXCEEDED(7020),

    /**
     * Maximum order count has exceeded the risk limit
     */
    MAX_ORDER_COUNT_EXCEEDED(7021),

    /**
     * Rejected due to kill switch activation
     */
    REJECTED_DUE_TO_KILL_SWITCH_ACTIVATION(7022);

    private static final OrderRejectionReason[] VALUES = values();

    private final int wire;

    OrderRejectionReason(int wire) {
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
    public static OrderRejectionReason get(int wire) {
        for (OrderRejectionReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
