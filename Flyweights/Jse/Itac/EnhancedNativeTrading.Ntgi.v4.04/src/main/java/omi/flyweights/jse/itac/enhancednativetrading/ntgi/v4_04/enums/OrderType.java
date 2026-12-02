package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums;

/**
 * Type of the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Market Order
     */
    MARKET_ORDER((short) 1),

    /**
     * Limit Order
     */
    LIMIT_ORDER((short) 2),

    /**
     * Stop Order
     */
    STOP_ORDER((short) 3),

    /**
     * Stop Limit Order
     */
    STOP_LIMIT_ORDER((short) 4),

    /**
     * Market To Limit Order
     */
    MARKET_TO_LIMIT_ORDER((short) 5),

    /**
     * Market If Touched
     */
    MARKET_IF_TOUCHED((short) 6);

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
