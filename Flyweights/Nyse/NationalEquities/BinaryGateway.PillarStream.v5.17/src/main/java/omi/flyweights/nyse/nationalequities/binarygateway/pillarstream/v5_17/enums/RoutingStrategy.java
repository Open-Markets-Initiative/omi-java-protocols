package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Routing strategy
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RoutingStrategy {

    /**
     * Midpoint Ping
     */
    MIDPOINT_PING((short) 1),

    /**
     * Retail Price Improvement Seeking
     */
    RETAIL_PRICE_IMPROVEMENT_SEEKING((short) 2),

    /**
     * Retail Midpoint Ping
     */
    RETAIL_MIDPOINT_PING((short) 3);

    private static final RoutingStrategy[] BY_WIRE = new RoutingStrategy[256];

    static {
        for (RoutingStrategy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RoutingStrategy(short wire) {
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
    public static RoutingStrategy get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
