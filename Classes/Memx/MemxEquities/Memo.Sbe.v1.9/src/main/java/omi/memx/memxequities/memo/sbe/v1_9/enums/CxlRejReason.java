package omi.memx.memxequities.memo.sbe.v1_9.enums;

import java.util.Optional;

/**
 * Code to identify reason for cancel rejection.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejReason {

    /**
     * Other
     */
    OTHER((short) 0, "Other"),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL((short) 1, "MissingSymbol"),

    /**
     * MissingClOrdId
     */
    MISSING_CL_ORD_ID((short) 2, "MissingClOrdId"),

    /**
     * MissingOrigOrderIdentifiers
     */
    MISSING_ORIG_ORDER_IDENTIFIERS((short) 3, "MissingOrigOrderIdentifiers"),

    /**
     * AmbiguousOrigOrderIdentifiers
     */
    AMBIGUOUS_ORIG_ORDER_IDENTIFIERS((short) 4, "AmbiguousOrigOrderIdentifiers"),

    /**
     * UnknownOrigOrder
     */
    UNKNOWN_ORIG_ORDER((short) 5, "UnknownOrigOrder"),

    /**
     * OrigOrderSymbolNotMatchingRequestSymbol
     */
    ORIG_ORDER_SYMBOL_NOT_MATCHING_REQUEST_SYMBOL((short) 6, "OrigOrderSymbolNotMatchingRequestSymbol"),

    /**
     * MissingLocate
     */
    MISSING_LOCATE((short) 7, "MissingLocate"),

    /**
     * InvalidOrderQuantity
     */
    INVALID_ORDER_QUANTITY((short) 8, "InvalidOrderQuantity"),

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL((short) 9, "InvalidSymbol"),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE((short) 10, "InvalidLimitPrice"),

    /**
     * InvalidLimitPriceIncrement
     */
    INVALID_LIMIT_PRICE_INCREMENT((short) 11, "InvalidLimitPriceIncrement"),

    /**
     * InvalidLocate
     */
    INVALID_LOCATE((short) 12, "InvalidLocate"),

    /**
     * SymbolHaltedOrPaused
     */
    SYMBOL_HALTED_OR_PAUSED((short) 13, "SymbolHaltedOrPaused"),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 14, "ExchangeClosed"),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 15, "DuplicateClOrdID"),

    /**
     * OrderSizeExceedsLimit
     */
    ORDER_SIZE_EXCEEDS_LIMIT((short) 16, "OrderSizeExceedsLimit"),

    /**
     * ExceededMaxNotionalOrderAmt
     */
    EXCEEDED_MAX_NOTIONAL_ORDER_AMT((short) 17, "ExceededMaxNotionalOrderAmt"),

    /**
     * UnsupportedDisplayQuantityChange
     */
    UNSUPPORTED_DISPLAY_QUANTITY_CHANGE((short) 18, "UnsupportedDisplayQuantityChange"),

    /**
     * UnsupportedOrdTypeChange
     */
    UNSUPPORTED_ORD_TYPE_CHANGE((short) 19, "UnsupportedOrdTypeChange"),

    /**
     * UnsupportedSideChange
     */
    UNSUPPORTED_SIDE_CHANGE((short) 20, "UnsupportedSideChange"),

    /**
     * UnsupportedQuantityChange
     */
    UNSUPPORTED_QUANTITY_CHANGE((short) 21, "UnsupportedQuantityChange"),

    /**
     * OrderInPendingState
     */
    ORDER_IN_PENDING_STATE((short) 22, "OrderInPendingState"),

    /**
     * BlockSessionRiskRuleViolated
     */
    BLOCK_SESSION_RISK_RULE_VIOLATED((short) 23, "BlockSessionRiskRuleViolated"),

    /**
     * BlockSellShortRiskRuleViolated
     */
    BLOCK_SELL_SHORT_RISK_RULE_VIOLATED((short) 24, "BlockSellShortRiskRuleViolated"),

    /**
     * MaxSharesPerOrderRiskRuleBreach
     */
    MAX_SHARES_PER_ORDER_RISK_RULE_BREACH((short) 25, "MaxSharesPerOrderRiskRuleBreach"),

    /**
     * NoNBBOAvailable
     */
    NO_NBBO_AVAILABLE((short) 26, "NoNBBOAvailable"),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH((short) 27, "MaxNotionalValuePerOrderRiskRuleBreach"),

    /**
     * MaxADVPercentPerOrderRiskRuleBreach
     */
    MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH((short) 28, "MaxADVPercentPerOrderRiskRuleBreach"),

    /**
     * PricePercentCollarRiskRuleViolated
     */
    PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED((short) 29, "PricePercentCollarRiskRuleViolated"),

    /**
     * PriceValueCollarRiskRuleViolated
     */
    PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED((short) 30, "PriceValueCollarRiskRuleViolated"),

    /**
     * HardToBorrowSecurityRiskRuleViolated
     */
    HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED((short) 31, "HardToBorrowSecurityRiskRuleViolated"),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 32, "InvalidSide"),

    /**
     * InvalidOrdType
     */
    INVALID_ORD_TYPE((short) 33, "InvalidOrdType"),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 34, "InvalidClOrdId"),

    /**
     * InvalidLnkId
     */
    INVALID_LNK_ID((short) 35, "InvalidLnkId"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    CxlRejReason(short wire, String description) {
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
    public static Optional<CxlRejReason> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(OTHER);
            case 1 -> Optional.of(MISSING_SYMBOL);
            case 2 -> Optional.of(MISSING_CL_ORD_ID);
            case 3 -> Optional.of(MISSING_ORIG_ORDER_IDENTIFIERS);
            case 4 -> Optional.of(AMBIGUOUS_ORIG_ORDER_IDENTIFIERS);
            case 5 -> Optional.of(UNKNOWN_ORIG_ORDER);
            case 6 -> Optional.of(ORIG_ORDER_SYMBOL_NOT_MATCHING_REQUEST_SYMBOL);
            case 7 -> Optional.of(MISSING_LOCATE);
            case 8 -> Optional.of(INVALID_ORDER_QUANTITY);
            case 9 -> Optional.of(INVALID_SYMBOL);
            case 10 -> Optional.of(INVALID_LIMIT_PRICE);
            case 11 -> Optional.of(INVALID_LIMIT_PRICE_INCREMENT);
            case 12 -> Optional.of(INVALID_LOCATE);
            case 13 -> Optional.of(SYMBOL_HALTED_OR_PAUSED);
            case 14 -> Optional.of(EXCHANGE_CLOSED);
            case 15 -> Optional.of(DUPLICATE_CL_ORD_ID);
            case 16 -> Optional.of(ORDER_SIZE_EXCEEDS_LIMIT);
            case 17 -> Optional.of(EXCEEDED_MAX_NOTIONAL_ORDER_AMT);
            case 18 -> Optional.of(UNSUPPORTED_DISPLAY_QUANTITY_CHANGE);
            case 19 -> Optional.of(UNSUPPORTED_ORD_TYPE_CHANGE);
            case 20 -> Optional.of(UNSUPPORTED_SIDE_CHANGE);
            case 21 -> Optional.of(UNSUPPORTED_QUANTITY_CHANGE);
            case 22 -> Optional.of(ORDER_IN_PENDING_STATE);
            case 23 -> Optional.of(BLOCK_SESSION_RISK_RULE_VIOLATED);
            case 24 -> Optional.of(BLOCK_SELL_SHORT_RISK_RULE_VIOLATED);
            case 25 -> Optional.of(MAX_SHARES_PER_ORDER_RISK_RULE_BREACH);
            case 26 -> Optional.of(NO_NBBO_AVAILABLE);
            case 27 -> Optional.of(MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH);
            case 28 -> Optional.of(MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH);
            case 29 -> Optional.of(PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED);
            case 30 -> Optional.of(PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED);
            case 31 -> Optional.of(HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED);
            case 32 -> Optional.of(INVALID_SIDE);
            case 33 -> Optional.of(INVALID_ORD_TYPE);
            case 34 -> Optional.of(INVALID_CL_ORD_ID);
            case 35 -> Optional.of(INVALID_LNK_ID);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
