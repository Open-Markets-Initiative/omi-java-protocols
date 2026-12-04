package omi.bme.meff.marketandorder.bmegate.v1_6.enums;

import java.util.Optional;

/**
 * Adjustments rule
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AdjustmentsRule {

    /**
     * Extraordinary Dividend Adjustments Only
     */
    EXTRAORDINARY_DIVIDEND_ADJUSTMENTS_ONLY('E', "Extraordinary Dividend Adjustments Only"),

    /**
     * Total
     */
    TOTAL('T', "Total");

    private final char wire;

    private final String description;

    AdjustmentsRule(char wire, String description) {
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
    public static Optional<AdjustmentsRule> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(EXTRAORDINARY_DIVIDEND_ADJUSTMENTS_ONLY);
            case 'T' -> Optional.of(TOTAL);
            default -> Optional.empty();
        };
    }
}
