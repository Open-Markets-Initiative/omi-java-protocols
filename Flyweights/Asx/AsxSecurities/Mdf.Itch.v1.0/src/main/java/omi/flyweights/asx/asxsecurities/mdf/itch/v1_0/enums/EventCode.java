package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * System event code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. Outside of time stamp messages, the first message sent in any trading day.
     */
    START_OF_MESSAGES('O'),

    /**
     * End of Messages. Always the last message sent in any trading day.
     */
    END_OF_MESSAGES('C'),

    /**
     * Done for day. No More Trades, Trade Reporting Done for Day
     */
    DONE_FOR_DAY('E');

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
