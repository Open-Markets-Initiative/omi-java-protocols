package omi.bmv.bmvmarketdata.product28.intra.v1_1.enums;

import java.util.Optional;

/**
 * A: Preopening C: After closing
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Sending {

    /**
     * Preopening
     */
    PREOPENING('A', "Preopening"),

    /**
     * After Closing
     */
    AFTER_CLOSING('C', "After Closing");

    private final char wire;

    private final String description;

    Sending(char wire, String description) {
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
    public static Optional<Sending> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(PREOPENING);
            case 'C' -> Optional.of(AFTER_CLOSING);
            default -> Optional.empty();
        };
    }
}
