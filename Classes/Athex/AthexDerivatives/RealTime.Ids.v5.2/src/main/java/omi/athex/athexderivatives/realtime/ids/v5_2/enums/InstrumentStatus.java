package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * The Instrument's status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentStatus {

    /**
     * Active
     */
    ACTIVE('A', "Active"),

    /**
     * Halt
     */
    HALT('H', "Halt"),

    /**
     * Suspended
     */
    SUSPENDED('S', "Suspended"),

    /**
     * Resumed, the beginning of an unscheduled Pre-call period
     */
    RESUMED('R', "Resumed, the beginning of an unscheduled Pre-call period");

    private final char wire;

    private final String description;

    InstrumentStatus(char wire, String description) {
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
    public static Optional<InstrumentStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACTIVE);
            case 'H' -> Optional.of(HALT);
            case 'S' -> Optional.of(SUSPENDED);
            case 'R' -> Optional.of(RESUMED);
            default -> Optional.empty();
        };
    }
}
