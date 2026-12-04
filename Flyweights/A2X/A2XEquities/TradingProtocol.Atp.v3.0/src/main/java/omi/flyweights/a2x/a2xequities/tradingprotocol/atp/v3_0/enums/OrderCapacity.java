package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v3_0.enums;

/**
 * Order capacity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCapacity {

    /**
     * Unchanged
     */
    UNCHANGED((short) 0),

    /**
     * AOTC (A) (previously Agency)
     */
    AOTC((short) 1),

    /**
     * DEAL (P) (previously Principal)
     */
    DEAL((short) 2),

    /**
     * MTCH (R)
     */
    MTCH((short) 3);

    private static final OrderCapacity[] BY_WIRE = new OrderCapacity[256];

    static {
        for (OrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderCapacity(short wire) {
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
    public static OrderCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
