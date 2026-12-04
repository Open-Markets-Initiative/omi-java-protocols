package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Code to identify reason for cancel rejection.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejReason {

    /**
     * TooLateToCancel
     */
    TOO_LATE_TO_CANCEL(0, "TooLateToCancel"),

    /**
     * UnknownOrder
     */
    UNKNOWN_ORDER(1, "UnknownOrder"),

    /**
     * OrderAlreadyPendingCancelOrReplace
     */
    ORDER_ALREADY_PENDING_CANCEL_OR_REPLACE(3, "OrderAlreadyPendingCancelOrReplace"),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID(6, "DuplicateClOrdID"),

    /**
     * PriceExceedsCurrentPriceBand
     */
    PRICE_EXCEEDS_CURRENT_PRICE_BAND(8, "PriceExceedsCurrentPriceBand"),

    /**
     * InvalidPriceIncrement
     */
    INVALID_PRICE_INCREMENT(18, "InvalidPriceIncrement"),

    /**
     * Other
     */
    OTHER(99, "Other"),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL(100, "MissingSymbol"),

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL(101, "InvalidSymbol"),

    /**
     * MissingClOrdID
     */
    MISSING_CL_ORD_ID(102, "MissingClOrdID"),

    /**
     * InvalidClOrdID
     */
    INVALID_CL_ORD_ID(103, "InvalidClOrdID"),

    /**
     * MissingSide
     */
    MISSING_SIDE(104, "MissingSide"),

    /**
     * InvalidSide
     */
    INVALID_SIDE(105, "InvalidSide"),

    /**
     * MissingOrderQty
     */
    MISSING_ORDER_QTY(106, "MissingOrderQty"),

    /**
     * InvalidOrderQty
     */
    INVALID_ORDER_QTY(107, "InvalidOrderQty"),

    /**
     * MissingOrderType
     */
    MISSING_ORDER_TYPE(108, "MissingOrderType"),

    /**
     * InvalidOrderType
     */
    INVALID_ORDER_TYPE(109, "InvalidOrderType"),

    /**
     * MissingLimitPrice
     */
    MISSING_LIMIT_PRICE(110, "MissingLimitPrice"),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE(111, "InvalidLimitPrice"),

    /**
     * MissingListSeqNo
     */
    MISSING_LIST_SEQ_NO(114, "MissingListSeqNo"),

    /**
     * InvalidListSeqNo
     */
    INVALID_LIST_SEQ_NO(115, "InvalidListSeqNo"),

    /**
     * MissingOrigClOrdID
     */
    MISSING_ORIG_CL_ORD_ID(116, "MissingOrigClOrdID"),

    /**
     * InvalidOrigClOrdID
     */
    INVALID_ORIG_CL_ORD_ID(117, "InvalidOrigClOrdID"),

    /**
     * MissingOrderID
     */
    MISSING_ORDER_ID(118, "MissingOrderID"),

    /**
     * InvalidOrderID
     */
    INVALID_ORDER_ID(119, "InvalidOrderID"),

    /**
     * MissingSendingTime
     */
    MISSING_SENDING_TIME(120, "MissingSendingTime"),

    /**
     * InvalidSendingTime
     */
    INVALID_SENDING_TIME(121, "InvalidSendingTime"),

    /**
     * Halted
     */
    HALTED(200, "Halted"),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED(201, "FirmDisabled"),

    /**
     * EFIDDisabled
     */
    EFID_DISABLED(202, "EFIDDisabled"),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED(203, "AccountDisabled"),

    /**
     * UnsupportedOrdTypeChange
     */
    UNSUPPORTED_ORD_TYPE_CHANGE(204, "UnsupportedOrdTypeChange"),

    /**
     * UnsupportedSideChange
     */
    UNSUPPORTED_SIDE_CHANGE(205, "UnsupportedSideChange"),

    /**
     * SymbolMismatch
     */
    SYMBOL_MISMATCH(206, "SymbolMismatch"),

    /**
     * OrigOrderIDMismatch
     */
    ORIG_ORDER_ID_MISMATCH(207, "OrigOrderIDMismatch"),

    /**
     * UnsupportedOrderPropertyChange
     */
    UNSUPPORTED_ORDER_PROPERTY_CHANGE(208, "UnsupportedOrderPropertyChange"),

    /**
     * NonTestSymbolsBlocked
     */
    NON_TEST_SYMBOLS_BLOCKED(300, "NonTestSymbolsBlocked"),

    /**
     * NotionalValueExceedsThreshold
     */
    NOTIONAL_VALUE_EXCEEDS_THRESHOLD(301, "NotionalValueExceedsThreshold"),

    /**
     * MaxNotionalValuePerOrderRiskRuleViolated
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_VIOLATED(302, "MaxNotionalValuePerOrderRiskRuleViolated"),

    /**
     * BlockNonTestSymbolRiskRuleViolated
     */
    BLOCK_NON_TEST_SYMBOL_RISK_RULE_VIOLATED(303, "BlockNonTestSymbolRiskRuleViolated"),

    /**
     * MaxContractsPerOrderRiskRuleViolated
     */
    MAX_CONTRACTS_PER_ORDER_RISK_RULE_VIOLATED(304, "MaxContractsPerOrderRiskRuleViolated"),

    /**
     * NBBOWidthExceedsThreshold
     */
    NBBO_WIDTH_EXCEEDS_THRESHOLD(305, "NBBOWidthExceedsThreshold"),

    /**
     * ExchangePriceValueCollarRiskRuleViolated
     */
    EXCHANGE_PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED(306, "ExchangePriceValueCollarRiskRuleViolated"),

    /**
     * ExecutionPriceHigherThanStrikePrice
     */
    EXECUTION_PRICE_HIGHER_THAN_STRIKE_PRICE(307, "ExecutionPriceHigherThanStrikePrice"),

    /**
     * MarketBuyWhenNBOIsZero
     */
    MARKET_BUY_WHEN_NBO_IS_ZERO(308, "MarketBuyWhenNBOIsZero"),

    /**
     * MarketSellWhenNBBGreaterThanThreshold
     */
    MARKET_SELL_WHEN_NBB_GREATER_THAN_THRESHOLD(309, "MarketSellWhenNBBGreaterThanThreshold"),

    /**
     * QuotePriceOutsideExchangeThreshold
     */
    QUOTE_PRICE_OUTSIDE_EXCHANGE_THRESHOLD(310, "QuotePriceOutsideExchangeThreshold"),

    /**
     * NumContractsExecutedExceedsThreshold
     */
    NUM_CONTRACTS_EXECUTED_EXCEEDS_THRESHOLD(312, "NumContractsExecutedExceedsThreshold"),

    /**
     * NotionalValueOfExecutionsExceedsThreshold
     */
    NOTIONAL_VALUE_OF_EXECUTIONS_EXCEEDS_THRESHOLD(313, "NotionalValueOfExecutionsExceedsThreshold"),

    /**
     * CountOfExecutionsExceedsThreshold
     */
    COUNT_OF_EXECUTIONS_EXCEEDS_THRESHOLD(314, "CountOfExecutionsExceedsThreshold"),

    /**
     * OutstandingPercentageThresholdExceeded
     */
    OUTSTANDING_PERCENTAGE_THRESHOLD_EXCEEDED(315, "OutstandingPercentageThresholdExceeded"),

    /**
     * TripsThresholdExceeded
     */
    TRIPS_THRESHOLD_EXCEEDED(316, "TripsThresholdExceeded"),

    /**
     * ISOOrdersNotAllowed
     */
    ISO_ORDERS_NOT_ALLOWED(317, "ISOOrdersNotAllowed"),

    /**
     * MarketIsCrossed
     */
    MARKET_IS_CROSSED(318, "MarketIsCrossed"),

    /**
     * ActiveRiskBreach
     */
    ACTIVE_RISK_BREACH(319, "ActiveRiskBreach"),

    /**
     * ManualRiskBreach
     */
    MANUAL_RISK_BREACH(320, "ManualRiskBreach"),

    /**
     * GrossNotionalValueExceedsThreshold
     */
    GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD(321, "GrossNotionalValueExceedsThreshold"),

    /**
     * NetNotionalValueExceedsThreshold
     */
    NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD(322, "NetNotionalValueExceedsThreshold"),

    /**
     * DuplicateOrderThresholdExceeded
     */
    DUPLICATE_ORDER_THRESHOLD_EXCEEDED(323, "DuplicateOrderThresholdExceeded"),

    /**
     * OrderRateThresholdExceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED(324, "OrderRateThresholdExceeded"),

    /**
     * MassCancelLockoutInEffect
     */
    MASS_CANCEL_LOCKOUT_IN_EFFECT(325, "MassCancelLockoutInEffect"),

    /**
     * MarketOrderGrossNotionalValueExceedsThreshold
     */
    MARKET_ORDER_GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD(326, "MarketOrderGrossNotionalValueExceedsThreshold"),

    /**
     * MarketOrderNetNotionalValueExceedsThreshold
     */
    MARKET_ORDER_NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD(327, "MarketOrderNetNotionalValueExceedsThreshold"),

    /**
     * LimitOrderFatFingerCheck
     */
    LIMIT_ORDER_FAT_FINGER_CHECK(328, "LimitOrderFatFingerCheck"),

    /**
     * BulkQuoteFatFingerCheck
     */
    BULK_QUOTE_FAT_FINGER_CHECK(329, "BulkQuoteFatFingerCheck"),

    /**
     * NullValue
     */
    NULL_VALUE(65535, "NullValue");

    private final int wire;

    private final String description;

    CxlRejReason(int wire, String description) {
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
    public static Optional<CxlRejReason> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(TOO_LATE_TO_CANCEL);
            case 1 -> Optional.of(UNKNOWN_ORDER);
            case 3 -> Optional.of(ORDER_ALREADY_PENDING_CANCEL_OR_REPLACE);
            case 6 -> Optional.of(DUPLICATE_CL_ORD_ID);
            case 8 -> Optional.of(PRICE_EXCEEDS_CURRENT_PRICE_BAND);
            case 18 -> Optional.of(INVALID_PRICE_INCREMENT);
            case 99 -> Optional.of(OTHER);
            case 100 -> Optional.of(MISSING_SYMBOL);
            case 101 -> Optional.of(INVALID_SYMBOL);
            case 102 -> Optional.of(MISSING_CL_ORD_ID);
            case 103 -> Optional.of(INVALID_CL_ORD_ID);
            case 104 -> Optional.of(MISSING_SIDE);
            case 105 -> Optional.of(INVALID_SIDE);
            case 106 -> Optional.of(MISSING_ORDER_QTY);
            case 107 -> Optional.of(INVALID_ORDER_QTY);
            case 108 -> Optional.of(MISSING_ORDER_TYPE);
            case 109 -> Optional.of(INVALID_ORDER_TYPE);
            case 110 -> Optional.of(MISSING_LIMIT_PRICE);
            case 111 -> Optional.of(INVALID_LIMIT_PRICE);
            case 114 -> Optional.of(MISSING_LIST_SEQ_NO);
            case 115 -> Optional.of(INVALID_LIST_SEQ_NO);
            case 116 -> Optional.of(MISSING_ORIG_CL_ORD_ID);
            case 117 -> Optional.of(INVALID_ORIG_CL_ORD_ID);
            case 118 -> Optional.of(MISSING_ORDER_ID);
            case 119 -> Optional.of(INVALID_ORDER_ID);
            case 120 -> Optional.of(MISSING_SENDING_TIME);
            case 121 -> Optional.of(INVALID_SENDING_TIME);
            case 200 -> Optional.of(HALTED);
            case 201 -> Optional.of(FIRM_DISABLED);
            case 202 -> Optional.of(EFID_DISABLED);
            case 203 -> Optional.of(ACCOUNT_DISABLED);
            case 204 -> Optional.of(UNSUPPORTED_ORD_TYPE_CHANGE);
            case 205 -> Optional.of(UNSUPPORTED_SIDE_CHANGE);
            case 206 -> Optional.of(SYMBOL_MISMATCH);
            case 207 -> Optional.of(ORIG_ORDER_ID_MISMATCH);
            case 208 -> Optional.of(UNSUPPORTED_ORDER_PROPERTY_CHANGE);
            case 300 -> Optional.of(NON_TEST_SYMBOLS_BLOCKED);
            case 301 -> Optional.of(NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 302 -> Optional.of(MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_VIOLATED);
            case 303 -> Optional.of(BLOCK_NON_TEST_SYMBOL_RISK_RULE_VIOLATED);
            case 304 -> Optional.of(MAX_CONTRACTS_PER_ORDER_RISK_RULE_VIOLATED);
            case 305 -> Optional.of(NBBO_WIDTH_EXCEEDS_THRESHOLD);
            case 306 -> Optional.of(EXCHANGE_PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED);
            case 307 -> Optional.of(EXECUTION_PRICE_HIGHER_THAN_STRIKE_PRICE);
            case 308 -> Optional.of(MARKET_BUY_WHEN_NBO_IS_ZERO);
            case 309 -> Optional.of(MARKET_SELL_WHEN_NBB_GREATER_THAN_THRESHOLD);
            case 310 -> Optional.of(QUOTE_PRICE_OUTSIDE_EXCHANGE_THRESHOLD);
            case 312 -> Optional.of(NUM_CONTRACTS_EXECUTED_EXCEEDS_THRESHOLD);
            case 313 -> Optional.of(NOTIONAL_VALUE_OF_EXECUTIONS_EXCEEDS_THRESHOLD);
            case 314 -> Optional.of(COUNT_OF_EXECUTIONS_EXCEEDS_THRESHOLD);
            case 315 -> Optional.of(OUTSTANDING_PERCENTAGE_THRESHOLD_EXCEEDED);
            case 316 -> Optional.of(TRIPS_THRESHOLD_EXCEEDED);
            case 317 -> Optional.of(ISO_ORDERS_NOT_ALLOWED);
            case 318 -> Optional.of(MARKET_IS_CROSSED);
            case 319 -> Optional.of(ACTIVE_RISK_BREACH);
            case 320 -> Optional.of(MANUAL_RISK_BREACH);
            case 321 -> Optional.of(GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 322 -> Optional.of(NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 323 -> Optional.of(DUPLICATE_ORDER_THRESHOLD_EXCEEDED);
            case 324 -> Optional.of(ORDER_RATE_THRESHOLD_EXCEEDED);
            case 325 -> Optional.of(MASS_CANCEL_LOCKOUT_IN_EFFECT);
            case 326 -> Optional.of(MARKET_ORDER_GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 327 -> Optional.of(MARKET_ORDER_NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 328 -> Optional.of(LIMIT_ORDER_FAT_FINGER_CHECK);
            case 329 -> Optional.of(BULK_QUOTE_FAT_FINGER_CHECK);
            case 65535 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
