package omi.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

import java.util.Optional;

/**
 * 3rd character: Order Scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderScope {

    /**
     * Purge Day orders (default)
     */
    DAY_ORDERS('D', "Purge Day orders (default)"),

    /**
     * Purge GTC and GTD orders
     */
    GTC_AND_GTD_ORDERS('M', "Purge GTC and GTD orders");

    private final char wire;

    private final String description;

    OrderScope(char wire, String description) {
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
    public static Optional<OrderScope> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DAY_ORDERS);
            case 'M' -> Optional.of(GTC_AND_GTD_ORDERS);
            default -> Optional.empty();
        };
    }
}
