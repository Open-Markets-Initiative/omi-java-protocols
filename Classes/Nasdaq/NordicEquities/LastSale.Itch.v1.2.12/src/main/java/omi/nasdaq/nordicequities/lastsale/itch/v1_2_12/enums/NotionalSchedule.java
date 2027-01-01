package omi.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

import java.util.Optional;

/**
 * How the notional amount changes over the term
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NotionalSchedule {

    /**
     * Constant
     */
    CONSTANT('C', "Constant"),

    /**
     * Accreting
     */
    ACCRETING('A', "Accreting"),

    /**
     * Amortising
     */
    AMORTISING('M', "Amortising"),

    /**
     * Customised
     */
    CUSTOMISED('U', "Customised");

    private final char wire;

    private final String description;

    NotionalSchedule(char wire, String description) {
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
    public static Optional<NotionalSchedule> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CONSTANT);
            case 'A' -> Optional.of(ACCRETING);
            case 'M' -> Optional.of(AMORTISING);
            case 'U' -> Optional.of(CUSTOMISED);
            default -> Optional.empty();
        };
    }
}
