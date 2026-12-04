package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Indicates if the order should participate only in Turquoise Dark Uncross events, or in continuous trading as well.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ExecInstruction {

    /**
     * Apply User Level Default
     */
    APPLY_USER_LEVEL_DEFAULT((byte) 0, "Apply User Level Default"),

    /**
     * Turquoise Dark Uncross Only
     */
    TURQUOISE_DARK_UNCROSS_ONLY((byte) 1, "Turquoise Dark Uncross Only"),

    /**
     * Continuous Only
     */
    CONTINUOUS_ONLY((byte) 2, "Continuous Only"),

    /**
     * Continuous And Turquoise Dark Uncross
     */
    CONTINUOUS_AND_TURQUOISE_DARK_UNCROSS((byte) 5, "Continuous And Turquoise Dark Uncross"),

    /**
     * Turquoise Dark Uncross Then Continuous
     */
    TURQUOISE_DARK_UNCROSS_THEN_CONTINUOUS((byte) 6, "Turquoise Dark Uncross Then Continuous");

    private final byte wire;

    private final String description;

    ExecInstruction(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<ExecInstruction> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(APPLY_USER_LEVEL_DEFAULT);
            case 1 -> Optional.of(TURQUOISE_DARK_UNCROSS_ONLY);
            case 2 -> Optional.of(CONTINUOUS_ONLY);
            case 5 -> Optional.of(CONTINUOUS_AND_TURQUOISE_DARK_UNCROSS);
            case 6 -> Optional.of(TURQUOISE_DARK_UNCROSS_THEN_CONTINUOUS);
            default -> Optional.empty();
        };
    }
}
