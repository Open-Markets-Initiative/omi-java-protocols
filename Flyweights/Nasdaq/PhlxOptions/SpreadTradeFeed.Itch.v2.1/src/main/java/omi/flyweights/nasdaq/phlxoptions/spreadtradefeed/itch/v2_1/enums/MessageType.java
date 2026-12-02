package omi.flyweights.nasdaq.phlxoptions.spreadtradefeed.itch.v2_1.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * A Complex Order Strategy Message containing the strategy definition will be sent whenever a complex order is added in the system for an underlying.
     */
    COMPLEX_STRATEGY_DIRECTORY_MESSAGE('s'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an index or equity option within the options market.
     */
    STRATEGY_TRADING_ACTION_MESSAGE('H'),

    /**
     * The Complex Strategy Trade Report message is used to publish real-time trade information for complex strategies.
     */
    COMPLEX_STRATEGY_TRADE_REPORT('R');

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
