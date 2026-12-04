package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * The status of the order.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrderStatus {

    /**
     * New
     */
    NEW((byte) 0),

    /**
     * Partially Filled
     */
    PARTIALLY_FILLED((byte) 1),

    /**
     * Filled
     */
    FILLED((byte) 2),

    /**
     * Cancelled
     */
    CANCELLED((byte) 4),

    /**
     * Expired
     */
    EXPIRED((byte) 6),

    /**
     * Rejected
     */
    REJECTED((byte) 8),

    /**
     * Pending Cancel
     */
    PENDING_CANCEL((byte) 13);

    private static final OrderStatus[] BY_WIRE = new OrderStatus[256];

    static {
        for (OrderStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OrderStatus(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrderStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
