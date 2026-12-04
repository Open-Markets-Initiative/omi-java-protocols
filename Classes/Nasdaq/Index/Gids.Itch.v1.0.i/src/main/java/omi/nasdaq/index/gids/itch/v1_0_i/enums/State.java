package omi.nasdaq.index.gids.itch.v1_0_i.enums;

import java.util.Optional;

/**
 * Denotes the current Index state associated with the Instrument ID.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum State {

    /**
     * Active
     */
    ACTIVE('A', "Active"),

    /**
     * Held
     */
    HELD('H', "Held"),

    /**
     * Pending
     */
    PENDING('P', "Pending"),

    /**
     * Deleted
     */
    DELETED('D', "Deleted");

    private final char wire;

    private final String description;

    State(char wire, String description) {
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
    public static Optional<State> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACTIVE);
            case 'H' -> Optional.of(HELD);
            case 'P' -> Optional.of(PENDING);
            case 'D' -> Optional.of(DELETED);
            default -> Optional.empty();
        };
    }
}
