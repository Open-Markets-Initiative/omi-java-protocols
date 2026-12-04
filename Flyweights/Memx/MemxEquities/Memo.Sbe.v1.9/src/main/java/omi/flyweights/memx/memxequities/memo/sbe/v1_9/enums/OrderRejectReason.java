package omi.flyweights.memx.memxequities.memo.sbe.v1_9.enums;

/**
 * Reason code for order rejection.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectReason {

    /**
     * Other
     */
    OTHER((short) 0),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL((short) 1),

    /**
     * MissingLocate
     */
    MISSING_LOCATE((short) 2),

    /**
     * MissingClOrdId
     */
    MISSING_CL_ORD_ID((short) 3),

    /**
     * MissingSide
     */
    MISSING_SIDE((short) 4),

    /**
     * MissingOrderQuantity
     */
    MISSING_ORDER_QUANTITY((short) 5),

    /**
     * MissingOrderType
     */
    MISSING_ORDER_TYPE((short) 6),

    /**
     * MissingTimeInForce
     */
    MISSING_TIME_IN_FORCE((short) 7),

    /**
     * MissingOrderCapacity
     */
    MISSING_ORDER_CAPACITY((short) 8),

    /**
     * MissingExecInst
     */
    MISSING_EXEC_INST((short) 9),

    /**
     * MissingLimitPrice
     */
    MISSING_LIMIT_PRICE((short) 10),

    /**
     * MissingMaxFloor
     */
    MISSING_MAX_FLOOR((short) 11),

    /**
     * MissingReserveReplenishAmountType
     */
    MISSING_RESERVE_REPLENISH_AMOUNT_TYPE((short) 12),

    /**
     * MissingReserveReplenishTimeType
     */
    MISSING_RESERVE_REPLENISH_TIME_TYPE((short) 13),

    /**
     * MissingRandomReplenishValue
     */
    MISSING_RANDOM_REPLENISH_VALUE((short) 14),

    /**
     * MissingRepriceFrequencyType
     */
    MISSING_REPRICE_FREQUENCY_TYPE((short) 15),

    /**
     * MissingRepriceBehaviorType
     */
    MISSING_REPRICE_BEHAVIOR_TYPE((short) 16),

    /**
     * MissingCustomerCapacityType
     */
    MISSING_CUSTOMER_CAPACITY_TYPE((short) 17),

    /**
     * MissingExpireTime
     */
    MISSING_EXPIRE_TIME((short) 18),

    /**
     * MissingPegType
     */
    MISSING_PEG_TYPE((short) 19),

    /**
     * InvalidModifierForOrderType
     */
    INVALID_MODIFIER_FOR_ORDER_TYPE((short) 20),

    /**
     * InvalidModifiersCombination
     */
    INVALID_MODIFIERS_COMBINATION((short) 21),

    /**
     * InvalidTradingSessionForOrderType
     */
    INVALID_TRADING_SESSION_FOR_ORDER_TYPE((short) 22),

    /**
     * InvalidTimeInForceForOrderType
     */
    INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE((short) 23),

    /**
     * InvalidMinQuantity
     */
    INVALID_MIN_QUANTITY((short) 24),

    /**
     * InvalidOrderQuantity
     */
    INVALID_ORDER_QUANTITY((short) 25),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 26),

    /**
     * InvalidOrderType
     */
    INVALID_ORDER_TYPE((short) 27),

    /**
     * InvalidTimeInForce
     */
    INVALID_TIME_IN_FORCE((short) 28),

    /**
     * InvalidOrderCapacity
     */
    INVALID_ORDER_CAPACITY((short) 29),

    /**
     * InvalidCustomerCapacity
     */
    INVALID_CUSTOMER_CAPACITY((short) 30),

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL((short) 31),

    /**
     * InvalidExpireTime
     */
    INVALID_EXPIRE_TIME((short) 32),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE((short) 33),

    /**
     * InvalidLimitPriceIncrement
     */
    INVALID_LIMIT_PRICE_INCREMENT((short) 34),

    /**
     * InvalidMaxFloor
     */
    INVALID_MAX_FLOOR((short) 35),

    /**
     * InvalidRandomReplenishValue
     */
    INVALID_RANDOM_REPLENISH_VALUE((short) 36),

    /**
     * InvalidRandomReplenishValueForReserveType
     */
    INVALID_RANDOM_REPLENISH_VALUE_FOR_RESERVE_TYPE((short) 37),

    /**
     * InvalidReserveReplenishAmountType
     */
    INVALID_RESERVE_REPLENISH_AMOUNT_TYPE((short) 38),

    /**
     * InvalidReserveReplenishTimeType
     */
    INVALID_RESERVE_REPLENISH_TIME_TYPE((short) 39),

    /**
     * InvalidRepriceFrequencyType
     */
    INVALID_REPRICE_FREQUENCY_TYPE((short) 40),

    /**
     * InvalidRepriceBehaviorType
     */
    INVALID_REPRICE_BEHAVIOR_TYPE((short) 41),

    /**
     * InvalidRepriceBehaviorForRepriceFrequency
     */
    INVALID_REPRICE_BEHAVIOR_FOR_REPRICE_FREQUENCY((short) 42),

    /**
     * InvalidMPIDValue
     */
    INVALID_MPID_VALUE((short) 43),

    /**
     * InvalidPegType
     */
    INVALID_PEG_TYPE((short) 44),

    /**
     * InvalidModifierForPegType
     */
    INVALID_MODIFIER_FOR_PEG_TYPE((short) 45),

    /**
     * InvalidLocate
     */
    INVALID_LOCATE((short) 46),

    /**
     * SymbolHaltedOrPaused
     */
    SYMBOL_HALTED_OR_PAUSED((short) 47),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 48),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 49),

    /**
     * OrderSizeExceedsLimit
     */
    ORDER_SIZE_EXCEEDS_LIMIT((short) 50),

    /**
     * OrderNotionalExceedsLimit
     */
    ORDER_NOTIONAL_EXCEEDS_LIMIT((short) 51),

    /**
     * BlockISORiskRuleViolated
     */
    BLOCK_ISO_RISK_RULE_VIOLATED((short) 52),

    /**
     * BlockSessionRiskRuleViolated
     */
    BLOCK_SESSION_RISK_RULE_VIOLATED((short) 53),

    /**
     * BlockSellShortRiskRuleViolated
     */
    BLOCK_SELL_SHORT_RISK_RULE_VIOLATED((short) 54),

    /**
     * BlockNonTestSymbolsRiskRuleViolated
     */
    BLOCK_NON_TEST_SYMBOLS_RISK_RULE_VIOLATED((short) 55),

    /**
     * MaxSharesPerOrderRiskRuleBreach
     */
    MAX_SHARES_PER_ORDER_RISK_RULE_BREACH((short) 56),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH((short) 57),

    /**
     * PricePercentCollarRiskRuleViolated
     */
    PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED((short) 58),

    /**
     * PriceValueCollarRiskRuleViolated
     */
    PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED((short) 59),

    /**
     * MaxADVPercentPerOrderRiskRuleBreach
     */
    MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH((short) 60),

    /**
     * DailyGrossNotionalExposureRiskRuleBreach
     */
    DAILY_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 61),

    /**
     * DailyNetNotionalExposureRiskRuleBreach
     */
    DAILY_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 62),

    /**
     * MaxNumDuplicateOrdersRiskRuleBreach
     */
    MAX_NUM_DUPLICATE_ORDERS_RISK_RULE_BREACH((short) 63),

    /**
     * MaxOrderRateRiskRuleBreach
     */
    MAX_ORDER_RATE_RISK_RULE_BREACH((short) 64),

    /**
     * RestrictedSecurityRiskRuleViolated
     */
    RESTRICTED_SECURITY_RISK_RULE_VIOLATED((short) 65),

    /**
     * HardToBorrowSecurityRiskRuleViolated
     */
    HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED((short) 66),

    /**
     * InvalidSelfTradePreventionConfiguration
     */
    INVALID_SELF_TRADE_PREVENTION_CONFIGURATION((short) 67),

    /**
     * InvalidSelfTradePreventionType
     */
    INVALID_SELF_TRADE_PREVENTION_TYPE((short) 68),

    /**
     * InvalidRiskGroupId
     */
    INVALID_RISK_GROUP_ID((short) 69),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED((short) 70),

    /**
     * MPIDDisabled
     */
    MPID_DISABLED((short) 71),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED((short) 72),

    /**
     * NoNBBOAvailable
     */
    NO_NBBO_AVAILABLE((short) 73),

    /**
     * CannotTradeNonTestSymbol
     */
    CANNOT_TRADE_NON_TEST_SYMBOL((short) 74),

    /**
     * MissingFirm
     */
    MISSING_FIRM((short) 75),

    /**
     * MissingAccount
     */
    MISSING_ACCOUNT((short) 76),

    /**
     * MissingMPID
     */
    MISSING_MPID((short) 77),

    /**
     * MissingRiskGroup
     */
    MISSING_RISK_GROUP((short) 78),

    /**
     * DailyMarketOrderGrossNotionalExposureRiskRuleBreach
     */
    DAILY_MARKET_ORDER_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 79),

    /**
     * DailyMarketOrderNetNotionalExposureRiskRuleBreach
     */
    DAILY_MARKET_ORDER_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 80),

    /**
     * MissingDispMethodType
     */
    MISSING_DISP_METHOD_TYPE((short) 81),

    /**
     * MissingFirmRiskSetting
     */
    MISSING_FIRM_RISK_SETTING((short) 82),

    /**
     * InvalidAccountMPIDToFirm
     */
    INVALID_ACCOUNT_MPID_TO_FIRM((short) 83),

    /**
     * InvalidPegOffsetValue
     */
    INVALID_PEG_OFFSET_VALUE((short) 84),

    /**
     * InvalidDispMethodType
     */
    INVALID_DISP_METHOD_TYPE((short) 85),

    /**
     * MissingCancelGroupId
     */
    MISSING_CANCEL_GROUP_ID((short) 86),

    /**
     * InvalidCancelGroupId
     */
    INVALID_CANCEL_GROUP_ID((short) 87),

    /**
     * MissingSTPGroupId
     */
    MISSING_STP_GROUP_ID((short) 88),

    /**
     * InvalidSTPGroupId
     */
    INVALID_STP_GROUP_ID((short) 89),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 90),

    /**
     * InvalidLnkId
     */
    INVALID_LNK_ID((short) 91),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final OrderRejectReason[] BY_WIRE = new OrderRejectReason[256];

    static {
        for (OrderRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderRejectReason(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrderRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
