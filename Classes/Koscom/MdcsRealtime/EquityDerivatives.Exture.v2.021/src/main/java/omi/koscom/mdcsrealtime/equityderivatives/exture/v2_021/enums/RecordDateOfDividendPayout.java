package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RecordDateOfDividendPayout {

    /**
     * Exercise Day
     */
    EXERCISE_DAY('1', "Exercise Day"),

    /**
     * Last Day Of Previous Year
     */
    LAST_DAY_OF_PREVIOUS_YEAR('2', "Last Day Of Previous Year"),

    /**
     * Last Day Of Current Year
     */
    LAST_DAY_OF_CURRENT_YEAR('3', "Last Day Of Current Year");

    private final char wire;

    private final String description;

    RecordDateOfDividendPayout(char wire, String description) {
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
    public static Optional<RecordDateOfDividendPayout> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(EXERCISE_DAY);
            case '2' -> Optional.of(LAST_DAY_OF_PREVIOUS_YEAR);
            case '3' -> Optional.of(LAST_DAY_OF_CURRENT_YEAR);
            default -> Optional.empty();
        };
    }
}
