package omi.flyweights.nasdaq.mrxoptions.quoting.sqf.v9_0.enums;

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
     * Start of Pre-Trading Quote: quotes will now be added to the book and considered for execution when trading starts on this option only if the option is a part of Pre-Trading (extended trading hours venues).
     */
    START_OF_PRE_TRADING_QUOTE('R'),

    /**
     * Start of Pre-Trading Opening Process (extended trading hours venues).
     */
    START_OF_PRE_TRADING_OPENING_PROCESS('P'),

    /**
     * End of Pre-Trading. The Pre-trading session is closed (extended trading hours venues).
     */
    END_OF_PRE_TRADING('D'),

    /**
     * Start of Quote. Quotes sent to the system will now be added to the book and considered for execution when trading starts on this option.
     */
    START_OF_QUOTE('B'),

    /**
     * Start of Opening Process.
     */
    START_OF_OPENING_PROCESS('Q'),

    /**
     * End of WCO Early closing. No new orders or changes to existing Orders on last trading date of WCO options.
     */
    END_OF_WCO_EARLY_CLOSING('W'),

    /**
     * End of Normal Hours Processing.
     */
    END_OF_NORMAL_HOURS_PROCESSING('N'),

    /**
     * End of Late Hours Processing.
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
