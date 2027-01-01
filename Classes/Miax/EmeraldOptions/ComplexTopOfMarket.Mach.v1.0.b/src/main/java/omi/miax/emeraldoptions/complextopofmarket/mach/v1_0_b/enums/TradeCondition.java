package omi.miax.emeraldoptions.complextopofmarket.mach.v1_0_b.enums;

import java.util.Optional;

/**
 * Trade Condition Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Complex Order matched with another Complex Order
     */
    COMPLEX_MATCH('S', "Complex Order matched with another Complex Order"),

    /**
     * Complex Order matched (legged) with simple orders
     */
    LEGGED_MATCH('L', "Complex Order matched (legged) with simple orders");

    private final char wire;

    private final String description;

    TradeCondition(char wire, String description) {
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
    public static Optional<TradeCondition> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(COMPLEX_MATCH);
            case 'L' -> Optional.of(LEGGED_MATCH);
            default -> Optional.empty();
        };
    }
}
