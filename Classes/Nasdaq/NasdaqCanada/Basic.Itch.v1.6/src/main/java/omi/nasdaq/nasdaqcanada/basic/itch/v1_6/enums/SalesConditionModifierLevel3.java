package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

import java.util.Optional;

/**
 * Used for Settlement Terms Information
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SalesConditionModifierLevel3 {

    /**
     * Regular (Last Sale Condition Matrix)
     */
    REGULAR(' ', "Regular (Last Sale Condition Matrix)"),

    /**
     * Cash Today
     */
    CASH_TODAY('T', "Cash Today"),

    /**
     * Cash Tomorrow
     */
    CASH_TOMORROW('C', "Cash Tomorrow"),

    /**
     * Delayed Delivery
     */
    DELAYED_DELIVERY('D', "Delayed Delivery");

    private final char wire;

    private final String description;

    SalesConditionModifierLevel3(char wire, String description) {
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
    public static Optional<SalesConditionModifierLevel3> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(REGULAR);
            case 'T' -> Optional.of(CASH_TODAY);
            case 'C' -> Optional.of(CASH_TOMORROW);
            case 'D' -> Optional.of(DELAYED_DELIVERY);
            default -> Optional.empty();
        };
    }
}
