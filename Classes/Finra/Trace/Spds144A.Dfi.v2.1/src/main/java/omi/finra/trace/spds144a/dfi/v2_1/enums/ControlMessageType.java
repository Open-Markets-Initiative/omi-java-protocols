package omi.finra.trace.spds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Control message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ControlMessageType {

    /**
     * Signifies the beginning of Finra's daily operational cycle
     */
    START_OF_DAY_MESSAGE('I', "Signifies the beginning of Finra's daily operational cycle"),

    /**
     * Signals the end of activity for the operational cycle
     */
    END_OF_DAY_MESSAGE('J', "Signals the end of activity for the operational cycle"),

    /**
     * Signifies the opening of the market for the session indicated in the message header
     */
    MARKET_SESSION_OPEN_MESSAGE('O', "Signifies the opening of the market for the session indicated in the message header"),

    /**
     * Signals the closing of the market for the session indicated in the message header
     */
    MARKET_SESSION_CLOSE_MESSAGE('C', "Signals the closing of the market for the session indicated in the message header"),

    /**
     * Signals that no further trade reports or corrections will be sent for that market session
     */
    END_OF_TRADE_REPORTING_MESSAGE('X', "Signals that no further trade reports or corrections will be sent for that market session"),

    /**
     * Signals that there will be no further transmissions of data
     */
    END_OF_TRANSMISSIONS_MESSAGE('Z', "Signals that there will be no further transmissions of data");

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
