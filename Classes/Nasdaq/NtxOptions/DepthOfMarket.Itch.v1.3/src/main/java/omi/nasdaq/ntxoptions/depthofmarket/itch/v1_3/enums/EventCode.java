package omi.nasdaq.ntxoptions.depthofmarket.itch.v1_3.enums;

import java.util.Optional;

/**
 * Refer to System Event Codes below
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. Outside of time stamp messages, the start of day message is the first message sent in any trading day.
     */
    START_OF_MESSAGES('O', "Start of Messages. Outside of time stamp messages, the start of day message is the first message sent in any trading day."),

    /**
     * Start of System hours. This message indicates that NASDAQ is open and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S', "Start of System hours. This message indicates that NASDAQ is open and ready to start accepting orders."),

    /**
     * Start of Market hours. This message is intended to indicate that Market Hours orders are available for execution.
     */
    START_OF_OPENING_PROCESS('Q', "Start of Market hours. This message is intended to indicate that Market Hours orders are available for execution."),

    /**
     * End of System hours. It indicates that NASDAQ is now closed and will not accept any new orders today. It is still possible to receive Broken Trade messages and Order Delete messages after the End of Day.
     */
    END_OF_SYSTEM_HOURS('E', "End of System hours. It indicates that NASDAQ is now closed and will not accept any new orders today. It is still possible to receive Broken Trade messages and Order Delete messages after the End of Day."),

    /**
     * End of Messages. This is always the last message sent in any trading day.
     */
    END_OF_MESSAGES('C', "End of Messages. This is always the last message sent in any trading day."),

    /**
     * End of Normal Hours Processing - BX will no longer accept any new orders or changes to existing orders for options that trade during normal trading hours.
     */
    END_OF_NORMAL_HOURS_PROCESSING('N', "End of Normal Hours Processing - BX will no longer accept any new orders or changes to existing orders for options that trade during normal trading hours."),

    /**
     * End of Late Hours Processing - BX will no longer accept any new orders or changes to existing orders for options that trade during extended hours.
     */
    END_OF_LATE_HOURS_PROCESSING('L', "End of Late Hours Processing - BX will no longer accept any new orders or changes to existing orders for options that trade during extended hours.");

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
            case 'E' -> Optional.of(END_OF_SYSTEM_HOURS);
            case 'C' -> Optional.of(END_OF_MESSAGES);
            case 'N' -> Optional.of(END_OF_NORMAL_HOURS_PROCESSING);
            case 'L' -> Optional.of(END_OF_LATE_HOURS_PROCESSING);
            default -> Optional.empty();
        };
    }
}
