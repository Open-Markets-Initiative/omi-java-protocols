package omi.flyweights.nasdaq.mrxoptions.otto.ouch.v3_0_0.enums;

/**
 * See System Event Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. This is always the first message sent in any trading day.
     */
    START_OF_MESSAGES('O'),

    /**
     * Start of System Hours. The system is up and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start of Pre-Trading Opening Process. The venues where Pre-trading is supported will begin the Opening Process in the specific Underlyings (extended trading hours edition).
     */
    START_OF_PRE_TRADING_OPENING_PROCESS('P'),

    /**
     * End of Pre-Trading. Pre-Trading is closed (extended trading hours edition).
     */
    END_OF_PRE_TRADING('D'),

    /**
     * Start of Opening Process. The system has started its opening process.
     */
    START_OF_OPENING_PROCESS('Q'),

    /**
     * End of WCO Early closing. No new orders or changes to existing orders on last trading date of WCO options.
     */
    END_OF_WCO_EARLY_CLOSING('W'),

    /**
     * End of Normal Hours Processing. No new executions for options that trade during normal hours.
     */
    END_OF_NORMAL_HOURS_PROCESSING('N'),

    /**
     * End of Late Hours Processing. No new executions for options that trade during extended hours.
     */
    END_OF_LATE_HOURS_PROCESSING('L'),

    /**
     * End of System Hours. The system is now closed.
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
