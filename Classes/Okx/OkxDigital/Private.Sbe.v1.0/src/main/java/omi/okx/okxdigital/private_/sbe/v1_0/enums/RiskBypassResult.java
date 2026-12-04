package omi.okx.okxdigital.private_.sbe.v1_0.enums;

import java.util.Optional;

/**
 * riskBypassResult
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RiskBypassResult {

    /**
     * APPLIED
     */
    APPLIED((byte) 1, "APPLIED"),

    /**
     * IMR_GATE_RATIO_BELOW_THRESHOLD
     */
    IMR_GATE_RATIO_BELOW_THRESHOLD((byte) 2, "IMR_GATE_RATIO_BELOW_THRESHOLD"),

    /**
     * ADJUSTED_EQUITY_BELOW_MINIMUM
     */
    ADJUSTED_EQUITY_BELOW_MINIMUM((byte) 3, "ADJUSTED_EQUITY_BELOW_MINIMUM"),

    /**
     * BORROWING_LIMIT_EXCEEDED
     */
    BORROWING_LIMIT_EXCEEDED((byte) 4, "BORROWING_LIMIT_EXCEEDED"),

    /**
     * PER_ORDER_VALUE_LIMIT_EXCEEDED
     */
    PER_ORDER_VALUE_LIMIT_EXCEEDED((byte) 5, "PER_ORDER_VALUE_LIMIT_EXCEEDED"),

    /**
     * CUMULATIVE_ORDER_VALUE_LIMIT_EXCEEDED
     */
    CUMULATIVE_ORDER_VALUE_LIMIT_EXCEEDED((byte) 6, "CUMULATIVE_ORDER_VALUE_LIMIT_EXCEEDED"),

    /**
     * PLATFORM_DISABLED
     */
    PLATFORM_DISABLED((byte) 7, "PLATFORM_DISABLED"),

    /**
     * UNSUPPORTED_TYPE
     */
    UNSUPPORTED_TYPE((byte) 8, "UNSUPPORTED_TYPE"),

    /**
     * AUTO_BORROW_DISABLED
     */
    AUTO_BORROW_DISABLED((byte) 9, "AUTO_BORROW_DISABLED"),

    /**
     * MULTIPLE_MARGIN_CURRENCIES_IN_BATCH
     */
    MULTIPLE_MARGIN_CURRENCIES_IN_BATCH((byte) 10, "MULTIPLE_MARGIN_CURRENCIES_IN_BATCH"),

    /**
     * TEMPORARILY_UNAVAILABLE
     */
    TEMPORARILY_UNAVAILABLE((byte) 11, "TEMPORARILY_UNAVAILABLE"),

    /**
     * riskBypassResult
     */
    NO_VALUE((byte) -128, "riskBypassResult");

    private final byte wire;

    private final String description;

    RiskBypassResult(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<RiskBypassResult> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(APPLIED);
            case 2 -> Optional.of(IMR_GATE_RATIO_BELOW_THRESHOLD);
            case 3 -> Optional.of(ADJUSTED_EQUITY_BELOW_MINIMUM);
            case 4 -> Optional.of(BORROWING_LIMIT_EXCEEDED);
            case 5 -> Optional.of(PER_ORDER_VALUE_LIMIT_EXCEEDED);
            case 6 -> Optional.of(CUMULATIVE_ORDER_VALUE_LIMIT_EXCEEDED);
            case 7 -> Optional.of(PLATFORM_DISABLED);
            case 8 -> Optional.of(UNSUPPORTED_TYPE);
            case 9 -> Optional.of(AUTO_BORROW_DISABLED);
            case 10 -> Optional.of(MULTIPLE_MARGIN_CURRENCIES_IN_BATCH);
            case 11 -> Optional.of(TEMPORARILY_UNAVAILABLE);
            case -128 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
