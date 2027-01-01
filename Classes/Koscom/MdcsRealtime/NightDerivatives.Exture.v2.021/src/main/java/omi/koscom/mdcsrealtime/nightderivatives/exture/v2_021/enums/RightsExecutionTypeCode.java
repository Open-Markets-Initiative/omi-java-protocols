package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Rights Execution_Type Code A: American E: European Z: Others.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RightsExecutionTypeCode {

    /**
     * American
     */
    AMERICAN('A', "American"),

    /**
     * European
     */
    EUROPEAN('E', "European"),

    /**
     * Others
     */
    OTHERS('Z', "Others");

    private final char wire;

    private final String description;

    RightsExecutionTypeCode(char wire, String description) {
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
    public static Optional<RightsExecutionTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AMERICAN);
            case 'E' -> Optional.of(EUROPEAN);
            case 'Z' -> Optional.of(OTHERS);
            default -> Optional.empty();
        };
    }
}
