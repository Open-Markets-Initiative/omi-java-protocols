package omi.miax.pearloptions.expressorders.meo.v2_1_a.enums;

import java.util.Optional;

/**
 * Covered or uncovered
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CoveredUncovered {

    /**
     * Covered
     */
    COVERED('C', "Covered"),

    /**
     * Uncovered
     */
    UNCOVERED('U', "Uncovered"),

    /**
     * For MMs
     */
    NA('N', "For MMs");

    private final char wire;

    private final String description;

    CoveredUncovered(char wire, String description) {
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
    public static Optional<CoveredUncovered> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(COVERED);
            case 'U' -> Optional.of(UNCOVERED);
            case 'N' -> Optional.of(NA);
            default -> Optional.empty();
        };
    }
}
