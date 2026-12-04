package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Indicates if the quantity reported is actual or estimated
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantityIndicator {

    /**
     * Actual
     */
    ACTUAL('A', "Actual"),

    /**
     * Estimated
     */
    ESTIMATED('E', "Estimated");

    private final char wire;

    private final String description;

    QuantityIndicator(char wire, String description) {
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
    public static Optional<QuantityIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACTUAL);
            case 'E' -> Optional.of(ESTIMATED);
            default -> Optional.empty();
        };
    }
}
