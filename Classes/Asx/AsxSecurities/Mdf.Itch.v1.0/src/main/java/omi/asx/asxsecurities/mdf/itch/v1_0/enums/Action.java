package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Currently set to 0. This field will be used in future releases
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Action {

    /**
     * New
     */
    NEW((short) 1, "New"),

    /**
     * Updated (Not used by ASX)
     */
    UPDATED((short) 2, "Updated (Not used by ASX)"),

    /**
     * Canceled
     */
    CANCELED((short) 3, "Canceled");

    private final short wire;

    private final String description;

    Action(short wire, String description) {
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
    public static Optional<Action> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NEW);
            case 2 -> Optional.of(UPDATED);
            case 3 -> Optional.of(CANCELED);
            default -> Optional.empty();
        };
    }
}
