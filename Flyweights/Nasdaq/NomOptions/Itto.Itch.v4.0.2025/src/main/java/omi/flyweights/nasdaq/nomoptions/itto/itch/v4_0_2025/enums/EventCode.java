package omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.enums;

/**
 * Refer to System Event Codes below
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. This is always the first message sent in any trading day.
     */
    START_OF_MESSAGES('O'),

    /**
     * Start of System Hours. This message indicates that NASDAQ is open and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start of Opening Process. This message is intended to indicate that NASDAQ has started its opening auction process.
     */
    START_OF_OPENING_PROCESS('Q'),

    /**
     * End of Normal Hours Processing - This message is intended to indicate that NASDAQ will no longer accept any new orders or changes to existing orders for options that trade during normal trading hours.
     */
    END_OF_NORMAL_HOURS_PROCESSING('N'),

    /**
     * End of Late Hours Processing - This message is intended to indicate that NASDAQ will no longer accept any new orders or changes to existing orders for options that trade during extended hours.
     */
    END_OF_LATE_HOURS_PROCESSING('L'),

    /**
     * End of System Hours. This message indicates that NASDAQ options system is now closed.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * End of Messages. This is always the last message sent in any trading day.
     */
    END_OF_MESSAGES('C');

    private static final EventCode[] BY_WIRE = new EventCode[256];

    static {
        for (EventCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventCode(char wire) {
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
    public static EventCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
