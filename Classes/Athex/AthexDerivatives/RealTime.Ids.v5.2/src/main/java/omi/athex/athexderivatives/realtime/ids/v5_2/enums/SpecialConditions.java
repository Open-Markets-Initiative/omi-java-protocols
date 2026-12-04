package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * The condition of the order if available
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialConditions {

    /**
     * None
     */
    NONE('N', "None"),

    /**
     * Fill or kill
     */
    FILL_OR_KILL('F', "Fill or kill"),

    /**
     * Immediate or cancel
     */
    IMMEDIATE_OR_CANCEL('I', "Immediate or cancel"),

    /**
     * Stop Instrument
     */
    STOP_INSTRUMENT('S', "Stop Instrument"),

    /**
     * Stop Index
     */
    STOP_INDEX('D', "Stop Index"),

    /**
     * All or none
     */
    ALL_OR_NONE('A', "All or none"),

    /**
     * Minimum fill
     */
    MINIMUM_FILL('M', "Minimum fill"),

    /**
     * Multiple of
     */
    MULTIPLE_OF('O', "Multiple of");

    private final char wire;

    private final String description;

    SpecialConditions(char wire, String description) {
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
    public static Optional<SpecialConditions> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NONE);
            case 'F' -> Optional.of(FILL_OR_KILL);
            case 'I' -> Optional.of(IMMEDIATE_OR_CANCEL);
            case 'S' -> Optional.of(STOP_INSTRUMENT);
            case 'D' -> Optional.of(STOP_INDEX);
            case 'A' -> Optional.of(ALL_OR_NONE);
            case 'M' -> Optional.of(MINIMUM_FILL);
            case 'O' -> Optional.of(MULTIPLE_OF);
            default -> Optional.empty();
        };
    }
}
