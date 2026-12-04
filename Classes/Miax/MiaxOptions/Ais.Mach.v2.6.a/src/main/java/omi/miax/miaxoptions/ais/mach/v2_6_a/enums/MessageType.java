package omi.miax.miaxoptions.ais.mach.v2_6_a.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This is the message format that will be used to disseminate the "seconds" part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE('1', "This is the message format that will be used to disseminate the \"seconds\" part of the timestamp that is applicable to all messages that are sent in the current second."),

    /**
     * This is the message format that will be used to disseminate all Option series traded on MIAX for the current session.
     */
    SIMPLE_SERIES_UPDATE_MESSAGE('P', "This is the message format that will be used to disseminate all Option series traded on MIAX for the current session."),

    /**
     * This is the message format that will be used to disseminate stock option strategies traded on MIAX for the current session.
     */
    COMPLEX_STRATEGY_DEFINITION_UPDATE_MESSAGE('C', "This is the message format that will be used to disseminate stock option strategies traded on MIAX for the current session."),

    /**
     * This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE('S', "This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems."),

    /**
     * This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX.
     */
    SIMPLE_LIQUIDITY_SEEKING_EVENT_NOTIFICATION_MESSAGE('L', "This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX."),

    /**
     * This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX
     */
    COMPLEX_LIQUIDITY_SEEKING_EVENT_NOTIFICATION_MESSAGE('l', "This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX"),

    /**
     * This message format will be used to notify firms of changes to the trading status of all the options of an underlying.
     */
    UNDERLYING_TRADING_STATUS_NOTIFICATION_MESSAGE('H', "This message format will be used to notify firms of changes to the trading status of all the options of an underlying."),

    /**
     * This message format will be used to notify firms of the current state and Theoretical Settlement Reference Price (TSRP) or Final Settlement Reference Price (FSRP) of each option involved in settlement, on the settlement day, until the Final Settlement Price is determined.
     */
    THEORETICAL_SETTLEMENT_REFERENCE_PRICE_NOTIFICATION_MESSAGE('M', "This message format will be used to notify firms of the current state and Theoretical Settlement Reference Price (TSRP) or Final Settlement Reference Price (FSRP) of each option involved in settlement, on the settlement day, until the Final Settlement Price is determined."),

    /**
     * This message format will be used to notify firms of the Theoretical Settlement Price, on the settlement day, until the Final Settlement Price is determined.
     */
    THEORETICAL_SETTLEMENT_PRICE_NOTIFICATION_MESSAGE('N', "This message format will be used to notify firms of the Theoretical Settlement Price, on the settlement day, until the Final Settlement Price is determined.");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(SYSTEM_TIME_MESSAGE);
            case 'P' -> Optional.of(SIMPLE_SERIES_UPDATE_MESSAGE);
            case 'C' -> Optional.of(COMPLEX_STRATEGY_DEFINITION_UPDATE_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_STATE_MESSAGE);
            case 'L' -> Optional.of(SIMPLE_LIQUIDITY_SEEKING_EVENT_NOTIFICATION_MESSAGE);
            case 'l' -> Optional.of(COMPLEX_LIQUIDITY_SEEKING_EVENT_NOTIFICATION_MESSAGE);
            case 'H' -> Optional.of(UNDERLYING_TRADING_STATUS_NOTIFICATION_MESSAGE);
            case 'M' -> Optional.of(THEORETICAL_SETTLEMENT_REFERENCE_PRICE_NOTIFICATION_MESSAGE);
            case 'N' -> Optional.of(THEORETICAL_SETTLEMENT_PRICE_NOTIFICATION_MESSAGE);
            default -> Optional.empty();
        };
    }
}
