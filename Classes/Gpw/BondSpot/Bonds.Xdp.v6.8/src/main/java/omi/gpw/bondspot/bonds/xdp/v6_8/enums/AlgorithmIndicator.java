package omi.gpw.bondspot.bonds.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Field includes information about the methodology of calculating YTM
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AlgorithmIndicator {

    /**
     * Ismallp Algorithm
     */
    ISMALLP_ALGORITHM('1', "Ismallp Algorithm"),

    /**
     * Isma Algorithm
     */
    ISMA_ALGORITHM('2', "Isma Algorithm");

    private final char wire;

    private final String description;

    AlgorithmIndicator(char wire, String description) {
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
    public static Optional<AlgorithmIndicator> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(ISMALLP_ALGORITHM);
            case '2' -> Optional.of(ISMA_ALGORITHM);
            default -> Optional.empty();
        };
    }
}
