package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.enums;

/**
 * Current market state.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketState {

    /**
     * Pre Opening
     */
    PRE_OPENING((short) 1),

    /**
     * Early Trading Session (Future Implementation)
     */
    EARLY_TRADING_SESSION((short) 2),

    /**
     * Regular Trading Session
     */
    REGULAR_TRADING_SESSION((short) 3),

    /**
     * After-Hours Trading Session (Future Implementation)
     */
    AFTER_HOURS_TRADING_SESSION((short) 4);

    private static final MarketState[] BY_WIRE = new MarketState[256];

    static {
        for (MarketState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketState(short wire) {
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
    public static MarketState get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
