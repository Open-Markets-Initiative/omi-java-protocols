package omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

import java.util.Optional;

/**
 * Action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * Set (add or update) ARM settings / Set (add or update) ARM2 settings / Set (added or updated) ARM settings
     */
    SET_ADD_OR_UPDATE_ARM_SETTINGS('S', "Set (add or update) ARM settings / Set (add or update) ARM2 settings / Set (added or updated) ARM settings"),

    /**
     * Delete ARM settings / Deleted ARM settings
     */
    DELETE_ARM_SETTINGS('D', "Delete ARM settings / Deleted ARM settings");

    private final char wire;

    private final String description;

    Action(char wire, String description) {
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
    public static Optional<Action> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(SET_ADD_OR_UPDATE_ARM_SETTINGS);
            case 'D' -> Optional.of(DELETE_ARM_SETTINGS);
            default -> Optional.empty();
        };
    }
}
