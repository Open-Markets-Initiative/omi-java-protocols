package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * If included, must contain one of the following values: ‘ ’ = None D = Disclosed M = Minimum
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantityTerm {

    /**
     * None
     */
    NONE(' ', "None"),

    /**
     * Disclosed
     */
    DISCLOSED('D', "Disclosed"),

    /**
     * Minimum
     */
    MINIMUM('M', "Minimum");

    private final char wire;

    private final String description;

    QuantityTerm(char wire, String description) {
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
    public static Optional<QuantityTerm> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NONE);
            case 'D' -> Optional.of(DISCLOSED);
            case 'M' -> Optional.of(MINIMUM);
            default -> Optional.empty();
        };
    }
}
