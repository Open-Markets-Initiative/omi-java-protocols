package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * The order's lifetime
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderLifetime {

    /**
     * Day
     */
    DAY('D', "Day"),

    /**
     * Good till cancel
     */
    GOOD_TILL_CANCEL('C', "Good till cancel"),

    /**
     * Good till date
     */
    GOOD_TILL_DATE('E', "Good till date");

    private final char wire;

    private final String description;

    OrderLifetime(char wire, String description) {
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
    public static Optional<OrderLifetime> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DAY);
            case 'C' -> Optional.of(GOOD_TILL_CANCEL);
            case 'E' -> Optional.of(GOOD_TILL_DATE);
            default -> Optional.empty();
        };
    }
}
