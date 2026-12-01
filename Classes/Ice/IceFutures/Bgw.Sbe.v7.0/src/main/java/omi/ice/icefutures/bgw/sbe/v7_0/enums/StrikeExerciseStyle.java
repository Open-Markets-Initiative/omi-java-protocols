package omi.ice.icefutures.bgw.sbe.v7_0.enums;

import java.util.Optional;

/**
 * strikeExerciseStyle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StrikeExerciseStyle {

    /**
     * European
     */
    EUROPEAN((short) 0, "European"),

    /**
     * American
     */
    AMERICAN((short) 1, "American"),

    /**
     * Asian
     */
    ASIAN((short) 3, "Asian"),

    /**
     * strikeExerciseStyle
     */
    NO_VALUE((short) 255, "strikeExerciseStyle");

    private final short wire;

    private final String description;

    StrikeExerciseStyle(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<StrikeExerciseStyle> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(EUROPEAN);
            case 1 -> Optional.of(AMERICAN);
            case 3 -> Optional.of(ASIAN);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
