package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums;

/**
 * Whether the order is All or None, Minimum Quantity, or unspecified.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Unspecified
     */
    UNSPECIFIED((short) 0),

    /**
     * All Or None
     */
    ALL_OR_NONE((short) 1),

    /**
     * Minimum Quantity
     */
    MINIMUM_QUANTITY((short) 2);

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderType(short wire) {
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
    public static OrderType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
