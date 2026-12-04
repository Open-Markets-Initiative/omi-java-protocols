package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Symbol of the variation of the price versus the previous (traded or reference) price, valid values: ‘+’ - positive ‘-‘ - negative ‘0’ - no variation or data field not significant Null - not significant
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickDirection {

    /**
     * Positive
     */
    POSITIVE('+', "Positive"),

    /**
     * Negative
     */
    NEGATIVE('-', "Negative"),

    /**
     * No Variation Or Data Field Not Significant
     */
    NO_VARIATION_OR_DATA_FIELD_NOT_SIGNIFICANT('0', "No Variation Or Data Field Not Significant");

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
            case '+' -> Optional.of(POSITIVE);
            case '-' -> Optional.of(NEGATIVE);
            case '0' -> Optional.of(NO_VARIATION_OR_DATA_FIELD_NOT_SIGNIFICANT);
            default -> Optional.empty();
        };
    }
}
