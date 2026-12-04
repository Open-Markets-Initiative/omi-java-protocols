package omi.ltse.ltseequities.memo.sbe.v2_0.enums;

import java.util.Optional;

/**
 * CxlRejReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejReason {

    /**
     * TooLateToCancel
     */
    TOO_LATE_TO_CANCEL((short) 0, "TooLateToCancel"),

    /**
     * UnknownOrigOrder
     */
    UNKNOWN_ORIG_ORDER((short) 1, "UnknownOrigOrder"),

    /**
     * OrderInPendingState
     */
    ORDER_IN_PENDING_STATE((short) 3, "OrderInPendingState"),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 6, "DuplicateClOrdID"),

    /**
     * InvalidLimitPriceIncrement
     */
    INVALID_LIMIT_PRICE_INCREMENT((short) 18, "InvalidLimitPriceIncrement"),

    /**
     * Other
     */
    OTHER((short) 99, "Other"),

    /**
     * MissingSymbol
     */
    MISSING_SYMBOL((short) 100, "MissingSymbol"),

    /**
     * MissingLocate
     */
    MISSING_LOCATE((short) 101, "MissingLocate"),

    /**
     * MissingClOrdId
     */
    MISSING_CL_ORD_ID((short) 102, "MissingClOrdId"),

    /**
     * InvalidOrderQuantity
     */
    INVALID_ORDER_QUANTITY((short) 103, "InvalidOrderQuantity"),

    /**
     * InvalidSymbol
     */
    INVALID_SYMBOL((short) 104, "InvalidSymbol"),

    /**
     * InvalidLimitPrice
     */
    INVALID_LIMIT_PRICE((short) 105, "InvalidLimitPrice"),

    /**
     * SymbolHaltedOrPaused
     */
    SYMBOL_HALTED_OR_PAUSED((short) 107, "SymbolHaltedOrPaused"),

    /**
     * OrderSizeExceedsLimit
     */
    ORDER_SIZE_EXCEEDS_LIMIT((short) 108, "OrderSizeExceedsLimit"),

    /**
     * ExceededMaxNotionalOrderAmt
     */
    EXCEEDED_MAX_NOTIONAL_ORDER_AMT((short) 109, "ExceededMaxNotionalOrderAmt"),

    /**
     * MissingOrigOrderIdentifiers
     */
    MISSING_ORIG_ORDER_IDENTIFIERS((short) 110, "MissingOrigOrderIdentifiers"),

    /**
     * AmbiguousOrigOrderIdentifiers
     */
    AMBIGUOUS_ORIG_ORDER_IDENTIFIERS((short) 111, "AmbiguousOrigOrderIdentifiers"),

    /**
     * OrigOrderSymbolNotMatchingRequestSymbol
     */
    ORIG_ORDER_SYMBOL_NOT_MATCHING_REQUEST_SYMBOL((short) 112, "OrigOrderSymbolNotMatchingRequestSymbol"),

    /**
     * UnsupportedDisplayQuantityChange
     */
    UNSUPPORTED_DISPLAY_QUANTITY_CHANGE((short) 113, "UnsupportedDisplayQuantityChange"),

    /**
     * UnsupportedOrdTypeChange
     */
    UNSUPPORTED_ORD_TYPE_CHANGE((short) 114, "UnsupportedOrdTypeChange"),

    /**
     * UnsupportedSideChange
     */
    UNSUPPORTED_SIDE_CHANGE((short) 115, "UnsupportedSideChange"),

    /**
     * UnsupportedQuantityChange
     */
    UNSUPPORTED_QUANTITY_CHANGE((short) 116, "UnsupportedQuantityChange"),

    /**
     * InvalidLocate
     */
    INVALID_LOCATE((short) 117, "InvalidLocate"),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 118, "ExchangeClosed"),

    /**
     * BlockSessionRiskRuleViolated
     */
    BLOCK_SESSION_RISK_RULE_VIOLATED((short) 119, "BlockSessionRiskRuleViolated"),

    /**
     * BlockSellShortRiskRuleViolated
     */
    BLOCK_SELL_SHORT_RISK_RULE_VIOLATED((short) 120, "BlockSellShortRiskRuleViolated"),

    /**
     * MaxSharesPerOrderRiskRuleBreach
     */
    MAX_SHARES_PER_ORDER_RISK_RULE_BREACH((short) 121, "MaxSharesPerOrderRiskRuleBreach"),

    /**
     * NoNBBOAvailable
     */
    NO_NBBO_AVAILABLE((short) 122, "NoNBBOAvailable"),

    /**
     * MaxNotionalValuePerOrderRiskRuleBreach
     */
    MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH((short) 123, "MaxNotionalValuePerOrderRiskRuleBreach"),

    /**
     * MaxADVPercentPerOrderRiskRuleBreach
     */
    MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH((short) 124, "MaxADVPercentPerOrderRiskRuleBreach"),

    /**
     * PricePercentCollarRiskRuleViolated
     */
    PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED((short) 125, "PricePercentCollarRiskRuleViolated"),

    /**
     * PriceValueCollarRiskRuleViolated
     */
    PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED((short) 126, "PriceValueCollarRiskRuleViolated"),

    /**
     * HardToBorrowSecurityRiskRuleViolated
     */
    HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED((short) 127, "HardToBorrowSecurityRiskRuleViolated"),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 128, "InvalidSide"),

    /**
     * InvalidOrdType
     */
    INVALID_ORD_TYPE((short) 129, "InvalidOrdType"),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 130, "InvalidClOrdId"),

    /**
     * InvalidLnkId
     */
    INVALID_LNK_ID((short) 131, "InvalidLnkId"),

    /**
     * MissingLocateBroker
     */
    MISSING_LOCATE_BROKER((short) 132, "MissingLocateBroker"),

    /**
     * InvalidLocateBroker
     */
    INVALID_LOCATE_BROKER((short) 133, "InvalidLocateBroker"),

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
            case 0 -> Optional.of(TOO_LATE_TO_CANCEL);
            case 1 -> Optional.of(UNKNOWN_ORIG_ORDER);
            case 3 -> Optional.of(ORDER_IN_PENDING_STATE);
            case 6 -> Optional.of(DUPLICATE_CL_ORD_ID);
            case 18 -> Optional.of(INVALID_LIMIT_PRICE_INCREMENT);
            case 99 -> Optional.of(OTHER);
            case 100 -> Optional.of(MISSING_SYMBOL);
            case 101 -> Optional.of(MISSING_LOCATE);
            case 102 -> Optional.of(MISSING_CL_ORD_ID);
            case 103 -> Optional.of(INVALID_ORDER_QUANTITY);
            case 104 -> Optional.of(INVALID_SYMBOL);
            case 105 -> Optional.of(INVALID_LIMIT_PRICE);
            case 107 -> Optional.of(SYMBOL_HALTED_OR_PAUSED);
            case 108 -> Optional.of(ORDER_SIZE_EXCEEDS_LIMIT);
            case 109 -> Optional.of(EXCEEDED_MAX_NOTIONAL_ORDER_AMT);
            case 110 -> Optional.of(MISSING_ORIG_ORDER_IDENTIFIERS);
            case 111 -> Optional.of(AMBIGUOUS_ORIG_ORDER_IDENTIFIERS);
            case 112 -> Optional.of(ORIG_ORDER_SYMBOL_NOT_MATCHING_REQUEST_SYMBOL);
            case 113 -> Optional.of(UNSUPPORTED_DISPLAY_QUANTITY_CHANGE);
            case 114 -> Optional.of(UNSUPPORTED_ORD_TYPE_CHANGE);
            case 115 -> Optional.of(UNSUPPORTED_SIDE_CHANGE);
            case 116 -> Optional.of(UNSUPPORTED_QUANTITY_CHANGE);
            case 117 -> Optional.of(INVALID_LOCATE);
            case 118 -> Optional.of(EXCHANGE_CLOSED);
            case 119 -> Optional.of(BLOCK_SESSION_RISK_RULE_VIOLATED);
            case 120 -> Optional.of(BLOCK_SELL_SHORT_RISK_RULE_VIOLATED);
            case 121 -> Optional.of(MAX_SHARES_PER_ORDER_RISK_RULE_BREACH);
            case 122 -> Optional.of(NO_NBBO_AVAILABLE);
            case 123 -> Optional.of(MAX_NOTIONAL_VALUE_PER_ORDER_RISK_RULE_BREACH);
            case 124 -> Optional.of(MAX_ADV_PERCENT_PER_ORDER_RISK_RULE_BREACH);
            case 125 -> Optional.of(PRICE_PERCENT_COLLAR_RISK_RULE_VIOLATED);
            case 126 -> Optional.of(PRICE_VALUE_COLLAR_RISK_RULE_VIOLATED);
            case 127 -> Optional.of(HARD_TO_BORROW_SECURITY_RISK_RULE_VIOLATED);
            case 128 -> Optional.of(INVALID_SIDE);
            case 129 -> Optional.of(INVALID_ORD_TYPE);
            case 130 -> Optional.of(INVALID_CL_ORD_ID);
            case 131 -> Optional.of(INVALID_LNK_ID);
            case 132 -> Optional.of(MISSING_LOCATE_BROKER);
            case 133 -> Optional.of(INVALID_LOCATE_BROKER);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
