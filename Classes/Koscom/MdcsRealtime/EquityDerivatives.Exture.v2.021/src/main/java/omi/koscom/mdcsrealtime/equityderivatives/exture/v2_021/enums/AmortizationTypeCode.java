package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AmortizationTypeCode {

    /**
     * Level Payment Of Principal
     */
    LEVEL_PAYMENT_OF_PRINCIPAL('1', "Level Payment Of Principal"),

    /**
     * Level Payment Of Principal And Interest
     */
    LEVEL_PAYMENT_OF_PRINCIPAL_AND_INTEREST('2', "Level Payment Of Principal And Interest"),

    /**
     * Un Level Payment
     */
    UN_LEVEL_PAYMENT('3', "Un Level Payment");

    private final char wire;

    private final String description;

    AmortizationTypeCode(char wire, String description) {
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
    public static Optional<AmortizationTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(LEVEL_PAYMENT_OF_PRINCIPAL);
            case '2' -> Optional.of(LEVEL_PAYMENT_OF_PRINCIPAL_AND_INTEREST);
            case '3' -> Optional.of(UN_LEVEL_PAYMENT);
            default -> Optional.empty();
        };
    }
}
