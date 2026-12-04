package omi.miax.miaxoptions.clearingtradedrop.ctd.v1_3_a.enums;

import java.util.Optional;

/**
 * Directed Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DirectedStatus {

    /**
     * Externally Directed
     */
    EXTERNALLY_DIRECTED('E', "Externally Directed"),

    /**
     * Non Directed
     */
    NON_DIRECTED('N', "Non Directed"),

    /**
     * Dfc Invalid
     */
    DFC_INVALID('X', "Dfc Invalid");

    private final char wire;

    private final String description;

    DirectedStatus(char wire, String description) {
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
    public static Optional<DirectedStatus> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(EXTERNALLY_DIRECTED);
            case 'N' -> Optional.of(NON_DIRECTED);
            case 'X' -> Optional.of(DFC_INVALID);
            default -> Optional.empty();
        };
    }
}
