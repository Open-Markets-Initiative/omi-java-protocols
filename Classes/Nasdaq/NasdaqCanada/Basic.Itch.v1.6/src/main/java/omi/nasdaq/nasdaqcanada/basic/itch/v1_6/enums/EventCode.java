package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

import java.util.Optional;

/**
 * Denotes the Nasdaq Canada market system event code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * First message of the day
     */
    FIRST_MESSAGE_OF_THE_DAY('O', "First message of the day"),

    /**
     * Start of Nasdaq Canada Trading Session
     */
    START_OF_NASDAQ_CANADA_TRADING_SESSION('S', "Start of Nasdaq Canada Trading Session"),

    /**
     * Start of Primary Market Trading Activity Session
     */
    START_OF_PRIMARY_MARKET_TRADING_ACTIVITY_SESSION('Q', "Start of Primary Market Trading Activity Session"),

    /**
     * End of Primary Market Trading Session. Indicates the Pegged orders are no longer available for execution
     */
    END_OF_PRIMARY_MARKET_TRADING_SESSION('M', "End of Primary Market Trading Session. Indicates the Pegged orders are no longer available for execution"),

    /**
     * End of Nasdaq Canada Trading Session
     */
    END_OF_NASDAQ_CANADA_TRADING_SESSION('E', "End of Nasdaq Canada Trading Session"),

    /**
     * End of Messages. Last message of the day
     */
    END_OF_MESSAGES('C', "End of Messages. Last message of the day");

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
            case 'O' -> Optional.of(FIRST_MESSAGE_OF_THE_DAY);
            case 'S' -> Optional.of(START_OF_NASDAQ_CANADA_TRADING_SESSION);
            case 'Q' -> Optional.of(START_OF_PRIMARY_MARKET_TRADING_ACTIVITY_SESSION);
            case 'M' -> Optional.of(END_OF_PRIMARY_MARKET_TRADING_SESSION);
            case 'E' -> Optional.of(END_OF_NASDAQ_CANADA_TRADING_SESSION);
            case 'C' -> Optional.of(END_OF_MESSAGES);
            default -> Optional.empty();
        };
    }
}
