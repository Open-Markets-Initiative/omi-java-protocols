package omi.nasdaq.mrxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * See System Event Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. This is always the first message sent in any trading day.
     */
    START_OF_MESSAGES('O', "Start of Messages. This is always the first message sent in any trading day."),

    /**
     * Start of System Hours. The system is up and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S', "Start of System Hours. The system is up and ready to start accepting orders."),

    /**
     * Start of Pre-Trading Quote: quotes will now be added to the book and considered for execution when trading starts on this option only if the option is a part of Pre-Trading (extended trading hours venues).
     */
    START_OF_PRE_TRADING_QUOTE('R', "Start of Pre-Trading Quote: quotes will now be added to the book and considered for execution when trading starts on this option only if the option is a part of Pre-Trading (extended trading hours venues)."),

    /**
     * Start of Pre-Trading Opening Process (extended trading hours venues).
     */
    START_OF_PRE_TRADING_OPENING_PROCESS('P', "Start of Pre-Trading Opening Process (extended trading hours venues)."),

    /**
     * End of Pre-Trading. The Pre-trading session is closed (extended trading hours venues).
     */
    END_OF_PRE_TRADING('D', "End of Pre-Trading. The Pre-trading session is closed (extended trading hours venues)."),

    /**
     * Start of Quote. Quotes sent to the system will now be added to the book and considered for execution when trading starts on this option.
     */
    START_OF_QUOTE('B', "Start of Quote. Quotes sent to the system will now be added to the book and considered for execution when trading starts on this option."),

    /**
     * Start of Opening Process.
     */
    START_OF_OPENING_PROCESS('Q', "Start of Opening Process."),

    /**
     * End of WCO Early closing. No new orders or changes to existing Orders on last trading date of WCO options.
     */
    END_OF_WCO_EARLY_CLOSING('W', "End of WCO Early closing. No new orders or changes to existing Orders on last trading date of WCO options."),

    /**
     * End of Normal Hours Processing.
     */
    END_OF_NORMAL_HOURS_PROCESSING('N', "End of Normal Hours Processing."),

    /**
     * End of Late Hours Processing.
     */
    END_OF_LATE_HOURS_PROCESSING('L', "End of Late Hours Processing."),

    /**
     * End of System Hours. The system is now closed.
     */
    END_OF_SYSTEM_HOURS('E', "End of System Hours. The system is now closed."),

    /**
     * End of Messages. This is always the last message sent in any trading day.
     */
    END_OF_MESSAGES('C', "End of Messages. This is always the last message sent in any trading day.");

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
            case 'R' -> Optional.of(START_OF_PRE_TRADING_QUOTE);
            case 'P' -> Optional.of(START_OF_PRE_TRADING_OPENING_PROCESS);
            case 'D' -> Optional.of(END_OF_PRE_TRADING);
            case 'B' -> Optional.of(START_OF_QUOTE);
            case 'Q' -> Optional.of(START_OF_OPENING_PROCESS);
            case 'W' -> Optional.of(END_OF_WCO_EARLY_CLOSING);
            case 'N' -> Optional.of(END_OF_NORMAL_HOURS_PROCESSING);
            case 'L' -> Optional.of(END_OF_LATE_HOURS_PROCESSING);
            case 'E' -> Optional.of(END_OF_SYSTEM_HOURS);
            case 'C' -> Optional.of(END_OF_MESSAGES);
            default -> Optional.empty();
        };
    }
}
