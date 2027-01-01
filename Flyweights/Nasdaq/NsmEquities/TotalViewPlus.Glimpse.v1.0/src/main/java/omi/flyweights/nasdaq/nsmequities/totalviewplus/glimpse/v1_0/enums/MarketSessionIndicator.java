package omi.flyweights.nasdaq.nsmequities.totalviewplus.glimpse.v1_0.enums;

/**
 * Indicates the session/market the data originates from
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketSessionIndicator {

    /**
     * Value of the End of Snapshot message, which covers every market center and session
     */
    SNAPSHOT((short) 0),

    /**
     * Nasdaq 9PM-4AM Session
     */
    NASDAQ_9_PM_4AM_SESSION((short) 1),

    /**
     * Nasdaq 4AM-9PM Session
     */
    NASDAQ_4_AM_9PM_SESSION((short) 2),

    /**
     * Nasdaq Texas
     */
    NASDAQ_TEXAS((short) 3),

    /**
     * PSX
     */
    PSX((short) 4),

    /**
     * Reserved for future use
     */
    RESERVED((short) 5);

    private static final MarketSessionIndicator[] BY_WIRE = new MarketSessionIndicator[256];

    static {
        for (MarketSessionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketSessionIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MarketSessionIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
