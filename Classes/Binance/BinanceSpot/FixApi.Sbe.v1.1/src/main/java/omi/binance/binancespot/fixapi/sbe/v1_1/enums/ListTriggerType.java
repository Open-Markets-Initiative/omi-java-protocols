package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * ListTriggerType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListTriggerType {

    /**
     * Activated
     */
    ACTIVATED('1', "Activated"),

    /**
     * PartiallyFilled
     */
    PARTIALLY_FILLED('2', "PartiallyFilled"),

    /**
     * Filled
     */
    FILLED('3', "Filled"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable");

    private final char wire;

    private final String description;

    ListTriggerType(char wire, String description) {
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
    public static Optional<ListTriggerType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(ACTIVATED);
            case '2' -> Optional.of(PARTIALLY_FILLED);
            case '3' -> Optional.of(FILLED);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
