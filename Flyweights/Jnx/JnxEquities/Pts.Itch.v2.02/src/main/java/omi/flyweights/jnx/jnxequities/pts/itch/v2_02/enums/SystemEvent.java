package omi.flyweights.jnx.jnxequities.pts.itch.v2_02.enums;

/**
 * Refer to Table 1 below.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemEvent {

    /**
     * Always the first message (except for Timestamp – Seconds Messages) sent on any trading day.
     */
    START_OF_MESSAGES('O'),

    /**
     * Market is open and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start of trading session.
     */
    START_OF_MARKET_HOURS('Q'),

    /**
     * End of trading session.
     */
    END_OF_MARKET_HOURS('M'),

    /**
     * Market is closed and will not accept any new orders.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * Always the last message sent on any trading day.
     */
    END_OF_MESSAGES('C');

    private static final SystemEvent[] BY_WIRE = new SystemEvent[256];

    static {
        for (SystemEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SystemEvent(char wire) {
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
    public static SystemEvent get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
