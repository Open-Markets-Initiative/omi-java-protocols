package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

import java.util.Optional;

/**
 * Origin of the message: M (BMV), I (BIVA), A (Both)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Origin {

    /**
     * Bmv
     */
    BMV('M', "Bmv"),

    /**
     * Biva
     */
    BIVA('I', "Biva"),

    /**
     * Snapshot consolidated Feed request only
     */
    BOTH('A', "Snapshot consolidated Feed request only");

    private final char wire;

    private final String description;

    Origin(char wire, String description) {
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
    public static Optional<Origin> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(BMV);
            case 'I' -> Optional.of(BIVA);
            case 'A' -> Optional.of(BOTH);
            default -> Optional.empty();
        };
    }
}
