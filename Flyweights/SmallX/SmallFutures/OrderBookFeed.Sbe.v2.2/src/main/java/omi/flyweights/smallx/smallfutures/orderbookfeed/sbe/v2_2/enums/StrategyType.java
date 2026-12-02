package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Type of multi-leg strategy
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StrategyType {

    /**
     * Custom spread/Unrecognized
     */
    CUSTOM((short) 0),

    /**
     * Futures calendar, front minus back month
     */
    FUTURES_CALENDAR((short) 1),

    /**
     * Futures Inter-Commodity Spread, two-legged cross-product futures strategy with up to 5 ratio in legs
     */
    FUTURES_INTER_COMMODITY((short) 2),

    /**
     * Covered Call
     */
    COVERED((short) 3),

    /**
     * OPTION_BUTTERFLY
     */
    OPTION_BUTTERFLY((short) 4),

    /**
     * OPTION_VERTICAL
     */
    OPTION_VERTICAL((short) 5),

    /**
     * OPTION_STRANGLE
     */
    OPTION_STRANGLE((short) 6),

    /**
     * OPTION_STRADDLE
     */
    OPTION_STRADDLE((short) 7),

    /**
     * OPTION_DIAGONAL
     */
    OPTION_DIAGONAL((short) 8),

    /**
     * OPTION_CALENDAR
     */
    OPTION_CALENDAR((short) 9),

    /**
     * OPTION_IRON_CONDOR
     */
    OPTION_IRON_CONDOR((short) 10),

    /**
     * PROTECTIVE_PUT
     */
    PROTECTIVE_PUT((short) 11);

    private static final StrategyType[] BY_WIRE = new StrategyType[256];

    static {
        for (StrategyType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StrategyType(short wire) {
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
    public static StrategyType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
