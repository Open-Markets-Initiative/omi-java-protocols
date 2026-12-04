package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * System event code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. Outside of time stamp messages, the first message sent in any trading day.
     */
    START_OF_MESSAGES('O', "Start of Messages. Outside of time stamp messages, the first message sent in any trading day."),

    /**
     * End of Messages. Always the last message sent in any trading day.
     */
    END_OF_MESSAGES('C', "End of Messages. Always the last message sent in any trading day."),

    /**
     * Done for day. No More Trades, Trade Reporting Done for Day
     */
    DONE_FOR_DAY('E', "Done for day. No More Trades, Trade Reporting Done for Day");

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
            case 'C' -> Optional.of(END_OF_MESSAGES);
            case 'E' -> Optional.of(DONE_FOR_DAY);
            default -> Optional.empty();
        };
    }
}
