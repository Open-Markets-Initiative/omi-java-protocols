package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: Mark Impossible 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceChangeAgainstPreviousDay {

    /**
     * Mark Impossible
     */
    MARK_IMPOSSIBLE('0', "Mark Impossible"),

    /**
     * High Limit
     */
    HIGH_LIMIT('1', "High Limit"),

    /**
     * Ascended
     */
    ASCENDED('2', "Ascended"),

    /**
     * Unchanged
     */
    UNCHANGED('3', "Unchanged"),

    /**
     * Low Limit
     */
    LOW_LIMIT('4', "Low Limit"),

    /**
     * Declined
     */
    DECLINED('5', "Declined");

    private final char wire;

    private final String description;

    PriceChangeAgainstPreviousDay(char wire, String description) {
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
    public static Optional<PriceChangeAgainstPreviousDay> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(MARK_IMPOSSIBLE);
            case '1' -> Optional.of(HIGH_LIMIT);
            case '2' -> Optional.of(ASCENDED);
            case '3' -> Optional.of(UNCHANGED);
            case '4' -> Optional.of(LOW_LIMIT);
            case '5' -> Optional.of(DECLINED);
            default -> Optional.empty();
        };
    }
}
