package omi.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

import java.util.Optional;

/**
 * Roll convention of the derivative
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RollConvention {

    /**
     * Stdx
     */
    STDX('S', "Stdx"),

    /**
     * Immx
     */
    IMMX('I', "Immx");

    private final char wire;

    private final String description;

    RollConvention(char wire, String description) {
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
    public static Optional<RollConvention> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(STDX);
            case 'I' -> Optional.of(IMMX);
            default -> Optional.empty();
        };
    }
}
