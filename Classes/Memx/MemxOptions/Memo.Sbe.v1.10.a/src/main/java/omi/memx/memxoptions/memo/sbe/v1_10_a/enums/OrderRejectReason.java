package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Reason code for order rejection.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectReason {

    /**
     * UnknownSymbol
     */
    UNKNOWN_SYMBOL(1, "UnknownSymbol"),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED(2, "ExchangeClosed"),

    /**
     * DuplicateOrder
     */
    DUPLICATE_ORDER(6, "DuplicateOrder"),

    /**
     * PriceExceedsCurrentPriceBand
     */
    PRICE_EXCEEDS_CURRENT_PRICE_BAND(16, "PriceExceedsCurrentPriceBand"),

    /**
     * InvalidPriceIncrement
     */
    INVALID_PRICE_INCREMENT(18, "InvalidPriceIncrement"),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH(27, "MaxNotionalValuePerOrderRiskRuleBreach"),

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
     * MissingTimeInForce
     */
    MISSING_TIME_IN_FORCE(110, "MissingTimeInForce"),

    /**
     * InvalidTimeInForce
     */
    INVALID_TIME_IN_FORCE(111, "InvalidTimeInForce"),

    /**
     * MissingTradingCapacity
     */
    MISSING_TRADING_CAPACITY(112, "MissingTradingCapacity"),

    /**
     * InvalidTradingCapacity
     */
    INVALID_TRADING_CAPACITY(113, "InvalidTradingCapacity"),

    /**
     * MissingExecInst
     */
    MISSING_EXEC_INST(114, "MissingExecInst"),

    /**
     * InvalidExecInst
     */
    INVALID_EXEC_INST(115, "InvalidExecInst"),

    /**
     * MissingLimitPrice
     */
    MISSING_LIMIT_PRICE(118, "MissingLimitPrice"),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE(119, "InvalidLimitPrice"),

    /**
     * MissingMatchTradePreventionType
     */
    MISSING_MATCH_TRADE_PREVENTION_TYPE(124, "MissingMatchTradePreventionType"),

    /**
     * InvalidMatchTradePreventionType
     */
    INVALID_MATCH_TRADE_PREVENTION_TYPE(125, "InvalidMatchTradePreventionType"),

    /**
     * MissingCancelGroupID
     */
    MISSING_CANCEL_GROUP_ID(126, "MissingCancelGroupID"),

    /**
     * InvalidCancelGroupID
     */
    INVALID_CANCEL_GROUP_ID(127, "InvalidCancelGroupID"),

    /**
     * MissingMTPGroupID
     */
    MISSING_MTP_GROUP_ID(128, "MissingMTPGroupID"),

    /**
     * InvalidMTPGroupID
     */
    INVALID_MTP_GROUP_ID(129, "InvalidMTPGroupID"),

    /**
     * MissingRiskGroupID
     */
    MISSING_RISK_GROUP_ID(134, "MissingRiskGroupID"),

    /**
     * InvalidRiskGroupID
     */
    INVALID_RISK_GROUP_ID(135, "InvalidRiskGroupID"),

    /**
     * MissingEFID
     */
    MISSING_EFID(136, "MissingEFID"),

    /**
     * InvalidEFID
     */
    INVALID_EFID(137, "InvalidEFID"),

    /**
     * MissingListSeqNo
     */
    MISSING_LIST_SEQ_NO(138, "MissingListSeqNo"),

    /**
     * InvalidListSeqNo
     */
    INVALID_LIST_SEQ_NO(139, "InvalidListSeqNo"),

    /**
     * QuotesHaveDifferentUnderliers
     */
    QUOTES_HAVE_DIFFERENT_UNDERLIERS(140, "QuotesHaveDifferentUnderliers"),

    /**
     * TwoSidedQuotesCross
     */
    TWO_SIDED_QUOTES_CROSS(141, "TwoSidedQuotesCross"),

    /**
     * MissingPositionEffect
     */
    MISSING_POSITION_EFFECT(142, "MissingPositionEffect"),

    /**
     * InvalidPositionEffect
     */
    INVALID_POSITION_EFFECT(143, "InvalidPositionEffect"),

    /**
     * MissingRepriceBehaviorType
     */
    MISSING_REPRICE_BEHAVIOR_TYPE(144, "MissingRepriceBehaviorType"),

    /**
     * InvalidRepriceBehaviorType
     */
    INVALID_REPRICE_BEHAVIOR_TYPE(145, "InvalidRepriceBehaviorType"),

    /**
     * MissingRepriceFrequencyType
     */
    MISSING_REPRICE_FREQUENCY_TYPE(146, "MissingRepriceFrequencyType"),

    /**
     * InvalidRepriceFrequencyType
     */
    INVALID_REPRICE_FREQUENCY_TYPE(147, "InvalidRepriceFrequencyType"),

    /**
     * MissingPartyRoleType
     */
    MISSING_PARTY_ROLE_TYPE(148, "MissingPartyRoleType"),

    /**
     * InvalidPartyRoleType
     */
    INVALID_PARTY_ROLE_TYPE(149, "InvalidPartyRoleType"),

    /**
     * MissingPartyID
     */
    MISSING_PARTY_ID(150, "MissingPartyID"),

    /**
     * InvalidPartyID
     */
    INVALID_PARTY_ID(151, "InvalidPartyID"),

    /**
     * MissingPartyIDSource
     */
    MISSING_PARTY_ID_SOURCE(152, "MissingPartyIDSource"),

    /**
     * InvalidPartyIDSource
     */
    INVALID_PARTY_ID_SOURCE(153, "InvalidPartyIDSource"),

    /**
     * UnderlyingSymbolNotOpen
     */
    UNDERLYING_SYMBOL_NOT_OPEN(154, "UnderlyingSymbolNotOpen"),

    /**
     * MissingSendingTime
     */
    MISSING_SENDING_TIME(155, "MissingSendingTime"),

    /**
     * InvalidSendingTime
     */
    INVALID_SENDING_TIME(156, "InvalidSendingTime"),

    /**
     * MissingSubAccount
     */
    MISSING_SUB_ACCOUNT(157, "MissingSubAccount"),

    /**
     * InvalidSubAccount
     */
    INVALID_SUB_ACCOUNT(158, "InvalidSubAccount"),

    /**
     * MissingGiveUp
     */
    MISSING_GIVE_UP(159, "MissingGiveUp"),

    /**
     * InvalidGiveUp
     */
    INVALID_GIVE_UP(160, "InvalidGiveUp"),

    /**
     * MissingCMTA
     */
    MISSING_CMTA(161, "MissingCMTA"),

    /**
     * InvalidCMTA
     */
    INVALID_CMTA(162, "InvalidCMTA"),

    /**
     * MissingActionableID
     */
    MISSING_ACTIONABLE_ID(163, "MissingActionableID"),

    /**
     * InvalidActionableID
     */
    INVALID_ACTIONABLE_ID(164, "InvalidActionableID"),

    /**
     * MissingOptionalOCCData
     */
    MISSING_OPTIONAL_OCC_DATA(165, "MissingOptionalOCCData"),

    /**
     * InvalidOptionalOCCData
     */
    INVALID_OPTIONAL_OCC_DATA(166, "InvalidOptionalOCCData"),

    /**
     * MissingPreferredMarketMaker
     */
    MISSING_PREFERRED_MARKET_MAKER(167, "MissingPreferredMarketMaker"),

    /**
     * InvalidPreferredMarketMaker
     */
    INVALID_PREFERRED_MARKET_MAKER(168, "InvalidPreferredMarketMaker"),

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
     * InvalidModifierForOrderType
     */
    INVALID_MODIFIER_FOR_ORDER_TYPE(204, "InvalidModifierForOrderType"),

    /**
     * InvalidTimeInForceForOrderType
     */
    INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE(205, "InvalidTimeInForceForOrderType"),

    /**
     * InvalidModifiersCombination
     */
    INVALID_MODIFIERS_COMBINATION(206, "InvalidModifiersCombination"),

    /**
     * PostOnlyNotAllowed
     */
    POST_ONLY_NOT_ALLOWED(207, "PostOnlyNotAllowed"),

    /**
     * QuoteModifyRejected
     */
    QUOTE_MODIFY_REJECTED(208, "QuoteModifyRejected"),

    /**
     * QuotingDisabled
     */
    QUOTING_DISABLED(209, "QuotingDisabled"),

    /**
     * InvalidQuoteComponentCount
     */
    INVALID_QUOTE_COMPONENT_COUNT(210, "InvalidQuoteComponentCount"),

    /**
     * InvalidPreferredMarketMakerForTradingCapacity
     */
    INVALID_PREFERRED_MARKET_MAKER_FOR_TRADING_CAPACITY(212, "InvalidPreferredMarketMakerForTradingCapacity"),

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
     * MarketOrdersNotAllowed
     */
    MARKET_ORDERS_NOT_ALLOWED(330, "MarketOrdersNotAllowed"),

    /**
     * UnderlierOnRestrictedList
     */
    UNDERLIER_ON_RESTRICTED_LIST(331, "UnderlierOnRestrictedList"),

    /**
     * NullValue
     */
    NULL_VALUE(65535, "NullValue");

    private final int wire;

    private final String description;

    OrderRejectReason(int wire, String description) {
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
    public static Optional<OrderRejectReason> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(UNKNOWN_SYMBOL);
            case 2 -> Optional.of(EXCHANGE_CLOSED);
            case 6 -> Optional.of(DUPLICATE_ORDER);
            case 16 -> Optional.of(PRICE_EXCEEDS_CURRENT_PRICE_BAND);
            case 18 -> Optional.of(INVALID_PRICE_INCREMENT);
            case 27 -> Optional.of(MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH);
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
            case 110 -> Optional.of(MISSING_TIME_IN_FORCE);
            case 111 -> Optional.of(INVALID_TIME_IN_FORCE);
            case 112 -> Optional.of(MISSING_TRADING_CAPACITY);
            case 113 -> Optional.of(INVALID_TRADING_CAPACITY);
            case 114 -> Optional.of(MISSING_EXEC_INST);
            case 115 -> Optional.of(INVALID_EXEC_INST);
            case 118 -> Optional.of(MISSING_LIMIT_PRICE);
            case 119 -> Optional.of(INVALID_LIMIT_PRICE);
            case 124 -> Optional.of(MISSING_MATCH_TRADE_PREVENTION_TYPE);
            case 125 -> Optional.of(INVALID_MATCH_TRADE_PREVENTION_TYPE);
            case 126 -> Optional.of(MISSING_CANCEL_GROUP_ID);
            case 127 -> Optional.of(INVALID_CANCEL_GROUP_ID);
            case 128 -> Optional.of(MISSING_MTP_GROUP_ID);
            case 129 -> Optional.of(INVALID_MTP_GROUP_ID);
            case 134 -> Optional.of(MISSING_RISK_GROUP_ID);
            case 135 -> Optional.of(INVALID_RISK_GROUP_ID);
            case 136 -> Optional.of(MISSING_EFID);
            case 137 -> Optional.of(INVALID_EFID);
            case 138 -> Optional.of(MISSING_LIST_SEQ_NO);
            case 139 -> Optional.of(INVALID_LIST_SEQ_NO);
            case 140 -> Optional.of(QUOTES_HAVE_DIFFERENT_UNDERLIERS);
            case 141 -> Optional.of(TWO_SIDED_QUOTES_CROSS);
            case 142 -> Optional.of(MISSING_POSITION_EFFECT);
            case 143 -> Optional.of(INVALID_POSITION_EFFECT);
            case 144 -> Optional.of(MISSING_REPRICE_BEHAVIOR_TYPE);
            case 145 -> Optional.of(INVALID_REPRICE_BEHAVIOR_TYPE);
            case 146 -> Optional.of(MISSING_REPRICE_FREQUENCY_TYPE);
            case 147 -> Optional.of(INVALID_REPRICE_FREQUENCY_TYPE);
            case 148 -> Optional.of(MISSING_PARTY_ROLE_TYPE);
            case 149 -> Optional.of(INVALID_PARTY_ROLE_TYPE);
            case 150 -> Optional.of(MISSING_PARTY_ID);
            case 151 -> Optional.of(INVALID_PARTY_ID);
            case 152 -> Optional.of(MISSING_PARTY_ID_SOURCE);
            case 153 -> Optional.of(INVALID_PARTY_ID_SOURCE);
            case 154 -> Optional.of(UNDERLYING_SYMBOL_NOT_OPEN);
            case 155 -> Optional.of(MISSING_SENDING_TIME);
            case 156 -> Optional.of(INVALID_SENDING_TIME);
            case 157 -> Optional.of(MISSING_SUB_ACCOUNT);
            case 158 -> Optional.of(INVALID_SUB_ACCOUNT);
            case 159 -> Optional.of(MISSING_GIVE_UP);
            case 160 -> Optional.of(INVALID_GIVE_UP);
            case 161 -> Optional.of(MISSING_CMTA);
            case 162 -> Optional.of(INVALID_CMTA);
            case 163 -> Optional.of(MISSING_ACTIONABLE_ID);
            case 164 -> Optional.of(INVALID_ACTIONABLE_ID);
            case 165 -> Optional.of(MISSING_OPTIONAL_OCC_DATA);
            case 166 -> Optional.of(INVALID_OPTIONAL_OCC_DATA);
            case 167 -> Optional.of(MISSING_PREFERRED_MARKET_MAKER);
            case 168 -> Optional.of(INVALID_PREFERRED_MARKET_MAKER);
            case 200 -> Optional.of(HALTED);
            case 201 -> Optional.of(FIRM_DISABLED);
            case 202 -> Optional.of(EFID_DISABLED);
            case 203 -> Optional.of(ACCOUNT_DISABLED);
            case 204 -> Optional.of(INVALID_MODIFIER_FOR_ORDER_TYPE);
            case 205 -> Optional.of(INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE);
            case 206 -> Optional.of(INVALID_MODIFIERS_COMBINATION);
            case 207 -> Optional.of(POST_ONLY_NOT_ALLOWED);
            case 208 -> Optional.of(QUOTE_MODIFY_REJECTED);
            case 209 -> Optional.of(QUOTING_DISABLED);
            case 210 -> Optional.of(INVALID_QUOTE_COMPONENT_COUNT);
            case 212 -> Optional.of(INVALID_PREFERRED_MARKET_MAKER_FOR_TRADING_CAPACITY);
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
            case 330 -> Optional.of(MARKET_ORDERS_NOT_ALLOWED);
            case 331 -> Optional.of(UNDERLIER_ON_RESTRICTED_LIST);
            case 65535 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
