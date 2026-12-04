package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Indicates the order type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Limit order type
     */
    LIMIT((short) 1),

    /**
     * Market order type
     */
    MARKET((short) 2),

    /**
     * Market to limit order type
     */
    MARKET_TO_LIMIT((short) 3),

    /**
     * Iceberg order type
     */
    ICEBERG((short) 4),

    /**
     * Stop limit order type
     */
    STOP_LIMIT((short) 5),

    /**
     * Stop loss order type
     */
    STOP_LOSS((short) 6);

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
