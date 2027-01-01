package omi.eurex.t7.eti.fbe.v14_1.enums;

import java.util.Optional;

/**
 * Defines the MassActionType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionType {

    /**
     * Suspend quotes
     */
    SUSPEND_QUOTES((short) 1, "Suspend quotes"),

    /**
     * Release quotes from suspension
     */
    RELEASE_QUOTES((short) 2, "Release quotes from suspension"),

    /**
     * Suspend and delete Quotes
     */
    SUSPEND_DELETE_QUOTES((short) 3, "Suspend and delete Quotes"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    MassActionType(short wire, String description) {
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
    public static Optional<MassActionType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SUSPEND_QUOTES);
            case 2 -> Optional.of(RELEASE_QUOTES);
            case 3 -> Optional.of(SUSPEND_DELETE_QUOTES);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
