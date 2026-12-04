package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Reason code for order rejection.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectReason {

    /**
     * UnknownSymbol
     */
    UNKNOWN_SYMBOL(1),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED(2),

    /**
     * DuplicateOrder
     */
    DUPLICATE_ORDER(6),

    /**
     * PriceExceedsCurrentPriceBand
     */
    PRICE_EXCEEDS_CURRENT_PRICE_BAND(16),

    /**
     * InvalidPriceIncrement
     */
    INVALID_PRICE_INCREMENT(18),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH(27),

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
     * MissingTimeInForce
     */
    MISSING_TIME_IN_FORCE(110),

    /**
     * InvalidTimeInForce
     */
    INVALID_TIME_IN_FORCE(111),

    /**
     * MissingTradingCapacity
     */
    MISSING_TRADING_CAPACITY(112),

    /**
     * InvalidTradingCapacity
     */
    INVALID_TRADING_CAPACITY(113),

    /**
     * MissingExecInst
     */
    MISSING_EXEC_INST(114),

    /**
     * InvalidExecInst
     */
    INVALID_EXEC_INST(115),

    /**
     * MissingLimitPrice
     */
    MISSING_LIMIT_PRICE(118),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE(119),

    /**
     * MissingMatchTradePreventionType
     */
    MISSING_MATCH_TRADE_PREVENTION_TYPE(124),

    /**
     * InvalidMatchTradePreventionType
     */
    INVALID_MATCH_TRADE_PREVENTION_TYPE(125),

    /**
     * MissingCancelGroupID
     */
    MISSING_CANCEL_GROUP_ID(126),

    /**
     * InvalidCancelGroupID
     */
    INVALID_CANCEL_GROUP_ID(127),

    /**
     * MissingMTPGroupID
     */
    MISSING_MTP_GROUP_ID(128),

    /**
     * InvalidMTPGroupID
     */
    INVALID_MTP_GROUP_ID(129),

    /**
     * MissingRiskGroupID
     */
    MISSING_RISK_GROUP_ID(134),

    /**
     * InvalidRiskGroupID
     */
    INVALID_RISK_GROUP_ID(135),

    /**
     * MissingEFID
     */
    MISSING_EFID(136),

    /**
     * InvalidEFID
     */
    INVALID_EFID(137),

    /**
     * MissingListSeqNo
     */
    MISSING_LIST_SEQ_NO(138),

    /**
     * InvalidListSeqNo
     */
    INVALID_LIST_SEQ_NO(139),

    /**
     * QuotesHaveDifferentUnderliers
     */
    QUOTES_HAVE_DIFFERENT_UNDERLIERS(140),

    /**
     * TwoSidedQuotesCross
     */
    TWO_SIDED_QUOTES_CROSS(141),

    /**
     * MissingPositionEffect
     */
    MISSING_POSITION_EFFECT(142),

    /**
     * InvalidPositionEffect
     */
    INVALID_POSITION_EFFECT(143),

    /**
     * MissingRepriceBehaviorType
     */
    MISSING_REPRICE_BEHAVIOR_TYPE(144),

    /**
     * InvalidRepriceBehaviorType
     */
    INVALID_REPRICE_BEHAVIOR_TYPE(145),

    /**
     * MissingRepriceFrequencyType
     */
    MISSING_REPRICE_FREQUENCY_TYPE(146),

    /**
     * InvalidRepriceFrequencyType
     */
    INVALID_REPRICE_FREQUENCY_TYPE(147),

    /**
     * MissingPartyRoleType
     */
    MISSING_PARTY_ROLE_TYPE(148),

    /**
     * InvalidPartyRoleType
     */
    INVALID_PARTY_ROLE_TYPE(149),

    /**
     * MissingPartyID
     */
    MISSING_PARTY_ID(150),

    /**
     * InvalidPartyID
     */
    INVALID_PARTY_ID(151),

    /**
     * MissingPartyIDSource
     */
    MISSING_PARTY_ID_SOURCE(152),

    /**
     * InvalidPartyIDSource
     */
    INVALID_PARTY_ID_SOURCE(153),

    /**
     * UnderlyingSymbolNotOpen
     */
    UNDERLYING_SYMBOL_NOT_OPEN(154),

    /**
     * MissingSendingTime
     */
    MISSING_SENDING_TIME(155),

    /**
     * InvalidSendingTime
     */
    INVALID_SENDING_TIME(156),

    /**
     * MissingSubAccount
     */
    MISSING_SUB_ACCOUNT(157),

    /**
     * InvalidSubAccount
     */
    INVALID_SUB_ACCOUNT(158),

    /**
     * MissingGiveUp
     */
    MISSING_GIVE_UP(159),

    /**
     * InvalidGiveUp
     */
    INVALID_GIVE_UP(160),

    /**
     * MissingCMTA
     */
    MISSING_CMTA(161),

    /**
     * InvalidCMTA
     */
    INVALID_CMTA(162),

    /**
     * MissingActionableID
     */
    MISSING_ACTIONABLE_ID(163),

    /**
     * InvalidActionableID
     */
    INVALID_ACTIONABLE_ID(164),

    /**
     * MissingOptionalOCCData
     */
    MISSING_OPTIONAL_OCC_DATA(165),

    /**
     * InvalidOptionalOCCData
     */
    INVALID_OPTIONAL_OCC_DATA(166),

    /**
     * MissingPreferredMarketMaker
     */
    MISSING_PREFERRED_MARKET_MAKER(167),

    /**
     * InvalidPreferredMarketMaker
     */
    INVALID_PREFERRED_MARKET_MAKER(168),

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
     * InvalidModifierForOrderType
     */
    INVALID_MODIFIER_FOR_ORDER_TYPE(204),

    /**
     * InvalidTimeInForceForOrderType
     */
    INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE(205),

    /**
     * InvalidModifiersCombination
     */
    INVALID_MODIFIERS_COMBINATION(206),

    /**
     * PostOnlyNotAllowed
     */
    POST_ONLY_NOT_ALLOWED(207),

    /**
     * QuoteModifyRejected
     */
    QUOTE_MODIFY_REJECTED(208),

    /**
     * QuotingDisabled
     */
    QUOTING_DISABLED(209),

    /**
     * InvalidQuoteComponentCount
     */
    INVALID_QUOTE_COMPONENT_COUNT(210),

    /**
     * InvalidPreferredMarketMakerForTradingCapacity
     */
    INVALID_PREFERRED_MARKET_MAKER_FOR_TRADING_CAPACITY(212),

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
     * MarketOrdersNotAllowed
     */
    MARKET_ORDERS_NOT_ALLOWED(330),

    /**
     * UnderlierOnRestrictedList
     */
    UNDERLIER_ON_RESTRICTED_LIST(331),

    /**
     * NullValue
     */
    NULL_VALUE(65535);

    private static final OrderRejectReason[] VALUES = values();

    private final int wire;

    OrderRejectReason(int wire) {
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
    public static OrderRejectReason get(int wire) {
        for (OrderRejectReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
