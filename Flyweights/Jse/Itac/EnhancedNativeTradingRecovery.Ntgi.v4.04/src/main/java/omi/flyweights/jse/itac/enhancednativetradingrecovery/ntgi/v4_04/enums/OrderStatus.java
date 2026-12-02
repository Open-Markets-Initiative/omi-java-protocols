package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Status of the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderStatus {

    /**
     * New
     */
    NEW((short) 0),

    /**
     * Partially Filled
     */
    PARTIALLY_FILLED((short) 1),

    /**
     * Filled
     */
    FILLED((short) 2),

    /**
     * Cancelled
     */
    CANCELLED((short) 4),

    /**
     * Expired
     */
    EXPIRED((short) 6),

    /**
     * Rejected
     */
    REJECTED((short) 8),

    /**
     * Suspended
     */
    SUSPENDED((short) 9);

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
