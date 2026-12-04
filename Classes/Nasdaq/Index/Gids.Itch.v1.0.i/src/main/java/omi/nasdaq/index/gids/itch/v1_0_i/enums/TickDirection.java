package omi.nasdaq.index.gids.itch.v1_0_i.enums;

import java.util.Optional;

/**
 * The net change direction for the tick value (since the last tick update).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickDirection {

    /**
     * Positive or zero net change (net gain)
     */
    POSITIVE('+', "Positive or zero net change (net gain)"),

    /**
     * Negative net change (net loss)
     */
    NEGATIVE('-', "Negative net change (net loss)"),

    /**
     * No net change calculated
     */
    NO_NET_CHANGE_CALCULATED(' ', "No net change calculated");

    private final char wire;

    private final String description;

    TickDirection(char wire, String description) {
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
    public static Optional<TickDirection> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(POSITIVE);
            case '-' -> Optional.of(NEGATIVE);
            case ' ' -> Optional.of(NO_NET_CHANGE_CALCULATED);
            default -> Optional.empty();
        };
    }
}
