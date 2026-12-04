package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Pertains to this side.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityType {

    /**
     * Fix Order
     */
    FIX_ORDER('F', "Fix Order"),

    /**
     * Binary Order
     */
    BINARY_ORDER('B', "Binary Order"),

    /**
     * Complex Fix Order
     */
    COMPLEX_FIX_ORDER('C', "Complex Fix Order"),

    /**
     * Complex Binary Order
     */
    COMPLEX_BINARY_ORDER('E', "Complex Binary Order"),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable) (e.g.: Manual Trade)
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) = N/A (Not Applicable) (e.g.: Manual Trade)"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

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
            case 'F' -> Optional.of(FIX_ORDER);
            case 'B' -> Optional.of(BINARY_ORDER);
            case 'C' -> Optional.of(COMPLEX_FIX_ORDER);
            case 'E' -> Optional.of(COMPLEX_BINARY_ORDER);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
