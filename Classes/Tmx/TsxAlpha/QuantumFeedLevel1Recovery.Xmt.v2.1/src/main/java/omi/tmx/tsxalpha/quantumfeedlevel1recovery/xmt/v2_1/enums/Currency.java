package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.enums;

import java.util.Optional;

/**
 * The Currency Associated With A Reported Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Currency {

    /**
     * Usd
     */
    USD('U', "Usd"),

    /**
     * Cad
     */
    CAD('C', "Cad");

    private final char wire;

    private final String description;

    Currency(char wire, String description) {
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
    public static Optional<Currency> fromWire(char wire) {
        return switch (wire) {
            case 'U' -> Optional.of(USD);
            case 'C' -> Optional.of(CAD);
            default -> Optional.empty();
        };
    }
}
