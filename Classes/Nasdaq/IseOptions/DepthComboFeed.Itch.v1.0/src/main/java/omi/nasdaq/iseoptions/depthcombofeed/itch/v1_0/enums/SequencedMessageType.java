package omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.enums;

import java.util.Optional;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S', "The system event message type is used to signal a market or data feed handler event."),

    /**
     * Whenever a complex order is added in the system for an underlying, the order is normalized and results in either the creation of a new complex strategy or is added to an existing strategy. A Complex Strategy Message containing the strategy definition will be sent.
     */
    COMPLEX_STRATEGY_DIRECTORY_MESSAGE('R', "Whenever a complex order is added in the system for an underlying, the order is normalized and results in either the creation of a new complex strategy or is added to an existing strategy. A Complex Strategy Message containing the strategy definition will be sent."),

    /**
     * ISE uses this administrative message to indicate the current trading status of a strategy within the ISE Options Market. Messages will be sent when the strategy is halted or is released for trading.
     */
    STRATEGY_TRADING_ACTION_MESSAGE('H', "ISE uses this administrative message to indicate the current trading status of a strategy within the ISE Options Market. Messages will be sent when the strategy is halted or is released for trading."),

    /**
     * The options system uses this administrative message to indicate when a strategy has completed the opening process and is now available for auto execution or when the option has closed and is no longer available for auto execution.
     */
    STRATEGY_OPEN_CLOSED_MESSAGE('O', "The options system uses this administrative message to indicate when a strategy has completed the opening process and is now available for auto execution or when the option has closed and is no longer available for auto execution."),

    /**
     * This message is used to send information regarding any of the top five price levels of an option’s order book. The message may contain multiple repeating items, each of which updates one side of one price level. All repeating items within the message relate to the same option.
     */
    STRATEGY_DEPTH_INCREMENTAL_MESSAGE('K', "This message is used to send information regarding any of the top five price levels of an option\u2019s order book. The message may contain multiple repeating items, each of which updates one side of one price level. All repeating items within the message relate to the same option."),

    /**
     * The ticker message is used to send real time trade information.
     */
    COMPLEX_STRATEGY_TICKER_MESSAGE('t', "The ticker message is used to send real time trade information.");

    private final char wire;

    private final String description;

    SequencedMessageType(char wire, String description) {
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
    public static Optional<SequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'R' -> Optional.of(COMPLEX_STRATEGY_DIRECTORY_MESSAGE);
            case 'H' -> Optional.of(STRATEGY_TRADING_ACTION_MESSAGE);
            case 'O' -> Optional.of(STRATEGY_OPEN_CLOSED_MESSAGE);
            case 'K' -> Optional.of(STRATEGY_DEPTH_INCREMENTAL_MESSAGE);
            case 't' -> Optional.of(COMPLEX_STRATEGY_TICKER_MESSAGE);
            default -> Optional.empty();
        };
    }
}
