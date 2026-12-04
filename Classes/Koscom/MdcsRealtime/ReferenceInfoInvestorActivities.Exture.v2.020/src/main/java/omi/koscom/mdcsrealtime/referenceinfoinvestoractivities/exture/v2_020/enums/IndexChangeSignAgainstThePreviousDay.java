package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.enums;

import java.util.Optional;

/**
 * Sign of the index change against the previous day. '+' ascended, ' ' unchanged, '-' declined.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexChangeSignAgainstThePreviousDay {

    /**
     * Ascended
     */
    ASCENDED('+', "Ascended"),

    /**
     * Unchanged
     */
    UNCHANGED(' ', "Unchanged"),

    /**
     * Declined
     */
    DECLINED('-', "Declined");

    private final char wire;

    private final String description;

    IndexChangeSignAgainstThePreviousDay(char wire, String description) {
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
    public static Optional<IndexChangeSignAgainstThePreviousDay> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(ASCENDED);
            case ' ' -> Optional.of(UNCHANGED);
            case '-' -> Optional.of(DECLINED);
            default -> Optional.empty();
        };
    }
}
