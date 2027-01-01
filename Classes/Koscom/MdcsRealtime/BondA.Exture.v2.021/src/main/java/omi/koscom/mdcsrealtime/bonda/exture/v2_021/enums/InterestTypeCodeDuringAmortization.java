package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Simple Interest 2: Compounding Interest 3: Coupon Bond
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InterestTypeCodeDuringAmortization {

    /**
     * Simple Interest
     */
    SIMPLE_INTEREST('1', "Simple Interest"),

    /**
     * Compounding Interest
     */
    COMPOUNDING_INTEREST('2', "Compounding Interest"),

    /**
     * Coupon Bond
     */
    COUPON_BOND('3', "Coupon Bond");

    private final char wire;

    private final String description;

    InterestTypeCodeDuringAmortization(char wire, String description) {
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
    public static Optional<InterestTypeCodeDuringAmortization> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(SIMPLE_INTEREST);
            case '2' -> Optional.of(COMPOUNDING_INTEREST);
            case '3' -> Optional.of(COUPON_BOND);
            default -> Optional.empty();
        };
    }
}
