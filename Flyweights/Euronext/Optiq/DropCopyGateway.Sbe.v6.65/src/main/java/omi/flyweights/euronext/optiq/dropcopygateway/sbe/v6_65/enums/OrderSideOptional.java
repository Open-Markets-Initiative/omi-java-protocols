package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums;

/**
 * orderSide
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderSideOptional {

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2),

    /**
     * Cross
     */
    CROSS((short) 3),

    /**
     * orderSide
     */
    NO_VALUE((short) 255);

    private static final OrderSideOptional[] BY_WIRE = new OrderSideOptional[256];

    static {
        for (OrderSideOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderSideOptional(short wire) {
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
    public static OrderSideOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
