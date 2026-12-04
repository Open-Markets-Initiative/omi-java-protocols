package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Limit type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Type {

    /**
     * Price Limits
     */
    PRICE_LIMITS((short) 1, "Price Limits"),

    /**
     * Circuit Breaker Limits
     */
    CIRCUIT_BREAKER_LIMITS((short) 2, "Circuit Breaker Limits");

    private final short wire;

    private final String description;

    Type(short wire, String description) {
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
    public static Optional<Type> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PRICE_LIMITS);
            case 2 -> Optional.of(CIRCUIT_BREAKER_LIMITS);
            default -> Optional.empty();
        };
    }
}
