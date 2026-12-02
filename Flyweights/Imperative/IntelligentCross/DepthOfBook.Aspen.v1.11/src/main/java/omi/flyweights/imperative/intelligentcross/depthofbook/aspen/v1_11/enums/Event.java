package omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_11.enums;

/**
 * Event Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Event {

    /**
     * Start Of Session
     */
    START_OF_SESSION('O'),

    /**
     * Market Accepting Orders
     */
    MARKET_ACCEPTING_ORDERS('S'),

    /**
     * Market Open For Trading
     */
    MARKET_OPEN_FOR_TRADING('Q'),

    /**
     * Market Trading Ended For Day
     */
    MARKET_TRADING_ENDED_FOR_DAY('E'),

    /**
     * End Of Session
     */
    END_OF_SESSION('C');

    private static final Event[] BY_WIRE = new Event[256];

    static {
        for (Event value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Event(char wire) {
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
    public static Event get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
