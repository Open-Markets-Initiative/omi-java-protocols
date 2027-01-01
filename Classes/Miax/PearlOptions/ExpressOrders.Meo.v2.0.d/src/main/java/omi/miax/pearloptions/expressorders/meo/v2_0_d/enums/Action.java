package omi.miax.pearloptions.expressorders.meo.v2_0_d.enums;

import java.util.Optional;

/**
 * Action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * Set (add or update) ARM or ARM2 settings
     */
    SET('S', "Set (add or update) ARM or ARM2 settings"),

    /**
     * Delete ARM settings; in the Self-Trade Protection Designation Request, Designate MPID for self-trade protection
     */
    DELETE('D', "Delete ARM settings; in the Self-Trade Protection Designation Request, Designate MPID for self-trade protection"),

    /**
     * Assign/Reassign an MPID to be an MM in a Product
     */
    ASSIGN('A', "Assign/Reassign an MPID to be an MM in a Product"),

    /**
     * Unassign
     */
    UNASSIGN('U', "Unassign");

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
            case 'S' -> Optional.of(SET);
            case 'D' -> Optional.of(DELETE);
            case 'A' -> Optional.of(ASSIGN);
            case 'U' -> Optional.of(UNASSIGN);
            default -> Optional.empty();
        };
    }
}
