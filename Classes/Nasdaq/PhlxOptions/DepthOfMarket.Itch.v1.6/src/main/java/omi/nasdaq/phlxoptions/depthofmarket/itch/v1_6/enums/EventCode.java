package omi.nasdaq.phlxoptions.depthofmarket.itch.v1_6.enums;

import java.util.Optional;

/**
 * System Event Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * After ~4:00am
     */
    START_OF_MESSAGES('O', "After ~4:00am"),

    /**
     * 7:00am
     */
    START_OF_SYSTEM_HOURS('S', "7:00am"),

    /**
     * 9:30:00am
     */
    START_OF_OPENING_PROCESS('Q', "9:30:00am"),

    /**
     * 4:00:00pm
     */
    END_OF_NORMAL_HOURS_PROCESSING('N', "4:00:00pm"),

    /**
     * 4:15:00pm
     */
    END_OF_LATE_HOURS_PROCESSING('L', "4:15:00pm"),

    /**
     * ~5:15pm
     */
    END_OF_SYSTEM_HOURS('E', "~5:15pm"),

    /**
     * ~5:20pm
     */
    END_OF_MESSAGES('C', "~5:20pm"),

    /**
     * 12:00 Noon
     */
    END_OF_WCO_EARLY_CLOSING('W', "12:00 Noon");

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
            case 'S' -> Optional.of(START_OF_SYSTEM_HOURS);
            case 'Q' -> Optional.of(START_OF_OPENING_PROCESS);
            case 'N' -> Optional.of(END_OF_NORMAL_HOURS_PROCESSING);
            case 'L' -> Optional.of(END_OF_LATE_HOURS_PROCESSING);
            case 'E' -> Optional.of(END_OF_SYSTEM_HOURS);
            case 'C' -> Optional.of(END_OF_MESSAGES);
            case 'W' -> Optional.of(END_OF_WCO_EARLY_CLOSING);
            default -> Optional.empty();
        };
    }
}
