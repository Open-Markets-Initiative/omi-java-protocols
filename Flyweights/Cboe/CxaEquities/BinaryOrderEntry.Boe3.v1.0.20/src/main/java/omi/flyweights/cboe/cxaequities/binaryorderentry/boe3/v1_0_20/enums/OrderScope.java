package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * 3rd character: Order Scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderScope {

    /**
     * Purge Day orders (default)
     */
    DAY_ORDERS('D'),

    /**
     * Purge GTC and GTD orders
     */
    GTC_AND_GTD_ORDERS('M');

    private static final OrderScope[] BY_WIRE = new OrderScope[256];

    static {
        for (OrderScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderScope(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrderScope get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
