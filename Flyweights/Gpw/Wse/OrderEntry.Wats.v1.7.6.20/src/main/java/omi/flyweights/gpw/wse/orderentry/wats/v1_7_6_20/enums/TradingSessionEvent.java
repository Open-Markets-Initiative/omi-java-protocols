package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Identifies an event related to the trading status of a trading session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionEvent {

    /**
     * Previous day restate start
     */
    PREVIOUS_DAY_RESTATE_START((short) 1),

    /**
     * Previous day restate end
     */
    PREVIOUS_DAY_RESTATE_END((short) 2),

    /**
     * Start of trading session MIC
     */
    START_OF_TRADING_SESSION_MIC((short) 3),

    /**
     * End of trading session MIC
     */
    END_OF_TRADING_SESSION_MIC((short) 4);

    private static final TradingSessionEvent[] BY_WIRE = new TradingSessionEvent[256];

    static {
        for (TradingSessionEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionEvent(short wire) {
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
    public static TradingSessionEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
