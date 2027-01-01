package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums;

/**
 * marketPhaseFlag
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketPhaseFlag {

    /**
     * Continuous_trading_only__default_
     */
    CONTINUOUS_TRADING_ONLY_DEFAULT((short) 1),

    /**
     * Trading_At_Last__TAL__trading_only
     */
    TRADING_AT_LAST_TAL_TRADING_ONLY((short) 2),

    /**
     * Both
     */
    BOTH((short) 3),

    /**
     * marketPhaseFlag
     */
    NO_VALUE((short) 255);

    private static final MarketPhaseFlag[] BY_WIRE = new MarketPhaseFlag[256];

    static {
        for (MarketPhaseFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketPhaseFlag(short wire) {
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
    public static MarketPhaseFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
