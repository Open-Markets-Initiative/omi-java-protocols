package omi.miax.pearloptions.expressorders.meo.v2_2_b.enums;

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
    BINARY_ORDER('O', "AR or Standard"),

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
            case 'O' -> Optional.of(BINARY_ORDER);
            case 'X' -> Optional.of(RESERVED_FOR_FUTURE_USE);
            default -> Optional.empty();
        };
    }
}
