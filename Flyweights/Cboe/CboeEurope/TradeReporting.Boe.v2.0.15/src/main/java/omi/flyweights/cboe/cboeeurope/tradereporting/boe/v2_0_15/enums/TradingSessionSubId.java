package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_15.enums;

/**
 * Defines the TradingSessionSubId values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionSubId {

    /**
     * Scheduled Opening Auction
     */
    SCHEDULED_OPENING_AUCTION((short) 2),

    /**
     * Scheduled Closing Auction
     */
    SCHEDULED_CLOSING_AUCTION((short) 4),

    /**
     * Scheduled Intraday Auction
     */
    SCHEDULED_INTRADAY_AUCTION((short) 6),

    /**
     * Unspecified Auction
     */
    UNSPECIFIED_AUCTION((short) 8),

    /**
     * Unscheduled Auction
     */
    UNSCHEDULED_AUCTION((short) 9),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING((short) 3),

    /**
     * Post Trading 10 = Out of Main Session Trading
     */
    POST_TRADING((short) 5),

    /**
     * Out of Main Session Trading
     */
    OUT_OF_MAIN_SESSION_TRADING((short) 10);

    private static final TradingSessionSubId[] BY_WIRE = new TradingSessionSubId[256];

    static {
        for (TradingSessionSubId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionSubId(short wire) {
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
    public static TradingSessionSubId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
