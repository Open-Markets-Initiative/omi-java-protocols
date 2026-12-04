package omi.bmv.bmvmarketdata.product40.intra.v1_1.enums;

import java.util.Optional;

/**
 * R-Rollover E-Engrapado(Chain of forwards) F-Forward(Foreign currency strategy)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfStrategy {

    /**
     * Rollover
     */
    ROLLOVER('R', "Rollover"),

    /**
     * Engrapado (Chain of forwards)
     */
    ENGRAPADO('E', "Engrapado (Chain of forwards)"),

    /**
     * Forward (Foreign currency strategy)
     */
    FORWARD('F', "Forward (Foreign currency strategy)");

    private final char wire;

    private final String description;

    TypeOfStrategy(char wire, String description) {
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
    public static Optional<TypeOfStrategy> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(ROLLOVER);
            case 'E' -> Optional.of(ENGRAPADO);
            case 'F' -> Optional.of(FORWARD);
            default -> Optional.empty();
        };
    }
}
