package omi.miax.emeraldoptions.orderfeed.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This is the message format that will be used to disseminate the “seconds” part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE('1', "This is the message format that will be used to disseminate the \u201Cseconds\u201D part of the timestamp that is applicable to all messages that are sent in the current second."),

    /**
     * This is the message format that will be used to disseminate all Option series traded on Emerald for the current session.
     */
    SIMPLE_SERIES_UPDATE_MESSAGE('P', "This is the message format that will be used to disseminate all Option series traded on Emerald for the current session."),

    /**
     * This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE('S', "This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems."),

    /**
     * This message format will be used to notify firms of changes to the trading status of all the options of an underlying.
     */
    UNDERLYING_TRADING_STATUS_NOTIFICATION_MESSAGE('H', "This message format will be used to notify firms of changes to the trading status of all the options of an underlying."),

    /**
     * This is the message format that will be used to disseminate Emerald Options Simple Orders.
     */
    SIMPLE_ORDER_MESSAGE('F', "This is the message format that will be used to disseminate Emerald Options Simple Orders."),

    /**
     * This is the message format that will be used to disseminate stock option strategies traded on Emerald for the current session. The Strategy ID sent in this message is utilized by the Administrative Information Subscriber (AIS) Feed for Complex Liquidity Seeking Events, the Emerald - MIAX Order Feed (MOR) for Complex Order dissemination, the Complex Top of Market Feed (cToM) for Complex Trade and Top of Market dissemination and the Emerald -MIAX Express Interface (MEI) for Complex eQuotes.
     */
    COMPLEX_STRATEGY_DEFINITION_UPDATE_MESSAGE('C', "This is the message format that will be used to disseminate stock option strategies traded on Emerald for the current session. The Strategy ID sent in this message is utilized by the Administrative Information Subscriber (AIS) Feed for Complex Liquidity Seeking Events, the Emerald - MIAX Order Feed (MOR) for Complex Order dissemination, the Complex Top of Market Feed (cToM) for Complex Trade and Top of Market dissemination and the Emerald -MIAX Express Interface (MEI) for Complex eQuotes."),

    /**
     * This is the message format that will be used to disseminate Emerald Options Complex Orders.
     */
    COMPLEX_ORDER_MESSAGE('R', "This is the message format that will be used to disseminate Emerald Options Complex Orders."),

    /**
     * This is the message format that will be used to disseminate Order Close for Emerald Options Simple and Complex Orders.
     */
    ORDER_CLOSE_MESSAGE('x', "This is the message format that will be used to disseminate Order Close for Emerald Options Simple and Complex Orders.");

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
            case 'S' -> Optional.of(SYSTEM_STATE_MESSAGE);
            case 'H' -> Optional.of(UNDERLYING_TRADING_STATUS_NOTIFICATION_MESSAGE);
            case 'F' -> Optional.of(SIMPLE_ORDER_MESSAGE);
            case 'C' -> Optional.of(COMPLEX_STRATEGY_DEFINITION_UPDATE_MESSAGE);
            case 'R' -> Optional.of(COMPLEX_ORDER_MESSAGE);
            case 'x' -> Optional.of(ORDER_CLOSE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
