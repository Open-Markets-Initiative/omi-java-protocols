package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * ExpiryReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExpiryReason {

    /**
     * Rejected
     */
    REJECTED((short) 1, "Rejected"),

    /**
     * ExchangeCanceled
     */
    EXCHANGE_CANCELED((short) 2, "ExchangeCanceled"),

    /**
     * OcoTrigger
     */
    OCO_TRIGGER((short) 3, "OcoTrigger"),

    /**
     * OtoPhaseOneExpired
     */
    OTO_PHASE_ONE_EXPIRED((short) 4, "OtoPhaseOneExpired"),

    /**
     * UnfilledIocQuantityExpired
     */
    UNFILLED_IOC_QUANTITY_EXPIRED((short) 5, "UnfilledIocQuantityExpired"),

    /**
     * UnfilledFokOrderExpired
     */
    UNFILLED_FOK_ORDER_EXPIRED((short) 6, "UnfilledFokOrderExpired"),

    /**
     * InsufficientLiquidity
     */
    INSUFFICIENT_LIQUIDITY((short) 7, "InsufficientLiquidity"),

    /**
     * ExecutionRulePriceRangeExceeded
     */
    EXECUTION_RULE_PRICE_RANGE_EXCEEDED((short) 8, "ExecutionRulePriceRangeExceeded"),

    /**
     * Exhausted
     */
    EXHAUSTED((short) 9, "Exhausted"),

    /**
     * InsufficientQuoteNotionalLimit
     */
    INSUFFICIENT_QUOTE_NOTIONAL_LIMIT((short) 10, "InsufficientQuoteNotionalLimit"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable"),

    /**
     * ExpiryReason
     */
    NO_VALUE((short) 255, "ExpiryReason");

    private final short wire;

    private final String description;

    ExpiryReason(short wire, String description) {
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
    public static Optional<ExpiryReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(REJECTED);
            case 2 -> Optional.of(EXCHANGE_CANCELED);
            case 3 -> Optional.of(OCO_TRIGGER);
            case 4 -> Optional.of(OTO_PHASE_ONE_EXPIRED);
            case 5 -> Optional.of(UNFILLED_IOC_QUANTITY_EXPIRED);
            case 6 -> Optional.of(UNFILLED_FOK_ORDER_EXPIRED);
            case 7 -> Optional.of(INSUFFICIENT_LIQUIDITY);
            case 8 -> Optional.of(EXECUTION_RULE_PRICE_RANGE_EXCEEDED);
            case 9 -> Optional.of(EXHAUSTED);
            case 10 -> Optional.of(INSUFFICIENT_QUOTE_NOTIONAL_LIMIT);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
