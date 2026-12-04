package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Q: Quantity Update S: Shelved U: Un-shelved
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * Quantity Update
     */
    QUANTITY_UPDATE('Q', "Quantity Update"),

    /**
     * Shelved
     */
    SHELVED('S', "Shelved"),

    /**
     * Unshelved
     */
    UNSHELVED('U', "Unshelved");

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
            case 'Q' -> Optional.of(QUANTITY_UPDATE);
            case 'S' -> Optional.of(SHELVED);
            case 'U' -> Optional.of(UNSHELVED);
            default -> Optional.empty();
        };
    }
}
