package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PaymentMethods {

    /**
     * Cash
     */
    CASH('C', "Cash"),

    /**
     * Spot
     */
    SPOT('D', "Spot"),

    /**
     * Cash + Spot
     */
    CASH_AND_SPOT('A', "Cash + Spot"),

    /**
     * N/A
     */
    NOT_APPLICABLE('O', "N/A");

    private final char wire;

    private final String description;

    PaymentMethods(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<PaymentMethods> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CASH);
            case 'D' -> Optional.of(SPOT);
            case 'A' -> Optional.of(CASH_AND_SPOT);
            case 'O' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
