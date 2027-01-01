package omi.cboe.bxeequities.binaryorderentry.boe.v2_0_57.enums;

import java.util.Optional;

/**
 * Defines the ExecutorQualifiedRole values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutorQualifiedRole {

    /**
     * None - Only applicable if using a reserved value for ExecutorID
     */
    NONE((short) 0, "None - Only applicable if using a reserved value for ExecutorID"),

    /**
     * Algorithm
     */
    ALGORITHM((short) 22, "Algorithm"),

    /**
     * Natural person
     */
    NATURAL_PERSON((short) 24, "Natural person");

    private final short wire;

    private final String description;

    ExecutorQualifiedRole(short wire, String description) {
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
    public static Optional<ExecutorQualifiedRole> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 22 -> Optional.of(ALGORITHM);
            case 24 -> Optional.of(NATURAL_PERSON);
            default -> Optional.empty();
        };
    }
}
