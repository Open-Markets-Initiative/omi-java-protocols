package omi.eurex.t7.eti.fbe.v11_0.enums;

import java.util.Optional;

/**
 * Defines the OwnershipIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OwnershipIndicator {

    /**
     * Do not change ownership
     */
    NO_CHANGE_OF_OWNERSHIP((short) 0, "Do not change ownership"),

    /**
     * Change ownership to executing party (User ID)
     */
    CHANGE_TO_EXECUTING_TRADER((short) 1, "Change ownership to executing party (User ID)"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    OwnershipIndicator(short wire, String description) {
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
    public static Optional<OwnershipIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_CHANGE_OF_OWNERSHIP);
            case 1 -> Optional.of(CHANGE_TO_EXECUTING_TRADER);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
