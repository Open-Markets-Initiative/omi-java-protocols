package omi.nasdaq.index.gids.itch.v1_0_i.enums;

import java.util.Optional;

/**
 * Denotes the GIDS system event code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Outside of time stamp messages, the first message sent in any trading day.
     */
    START_OF_MESSAGES('O', "Outside of time stamp messages, the first message sent in any trading day."),

    /**
     * The beginning of the operational cycle for processing.
     */
    START_OF_DAY('S', "The beginning of the operational cycle for processing."),

    /**
     * The end of active message dissemination for the operational cycle.
     */
    END_OF_DAY('E', "The end of active message dissemination for the operational cycle."),

    /**
     * Always the last message sent in any trading day
     */
    END_OF_MESSAGES('C', "Always the last message sent in any trading day"),

    /**
     * Start of the stated GIDS Index Schedule identified in the next field.
     */
    SESSION_OPEN('Q', "Start of the stated GIDS Index Schedule identified in the next field."),

    /**
     * End of the stated GIDS Index Schedule identified in the next field.
     */
    SESSION_CLOSE('M', "End of the stated GIDS Index Schedule identified in the next field.");

    private final char wire;

    private final String description;

    EventCode(char wire, String description) {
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
    public static Optional<EventCode> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(START_OF_MESSAGES);
            case 'S' -> Optional.of(START_OF_DAY);
            case 'E' -> Optional.of(END_OF_DAY);
            case 'C' -> Optional.of(END_OF_MESSAGES);
            case 'Q' -> Optional.of(SESSION_OPEN);
            case 'M' -> Optional.of(SESSION_CLOSE);
            default -> Optional.empty();
        };
    }
}
