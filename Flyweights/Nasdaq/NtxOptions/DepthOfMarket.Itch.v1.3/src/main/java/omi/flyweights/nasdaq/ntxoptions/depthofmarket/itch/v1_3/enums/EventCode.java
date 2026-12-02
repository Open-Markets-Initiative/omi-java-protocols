package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.enums;

/**
 * Refer to System Event Codes below
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. Outside of time stamp messages, the start of day message is the first message sent in any trading day.
     */
    START_OF_MESSAGES('O'),

    /**
     * Start of System hours. This message indicates that NASDAQ is open and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start of Market hours. This message is intended to indicate that Market Hours orders are available for execution.
     */
    START_OF_OPENING_PROCESS('Q'),

    /**
     * End of System hours. It indicates that NASDAQ is now closed and will not accept any new orders today. It is still possible to receive Broken Trade messages and Order Delete messages after the End of Day.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * End of Messages. This is always the last message sent in any trading day.
     */
    END_OF_MESSAGES('C'),

    /**
     * End of Normal Hours Processing - BX will no longer accept any new orders or changes to existing orders for options that trade during normal trading hours.
     */
    END_OF_NORMAL_HOURS_PROCESSING('N'),

    /**
     * End of Late Hours Processing - BX will no longer accept any new orders or changes to existing orders for options that trade during extended hours.
     */
    END_OF_LATE_HOURS_PROCESSING('L');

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
