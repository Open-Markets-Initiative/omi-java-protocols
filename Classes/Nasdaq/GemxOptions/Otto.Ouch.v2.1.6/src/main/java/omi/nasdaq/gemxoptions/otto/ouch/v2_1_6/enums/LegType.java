package omi.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

import java.util.Optional;

/**
 * Defines the LegType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegType {

    /**
     * Option
     */
    OPTION('O', "Option"),

    /**
     * Stock
     */
    STOCK('S', "Stock");

    private final char wire;

    private final String description;

    LegType(char wire, String description) {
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
    public static Optional<LegType> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPTION);
            case 'S' -> Optional.of(STOCK);
            default -> Optional.empty();
        };
    }
}
