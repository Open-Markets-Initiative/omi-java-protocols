package omi.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums;

import java.util.Optional;

/**
 * Liquidity Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityType {

    /**
     * Simple Quote
     */
    SIMPLE_QUOTE('Q', "Simple Quote"),

    /**
     * Simple E Quote
     */
    SIMPLE_E_QUOTE('E', "Simple E Quote"),

    /**
     * Complex E Quote
     */
    COMPLEX_E_QUOTE('C', "Complex E Quote"),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE('X', "Reserved For Future Use");

    private final char wire;

    private final String description;

    LiquidityType(char wire, String description) {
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
    public static Optional<LiquidityType> fromWire(char wire) {
        return switch (wire) {
            case 'Q' -> Optional.of(SIMPLE_QUOTE);
            case 'E' -> Optional.of(SIMPLE_E_QUOTE);
            case 'C' -> Optional.of(COMPLEX_E_QUOTE);
            case 'X' -> Optional.of(RESERVED_FOR_FUTURE_USE);
            default -> Optional.empty();
        };
    }
}
