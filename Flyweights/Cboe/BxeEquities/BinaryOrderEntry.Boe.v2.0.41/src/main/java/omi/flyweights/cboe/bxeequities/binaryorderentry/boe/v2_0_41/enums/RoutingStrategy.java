package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_41.enums;

/**
 * 3rd character: the routing strategy
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingStrategy {

    /**
     * Use default strategy (default)
     */
    USE_DEFAULT_STRATEGY('N'),

    /**
     * Parallel-D
     */
    PARALLEL_D('D'),

    /**
     * Parallel-2D
     */
    PARALLEL_2D('2');

    private static final RoutingStrategy[] BY_WIRE = new RoutingStrategy[256];

    static {
        for (RoutingStrategy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoutingStrategy(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RoutingStrategy get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
