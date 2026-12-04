package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums;

/**
 * riskBypassResult
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RiskBypassResult {

    /**
     * APPLIED
     */
    APPLIED((byte) 1),

    /**
     * IMR_GATE_RATIO_BELOW_THRESHOLD
     */
    IMR_GATE_RATIO_BELOW_THRESHOLD((byte) 2),

    /**
     * ADJUSTED_EQUITY_BELOW_MINIMUM
     */
    ADJUSTED_EQUITY_BELOW_MINIMUM((byte) 3),

    /**
     * BORROWING_LIMIT_EXCEEDED
     */
    BORROWING_LIMIT_EXCEEDED((byte) 4),

    /**
     * PER_ORDER_VALUE_LIMIT_EXCEEDED
     */
    PER_ORDER_VALUE_LIMIT_EXCEEDED((byte) 5),

    /**
     * CUMULATIVE_ORDER_VALUE_LIMIT_EXCEEDED
     */
    CUMULATIVE_ORDER_VALUE_LIMIT_EXCEEDED((byte) 6),

    /**
     * PLATFORM_DISABLED
     */
    PLATFORM_DISABLED((byte) 7),

    /**
     * UNSUPPORTED_TYPE
     */
    UNSUPPORTED_TYPE((byte) 8),

    /**
     * AUTO_BORROW_DISABLED
     */
    AUTO_BORROW_DISABLED((byte) 9),

    /**
     * MULTIPLE_MARGIN_CURRENCIES_IN_BATCH
     */
    MULTIPLE_MARGIN_CURRENCIES_IN_BATCH((byte) 10),

    /**
     * TEMPORARILY_UNAVAILABLE
     */
    TEMPORARILY_UNAVAILABLE((byte) 11),

    /**
     * riskBypassResult
     */
    NO_VALUE((byte) -128);

    private static final RiskBypassResult[] BY_WIRE = new RiskBypassResult[256];

    static {
        for (RiskBypassResult value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RiskBypassResult(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RiskBypassResult get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
