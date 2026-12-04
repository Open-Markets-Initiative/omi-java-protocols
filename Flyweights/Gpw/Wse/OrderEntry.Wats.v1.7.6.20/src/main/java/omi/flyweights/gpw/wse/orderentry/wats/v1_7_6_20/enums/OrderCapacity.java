package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Designates the capacity of the firm placing the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCapacity {

    /**
     * Agency (mapped to AOTC)
     */
    AGENCY((short) 1),

    /**
     * Principal (mapped to DEAL)
     */
    PRINCIPAL((short) 2),

    /**
     * Riskless Principal (mapped to MTCH)
     */
    RISKLESS_PRINCIPAL((short) 3);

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
