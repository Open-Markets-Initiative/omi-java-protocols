package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * ExpiryReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExpiryReason {

    /**
     * Rejected
     */
    REJECTED((short) 1),

    /**
     * ExchangeCanceled
     */
    EXCHANGE_CANCELED((short) 2),

    /**
     * OcoTrigger
     */
    OCO_TRIGGER((short) 3),

    /**
     * OtoPhaseOneExpired
     */
    OTO_PHASE_ONE_EXPIRED((short) 4),

    /**
     * UnfilledIocQuantityExpired
     */
    UNFILLED_IOC_QUANTITY_EXPIRED((short) 5),

    /**
     * UnfilledFokOrderExpired
     */
    UNFILLED_FOK_ORDER_EXPIRED((short) 6),

    /**
     * InsufficientLiquidity
     */
    INSUFFICIENT_LIQUIDITY((short) 7),

    /**
     * ExecutionRulePriceRangeExceeded
     */
    EXECUTION_RULE_PRICE_RANGE_EXCEEDED((short) 8),

    /**
     * Exhausted
     */
    EXHAUSTED((short) 9),

    /**
     * InsufficientQuoteNotionalLimit
     */
    INSUFFICIENT_QUOTE_NOTIONAL_LIMIT((short) 10),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254),

    /**
     * ExpiryReason
     */
    NO_VALUE((short) 255);

    private static final ExpiryReason[] BY_WIRE = new ExpiryReason[256];

    static {
        for (ExpiryReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExpiryReason(short wire) {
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
    public static ExpiryReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
