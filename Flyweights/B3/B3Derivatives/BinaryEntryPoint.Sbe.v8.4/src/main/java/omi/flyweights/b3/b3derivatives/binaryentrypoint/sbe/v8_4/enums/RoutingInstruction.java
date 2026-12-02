package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * routingInstruction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RoutingInstruction {

    /**
     * RETAIL_LIQUIDITY_TAKER
     */
    RETAIL_LIQUIDITY_TAKER((short) 1),

    /**
     * WAIVED_PRIORITY
     */
    WAIVED_PRIORITY((short) 2),

    /**
     * BROKER_ONLY
     */
    BROKER_ONLY((short) 3),

    /**
     * BROKER_ONLY_REMOVAL
     */
    BROKER_ONLY_REMOVAL((short) 4),

    /**
     * routingInstruction
     */
    NO_VALUE((short) 0);

    private static final RoutingInstruction[] BY_WIRE = new RoutingInstruction[256];

    static {
        for (RoutingInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RoutingInstruction(short wire) {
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
    public static RoutingInstruction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
