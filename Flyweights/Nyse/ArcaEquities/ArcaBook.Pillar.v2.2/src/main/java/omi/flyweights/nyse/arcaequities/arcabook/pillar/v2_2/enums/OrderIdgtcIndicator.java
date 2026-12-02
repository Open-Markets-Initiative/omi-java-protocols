package omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.enums;

/**
 * This field specifies if Trade Order ID is a GTC order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderIdgtcIndicator {

    /**
     * Day Order
     */
    DAY_ORDER((short) 0),

    /**
     * Gtc Order
     */
    GTC_ORDER((short) 1);

    private static final OrderIdgtcIndicator[] BY_WIRE = new OrderIdgtcIndicator[256];

    static {
        for (OrderIdgtcIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderIdgtcIndicator(short wire) {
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
    public static OrderIdgtcIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
