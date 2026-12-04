package omi.flyweights.nasdaq.iseoptions.tradecombofeed.itch.v1_0_1.enums;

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
     * Start of System Hours. This message indicates that the options system is open and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start of Opening Process. This message is intended to indicate that the options system has started its opening auction process.
     */
    START_OF_OPENING_PROCESS('Q'),

    /**
     * Start of Normal Hours Closing Process. This message is intended to indicate that the options system will no longer generate new executions for options that trade during normal hours.
     */
    START_OF_NORMAL_HOURS_CLOSING_PROCESS('N'),

    /**
     * Start of Late Hours Closing Process. This message is intended to indicate that the options system will no longer generate new executions for options that trade during extended hours.
     */
    START_OF_LATE_HOURS_CLOSING_PROCESS('L'),

    /**
     * End of System Hours. This message indicates that the options system is now closed.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * End of Messages. This is always the last message sent in any trading day.
     */
    END_OF_MESSAGES('C'),

    /**
     * End of WCO Early closing. This message is intended to indicate that the exchange will no longer accept any new orders or changes to existing Orders on last trading date of WCO options.
     */
    END_OF_WCO_EARLY_CLOSING('W');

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
