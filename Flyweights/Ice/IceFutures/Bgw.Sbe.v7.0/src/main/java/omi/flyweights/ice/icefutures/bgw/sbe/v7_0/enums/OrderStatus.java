package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * orderStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderStatus {

    /**
     * New
     */
    NEW((short) 0),

    /**
     * PartialFill
     */
    PARTIAL_FILL((short) 1),

    /**
     * Fill
     */
    FILL((short) 2),

    /**
     * Canceled
     */
    CANCELED((short) 4),

    /**
     * Replace
     */
    REPLACE((short) 5),

    /**
     * Rejected
     */
    REJECTED((short) 8),

    /**
     * orderStatus
     */
    NO_VALUE((short) 255);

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
