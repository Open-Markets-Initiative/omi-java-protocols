package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Type of Security Definition Request.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityRequestType {

    /**
     * Request
     */
    REQUEST('1', "Request"),

    /**
     * Query
     */
    QUERY('3', "Query");

    private final char wire;

    private final String description;

    SecurityRequestType(char wire, String description) {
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
    public static Optional<SecurityRequestType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(REQUEST);
            case '3' -> Optional.of(QUERY);
            default -> Optional.empty();
        };
    }
}
