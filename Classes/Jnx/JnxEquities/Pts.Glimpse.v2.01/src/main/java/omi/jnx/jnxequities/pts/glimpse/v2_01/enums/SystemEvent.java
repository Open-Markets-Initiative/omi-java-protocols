package omi.jnx.jnxequities.pts.glimpse.v2_01.enums;

import java.util.Optional;

/**
 * Refer to Table 1 below.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemEvent {

    /**
     * Always the first message (except for Timestamp – Seconds Messages) sent on any trading day.
     */
    START_OF_MESSAGES('O', "Always the first message (except for Timestamp \u2013 Seconds Messages) sent on any trading day."),

    /**
     * Always the last message sent on any trading day.
     */
    END_OF_MESSAGES('C', "Always the last message sent on any trading day.");

    private final char wire;

    private final String description;

    SystemEvent(char wire, String description) {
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
    public static Optional<SystemEvent> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(START_OF_MESSAGES);
            case 'C' -> Optional.of(END_OF_MESSAGES);
            default -> Optional.empty();
        };
    }
}
