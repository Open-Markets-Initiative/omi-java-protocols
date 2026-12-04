package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the type of exercise for an option only (otherwise left blank i.e
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExerciseType {

    /**
     * American
     */
    AMERICAN('A', "American"),

    /**
     * European
     */
    EUROPEAN('E', "European");

    private final char wire;

    private final String description;

    ExerciseType(char wire, String description) {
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
    public static Optional<ExerciseType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AMERICAN);
            case 'E' -> Optional.of(EUROPEAN);
            default -> Optional.empty();
        };
    }
}
