package omi.flyweights.nasdaq.nsmequities.totalviewplus.itch.v1_0.enums;

/**
 * Indicates the session/market the data originates from
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketSessionIndicator {

    /**
     * Nasdaq Extended Session (9:00 PM to 4:00 AM ET)
     */
    NASDAQ_EXTENDED_SESSION((short) 1),

    /**
     * Nasdaq Core Session (4:00 AM to 8:00 PM ET)
     */
    NASDAQ_CORE_SESSION((short) 2),

    /**
     * Nasdaq Texas (7:00 AM to 7:00 PM ET)
     */
    NASDAQ_TEXAS((short) 3),

    /**
     * Nasdaq PSX (8:00 AM to 5:00 PM ET)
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
