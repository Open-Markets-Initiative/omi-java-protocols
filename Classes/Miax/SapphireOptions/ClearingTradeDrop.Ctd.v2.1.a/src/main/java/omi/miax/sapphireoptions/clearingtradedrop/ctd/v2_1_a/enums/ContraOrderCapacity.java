package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Order Capacity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraOrderCapacity {

    /**
     * Option leg: ‘ ‘ (space) = Not applicable
     */
    NOT_APPLICABLE(' ', "Option leg: \u2018 \u2018 (space) = Not applicable"),

    /**
     * Stock leg: Principal
     */
    PRINCIPAL('P', "Stock leg: Principal"),

    /**
     * Stock leg: Agency
     */
    AGENCY('A', "Stock leg: Agency"),

    /**
     * Stock leg: Riskless Principal
     */
    RISKLESS_PRINCIPAL('R', "Stock leg: Riskless Principal");

    private final char wire;

    private final String description;

    ContraOrderCapacity(char wire, String description) {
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
    public static Optional<ContraOrderCapacity> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case 'P' -> Optional.of(PRINCIPAL);
            case 'A' -> Optional.of(AGENCY);
            case 'R' -> Optional.of(RISKLESS_PRINCIPAL);
            default -> Optional.empty();
        };
    }
}
