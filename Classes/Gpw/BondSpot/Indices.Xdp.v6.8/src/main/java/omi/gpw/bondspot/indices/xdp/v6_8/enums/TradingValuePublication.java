package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Trading value publication marker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingValuePublication {

    /**
     * Value Is Provided
     */
    VALUE_IS_PROVIDED('Y', "Value Is Provided"),

    /**
     * Value Is Not Provided
     */
    VALUE_IS_NOT_PROVIDED('N', "Value Is Not Provided");

    private final char wire;

    private final String description;

    TradingValuePublication(char wire, String description) {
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
    public static Optional<TradingValuePublication> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(VALUE_IS_PROVIDED);
            case 'N' -> Optional.of(VALUE_IS_NOT_PROVIDED);
            default -> Optional.empty();
        };
    }
}
