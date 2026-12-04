package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Status of the given order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderStatus {

    /**
     * New order( for Mass Quotes -&gt;operation accepted)
     */
    NEW((short) 1),

    /**
     * Order cancelled (Not applicable to mass quotes)
     */
    CANCELLED((short) 2),

    /**
     * Order rejected
     */
    REJECTED((short) 3),

    /**
     * Order filled (Not applicable to mass quotes)
     */
    FILLED((short) 4),

    /**
     * Order partially filled (Not applicable to mass quotes)
     */
    PARTIALLY_FILLED((short) 5),

    /**
     * Order expired (Not applicable to mass quotes)
     */
    EXPIRED((short) 6);

    private static final OrderStatus[] BY_WIRE = new OrderStatus[256];

    static {
        for (OrderStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderStatus(short wire) {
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
    public static OrderStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
