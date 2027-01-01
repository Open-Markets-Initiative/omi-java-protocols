package omi.miax.sapphireoptions.expressorders.meo.v1_1_d.enums;

import java.util.Optional;

/**
 * Liquidity unit type: AutoReplace Order (A), Standard Binary Order - New (O), Standard Binary Order - Cancel/Replace (R) or Standard Binary Order - Cancel (C)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityUnitType {

    /**
     * Auto Replace Order
     */
    AUTO_REPLACE_ORDER('A', "Auto Replace Order"),

    /**
     * Standard Binary Order New
     */
    STANDARD_BINARY_ORDER_NEW('O', "Standard Binary Order New"),

    /**
     * Standard Binary Order Cancel Replace
     */
    STANDARD_BINARY_ORDER_CANCEL_REPLACE('R', "Standard Binary Order Cancel Replace"),

    /**
     * Standard Binary Order Cancel
     */
    STANDARD_BINARY_ORDER_CANCEL('C', "Standard Binary Order Cancel");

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
            case 'O' -> Optional.of(STANDARD_BINARY_ORDER_NEW);
            case 'R' -> Optional.of(STANDARD_BINARY_ORDER_CANCEL_REPLACE);
            case 'C' -> Optional.of(STANDARD_BINARY_ORDER_CANCEL);
            default -> Optional.empty();
        };
    }
}
