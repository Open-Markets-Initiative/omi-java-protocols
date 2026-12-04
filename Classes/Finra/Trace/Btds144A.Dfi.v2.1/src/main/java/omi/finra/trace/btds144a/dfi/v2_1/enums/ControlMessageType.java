package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Control message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ControlMessageType {

    /**
     * Signifies the beginning of each operational cycle
     */
    START_OF_DAY_MESSAGE('I', "Signifies the beginning of each operational cycle"),

    /**
     * Signifies the end of each operational cycle
     */
    END_OF_DAY_MESSAGE('J', "Signifies the end of each operational cycle"),

    /**
     * Signifies the opening of the market session
     */
    MARKET_SESSION_OPEN_MESSAGE('O', "Signifies the opening of the market session"),

    /**
     * Signifies the closing of the market session
     */
    MARKET_SESSION_CLOSE_MESSAGE('C', "Signifies the closing of the market session"),

    /**
     * Signifies the end of the trade reporting session
     */
    END_OF_TRADE_REPORTING_MESSAGE('X', "Signifies the end of the trade reporting session"),

    /**
     * Signifies that no further transmissions will be sent for the day
     */
    END_OF_TRANSMISSIONS_MESSAGE('Z', "Signifies that no further transmissions will be sent for the day");

    private final char wire;

    private final String description;

    ControlMessageType(char wire, String description) {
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
    public static Optional<ControlMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(START_OF_DAY_MESSAGE);
            case 'J' -> Optional.of(END_OF_DAY_MESSAGE);
            case 'O' -> Optional.of(MARKET_SESSION_OPEN_MESSAGE);
            case 'C' -> Optional.of(MARKET_SESSION_CLOSE_MESSAGE);
            case 'X' -> Optional.of(END_OF_TRADE_REPORTING_MESSAGE);
            case 'Z' -> Optional.of(END_OF_TRANSMISSIONS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
