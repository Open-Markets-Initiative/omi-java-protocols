package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Routing Instruction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderPlacement {

    /**
     * 0x01: SpainAtMid Direct
     */
    SPAIN_AT_MID_DIRECT((short) 1),

    /**
     * 0x02: SpainAtMid Sweep
     */
    SPAIN_AT_MID_SWEEP((short) 2),

    /**
     * 0xFF: Limit, Market, Market to limit and Hidden orders (no RoutingInstruction)
     */
    NO_ROUTING_INSTRUCTION((short) 255);

    private static final OrderPlacement[] BY_WIRE = new OrderPlacement[256];

    static {
        for (OrderPlacement value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderPlacement(short wire) {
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
    public static OrderPlacement get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
