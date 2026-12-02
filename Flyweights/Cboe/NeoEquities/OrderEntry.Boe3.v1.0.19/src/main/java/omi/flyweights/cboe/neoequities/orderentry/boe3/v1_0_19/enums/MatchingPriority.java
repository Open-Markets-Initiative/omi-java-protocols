package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * The type of priority used to match an order in a trade
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MatchingPriority {

    /**
     * None
     */
    NONE((short) 0),

    /**
     * Broker Preferencing
     */
    BROKER_PREFERENCING((short) 1),

    /**
     * Market Maker Preferential Trading
     */
    MARKET_MAKER_PREFERENTIAL_TRADING((short) 100);

    private static final MatchingPriority[] BY_WIRE = new MatchingPriority[256];

    static {
        for (MatchingPriority value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MatchingPriority(short wire) {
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
    public static MatchingPriority get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
