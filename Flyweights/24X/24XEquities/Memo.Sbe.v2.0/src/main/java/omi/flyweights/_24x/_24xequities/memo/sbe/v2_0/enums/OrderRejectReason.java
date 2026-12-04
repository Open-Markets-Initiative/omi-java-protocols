package omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums;

/**
 * RejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectReason {

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL((short) 1),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 2),

    /**
     * OrderSizeExceedsLimit
     */
    ORDER_SIZE_EXCEEDS_LIMIT((short) 3),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 6),

    /**
     * InvalidLimitPriceIncrement
     */
    INVALID_LIMIT_PRICE_INCREMENT((short) 18),

    /**
     * NoNBBOAvailable
     */
    NO_NBBO_AVAILABLE((short) 19),

    /**
     * OrderNotionalExceedsLimit
     */
    ORDER_NOTIONAL_EXCEEDS_LIMIT((short) 20),

    /**
     * BlockSellShortRiskRuleViolated
     */
    BLOCK_SELL_SHORT_RISK_RULE_VIOLATED((short) 22),

    /**
     * HardToBorrowSecurityRiskRuleViolated
     */
    HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED((short) 23),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH((short) 27),

    /**
     * Other
     */
    OTHER((short) 99),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL((short) 100),

    /**
     * MissingLocateReqd
     */
    MISSING_LOCATE_REQD((short) 101),

    /**
     * InvalidLocateReqd
     */
    INVALID_LOCATE_REQD((short) 102),

    /**
     * MissingClOrdId
     */
    MISSING_CL_ORD_ID((short) 103),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 104),

    /**
     * MissingSide
     */
    MISSING_SIDE((short) 105),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 106),

    /**
     * MissingOrderQuantity
     */
    MISSING_ORDER_QUANTITY((short) 107),

    /**
     * InvalidOrderQuantity
     */
    INVALID_ORDER_QUANTITY((short) 108),

    /**
     * MissingOrderType
     */
    MISSING_ORDER_TYPE((short) 109),

    /**
     * InvalidOrderType
     */
    INVALID_ORDER_TYPE((short) 110),

    /**
     * MissingTimeInForce
     */
    MISSING_TIME_IN_FORCE((short) 111),

    /**
     * InvalidTimeInForce
     */
    INVALID_TIME_IN_FORCE((short) 112),

    /**
     * MissingOrderCapacity
     */
    MISSING_ORDER_CAPACITY((short) 113),

    /**
     * InvalidOrderCapacity
     */
    INVALID_ORDER_CAPACITY((short) 114),

    /**
     * MissingExecInst
     */
    MISSING_EXEC_INST((short) 115),

    /**
     * MissingLimitPrice
     */
    MISSING_LIMIT_PRICE((short) 116),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE((short) 117),

    /**
     * MissingMaxFloor
     */
    MISSING_MAX_FLOOR((short) 118),

    /**
     * InvalidMaxFloor
     */
    INVALID_MAX_FLOOR((short) 119),

    /**
     * MissingReserveReplenishAmountType
     */
    MISSING_RESERVE_REPLENISH_AMOUNT_TYPE((short) 120),

    /**
     * InvalidReserveReplenishAmountType
     */
    INVALID_RESERVE_REPLENISH_AMOUNT_TYPE((short) 121),

    /**
     * MissingReserveReplenishTimeType
     */
    MISSING_RESERVE_REPLENISH_TIME_TYPE((short) 122),

    /**
     * InvalidReserveReplenishTimeType
     */
    INVALID_RESERVE_REPLENISH_TIME_TYPE((short) 123),

    /**
     * MissingRandomReplenishValue
     */
    MISSING_RANDOM_REPLENISH_VALUE((short) 124),

    /**
     * InvalidRandomReplenishValue
     */
    INVALID_RANDOM_REPLENISH_VALUE((short) 125),

    /**
     * InvalidRandomReplenishValueForReserveType
     */
    INVALID_RANDOM_REPLENISH_VALUE_FOR_RESERVE_TYPE((short) 126),

    /**
     * MissingRepriceFrequencyType
     */
    MISSING_REPRICE_FREQUENCY_TYPE((short) 127),

    /**
     * InvalidRepriceFrequencyType
     */
    INVALID_REPRICE_FREQUENCY_TYPE((short) 128),

    /**
     * MissingRepriceBehaviorType
     */
    MISSING_REPRICE_BEHAVIOR_TYPE((short) 129),

    /**
     * InvalidRepriceBehaviorType
     */
    INVALID_REPRICE_BEHAVIOR_TYPE((short) 130),

    /**
     * InvalidRepriceBehaviorForRepriceFrequency
     */
    INVALID_REPRICE_BEHAVIOR_FOR_REPRICE_FREQUENCY((short) 131),

    /**
     * MissingCustomerCapacityType
     */
    MISSING_CUSTOMER_CAPACITY_TYPE((short) 132),

    /**
     * InvalidCustomerCapacityType
     */
    INVALID_CUSTOMER_CAPACITY_TYPE((short) 133),

    /**
     * MissingExpireTime
     */
    MISSING_EXPIRE_TIME((short) 134),

    /**
     * InvalidExpireTime
     */
    INVALID_EXPIRE_TIME((short) 135),

    /**
     * MissingPegType
     */
    MISSING_PEG_TYPE((short) 136),

    /**
     * InvalidPegType
     */
    INVALID_PEG_TYPE((short) 137),

    /**
     * InvalidModifierForOrderType
     */
    INVALID_MODIFIER_FOR_ORDER_TYPE((short) 138),

    /**
     * InvalidModifiersCombination
     */
    INVALID_MODIFIERS_COMBINATION((short) 139),

    /**
     * InvalidTradingSessionForOrderType
     */
    INVALID_TRADING_SESSION_FOR_ORDER_TYPE((short) 140),

    /**
     * InvalidTimeInForceForOrderType
     */
    INVALID_TIME_IN_FORCE_FOR_ORDER_TYPE((short) 141),

    /**
     * InvalidModifierForPegType
     */
    INVALID_MODIFIER_FOR_PEG_TYPE((short) 142),

    /**
     * InvalidMinQuantity
     */
    INVALID_MIN_QUANTITY((short) 143),

    /**
     * InvalidExecInst
     */
    INVALID_EXEC_INST((short) 144),

    /**
     * InvalidMPID
     */
    INVALID_MPID((short) 145),

    /**
     * SymbolHaltedOrPaused
     */
    SYMBOL_HALTED_OR_PAUSED((short) 146),

    /**
     * BlockISORiskRuleViolated
     */
    BLOCK_ISO_RISK_RULE_VIOLATED((short) 147),

    /**
     * BlockSessionRiskRuleViolated
     */
    BLOCK_SESSION_RISK_RULE_VIOLATED((short) 148),

    /**
     * BlockNonTestSymbolsRiskRuleViolated
     */
    BLOCK_NON_TEST_SYMBOLS_RISK_RULE_VIOLATED((short) 149),

    /**
     * MaxSharesPerOrderRiskRuleBreach
     */
    MAX_SHARES_PER_ORDER_RISK_RULE_BREACH((short) 150),

    /**
     * PricePercentCollarRiskRuleViolated
     */
    PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED((short) 151),

    /**
     * PriceValueCollarRiskRuleViolated
     */
    PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED((short) 152),

    /**
     * MaxADVPercentPerOrderRiskRuleBreach
     */
    MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH((short) 153),

    /**
     * DailyGrossNotionalExposureRiskRuleBreach
     */
    DAILY_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 154),

    /**
     * DailyNetNotionalExposureRiskRuleBreach
     */
    DAILY_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 155),

    /**
     * MaxNumDuplicateOrdersRiskRuleBreach
     */
    MAX_NUM_DUPLICATE_ORDERS_RISK_RULE_BREACH((short) 156),

    /**
     * MaxOrderRateRiskRuleBreach
     */
    MAX_ORDER_RATE_RISK_RULE_BREACH((short) 157),

    /**
     * RestrictedSecurityRiskRuleViolated
     */
    RESTRICTED_SECURITY_RISK_RULE_VIOLATED((short) 158),

    /**
     * InvalidSelfTradePreventionConfiguration
     */
    INVALID_SELF_TRADE_PREVENTION_CONFIGURATION((short) 159),

    /**
     * InvalidSelfTradePreventionType
     */
    INVALID_SELF_TRADE_PREVENTION_TYPE((short) 160),

    /**
     * InvalidRiskGroupId
     */
    INVALID_RISK_GROUP_ID((short) 161),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED((short) 162),

    /**
     * MPIDDisabled
     */
    MPID_DISABLED((short) 163),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED((short) 164),

    /**
     * CannotTradeNonTestSymbol
     */
    CANNOT_TRADE_NON_TEST_SYMBOL((short) 165),

    /**
     * MissingFirm
     */
    MISSING_FIRM((short) 166),

    /**
     * MissingAccount
     */
    MISSING_ACCOUNT((short) 167),

    /**
     * MissingMPID
     */
    MISSING_MPID((short) 168),

    /**
     * MissingRiskGroup
     */
    MISSING_RISK_GROUP((short) 169),

    /**
     * DailyMarketOrderGrossNotionalExposureRiskRuleBreach
     */
    DAILY_MARKET_ORDER_GROSS_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 170),

    /**
     * DailyMarketOrderNetNotionalExposureRiskRuleBreach
     */
    DAILY_MARKET_ORDER_NET_NOTIONAL_EXPOSURE_RISK_RULE_BREACH((short) 171),

    /**
     * MissingDispMethodType
     */
    MISSING_DISP_METHOD_TYPE((short) 172),

    /**
     * MissingFirmRiskSetting
     */
    MISSING_FIRM_RISK_SETTING((short) 173),

    /**
     * InvalidAccountMPIDToFirm
     */
    INVALID_ACCOUNT_MPID_TO_FIRM((short) 174),

    /**
     * InvalidPegOffsetValue
     */
    INVALID_PEG_OFFSET_VALUE((short) 175),

    /**
     * InvalidDispMethodType
     */
    INVALID_DISP_METHOD_TYPE((short) 176),

    /**
     * MissingCancelGroupId
     */
    MISSING_CANCEL_GROUP_ID((short) 177),

    /**
     * InvalidCancelGroupId
     */
    INVALID_CANCEL_GROUP_ID((short) 178),

    /**
     * MissingSTPGroupId
     */
    MISSING_STP_GROUP_ID((short) 179),

    /**
     * InvalidSTPGroupId
     */
    INVALID_STP_GROUP_ID((short) 180),

    /**
     * InvalidLnkId
     */
    INVALID_LNK_ID((short) 181),

    /**
     * MissingLocateBroker
     */
    MISSING_LOCATE_BROKER((short) 182),

    /**
     * InvalidLocateBroker
     */
    INVALID_LOCATE_BROKER((short) 183),

    /**
     * InvalidExtendedExecInst
     */
    INVALID_EXTENDED_EXEC_INST((short) 184),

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
