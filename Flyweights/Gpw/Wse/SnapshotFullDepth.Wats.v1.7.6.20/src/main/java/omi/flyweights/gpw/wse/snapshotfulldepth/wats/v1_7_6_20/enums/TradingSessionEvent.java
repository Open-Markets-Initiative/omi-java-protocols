package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Identifies an event related to the trading status of a trading session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionEvent {

    /**
     * Not applicable
     */
    NA((short) 1),

    /**
     * Start of technical session
     */
    START_OF_TECHNICAL_SESSION((short) 2),

    /**
     * End of technical session
     */
    END_OF_TECHNICAL_SESSION((short) 3),

    /**
     * Initial reference data start
     */
    INITIAL_REFERENCE_DATA_START((short) 4),

    /**
     * Initial reference data end
     */
    INITIAL_REFERENCE_DATA_END((short) 5),

    /**
     * Previous day restate start
     */
    PREVIOUS_DAY_RESTATE_START((short) 6),

    /**
     * Previous day restate end
     */
    PREVIOUS_DAY_RESTATE_END((short) 7),

    /**
     * Next session reference data start
     */
    NEXT_SESSION_REFERENCE_DATA_START((short) 8),

    /**
     * Next session reference data end
     */
    NEXT_SESSION_REFERENCE_DATA_END((short) 9),

    /**
     * Start of trading session MIC
     */
    START_OF_TRADING_SESSION_MIC((short) 12),

    /**
     * End of trading session MIC
     */
    END_OF_TRADING_SESSION_MIC((short) 13);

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
