package omi.flyweights.ltse.ltseequities.memo.sbe.v2_0.enums;

/**
 * CxlRejReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejReason {

    /**
     * TooLateToCancel
     */
    TOO_LATE_TO_CANCEL((short) 0),

    /**
     * UnknownOrigOrder
     */
    UNKNOWN_ORIG_ORDER((short) 1),

    /**
     * OrderInPendingState
     */
    ORDER_IN_PENDING_STATE((short) 3),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 6),

    /**
     * InvalidLimitPriceIncrement
     */
    INVALID_LIMIT_PRICE_INCREMENT((short) 18),

    /**
     * Other
     */
    OTHER((short) 99),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL((short) 100),

    /**
     * MissingLocate
     */
    MISSING_LOCATE((short) 101),

    /**
     * MissingClOrdId
     */
    MISSING_CL_ORD_ID((short) 102),

    /**
     * InvalidOrderQuantity
     */
    INVALID_ORDER_QUANTITY((short) 103),

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL((short) 104),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE((short) 105),

    /**
     * SymbolHaltedOrPaused
     */
    SYMBOL_HALTED_OR_PAUSED((short) 107),

    /**
     * OrderSizeExceedsLimit
     */
    ORDER_SIZE_EXCEEDS_LIMIT((short) 108),

    /**
     * ExceededMaxNotionalOrderAmt
     */
    EXCEEDED_MAX_NOTIONAL_ORDER_AMT((short) 109),

    /**
     * MissingOrigOrderIdentifiers
     */
    MISSING_ORIG_ORDER_IDENTIFIERS((short) 110),

    /**
     * AmbiguousOrigOrderIdentifiers
     */
    AMBIGUOUS_ORIG_ORDER_IDENTIFIERS((short) 111),

    /**
     * OrigOrderSymbolNotMatchingRequestSymbol
     */
    ORIG_ORDER_SYMBOL_NOT_MATCHING_REQUEST_SYMBOL((short) 112),

    /**
     * UnsupportedDisplayQuantityChange
     */
    UNSUPPORTED_DISPLAY_QUANTITY_CHANGE((short) 113),

    /**
     * UnsupportedOrdTypeChange
     */
    UNSUPPORTED_ORD_TYPE_CHANGE((short) 114),

    /**
     * UnsupportedSideChange
     */
    UNSUPPORTED_SIDE_CHANGE((short) 115),

    /**
     * UnsupportedQuantityChange
     */
    UNSUPPORTED_QUANTITY_CHANGE((short) 116),

    /**
     * InvalidLocate
     */
    INVALID_LOCATE((short) 117),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 118),

    /**
     * BlockSessionRiskRuleViolated
     */
    BLOCK_SESSION_RISK_RULE_VIOLATED((short) 119),

    /**
     * BlockSellShortRiskRuleViolated
     */
    BLOCK_SELL_SHORT_RISK_RULE_VIOLATED((short) 120),

    /**
     * MaxSharesPerOrderRiskRuleBreach
     */
    MAX_SHARES_PER_ORDER_RISK_RULE_BREACH((short) 121),

    /**
     * NoNBBOAvailable
     */
    NO_NBBO_AVAILABLE((short) 122),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH((short) 123),

    /**
     * MaxADVPercentPerOrderRiskRuleBreach
     */
    MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH((short) 124),

    /**
     * PricePercentCollarRiskRuleViolated
     */
    PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED((short) 125),

    /**
     * PriceValueCollarRiskRuleViolated
     */
    PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED((short) 126),

    /**
     * HardToBorrowSecurityRiskRuleViolated
     */
    HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED((short) 127),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 128),

    /**
     * InvalidOrdType
     */
    INVALID_ORD_TYPE((short) 129),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 130),

    /**
     * InvalidLnkId
     */
    INVALID_LNK_ID((short) 131),

    /**
     * MissingLocateBroker
     */
    MISSING_LOCATE_BROKER((short) 132),

    /**
     * InvalidLocateBroker
     */
    INVALID_LOCATE_BROKER((short) 133),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final CxlRejReason[] BY_WIRE = new CxlRejReason[256];

    static {
        for (CxlRejReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CxlRejReason(short wire) {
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
    public static CxlRejReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
