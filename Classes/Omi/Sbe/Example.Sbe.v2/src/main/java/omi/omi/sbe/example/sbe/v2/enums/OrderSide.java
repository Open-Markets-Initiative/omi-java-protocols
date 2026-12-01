package omi.omi.sbe.example.sbe.v2.enums;

import java.util.Optional;

/**
 * OrderSide
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderSide {

    /**
     * BUY
     */
    BUY('B', "BUY"),

    /**
     * SELL
     */
    SELL('S', "SELL"),

    /**
     * UNSET
     */
    UNSET('U', "UNSET");

    private final char wire;

    private final String description;

    OrderSide(char wire, String description) {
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
    public static Optional<OrderSide> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BUY);
            case 'S' -> Optional.of(SELL);
            case 'U' -> Optional.of(UNSET);
            default -> Optional.empty();
        };
    }
}
