package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.enums;

/**
 * Indicates the session/market the data originates from
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketSessionIndicator {

    /**
     * Nasdaq Global Trading Hours (9:00 PM to 4:00 AM)
     */
    GLOBAL_TRADING_HOURS((short) 1),

    /**
     * Nasdaq Primary Session (4:00 AM to 8:00 PM)
     */
    PRIMARY_SESSION((short) 2);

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
