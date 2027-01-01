package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Morning 2: Afternoon
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimingOfInterestRateDecisionTypeCode {

    /**
     * Morning
     */
    MORNING('1', "Morning"),

    /**
     * Afternoon
     */
    AFTERNOON('2', "Afternoon");

    private final char wire;

    private final String description;

    TimingOfInterestRateDecisionTypeCode(char wire, String description) {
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
    public static Optional<TimingOfInterestRateDecisionTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(MORNING);
            case '2' -> Optional.of(AFTERNOON);
            default -> Optional.empty();
        };
    }
}
