package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Symbol of the variation of the price versus the previous (traded or reference) price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickDirection {

    /**
     * Positive Rising
     */
    POSITIVE_RISING('+', "Positive Rising"),

    /**
     * Negative Falling
     */
    NEGATIVE_FALLING('-', "Negative Falling"),

    /**
     * No Variation Unchanged Or Data Field Not Significant Used For Trade Cancellation
     */
    NO_VARIATION_UNCHANGED_OR_DATA_FIELD_NOT_SIGNIFICANT_USED_FOR_TRADE_CANCELLATION('0', "No Variation Unchanged Or Data Field Not Significant Used For Trade Cancellation");

    private final char wire;

    private final String description;

    TickDirection(char wire, String description) {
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
    public static Optional<TickDirection> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(POSITIVE_RISING);
            case '-' -> Optional.of(NEGATIVE_FALLING);
            case '0' -> Optional.of(NO_VARIATION_UNCHANGED_OR_DATA_FIELD_NOT_SIGNIFICANT_USED_FOR_TRADE_CANCELLATION);
            default -> Optional.empty();
        };
    }
}
