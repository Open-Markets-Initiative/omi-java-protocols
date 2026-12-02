package omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums;

/**
 * Refer to System Event Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. Always the first message sent in any trading day (after ~4:00am).
     */
    START_OF_MESSAGES('O'),

    /**
     * Start of System Hours. The exchange is ready to start accepting orders (7:00am).
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start of Currency Opening Process. The options system has started its opening auction process for currency options (7:30:00am).
     */
    START_OF_CURRENCY_OPENING_PROCESS('F'),

    /**
     * Start of Opening Process. The exchange has started its opening process (9:30:00am).
     */
    START_OF_OPENING_PROCESS('Q'),

    /**
     * End of Normal Hours Processing. No new orders or changes to existing orders for options that trade during normal hours (4:00:00pm).
     */
    END_OF_NORMAL_HOURS_PROCESSING('N'),

    /**
     * End of Late Hours Processing. No new orders or changes to existing orders for options that trade during extended hours (4:15:00pm).
     */
    END_OF_LATE_HOURS_PROCESSING('L'),

    /**
     * End of System Hours. The system is now closed (~5:30pm).
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * End of Messages. Always the last message sent in any trading day (~5:35pm).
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
