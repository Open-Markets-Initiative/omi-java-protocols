package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Stated inline as String (1)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CreationStatus {

    /**
     * Created as specified
     */
    CREATED_AS_SPECIFIED('C', "Created as specified"),

    /**
     * Created with modifications
     */
    CREATED_WITH_MODIFICATIONS('M', "Created with modifications");

    private final char wire;

    private final String description;

    CreationStatus(char wire, String description) {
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
    public static Optional<CreationStatus> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CREATED_AS_SPECIFIED);
            case 'M' -> Optional.of(CREATED_WITH_MODIFICATIONS);
            default -> Optional.empty();
        };
    }
}
