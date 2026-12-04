package omi.memx.memxequities.memo.sbe.v1_9.enums;

import java.util.Optional;

/**
 * Reason code for order rejection.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectReason {

    /**
     * Other
     */
    OTHER((short) 0, "Other"),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL((short) 1, "MissingSymbol"),

    /**
     * MissingLocate
     */
    MISSING_LOCATE((short) 2, "MissingLocate"),

    /**
     * MissingClOrdId
     */
    MISSING_CL_ORD_ID((short) 3, "MissingClOrdId"),

    /**
     * MissingSide
     */
    MISSING_SIDE((short) 4, "MissingSide"),

    /**
     * MissingOrderQuantity
     */
    MISSING_ORDER_QUANTITY((short) 5, "MissingOrderQuantity"),

    /**
     * MissingOrderType
     */
    MISSING_ORDER_TYPE((short) 6, "MissingOrderType"),

    /**
     * MissingTimeInForce
     */
    MISSING_TIME_IN_FORCE((short) 7, "MissingTimeInForce"),

    /**
     * MissingOrderCapacity
     */
    MISSING_ORDER_CAPACITY((short) 8, "MissingOrderCapacity"),

    /**
     * MissingExecInst
     */
    MISSING_EXEC_INST((short) 9, "MissingExecInst"),

    /**
     * MissingLimitPrice
     */
    MISSING_LIMIT_PRICE((short) 10, "MissingLimitPrice"),

    /**
     * MissingMaxFloor
     */
    MISSING_MAX_FLOOR((short) 11, "MissingMaxFloor"),

    /**
     * MissingReserveReplenishAmountType
     */
    MISSING_RESERVE_REPLENISH_AMOUNT_TYPE((short) 12, "MissingReserveReplenishAmountType"),

    /**
     * MissingReserveReplenishTimeType
     */
    MISSING_RESERVE_REPLENISH_TIME_TYPE((short) 13, "MissingReserveReplenishTimeType"),

    /**
     * MissingRandomReplenishValue
     */
    MISSING_RANDOM_REPLENISH_VALUE((short) 14, "MissingRandomReplenishValue"),

    /**
     * MissingRepriceFrequencyType
     */
    MISSING_REPRICE_FREQUENCY_TYPE((short) 15, "MissingRepriceFrequencyType"),

    /**
     * MissingRepriceBehaviorType
     */
    MISSING_REPRICE_BEHAVIOR_TYPE((short) 16, "MissingRepriceBehaviorType"),

    /**
     * MissingCustomerCapacityType
     */
    MISSING_CUSTOMER_CAPACITY_TYPE((short) 17, "MissingCustomerCapacityType"),

    /**
     * MissingExpireTime
     */
    MISSING_EXPIRE_TIME((short) 18, "MissingExpireTime"),

    /**
     * MissingPegType
     */
    MISSING_PEG_TYPE((short) 19, "MissingPegType"),

    /**
     * InvalidModifierForOrderType
     */
    INVALID_MODIFIER_FOR_ORDER_TYPE((short) 20, "InvalidModifierForOrderType"),

    /**
     * InvalidModifiersCombination
     */
    INVALID_MODIFIERS_COMBINATION((short) 21, "InvalidModifiersCombination"),

    /**
     * InvalidTradingSessionForOrderType
     */
    INVALID_TRADING_SESSION_FOR_ORDER_TYPE((short) 22, "InvalidTradingSessionForOrderType"),

    /**
     * InvalidTimeInForceForOrderType
     */
    INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE((short) 23, "InvalidTimeInForceForOrderType"),

    /**
     * InvalidMinQuantity
     */
    INVALID_MIN_QUANTITY((short) 24, "InvalidMinQuantity"),

    /**
     * InvalidOrderQuantity
     */
    INVALID_ORDER_QUANTITY((short) 25, "InvalidOrderQuantity"),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 26, "InvalidSide"),

    /**
     * InvalidOrderType
     */
    INVALID_ORDER_TYPE((short) 27, "InvalidOrderType"),

    /**
     * InvalidTimeInForce
     */
    INVALID_TIME_IN_FORCE((short) 28, "InvalidTimeInForce"),

    /**
     * InvalidOrderCapacity
     */
    INVALID_ORDER_CAPACITY((short) 29, "InvalidOrderCapacity"),

    /**
     * InvalidCustomerCapacity
     */
    INVALID_CUSTOMER_CAPACITY((short) 30, "InvalidCustomerCapacity"),

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL((short) 31, "InvalidSymbol"),

    /**
     * InvalidExpireTime
     */
    INVALID_EXPIRE_TIME((short) 32, "InvalidExpireTime"),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE((short) 33, "InvalidLimitPrice"),

    /**
     * InvalidLimitPriceIncrement
     */
    INVALID_LIMIT_PRICE_INCREMENT((short) 34, "InvalidLimitPriceIncrement"),

    /**
     * InvalidMaxFloor
     */
    INVALID_MAX_FLOOR((short) 35, "InvalidMaxFloor"),

    /**
     * InvalidRandomReplenishValue
     */
    INVALID_RANDOM_REPLENISH_VALUE((short) 36, "InvalidRandomReplenishValue"),

    /**
     * InvalidRandomReplenishValueForReserveType
     */
    INVALID_RANDOM_REPLENISH_VALUE_FOR_RESERVE_TYPE((short) 37, "InvalidRandomReplenishValueForReserveType"),

    /**
     * InvalidReserveReplenishAmountType
     */
    INVALID_RESERVE_REPLENISH_AMOUNT_TYPE((short) 38, "InvalidReserveReplenishAmountType"),

    /**
     * InvalidReserveReplenishTimeType
     */
    INVALID_RESERVE_REPLENISH_TIME_TYPE((short) 39, "InvalidReserveReplenishTimeType"),

    /**
     * InvalidRepriceFrequencyType
     */
    INVALID_REPRICE_FREQUENCY_TYPE((short) 40, "InvalidRepriceFrequencyType"),

    /**
     * InvalidRepriceBehaviorType
     */
    INVALID_REPRICE_BEHAVIOR_TYPE((short) 41, "InvalidRepriceBehaviorType"),

    /**
     * InvalidRepriceBehaviorForRepriceFrequency
     */
    INVALID_REPRICE_BEHAVIOR_FOR_REPRICE_FREQUENCY((short) 42, "InvalidRepriceBehaviorForRepriceFrequency"),

    /**
     * InvalidMPIDValue
     */
    INVALID_MPID_VALUE((short) 43, "InvalidMPIDValue"),

    /**
     * InvalidPegType
     */
    INVALID_PEG_TYPE((short) 44, "InvalidPegType"),

    /**
     * InvalidModifierForPegType
     */
    INVALID_MODIFIER_FOR_PEG_TYPE((short) 45, "InvalidModifierForPegType"),

    /**
     * InvalidLocate
     */
    INVALID_LOCATE((short) 46, "InvalidLocate"),

    /**
     * SymbolHaltedOrPaused
     */
    SYMBOL_HALTED_OR_PAUSED((short) 47, "SymbolHaltedOrPaused"),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 48, "ExchangeClosed"),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 49, "DuplicateClOrdID"),

    /**
     * OrderSizeExceedsLimit
     */
    ORDER_SIZE_EXCEEDS_LIMIT((short) 50, "OrderSizeExceedsLimit"),

    /**
     * OrderNotionalExceedsLimit
     */
    ORDER_NOTIONAL_EXCEEDS_LIMIT((short) 51, "OrderNotionalExceedsLimit"),

    /**
     * BlockISORiskRuleViolated
     */
    BLOCK_ISO_RISK_RULE_VIOLATED((short) 52, "BlockISORiskRuleViolated"),

    /**
     * BlockSessionRiskRuleViolated
     */
    BLOCK_SESSION_RISK_RULE_VIOLATED((short) 53, "BlockSessionRiskRuleViolated"),

    /**
     * BlockSellShortRiskRuleViolated
     */
    BLOCK_SELL_SHORT_RISK_RULE_VIOLATED((short) 54, "BlockSellShortRiskRuleViolated"),

    /**
     * BlockNonTestSymbolsRiskRuleViolated
     */
    BLOCK_NON_TEST_SYMBOLS_RISK_RULE_VIOLATED((short) 55, "BlockNonTestSymbolsRiskRuleViolated"),

    /**
     * MaxSharesPerOrderRiskRuleBreach
     */
    MAX_SHARES_PER_ORDER_RISK_RULE_BREACH((short) 56, "MaxSharesPerOrderRiskRuleBreach"),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH((short) 57, "MaxNotionalValuePerOrderRiskRuleBreach"),

    /**
     * PricePercentCollarRiskRuleViolated
     */
    PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED((short) 58, "PricePercentCollarRiskRuleViolated"),

    /**
     * PriceValueCollarRiskRuleViolated
     */
    PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED((short) 59, "PriceValueCollarRiskRuleViolated"),

    /**
     * MaxADVPercentPerOrderRiskRuleBreach
     */
    MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH((short) 60, "MaxADVPercentPerOrderRiskRuleBreach"),

    /**
     * DailyGrossNotionalExposureRiskRuleBreach
     */
    DAILY_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 61, "DailyGrossNotionalExposureRiskRuleBreach"),

    /**
     * DailyNetNotionalExposureRiskRuleBreach
     */
    DAILY_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 62, "DailyNetNotionalExposureRiskRuleBreach"),

    /**
     * MaxNumDuplicateOrdersRiskRuleBreach
     */
    MAX_NUM_DUPLICATE_ORDERS_RISK_RULE_BREACH((short) 63, "MaxNumDuplicateOrdersRiskRuleBreach"),

    /**
     * MaxOrderRateRiskRuleBreach
     */
    MAX_ORDER_RATE_RISK_RULE_BREACH((short) 64, "MaxOrderRateRiskRuleBreach"),

    /**
     * RestrictedSecurityRiskRuleViolated
     */
    RESTRICTED_SECURITY_RISK_RULE_VIOLATED((short) 65, "RestrictedSecurityRiskRuleViolated"),

    /**
     * HardToBorrowSecurityRiskRuleViolated
     */
    HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED((short) 66, "HardToBorrowSecurityRiskRuleViolated"),

    /**
     * InvalidSelfTradePreventionConfiguration
     */
    INVALID_SELF_TRADE_PREVENTION_CONFIGURATION((short) 67, "InvalidSelfTradePreventionConfiguration"),

    /**
     * InvalidSelfTradePreventionType
     */
    INVALID_SELF_TRADE_PREVENTION_TYPE((short) 68, "InvalidSelfTradePreventionType"),

    /**
     * InvalidRiskGroupId
     */
    INVALID_RISK_GROUP_ID((short) 69, "InvalidRiskGroupId"),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED((short) 70, "FirmDisabled"),

    /**
     * MPIDDisabled
     */
    MPID_DISABLED((short) 71, "MPIDDisabled"),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED((short) 72, "AccountDisabled"),

    /**
     * NoNBBOAvailable
     */
    NO_NBBO_AVAILABLE((short) 73, "NoNBBOAvailable"),

    /**
     * CannotTradeNonTestSymbol
     */
    CANNOT_TRADE_NON_TEST_SYMBOL((short) 74, "CannotTradeNonTestSymbol"),

    /**
     * MissingFirm
     */
    MISSING_FIRM((short) 75, "MissingFirm"),

    /**
     * MissingAccount
     */
    MISSING_ACCOUNT((short) 76, "MissingAccount"),

    /**
     * MissingMPID
     */
    MISSING_MPID((short) 77, "MissingMPID"),

    /**
     * MissingRiskGroup
     */
    MISSING_RISK_GROUP((short) 78, "MissingRiskGroup"),

    /**
     * DailyMarketOrderGrossNotionalExposureRiskRuleBreach
     */
    DAILY_MARKET_ORDER_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 79, "DailyMarketOrderGrossNotionalExposureRiskRuleBreach"),

    /**
     * DailyMarketOrderNetNotionalExposureRiskRuleBreach
     */
    DAILY_MARKET_ORDER_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 80, "DailyMarketOrderNetNotionalExposureRiskRuleBreach"),

    /**
     * MissingDispMethodType
     */
    MISSING_DISP_METHOD_TYPE((short) 81, "MissingDispMethodType"),

    /**
     * MissingFirmRiskSetting
     */
    MISSING_FIRM_RISK_SETTING((short) 82, "MissingFirmRiskSetting"),

    /**
     * InvalidAccountMPIDToFirm
     */
    INVALID_ACCOUNT_MPID_TO_FIRM((short) 83, "InvalidAccountMPIDToFirm"),

    /**
     * InvalidPegOffsetValue
     */
    INVALID_PEG_OFFSET_VALUE((short) 84, "InvalidPegOffsetValue"),

    /**
     * InvalidDispMethodType
     */
    INVALID_DISP_METHOD_TYPE((short) 85, "InvalidDispMethodType"),

    /**
     * MissingCancelGroupId
     */
    MISSING_CANCEL_GROUP_ID((short) 86, "MissingCancelGroupId"),

    /**
     * InvalidCancelGroupId
     */
    INVALID_CANCEL_GROUP_ID((short) 87, "InvalidCancelGroupId"),

    /**
     * MissingSTPGroupId
     */
    MISSING_STP_GROUP_ID((short) 88, "MissingSTPGroupId"),

    /**
     * InvalidSTPGroupId
     */
    INVALID_STP_GROUP_ID((short) 89, "InvalidSTPGroupId"),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 90, "InvalidClOrdId"),

    /**
     * InvalidLnkId
     */
    INVALID_LNK_ID((short) 91, "InvalidLnkId"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    OrderRejectReason(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<OrderRejectReason> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(OTHER);
            case 1 -> Optional.of(MISSING_SYMBOL);
            case 2 -> Optional.of(MISSING_LOCATE);
            case 3 -> Optional.of(MISSING_CL_ORD_ID);
            case 4 -> Optional.of(MISSING_SIDE);
            case 5 -> Optional.of(MISSING_ORDER_QUANTITY);
            case 6 -> Optional.of(MISSING_ORDER_TYPE);
            case 7 -> Optional.of(MISSING_TIME_IN_FORCE);
            case 8 -> Optional.of(MISSING_ORDER_CAPACITY);
            case 9 -> Optional.of(MISSING_EXEC_INST);
            case 10 -> Optional.of(MISSING_LIMIT_PRICE);
            case 11 -> Optional.of(MISSING_MAX_FLOOR);
            case 12 -> Optional.of(MISSING_RESERVE_REPLENISH_AMOUNT_TYPE);
            case 13 -> Optional.of(MISSING_RESERVE_REPLENISH_TIME_TYPE);
            case 14 -> Optional.of(MISSING_RANDOM_REPLENISH_VALUE);
            case 15 -> Optional.of(MISSING_REPRICE_FREQUENCY_TYPE);
            case 16 -> Optional.of(MISSING_REPRICE_BEHAVIOR_TYPE);
            case 17 -> Optional.of(MISSING_CUSTOMER_CAPACITY_TYPE);
            case 18 -> Optional.of(MISSING_EXPIRE_TIME);
            case 19 -> Optional.of(MISSING_PEG_TYPE);
            case 20 -> Optional.of(INVALID_MODIFIER_FOR_ORDER_TYPE);
            case 21 -> Optional.of(INVALID_MODIFIERS_COMBINATION);
            case 22 -> Optional.of(INVALID_TRADING_SESSION_FOR_ORDER_TYPE);
            case 23 -> Optional.of(INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE);
            case 24 -> Optional.of(INVALID_MIN_QUANTITY);
            case 25 -> Optional.of(INVALID_ORDER_QUANTITY);
            case 26 -> Optional.of(INVALID_SIDE);
            case 27 -> Optional.of(INVALID_ORDER_TYPE);
            case 28 -> Optional.of(INVALID_TIME_IN_FORCE);
            case 29 -> Optional.of(INVALID_ORDER_CAPACITY);
            case 30 -> Optional.of(INVALID_CUSTOMER_CAPACITY);
            case 31 -> Optional.of(INVALID_SYMBOL);
            case 32 -> Optional.of(INVALID_EXPIRE_TIME);
            case 33 -> Optional.of(INVALID_LIMIT_PRICE);
            case 34 -> Optional.of(INVALID_LIMIT_PRICE_INCREMENT);
            case 35 -> Optional.of(INVALID_MAX_FLOOR);
            case 36 -> Optional.of(INVALID_RANDOM_REPLENISH_VALUE);
            case 37 -> Optional.of(INVALID_RANDOM_REPLENISH_VALUE_FOR_RESERVE_TYPE);
            case 38 -> Optional.of(INVALID_RESERVE_REPLENISH_AMOUNT_TYPE);
            case 39 -> Optional.of(INVALID_RESERVE_REPLENISH_TIME_TYPE);
            case 40 -> Optional.of(INVALID_REPRICE_FREQUENCY_TYPE);
            case 41 -> Optional.of(INVALID_REPRICE_BEHAVIOR_TYPE);
            case 42 -> Optional.of(INVALID_REPRICE_BEHAVIOR_FOR_REPRICE_FREQUENCY);
            case 43 -> Optional.of(INVALID_MPID_VALUE);
            case 44 -> Optional.of(INVALID_PEG_TYPE);
            case 45 -> Optional.of(INVALID_MODIFIER_FOR_PEG_TYPE);
            case 46 -> Optional.of(INVALID_LOCATE);
            case 47 -> Optional.of(SYMBOL_HALTED_OR_PAUSED);
            case 48 -> Optional.of(EXCHANGE_CLOSED);
            case 49 -> Optional.of(DUPLICATE_CL_ORD_ID);
            case 50 -> Optional.of(ORDER_SIZE_EXCEEDS_LIMIT);
            case 51 -> Optional.of(ORDER_NOTIONAL_EXCEEDS_LIMIT);
            case 52 -> Optional.of(BLOCK_ISO_RISK_RULE_VIOLATED);
            case 53 -> Optional.of(BLOCK_SESSION_RISK_RULE_VIOLATED);
            case 54 -> Optional.of(BLOCK_SELL_SHORT_RISK_RULE_VIOLATED);
            case 55 -> Optional.of(BLOCK_NON_TEST_SYMBOLS_RISK_RULE_VIOLATED);
            case 56 -> Optional.of(MAX_SHARES_PER_ORDER_RISK_RULE_BREACH);
            case 57 -> Optional.of(MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH);
            case 58 -> Optional.of(PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED);
            case 59 -> Optional.of(PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED);
            case 60 -> Optional.of(MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH);
            case 61 -> Optional.of(DAILY_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH);
            case 62 -> Optional.of(DAILY_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH);
            case 63 -> Optional.of(MAX_NUM_DUPLICATE_ORDERS_RISK_RULE_BREACH);
            case 64 -> Optional.of(MAX_ORDER_RATE_RISK_RULE_BREACH);
            case 65 -> Optional.of(RESTRICTED_SECURITY_RISK_RULE_VIOLATED);
            case 66 -> Optional.of(HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED);
            case 67 -> Optional.of(INVALID_SELF_TRADE_PREVENTION_CONFIGURATION);
            case 68 -> Optional.of(INVALID_SELF_TRADE_PREVENTION_TYPE);
            case 69 -> Optional.of(INVALID_RISK_GROUP_ID);
            case 70 -> Optional.of(FIRM_DISABLED);
            case 71 -> Optional.of(MPID_DISABLED);
            case 72 -> Optional.of(ACCOUNT_DISABLED);
            case 73 -> Optional.of(NO_NBBO_AVAILABLE);
            case 74 -> Optional.of(CANNOT_TRADE_NON_TEST_SYMBOL);
            case 75 -> Optional.of(MISSING_FIRM);
            case 76 -> Optional.of(MISSING_ACCOUNT);
            case 77 -> Optional.of(MISSING_MPID);
            case 78 -> Optional.of(MISSING_RISK_GROUP);
            case 79 -> Optional.of(DAILY_MARKET_ORDER_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH);
            case 80 -> Optional.of(DAILY_MARKET_ORDER_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH);
            case 81 -> Optional.of(MISSING_DISP_METHOD_TYPE);
            case 82 -> Optional.of(MISSING_FIRM_RISK_SETTING);
            case 83 -> Optional.of(INVALID_ACCOUNT_MPID_TO_FIRM);
            case 84 -> Optional.of(INVALID_PEG_OFFSET_VALUE);
            case 85 -> Optional.of(INVALID_DISP_METHOD_TYPE);
            case 86 -> Optional.of(MISSING_CANCEL_GROUP_ID);
            case 87 -> Optional.of(INVALID_CANCEL_GROUP_ID);
            case 88 -> Optional.of(MISSING_STP_GROUP_ID);
            case 89 -> Optional.of(INVALID_STP_GROUP_ID);
            case 90 -> Optional.of(INVALID_CL_ORD_ID);
            case 91 -> Optional.of(INVALID_LNK_ID);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
