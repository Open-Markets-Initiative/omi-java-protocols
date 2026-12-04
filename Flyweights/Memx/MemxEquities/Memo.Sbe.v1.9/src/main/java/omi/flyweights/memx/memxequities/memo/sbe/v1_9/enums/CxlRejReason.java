package omi.flyweights.memx.memxequities.memo.sbe.v1_9.enums;

/**
 * Code to identify reason for cancel rejection.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejReason {

    /**
     * Other
     */
    OTHER((short) 0),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL((short) 1),

    /**
     * MissingClOrdId
     */
    MISSING_CL_ORD_ID((short) 2),

    /**
     * MissingOrigOrderIdentifiers
     */
    MISSING_ORIG_ORDER_IDENTIFIERS((short) 3),

    /**
     * AmbiguousOrigOrderIdentifiers
     */
    AMBIGUOUS_ORIG_ORDER_IDENTIFIERS((short) 4),

    /**
     * UnknownOrigOrder
     */
    UNKNOWN_ORIG_ORDER((short) 5),

    /**
     * OrigOrderSymbolNotMatchingRequestSymbol
     */
    ORIG_ORDER_SYMBOL_NOT_MATCHING_REQUEST_SYMBOL((short) 6),

    /**
     * MissingLocate
     */
    MISSING_LOCATE((short) 7),

    /**
     * InvalidOrderQuantity
     */
    INVALID_ORDER_QUANTITY((short) 8),

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL((short) 9),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE((short) 10),

    /**
     * InvalidLimitPriceIncrement
     */
    INVALID_LIMIT_PRICE_INCREMENT((short) 11),

    /**
     * InvalidLocate
     */
    INVALID_LOCATE((short) 12),

    /**
     * SymbolHaltedOrPaused
     */
    SYMBOL_HALTED_OR_PAUSED((short) 13),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 14),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 15),

    /**
     * OrderSizeExceedsLimit
     */
    ORDER_SIZE_EXCEEDS_LIMIT((short) 16),

    /**
     * ExceededMaxNotionalOrderAmt
     */
    EXCEEDED_MAX_NOTIONAL_ORDER_AMT((short) 17),

    /**
     * UnsupportedDisplayQuantityChange
     */
    UNSUPPORTED_DISPLAY_QUANTITY_CHANGE((short) 18),

    /**
     * UnsupportedOrdTypeChange
     */
    UNSUPPORTED_ORD_TYPE_CHANGE((short) 19),

    /**
     * UnsupportedSideChange
     */
    UNSUPPORTED_SIDE_CHANGE((short) 20),

    /**
     * UnsupportedQuantityChange
     */
    UNSUPPORTED_QUANTITY_CHANGE((short) 21),

    /**
     * OrderInPendingState
     */
    ORDER_IN_PENDING_STATE((short) 22),

    /**
     * BlockSessionRiskRuleViolated
     */
    BLOCK_SESSION_RISK_RULE_VIOLATED((short) 23),

    /**
     * BlockSellShortRiskRuleViolated
     */
    BLOCK_SELL_SHORT_RISK_RULE_VIOLATED((short) 24),

    /**
     * MaxSharesPerOrderRiskRuleBreach
     */
    MAX_SHARES_PER_ORDER_RISK_RULE_BREACH((short) 25),

    /**
     * NoNBBOAvailable
     */
    NO_NBBO_AVAILABLE((short) 26),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH((short) 27),

    /**
     * MaxADVPercentPerOrderRiskRuleBreach
     */
    MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH((short) 28),

    /**
     * PricePercentCollarRiskRuleViolated
     */
    PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED((short) 29),

    /**
     * PriceValueCollarRiskRuleViolated
     */
    PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED((short) 30),

    /**
     * HardToBorrowSecurityRiskRuleViolated
     */
    HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED((short) 31),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 32),

    /**
     * InvalidOrdType
     */
    INVALID_ORD_TYPE((short) 33),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 34),

    /**
     * InvalidLnkId
     */
    INVALID_LNK_ID((short) 35),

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
