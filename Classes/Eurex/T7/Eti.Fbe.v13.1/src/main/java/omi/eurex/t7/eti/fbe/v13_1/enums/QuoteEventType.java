package omi.eurex.t7.eti.fbe.v13_1.enums;

import java.util.Optional;

/**
 * Defines the QuoteEventType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEventType {

    /**
     * Modified side
     */
    MODIFIED_QUOTE_SIDE((short) 2, "Modified side"),

    /**
     * Removed Quote Side
     */
    REMOVED_QUOTE_SIDE((short) 3, "Removed Quote Side"),

    /**
     * Partially Filled
     */
    PARTIALLY_FILLED((short) 4, "Partially Filled"),

    /**
     * Filled
     */
    FILLED((short) 5, "Filled"),

    /**
     * Quantity removed
     */
    REMOVED_QUANTITY((short) 6, "Quantity removed"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    QuoteEventType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<QuoteEventType> fromWire(short wire) {
        return switch (wire) {
            case 2 -> Optional.of(MODIFIED_QUOTE_SIDE);
            case 3 -> Optional.of(REMOVED_QUOTE_SIDE);
            case 4 -> Optional.of(PARTIALLY_FILLED);
            case 5 -> Optional.of(FILLED);
            case 6 -> Optional.of(REMOVED_QUANTITY);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
