package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Code to identify reason for cancel rejection.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejReason {

    /**
     * TooLateToCancel
     */
    TOO_LATE_TO_CANCEL(0),

    /**
     * UnknownOrder
     */
    UNKNOWN_ORDER(1),

    /**
     * OrderAlreadyPendingCancelOrReplace
     */
    ORDER_ALREADY_PENDING_CANCEL_OR_REPLACE(3),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID(6),

    /**
     * PriceExceedsCurrentPriceBand
     */
    PRICE_EXCEEDS_CURRENT_PRICE_BAND(8),

    /**
     * InvalidPriceIncrement
     */
    INVALID_PRICE_INCREMENT(18),

    /**
     * Other
     */
    OTHER(99),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL(100),

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL(101),

    /**
     * MissingClOrdID
     */
    MISSING_CL_ORD_ID(102),

    /**
     * InvalidClOrdID
     */
    INVALID_CL_ORD_ID(103),

    /**
     * MissingSide
     */
    MISSING_SIDE(104),

    /**
     * InvalidSide
     */
    INVALID_SIDE(105),

    /**
     * MissingOrderQty
     */
    MISSING_ORDER_QTY(106),

    /**
     * InvalidOrderQty
     */
    INVALID_ORDER_QTY(107),

    /**
     * MissingOrderType
     */
    MISSING_ORDER_TYPE(108),

    /**
     * InvalidOrderType
     */
    INVALID_ORDER_TYPE(109),

    /**
     * MissingLimitPrice
     */
    MISSING_LIMIT_PRICE(110),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE(111),

    /**
     * MissingListSeqNo
     */
    MISSING_LIST_SEQ_NO(114),

    /**
     * InvalidListSeqNo
     */
    INVALID_LIST_SEQ_NO(115),

    /**
     * MissingOrigClOrdID
     */
    MISSING_ORIG_CL_ORD_ID(116),

    /**
     * InvalidOrigClOrdID
     */
    INVALID_ORIG_CL_ORD_ID(117),

    /**
     * MissingOrderID
     */
    MISSING_ORDER_ID(118),

    /**
     * InvalidOrderID
     */
    INVALID_ORDER_ID(119),

    /**
     * MissingSendingTime
     */
    MISSING_SENDING_TIME(120),

    /**
     * InvalidSendingTime
     */
    INVALID_SENDING_TIME(121),

    /**
     * Halted
     */
    HALTED(200),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED(201),

    /**
     * EFIDDisabled
     */
    EFID_DISABLED(202),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED(203),

    /**
     * UnsupportedOrdTypeChange
     */
    UNSUPPORTED_ORD_TYPE_CHANGE(204),

    /**
     * UnsupportedSideChange
     */
    UNSUPPORTED_SIDE_CHANGE(205),

    /**
     * SymbolMismatch
     */
    SYMBOL_MISMATCH(206),

    /**
     * OrigOrderIDMismatch
     */
    ORIG_ORDER_ID_MISMATCH(207),

    /**
     * UnsupportedOrderPropertyChange
     */
    UNSUPPORTED_ORDER_PROPERTY_CHANGE(208),

    /**
     * NonTestSymbolsBlocked
     */
    NON_TEST_SYMBOLS_BLOCKED(300),

    /**
     * NotionalValueExceedsThreshold
     */
    NOTIONAL_VALUE_EXCEEDS_THRESHOLD(301),

    /**
     * MaxNotionalValuePerOrderRiskRuleViolated
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_VIOLATED(302),

    /**
     * BlockNonTestSymbolRiskRuleViolated
     */
    BLOCK_NON_TEST_SYMBOL_RISK_RULE_VIOLATED(303),

    /**
     * MaxContractsPerOrderRiskRuleViolated
     */
    MAX_CONTRACTS_PER_ORDER_RISK_RULE_VIOLATED(304),

    /**
     * NBBOWidthExceedsThreshold
     */
    NBBO_WIDTH_EXCEEDS_THRESHOLD(305),

    /**
     * ExchangePriceValueCollarRiskRuleViolated
     */
    EXCHANGE_PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED(306),

    /**
     * ExecutionPriceHigherThanStrikePrice
     */
    EXECUTION_PRICE_HIGHER_THAN_STRIKE_PRICE(307),

    /**
     * MarketBuyWhenNBOIsZero
     */
    MARKET_BUY_WHEN_NBO_IS_ZERO(308),

    /**
     * MarketSellWhenNBBGreaterThanThreshold
     */
    MARKET_SELL_WHEN_NBB_GREATER_THAN_THRESHOLD(309),

    /**
     * QuotePriceOutsideExchangeThreshold
     */
    QUOTE_PRICE_OUTSIDE_EXCHANGE_THRESHOLD(310),

    /**
     * NumContractsExecutedExceedsThreshold
     */
    NUM_CONTRACTS_EXECUTED_EXCEEDS_THRESHOLD(312),

    /**
     * NotionalValueOfExecutionsExceedsThreshold
     */
    NOTIONAL_VALUE_OF_EXECUTIONS_EXCEEDS_THRESHOLD(313),

    /**
     * CountOfExecutionsExceedsThreshold
     */
    COUNT_OF_EXECUTIONS_EXCEEDS_THRESHOLD(314),

    /**
     * OutstandingPercentageThresholdExceeded
     */
    OUTSTANDING_PERCENTAGE_THRESHOLD_EXCEEDED(315),

    /**
     * TripsThresholdExceeded
     */
    TRIPS_THRESHOLD_EXCEEDED(316),

    /**
     * ISOOrdersNotAllowed
     */
    ISO_ORDERS_NOT_ALLOWED(317),

    /**
     * MarketIsCrossed
     */
    MARKET_IS_CROSSED(318),

    /**
     * ActiveRiskBreach
     */
    ACTIVE_RISK_BREACH(319),

    /**
     * ManualRiskBreach
     */
    MANUAL_RISK_BREACH(320),

    /**
     * GrossNotionalValueExceedsThreshold
     */
    GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD(321),

    /**
     * NetNotionalValueExceedsThreshold
     */
    NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD(322),

    /**
     * DuplicateOrderThresholdExceeded
     */
    DUPLICATE_ORDER_THRESHOLD_EXCEEDED(323),

    /**
     * OrderRateThresholdExceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED(324),

    /**
     * MassCancelLockoutInEffect
     */
    MASS_CANCEL_LOCKOUT_IN_EFFECT(325),

    /**
     * MarketOrderGrossNotionalValueExceedsThreshold
     */
    MARKET_ORDER_GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD(326),

    /**
     * MarketOrderNetNotionalValueExceedsThreshold
     */
    MARKET_ORDER_NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD(327),

    /**
     * LimitOrderFatFingerCheck
     */
    LIMIT_ORDER_FAT_FINGER_CHECK(328),

    /**
     * BulkQuoteFatFingerCheck
     */
    BULK_QUOTE_FAT_FINGER_CHECK(329),

    /**
     * NullValue
     */
    NULL_VALUE(65535);

    private static final CxlRejReason[] VALUES = values();

    private final int wire;

    CxlRejReason(int wire) {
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
    public static CxlRejReason get(int wire) {
        for (CxlRejReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
