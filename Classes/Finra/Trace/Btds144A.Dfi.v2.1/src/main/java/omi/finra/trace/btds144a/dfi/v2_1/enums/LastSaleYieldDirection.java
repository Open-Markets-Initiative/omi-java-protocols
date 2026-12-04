package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Indicates the yield direction for the Last Sale Yield field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastSaleYieldDirection {

    /**
     * Negative Yield
     */
    NEGATIVE_YIELD('-', "Negative Yield"),

    /**
     * Positive Or Zero Yield
     */
    POSITIVE_OR_ZERO_YIELD(' ', "Positive Or Zero Yield");

    private final char wire;

    private final String description;

    LastSaleYieldDirection(char wire, String description) {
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
    public static Optional<LastSaleYieldDirection> fromWire(char wire) {
        return switch (wire) {
            case '-' -> Optional.of(NEGATIVE_YIELD);
            case ' ' -> Optional.of(POSITIVE_OR_ZERO_YIELD);
            default -> Optional.empty();
        };
    }
}
