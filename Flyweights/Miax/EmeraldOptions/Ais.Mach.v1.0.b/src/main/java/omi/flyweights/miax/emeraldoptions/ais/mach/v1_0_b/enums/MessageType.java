package omi.flyweights.miax.emeraldoptions.ais.mach.v1_0_b.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This is the message format that will be used to disseminate the "seconds" part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE('1'),

    /**
     * This is the message format that will be used to disseminate all Option series traded on Emerald for the current session.
     */
    SIMPLE_SERIES_UPDATE_MESSAGE('P'),

    /**
     * This is the message format that will be used to disseminate stock option strategies traded on Emerald for the current session.
     */
    COMPLEX_STRATEGY_DEFINITION_UPDATE_MESSAGE('C'),

    /**
     * This message format is used to notify the firms of the state changes of the system. This is a notification that applies to each Underlying group. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE('S'),

    /**
     * This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at Emerald.
     */
    SIMPLE_LIQUIDITY_SEEKING_EVENT_NOTIFICATION_MESSAGE('L'),

    /**
     * This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at Emerald
     */
    COMPLEX_LIQUIDITY_SEEKING_EVENT_NOTIFICATION_MESSAGE('l'),

    /**
     * This message format will be used to notify firms of changes to the trading status of all the options of an underlying.
     */
    UNDERLYING_TRADING_STATUS_NOTIFICATION_MESSAGE('H');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
