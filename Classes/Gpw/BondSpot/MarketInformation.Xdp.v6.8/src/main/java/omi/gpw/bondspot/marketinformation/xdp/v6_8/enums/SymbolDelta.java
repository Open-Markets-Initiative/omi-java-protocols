package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The field contains a symbol of Delta indicator from the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolDelta {

    /**
     * Positive Value
     */
    POSITIVE_VALUE('+', "Positive Value"),

    /**
     * Negative Value
     */
    NEGATIVE_VALUE('-', "Negative Value"),

    /**
     * Zero Value
     */
    ZERO_VALUE(' ', "Zero Value");

    private final char wire;

    private final String description;

    SymbolDelta(char wire, String description) {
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
    public static Optional<SymbolDelta> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(POSITIVE_VALUE);
            case '-' -> Optional.of(NEGATIVE_VALUE);
            case ' ' -> Optional.of(ZERO_VALUE);
            default -> Optional.empty();
        };
    }
}
