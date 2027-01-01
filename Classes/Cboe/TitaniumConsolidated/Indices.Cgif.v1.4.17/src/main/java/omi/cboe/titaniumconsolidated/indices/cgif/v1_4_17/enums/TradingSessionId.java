package omi.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums;

import java.util.Optional;

/**
 * Trading session in which the value was produced. R = Regular, E = Extended.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSessionId {

    /**
     * Regular
     */
    REGULAR('R', "Regular"),

    /**
     * Extended
     */
    EXTENDED('E', "Extended");

    private final char wire;

    private final String description;

    TradingSessionId(char wire, String description) {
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
    public static Optional<TradingSessionId> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(REGULAR);
            case 'E' -> Optional.of(EXTENDED);
            default -> Optional.empty();
        };
    }
}
