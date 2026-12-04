package omi.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.enums;

import java.util.Optional;

/**
 * Order type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderType {

    /**
     * Simple Order
     */
    SIMPLE_ORDER('S', "Simple Order"),

    /**
     * Complex Order
     */
    COMPLEX_ORDER('C', "Complex Order"),

    /**
     * Derived Order
     */
    DERIVED_ORDER('D', "Derived Order");

    private final char wire;

    private final String description;

    OrderType(char wire, String description) {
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
    public static Optional<OrderType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(SIMPLE_ORDER);
            case 'C' -> Optional.of(COMPLEX_ORDER);
            case 'D' -> Optional.of(DERIVED_ORDER);
            default -> Optional.empty();
        };
    }
}
