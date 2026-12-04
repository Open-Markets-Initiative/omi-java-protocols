package omi.bmv.bmvmarketdata.product17.intra.v1_1.enums;

import java.util.Optional;

/**
 * A-Registry operation U-Operation authorization C-Placement operation B-Delete operation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Movement {

    /**
     * Registry Operation
     */
    REGISTRY_OPERATION('A', "Registry Operation"),

    /**
     * Operation Authorization
     */
    OPERATION_AUTHORIZATION('U', "Operation Authorization"),

    /**
     * Placement Operation
     */
    PLACEMENT_OPERATION('C', "Placement Operation"),

    /**
     * Delete Operation
     */
    DELETE_OPERATION('B', "Delete Operation");

    private final char wire;

    private final String description;

    Movement(char wire, String description) {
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
    public static Optional<Movement> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(REGISTRY_OPERATION);
            case 'U' -> Optional.of(OPERATION_AUTHORIZATION);
            case 'C' -> Optional.of(PLACEMENT_OPERATION);
            case 'B' -> Optional.of(DELETE_OPERATION);
            default -> Optional.empty();
        };
    }
}
