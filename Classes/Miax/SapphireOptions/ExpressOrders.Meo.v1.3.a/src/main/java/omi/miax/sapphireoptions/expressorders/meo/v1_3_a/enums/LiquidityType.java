package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

import java.util.Optional;

/**
 * Liquidity type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityType {

    /**
     * AR or Standard
     */
    SIMPLE_BINARY_ORDER('O', "AR or Standard"),

    /**
     * Complex Binary Order
     */
    COMPLEX_BINARY_ORDER('X', "Complex Binary Order");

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
            case 'O' -> Optional.of(SIMPLE_BINARY_ORDER);
            case 'X' -> Optional.of(COMPLEX_BINARY_ORDER);
            default -> Optional.empty();
        };
    }
}
