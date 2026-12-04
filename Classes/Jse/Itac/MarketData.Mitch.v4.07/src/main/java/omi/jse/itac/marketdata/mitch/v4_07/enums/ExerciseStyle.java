package omi.jse.itac.marketdata.mitch.v4_07.enums;

import java.util.Optional;

/**
 * Exercise style of an options instrument. Contains a space if the instrument is not an option. Derivative market data groups only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExerciseStyle {

    /**
     * Not An Option
     */
    NOT_AN_OPTION(' ', "Not An Option"),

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

    ExerciseStyle(char wire, String description) {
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
    public static Optional<ExerciseStyle> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_AN_OPTION);
            case 'A' -> Optional.of(AMERICAN);
            case 'E' -> Optional.of(EUROPEAN);
            default -> Optional.empty();
        };
    }
}
