package omi.miax.pearloptions.expressorders.meo.v2_0_b.enums;

import java.util.Optional;

/**
 * Liquidity unit type: AutoReplace Order (A), Standard Order - New (O), Standard Order - Cancel/Replace (R) or Standard Order - Cancel (C)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityUnitType {

    /**
     * Auto Replace Order
     */
    AUTO_REPLACE_ORDER('A', "Auto Replace Order"),

    /**
     * Standard Order New
     */
    STANDARD_ORDER_NEW('O', "Standard Order New"),

    /**
     * Standard Order Cancel Replace
     */
    STANDARD_ORDER_CANCEL_REPLACE('R', "Standard Order Cancel Replace"),

    /**
     * Standard Order Cancel
     */
    STANDARD_ORDER_CANCEL('C', "Standard Order Cancel");

    private final char wire;

    private final String description;

    LiquidityUnitType(char wire, String description) {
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
    public static Optional<LiquidityUnitType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AUTO_REPLACE_ORDER);
            case 'O' -> Optional.of(STANDARD_ORDER_NEW);
            case 'R' -> Optional.of(STANDARD_ORDER_CANCEL_REPLACE);
            case 'C' -> Optional.of(STANDARD_ORDER_CANCEL);
            default -> Optional.empty();
        };
    }
}
