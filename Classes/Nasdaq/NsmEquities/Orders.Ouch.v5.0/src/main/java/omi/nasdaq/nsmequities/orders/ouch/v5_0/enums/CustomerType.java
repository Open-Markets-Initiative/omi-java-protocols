package omi.nasdaq.nsmequities.orders.ouch.v5_0.enums;

import java.util.Optional;

/**
 * CustomerType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerType {

    /**
     * use port default
     */
    USE_PORT_DEFAULT(' ', "use port default"),

    /**
     * Retail Designated Order
     */
    RETAIL_DESIGNATED_ORDER('R', "Retail Designated Order"),

    /**
     * Not Retail Designated (default)
     */
    NOT_RETAIL_DESIGNATED('N', "Not Retail Designated (default)");

    private final char wire;

    private final String description;

    CustomerType(char wire, String description) {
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
    public static Optional<CustomerType> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(USE_PORT_DEFAULT);
            case 'R' -> Optional.of(RETAIL_DESIGNATED_ORDER);
            case 'N' -> Optional.of(NOT_RETAIL_DESIGNATED);
            default -> Optional.empty();
        };
    }
}
