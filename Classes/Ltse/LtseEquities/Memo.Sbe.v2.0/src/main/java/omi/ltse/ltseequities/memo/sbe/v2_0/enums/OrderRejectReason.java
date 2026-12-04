package omi.ltse.ltseequities.memo.sbe.v2_0.enums;

import java.util.Optional;

/**
 * RejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectReason {

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL((short) 1, "InvalidSymbol"),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 2, "ExchangeClosed"),

    /**
     * OrderSizeExceedsLimit
     */
    ORDER_SIZE_EXCEEDS_LIMIT((short) 3, "OrderSizeExceedsLimit"),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 6, "DuplicateClOrdID"),

    /**
     * InvalidLimitPriceIncrement
     */
    INVALID_LIMIT_PRICE_INCREMENT((short) 18, "InvalidLimitPriceIncrement"),

    /**
     * NoNBBOAvailable
     */
    NO_NBBO_AVAILABLE((short) 19, "NoNBBOAvailable"),

    /**
     * OrderNotionalExceedsLimit
     */
    ORDER_NOTIONAL_EXCEEDS_LIMIT((short) 20, "OrderNotionalExceedsLimit"),

    /**
     * BlockSellShortRiskRuleViolated
     */
    BLOCK_SELL_SHORT_RISK_RULE_VIOLATED((short) 22, "BlockSellShortRiskRuleViolated"),

    /**
     * HardToBorrowSecurityRiskRuleViolated
     */
    HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED((short) 23, "HardToBorrowSecurityRiskRuleViolated"),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH((short) 27, "MaxNotionalValuePerOrderRiskRuleBreach"),

    /**
     * Other
     */
    OTHER((short) 99, "Other"),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL((short) 100, "MissingSymbol"),

    /**
     * MissingLocateReqd
     */
    MISSING_LOCATE_REQD((short) 101, "MissingLocateReqd"),

    /**
     * InvalidLocateReqd
     */
    INVALID_LOCATE_REQD((short) 102, "InvalidLocateReqd"),

    /**
     * MissingClOrdId
     */
    MISSING_CL_ORD_ID((short) 103, "MissingClOrdId"),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 104, "InvalidClOrdId"),

    /**
     * MissingSide
     */
    MISSING_SIDE((short) 105, "MissingSide"),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 106, "InvalidSide"),

    /**
     * MissingOrderQuantity
     */
    MISSING_ORDER_QUANTITY((short) 107, "MissingOrderQuantity"),

    /**
     * InvalidOrderQuantity
     */
    INVALID_ORDER_QUANTITY((short) 108, "InvalidOrderQuantity"),

    /**
     * MissingOrderType
     */
    MISSING_ORDER_TYPE((short) 109, "MissingOrderType"),

    /**
     * InvalidOrderType
     */
    INVALID_ORDER_TYPE((short) 110, "InvalidOrderType"),

    /**
     * MissingTimeInForce
     */
    MISSING_TIME_IN_FORCE((short) 111, "MissingTimeInForce"),

    /**
     * InvalidTimeInForce
     */
    INVALID_TIME_IN_FORCE((short) 112, "InvalidTimeInForce"),

    /**
     * MissingOrderCapacity
     */
    MISSING_ORDER_CAPACITY((short) 113, "MissingOrderCapacity"),

    /**
     * InvalidOrderCapacity
     */
    INVALID_ORDER_CAPACITY((short) 114, "InvalidOrderCapacity"),

    /**
     * MissingExecInst
     */
    MISSING_EXEC_INST((short) 115, "MissingExecInst"),

    /**
     * MissingLimitPrice
     */
    MISSING_LIMIT_PRICE((short) 116, "MissingLimitPrice"),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE((short) 117, "InvalidLimitPrice"),

    /**
     * MissingMaxFloor
     */
    MISSING_MAX_FLOOR((short) 118, "MissingMaxFloor"),

    /**
     * InvalidMaxFloor
     */
    INVALID_MAX_FLOOR((short) 119, "InvalidMaxFloor"),

    /**
     * MissingReserveReplenishAmountType
     */
    MISSING_RESERVE_REPLENISH_AMOUNT_TYPE((short) 120, "MissingReserveReplenishAmountType"),

    /**
     * InvalidReserveReplenishAmountType
     */
    INVALID_RESERVE_REPLENISH_AMOUNT_TYPE((short) 121, "InvalidReserveReplenishAmountType"),

    /**
     * MissingReserveReplenishTimeType
     */
    MISSING_RESERVE_REPLENISH_TIME_TYPE((short) 122, "MissingReserveReplenishTimeType"),

    /**
     * InvalidReserveReplenishTimeType
     */
    INVALID_RESERVE_REPLENISH_TIME_TYPE((short) 123, "InvalidReserveReplenishTimeType"),

    /**
     * MissingRandomReplenishValue
     */
    MISSING_RANDOM_REPLENISH_VALUE((short) 124, "MissingRandomReplenishValue"),

    /**
     * InvalidRandomReplenishValue
     */
    INVALID_RANDOM_REPLENISH_VALUE((short) 125, "InvalidRandomReplenishValue"),

    /**
     * InvalidRandomReplenishValueForReserveType
     */
    INVALID_RANDOM_REPLENISH_VALUE_FOR_RESERVE_TYPE((short) 126, "InvalidRandomReplenishValueForReserveType"),

    /**
     * MissingRepriceFrequencyType
     */
    MISSING_REPRICE_FREQUENCY_TYPE((short) 127, "MissingRepriceFrequencyType"),

    /**
     * InvalidRepriceFrequencyType
     */
    INVALID_REPRICE_FREQUENCY_TYPE((short) 128, "InvalidRepriceFrequencyType"),

    /**
     * MissingRepriceBehaviorType
     */
    MISSING_REPRICE_BEHAVIOR_TYPE((short) 129, "MissingRepriceBehaviorType"),

    /**
     * InvalidRepriceBehaviorType
     */
    INVALID_REPRICE_BEHAVIOR_TYPE((short) 130, "InvalidRepriceBehaviorType"),

    /**
     * InvalidRepriceBehaviorForRepriceFrequency
     */
    INVALID_REPRICE_BEHAVIOR_FOR_REPRICE_FREQUENCY((short) 131, "InvalidRepriceBehaviorForRepriceFrequency"),

    /**
     * MissingCustomerCapacityType
     */
    MISSING_CUSTOMER_CAPACITY_TYPE((short) 132, "MissingCustomerCapacityType"),

    /**
     * InvalidCustomerCapacityType
     */
    INVALID_CUSTOMER_CAPACITY_TYPE((short) 133, "InvalidCustomerCapacityType"),

    /**
     * MissingExpireTime
     */
    MISSING_EXPIRE_TIME((short) 134, "MissingExpireTime"),

    /**
     * InvalidExpireTime
     */
    INVALID_EXPIRE_TIME((short) 135, "InvalidExpireTime"),

    /**
     * MissingPegType
     */
    MISSING_PEG_TYPE((short) 136, "MissingPegType"),

    /**
     * InvalidPegType
     */
    INVALID_PEG_TYPE((short) 137, "InvalidPegType"),

    /**
     * InvalidModifierForOrderType
     */
    INVALID_MODIFIER_FOR_ORDER_TYPE((short) 138, "InvalidModifierForOrderType"),

    /**
     * InvalidModifiersCombination
     */
    INVALID_MODIFIERS_COMBINATION((short) 139, "InvalidModifiersCombination"),

    /**
     * InvalidTradingSessionForOrderType
     */
    INVALID_TRADING_SESSION_FOR_ORDER_TYPE((short) 140, "InvalidTradingSessionForOrderType"),

    /**
     * InvalidTimeInForceForOrderType
     */
    INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE((short) 141, "InvalidTimeInForceForOrderType"),

    /**
     * InvalidModifierForPegType
     */
    INVALID_MODIFIER_FOR_PEG_TYPE((short) 142, "InvalidModifierForPegType"),

    /**
     * InvalidMinQuantity
     */
    INVALID_MIN_QUANTITY((short) 143, "InvalidMinQuantity"),

    /**
     * InvalidExecInst
     */
    INVALID_EXEC_INST((short) 144, "InvalidExecInst"),

    /**
     * InvalidMPID
     */
    INVALID_MPID((short) 145, "InvalidMPID"),

    /**
     * SymbolHaltedOrPaused
     */
    SYMBOL_HALTED_OR_PAUSED((short) 146, "SymbolHaltedOrPaused"),

    /**
     * BlockISORiskRuleViolated
     */
    BLOCK_ISO_RISK_RULE_VIOLATED((short) 147, "BlockISORiskRuleViolated"),

    /**
     * BlockSessionRiskRuleViolated
     */
    BLOCK_SESSION_RISK_RULE_VIOLATED((short) 148, "BlockSessionRiskRuleViolated"),

    /**
     * BlockNonTestSymbolsRiskRuleViolated
     */
    BLOCK_NON_TEST_SYMBOLS_RISK_RULE_VIOLATED((short) 149, "BlockNonTestSymbolsRiskRuleViolated"),

    /**
     * MaxSharesPerOrderRiskRuleBreach
     */
    MAX_SHARES_PER_ORDER_RISK_RULE_BREACH((short) 150, "MaxSharesPerOrderRiskRuleBreach"),

    /**
     * PricePercentCollarRiskRuleViolated
     */
    PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED((short) 151, "PricePercentCollarRiskRuleViolated"),

    /**
     * PriceValueCollarRiskRuleViolated
     */
    PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED((short) 152, "PriceValueCollarRiskRuleViolated"),

    /**
     * MaxADVPercentPerOrderRiskRuleBreach
     */
    MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH((short) 153, "MaxADVPercentPerOrderRiskRuleBreach"),

    /**
     * DailyGrossNotionalExposureRiskRuleBreach
     */
    DAILY_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 154, "DailyGrossNotionalExposureRiskRuleBreach"),

    /**
     * DailyNetNotionalExposureRiskRuleBreach
     */
    DAILY_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 155, "DailyNetNotionalExposureRiskRuleBreach"),

    /**
     * MaxNumDuplicateOrdersRiskRuleBreach
     */
    MAX_NUM_DUPLICATE_ORDERS_RISK_RULE_BREACH((short) 156, "MaxNumDuplicateOrdersRiskRuleBreach"),

    /**
     * MaxOrderRateRiskRuleBreach
     */
    MAX_ORDER_RATE_RISK_RULE_BREACH((short) 157, "MaxOrderRateRiskRuleBreach"),

    /**
     * RestrictedSecurityRiskRuleViolated
     */
    RESTRICTED_SECURITY_RISK_RULE_VIOLATED((short) 158, "RestrictedSecurityRiskRuleViolated"),

    /**
     * InvalidSelfTradePreventionConfiguration
     */
    INVALID_SELF_TRADE_PREVENTION_CONFIGURATION((short) 159, "InvalidSelfTradePreventionConfiguration"),

    /**
     * InvalidSelfTradePreventionType
     */
    INVALID_SELF_TRADE_PREVENTION_TYPE((short) 160, "InvalidSelfTradePreventionType"),

    /**
     * InvalidRiskGroupId
     */
    INVALID_RISK_GROUP_ID((short) 161, "InvalidRiskGroupId"),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED((short) 162, "FirmDisabled"),

    /**
     * MPIDDisabled
     */
    MPID_DISABLED((short) 163, "MPIDDisabled"),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED((short) 164, "AccountDisabled"),

    /**
     * CannotTradeNonTestSymbol
     */
    CANNOT_TRADE_NON_TEST_SYMBOL((short) 165, "CannotTradeNonTestSymbol"),

    /**
     * MissingFirm
     */
    MISSING_FIRM((short) 166, "MissingFirm"),

    /**
     * MissingAccount
     */
    MISSING_ACCOUNT((short) 167, "MissingAccount"),

    /**
     * MissingMPID
     */
    MISSING_MPID((short) 168, "MissingMPID"),

    /**
     * MissingRiskGroup
     */
    MISSING_RISK_GROUP((short) 169, "MissingRiskGroup"),

    /**
     * DailyMarketOrderGrossNotionalExposureRiskRuleBreach
     */
    DAILY_MARKET_ORDER_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 170, "DailyMarketOrderGrossNotionalExposureRiskRuleBreach"),

    /**
     * DailyMarketOrderNetNotionalExposureRiskRuleBreach
     */
    DAILY_MARKET_ORDER_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 171, "DailyMarketOrderNetNotionalExposureRiskRuleBreach"),

    /**
     * MissingDispMethodType
     */
    MISSING_DISP_METHOD_TYPE((short) 172, "MissingDispMethodType"),

    /**
     * MissingFirmRiskSetting
     */
    MISSING_FIRM_RISK_SETTING((short) 173, "MissingFirmRiskSetting"),

    /**
     * InvalidAccountMPIDToFirm
     */
    INVALID_ACCOUNT_MPID_TO_FIRM((short) 174, "InvalidAccountMPIDToFirm"),

    /**
     * InvalidPegOffsetValue
     */
    INVALID_PEG_OFFSET_VALUE((short) 175, "InvalidPegOffsetValue"),

    /**
     * InvalidDispMethodType
     */
    INVALID_DISP_METHOD_TYPE((short) 176, "InvalidDispMethodType"),

    /**
     * MissingCancelGroupId
     */
    MISSING_CANCEL_GROUP_ID((short) 177, "MissingCancelGroupId"),

    /**
     * InvalidCancelGroupId
     */
    INVALID_CANCEL_GROUP_ID((short) 178, "InvalidCancelGroupId"),

    /**
     * MissingSTPGroupId
     */
    MISSING_STP_GROUP_ID((short) 179, "MissingSTPGroupId"),

    /**
     * InvalidSTPGroupId
     */
    INVALID_STP_GROUP_ID((short) 180, "InvalidSTPGroupId"),

    /**
     * InvalidLnkId
     */
    INVALID_LNK_ID((short) 181, "InvalidLnkId"),

    /**
     * MissingLocateBroker
     */
    MISSING_LOCATE_BROKER((short) 182, "MissingLocateBroker"),

    /**
     * InvalidLocateBroker
     */
    INVALID_LOCATE_BROKER((short) 183, "InvalidLocateBroker"),

    /**
     * InvalidExtendedExecInst
     */
    INVALID_EXTENDED_EXEC_INST((short) 184, "InvalidExtendedExecInst"),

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
            case 1 -> Optional.of(INVALID_SYMBOL);
            case 2 -> Optional.of(EXCHANGE_CLOSED);
            case 3 -> Optional.of(ORDER_SIZE_EXCEEDS_LIMIT);
            case 6 -> Optional.of(DUPLICATE_CL_ORD_ID);
            case 18 -> Optional.of(INVALID_LIMIT_PRICE_INCREMENT);
            case 19 -> Optional.of(NO_NBBO_AVAILABLE);
            case 20 -> Optional.of(ORDER_NOTIONAL_EXCEEDS_LIMIT);
            case 22 -> Optional.of(BLOCK_SELL_SHORT_RISK_RULE_VIOLATED);
            case 23 -> Optional.of(HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED);
            case 27 -> Optional.of(MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH);
            case 99 -> Optional.of(OTHER);
            case 100 -> Optional.of(MISSING_SYMBOL);
            case 101 -> Optional.of(MISSING_LOCATE_REQD);
            case 102 -> Optional.of(INVALID_LOCATE_REQD);
            case 103 -> Optional.of(MISSING_CL_ORD_ID);
            case 104 -> Optional.of(INVALID_CL_ORD_ID);
            case 105 -> Optional.of(MISSING_SIDE);
            case 106 -> Optional.of(INVALID_SIDE);
            case 107 -> Optional.of(MISSING_ORDER_QUANTITY);
            case 108 -> Optional.of(INVALID_ORDER_QUANTITY);
            case 109 -> Optional.of(MISSING_ORDER_TYPE);
            case 110 -> Optional.of(INVALID_ORDER_TYPE);
            case 111 -> Optional.of(MISSING_TIME_IN_FORCE);
            case 112 -> Optional.of(INVALID_TIME_IN_FORCE);
            case 113 -> Optional.of(MISSING_ORDER_CAPACITY);
            case 114 -> Optional.of(INVALID_ORDER_CAPACITY);
            case 115 -> Optional.of(MISSING_EXEC_INST);
            case 116 -> Optional.of(MISSING_LIMIT_PRICE);
            case 117 -> Optional.of(INVALID_LIMIT_PRICE);
            case 118 -> Optional.of(MISSING_MAX_FLOOR);
            case 119 -> Optional.of(INVALID_MAX_FLOOR);
            case 120 -> Optional.of(MISSING_RESERVE_REPLENISH_AMOUNT_TYPE);
            case 121 -> Optional.of(INVALID_RESERVE_REPLENISH_AMOUNT_TYPE);
            case 122 -> Optional.of(MISSING_RESERVE_REPLENISH_TIME_TYPE);
            case 123 -> Optional.of(INVALID_RESERVE_REPLENISH_TIME_TYPE);
            case 124 -> Optional.of(MISSING_RANDOM_REPLENISH_VALUE);
            case 125 -> Optional.of(INVALID_RANDOM_REPLENISH_VALUE);
            case 126 -> Optional.of(INVALID_RANDOM_REPLENISH_VALUE_FOR_RESERVE_TYPE);
            case 127 -> Optional.of(MISSING_REPRICE_FREQUENCY_TYPE);
            case 128 -> Optional.of(INVALID_REPRICE_FREQUENCY_TYPE);
            case 129 -> Optional.of(MISSING_REPRICE_BEHAVIOR_TYPE);
            case 130 -> Optional.of(INVALID_REPRICE_BEHAVIOR_TYPE);
            case 131 -> Optional.of(INVALID_REPRICE_BEHAVIOR_FOR_REPRICE_FREQUENCY);
            case 132 -> Optional.of(MISSING_CUSTOMER_CAPACITY_TYPE);
            case 133 -> Optional.of(INVALID_CUSTOMER_CAPACITY_TYPE);
            case 134 -> Optional.of(MISSING_EXPIRE_TIME);
            case 135 -> Optional.of(INVALID_EXPIRE_TIME);
            case 136 -> Optional.of(MISSING_PEG_TYPE);
            case 137 -> Optional.of(INVALID_PEG_TYPE);
            case 138 -> Optional.of(INVALID_MODIFIER_FOR_ORDER_TYPE);
            case 139 -> Optional.of(INVALID_MODIFIERS_COMBINATION);
            case 140 -> Optional.of(INVALID_TRADING_SESSION_FOR_ORDER_TYPE);
            case 141 -> Optional.of(INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE);
            case 142 -> Optional.of(INVALID_MODIFIER_FOR_PEG_TYPE);
            case 143 -> Optional.of(INVALID_MIN_QUANTITY);
            case 144 -> Optional.of(INVALID_EXEC_INST);
            case 145 -> Optional.of(INVALID_MPID);
            case 146 -> Optional.of(SYMBOL_HALTED_OR_PAUSED);
            case 147 -> Optional.of(BLOCK_ISO_RISK_RULE_VIOLATED);
            case 148 -> Optional.of(BLOCK_SESSION_RISK_RULE_VIOLATED);
            case 149 -> Optional.of(BLOCK_NON_TEST_SYMBOLS_RISK_RULE_VIOLATED);
            case 150 -> Optional.of(MAX_SHARES_PER_ORDER_RISK_RULE_BREACH);
            case 151 -> Optional.of(PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED);
            case 152 -> Optional.of(PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED);
            case 153 -> Optional.of(MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH);
            case 154 -> Optional.of(DAILY_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH);
            case 155 -> Optional.of(DAILY_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH);
            case 156 -> Optional.of(MAX_NUM_DUPLICATE_ORDERS_RISK_RULE_BREACH);
            case 157 -> Optional.of(MAX_ORDER_RATE_RISK_RULE_BREACH);
            case 158 -> Optional.of(RESTRICTED_SECURITY_RISK_RULE_VIOLATED);
            case 159 -> Optional.of(INVALID_SELF_TRADE_PREVENTION_CONFIGURATION);
            case 160 -> Optional.of(INVALID_SELF_TRADE_PREVENTION_TYPE);
            case 161 -> Optional.of(INVALID_RISK_GROUP_ID);
            case 162 -> Optional.of(FIRM_DISABLED);
            case 163 -> Optional.of(MPID_DISABLED);
            case 164 -> Optional.of(ACCOUNT_DISABLED);
            case 165 -> Optional.of(CANNOT_TRADE_NON_TEST_SYMBOL);
            case 166 -> Optional.of(MISSING_FIRM);
            case 167 -> Optional.of(MISSING_ACCOUNT);
            case 168 -> Optional.of(MISSING_MPID);
            case 169 -> Optional.of(MISSING_RISK_GROUP);
            case 170 -> Optional.of(DAILY_MARKET_ORDER_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH);
            case 171 -> Optional.of(DAILY_MARKET_ORDER_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH);
            case 172 -> Optional.of(MISSING_DISP_METHOD_TYPE);
            case 173 -> Optional.of(MISSING_FIRM_RISK_SETTING);
            case 174 -> Optional.of(INVALID_ACCOUNT_MPID_TO_FIRM);
            case 175 -> Optional.of(INVALID_PEG_OFFSET_VALUE);
            case 176 -> Optional.of(INVALID_DISP_METHOD_TYPE);
            case 177 -> Optional.of(MISSING_CANCEL_GROUP_ID);
            case 178 -> Optional.of(INVALID_CANCEL_GROUP_ID);
            case 179 -> Optional.of(MISSING_STP_GROUP_ID);
            case 180 -> Optional.of(INVALID_STP_GROUP_ID);
            case 181 -> Optional.of(INVALID_LNK_ID);
            case 182 -> Optional.of(MISSING_LOCATE_BROKER);
            case 183 -> Optional.of(INVALID_LOCATE_BROKER);
            case 184 -> Optional.of(INVALID_EXTENDED_EXEC_INST);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
