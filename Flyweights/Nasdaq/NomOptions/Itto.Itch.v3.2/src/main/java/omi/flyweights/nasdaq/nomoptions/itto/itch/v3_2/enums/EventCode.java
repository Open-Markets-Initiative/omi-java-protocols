package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.enums;

/**
 * Refer to System Event Codes below
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. This is always the first message sent in any trading day, typically after ~2:00am.
     */
    START_OF_MESSAGES('O'),

    /**
     * Start of System Hours. Indicates that Nasdaq is open and ready to start accepting orders, typically 7:00am.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start of Opening Process. Indicates that Nasdaq has started its opening auction process, typically 9:30:00am.
     */
    START_OF_OPENING_PROCESS('Q'),

    /**
     * End of Normal Hours Processing. Indicates that Nasdaq will no longer accept any new orders or changes to existing orders for options that trade during normal trading hours, typically 4:00:00pm.
     */
    END_OF_NORMAL_HOURS_PROCESSING('N'),

    /**
     * End of Late Hours Processing. Indicates that Nasdaq will no longer accept any new orders or changes to existing orders for options that trade during extended hours, typically 4:15:00pm.
     */
    END_OF_LATE_HOURS_PROCESSING('L'),

    /**
     * End of System Hours. Indicates that the Nasdaq options system is now closed, typically ~5:15pm.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * End of Messages. This is always the last message sent in any trading day, typically ~5:20pm.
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
