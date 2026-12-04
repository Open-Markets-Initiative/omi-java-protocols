package omi.cme.globex.streamlined.sbe.v5_9.enums;

import java.util.Optional;

/**
 * Code to represent the type of event.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EventTypeIndices {

    /**
     * Activation
     */
    ACTIVATION((short) 5, "Activation"),

    /**
     * Deletion
     */
    DELETION((short) 6, "Deletion"),

    /**
     * Modification
     */
    MODIFICATION((short) 120, "Modification");

    private final short wire;

    private final String description;

    EventTypeIndices(short wire, String description) {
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
    public static Optional<EventTypeIndices> fromWire(short wire) {
        return switch (wire) {
            case 5 -> Optional.of(ACTIVATION);
            case 6 -> Optional.of(DELETION);
            case 120 -> Optional.of(MODIFICATION);
            default -> Optional.empty();
        };
    }
}
