package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Expiry type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpiryType {

    /**
     * Flexible European Style Exercise Cash Settlement
     */
    FLEXIBLE_EUROPEAN_STYLE_EXERCISE_CASH_SETTLEMENT('X', "Flexible European Style Exercise Cash Settlement");

    private final char wire;

    private final String description;

    ExpiryType(char wire, String description) {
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
    public static Optional<ExpiryType> fromWire(char wire) {
        return wire == 'X' ? Optional.of(FLEXIBLE_EUROPEAN_STYLE_EXERCISE_CASH_SETTLEMENT) : Optional.empty();
    }
}
